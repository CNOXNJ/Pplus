package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.sql.*;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.controller.PWTask;

/* Modification: ENH875, T0091, ENH961, ENH959, T0115, T0113, CCCV-E768 */

// ENH875 - move error log record deletion to WIPRows.deleteRows
// ENH961 - sets status in task

public class PromoterBean extends RCMObject {

	private static Log _log = PWServerLogManager.getLog(PromoterBean.class
			.getPackage().getName());

	private String packageId = null;
	private String packageName = null;
	private HashSet<String> tblComps = new HashSet<String>();
	private boolean syncXnXA = false;
	
	// ENH959 - keep statistics
	private RCMStatistics stats = null;

	public PromoterBean(Environment srcEnv, Environment targetEnv,
			WIPTableFilter filter) {
		super(srcEnv, targetEnv, filter);
	}

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String id) {
		packageId = id;
	}

	public int promote(StringBuffer err, boolean forceCompValidation,
			boolean bypassResGen,boolean bypassULCommGen,
			PWTask task, int totalRows) throws Exception {

		Connection localConn = null;
		Connection mfConn = null;

		Statement stmt = null;
		ResultSet rs = null;

		int status = 0;

		try {

			localConn = DBConnMgr.getInstance().getConnection(getPromotionEnvironment().getId(),DBConnMgr.APPL);
			mfConn = DBConnMgr.getInstance().getConnection(getPromotionEnvironment().getId(),DBConnMgr.BUSINESS_RULES);
			mfConn.setAutoCommit(false);

			ApplyHelper helper = new ApplyHelper(getPromotionEnvironment(),
					getPackageId(),getPackageName(), localConn, mfConn,userObject.getUserId());

		     long packetSize = getPromotionEnvironment().getProps().getPacketSize();

			_log.debug("Packet Size " + packetSize);

			WIPTableFilter filter = new WIPTableFilter();
			filter.setEnvironment(getPromotionEnvironment().getId());
			filter.setLocked(true);

			HashMap<Integer, String> sqls = WIPRow.getSelectSQL(filter, getOrderByTimeStampClause());
			Set<Integer> keys = sqls.keySet();

			HashSet<String> tableSet = new HashSet<String>();
			HashMap<String, ArrayList<WIPRow>> rowsToApply = new HashMap<String, ArrayList<WIPRow>>();
					
			int count = 0;
			stmt = localConn.createStatement();
			for (Integer wipTable : keys ){
				String sql = sqls.get(wipTable);

				_log.debug("Sql " + sql);
			//	if (filter instanceof AuditTableFilter && getPromotionEnvironment().isRemoteAudit())
			//		stmt = mfConn.createStatement();
			//	else
			//		stmt = localConn.createStatement();
				rs = SqlPW.query(SqlPW.SQL_WIP_ROWS, stmt, sql.trim());

				while (rs.next()) {
					WIPRow wipRow = WIPRowFactory.createWIPRow(rs, wipTable
							.intValue());
					String companyCode = wipRow.getCompanyCode();
					String tableId = wipRow.getTableId();

					boolean isNewTable = tableSet.add(tableId);
					boolean isNewCompany = tblComps.add(companyCode);

					if (isNewCompany || isNewTable) 
						isAuthorized(companyCode, tableId, err);
					

					if (err.toString().length() == 0) {
						if (!syncXnXA
								&& (tableId.trim().equals("000") || tableId
										.trim().equals("00X")))
							syncXnXA = true;

						ArrayList<WIPRow> list = rowsToApply.get(tableId);
						if (list == null)
							list = new ArrayList<WIPRow>();
						list.add(wipRow);

						rowsToApply.put(tableId, list);
						count++;

						if (count != 0 && count % 10000 == 0)
							_log.debug(count + " rows processed");

						if (count != 0 && count % packetSize == 0) {
							_log.info("Applying " + packetSize + " rows");
							helper.transferToBusinessRules(rowsToApply);
							rowsToApply.clear();
							task.setStatus(10 + (int)((float)count / (float)totalRows * 70.0),
									"Transferred " + count + " of " + totalRows + " row(s)");
						}
					}

				}

				Utils.closeResultSet(rs);
			//	Utils.closeStatement(stmt);
			}

			if (err.toString().length() == 0 && !rowsToApply.isEmpty()) {
				_log.info("Applying remaining Rows size " + rowsToApply.size());
				helper.transferToBusinessRules(rowsToApply);
				rowsToApply.clear();
			}
			stats = helper.getStatistics();

			if (err.toString().length() > 0) {
				if (mfConn!=null)
					mfConn.rollback();
				_log.debug("Rolled Back Changes");
				return status;
			}

			if (helper.isTransferToBusinessRulesSuccess()) 
			{
				task.setStatus(80, "Transferred " + count + " of " + totalRows + " row(s)");
				_log.debug("NO errors on Business rules Data Transfer");
					
				if (!getPromotionEnvironment().isCompDesigner()){
					task.setStatus(81, "Transferring row(s) to the Event Table");
					helper.transferToEventTable();
				}
				
				task.setStatus(85, "Transferring row(s) to the Audit Log");
				//if (getPromotionEnvironment().isRemoteAudit())
					//helper.transferToRemoteAuditTable();
				//else
					helper.transferToAuditTable();
				
				helper.insertPackageInfo(localConn, getPromotionEnvironment(), packageId, packageName);
				
	
				mfConn.commit();
				_log.debug("Committed the apply Changes");
				
				status |= ApplyHelper.STATUS_APPLIED;

				_log.info("Apply is successful and changes committed (package " + packageId + ")");
				
				task.setStatus(90, "Synchronizing");
				synchronizeLocalXnXA(mfConn,localConn);
				syncRowCountForCommonTables();
				synchronizeCompanies();
				TCBean.getInstance().clearCache(helper.getChangedTables());
				task.setStatus(95, "Deleting row(s) from the WIP");
				deleteRecordsFromLocalWIP(localConn);
				
				_log.debug("Syncronized local tables and deleted the changes from WIP");
				
				err.setLength(0);

//				if (!forceCompValidation){
//					status |= ApplyHelper.STATUS_COMPANY_VALIDATION_BYPASSED;
//					_log.debug("Company Validation bypassed");
//				}
//				else{
//					helper.validateCompanies(err);
//					_log.debug("Company Validation done");
//				}

				
				if (bypassULCommGen){
				    _log.info("UL Guidelines Generation bypassed");
				}else{
				    _log.info("Starting UL Guidelines Generation");
					if (err.length() == 0 && helper.isCommutationRegenRequired()) {
						task.setStatus(97, "Starting Guideline Generation");
						syncRowCountForCommonTables();
						StringBuffer tmpErr = new StringBuffer();
						helper.regenCommutation(tmpErr);
						if (tmpErr.length() == 0) {
							status |= ApplyHelper.STATUS_COMMUTATIONS_REGENERATED;
						} else {
							err.append("Guideline Regeneration failed with following reasons:<br>");
							err.append(tmpErr);
						}
					}
					_log.info("UL Guidelines Generated");
				}

				if (bypassResGen){
				    _log.info("Reserves Generation bypassed");
				    status |= ApplyHelper.STATUS_REGEN_RESERVERS_BYPASSED;
				}else{
				    _log.info("Starting Reserves Generation");
					if (err.length() == 0 && helper.isReservesRegenRequired()) {
						task.setStatus(96, "Starting Reserves Generation");
						syncRowCountForCommonTables();
						StringBuffer tmpErr = new StringBuffer();
						helper.regenReservers(tmpErr);
						if (tmpErr.length() == 0) {
							status |= ApplyHelper.STATUS_RESERVERS_REGENERATED;
						} else {
							err.append("Reserves Regeneration failed with following reasons:<br>");
							err.append(tmpErr);
						}
					}
					_log.info("Reserves Generated");
				}

			} else 
			{
				mfConn.rollback();
				_log.debug("Rolled Back Changes");
				// CCCV-D506 - handle promote errors differently
				if ( isPromotion() ) {
					helper.transferToErrorMessage(err, localConn);
					deleteRecordsFromLocalWIP(localConn);
				} else {
					helper.transferToErrorTable();
					if (helper.getErrorSequences() != null)
						markFailedRowsInWip(localConn,helper.getErrorSequences());
				}
			}
		} catch (Throwable e) {
			mfConn.rollback();
			throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(localConn);
			DBConnMgr.getInstance().releaseConnection(mfConn);
		}

		return status;
	}

	private void deleteRecordsFromLocalWIP(Connection localConn) throws Exception {
		WIPTableFilter filter = new WIPTableFilter();
		filter.setEnvironment(getPromotionEnvironment().getId());
		filter.setLocked(true);
		WIPRows.deleteRows(localConn,filter);
	}

	private void markFailedRowsInWip(Connection connection,ArrayList failedRowSeqNums)
			throws Exception {

		if (failedRowSeqNums.isEmpty())
			return;

	
		PreparedStatement pstmtCommon = null;
		PreparedStatement pstmtPlan = null;
		PreparedStatement pstmtIndex = null;
		

		try {
		
			Iterator iter = failedRowSeqNums.iterator();
			StringBuffer csv = new StringBuffer("('");
			int numMarked = 0;
			while (iter.hasNext()) {
				String sq = (String) iter.next();
				if (numMarked != 0)
					csv.append("','");
				csv.append(sq);
				numMarked++;
			}
			csv.append("')");

			WIPProperties wipProp = WIPProperties.getInstance();

			if (_log.isTraceEnabled())
				_log.trace("DBSEQ: <" + csv.toString() + ">");

			pstmtCommon = connection
					.prepareStatement("update "
							+ getPromotionEnvironment().getApplSchema()
							+ ".commonwip set error_indicator = 'Y' where db_sequence in "
							+ csv);

			pstmtPlan = connection
					.prepareStatement("update "
							+ getPromotionEnvironment().getApplSchema()
							+ ".planwip set error_indicator = 'Y' where db_sequence in "
							+ csv);

			pstmtIndex = connection
					.prepareStatement("update "
							+ getPromotionEnvironment().getApplSchema()
							+ ".indexwip set error_indicator = 'Y' where db_sequence in "
							+ csv);

			int result = SqlPW.update(SqlPW.SQL_WIP_INS_ERRS, pstmtCommon);
			if (result != failedRowSeqNums.size())
				result = result
						+ SqlPW.update(SqlPW.SQL_WIP_INS_ERRS, pstmtIndex);
			if (result != failedRowSeqNums.size())
				result = result
						+ SqlPW.update(SqlPW.SQL_WIP_INS_ERRS, pstmtPlan);

			_log.debug("Done setting row error indicators.");

		} catch (Exception ex) {
			throw WrapperException
					.wrap(ex,
							"Errors occured during Promotion and exception raised while updating the WIP\n");
		} finally {
			Utils.closePreparedStatement(pstmtCommon);
			Utils.closePreparedStatement(pstmtPlan);
			Utils.closePreparedStatement(pstmtIndex);
		}
	}

	private void synchronizeLocalXnXA(Connection brConn,Connection applConn) throws Exception {

		if (!syncXnXA) {
			_log.info("No X and XA changes so no need to sync the local tables");
			return;
		}
	
		try {
			
			_log.info("X and XA changes are applied so sync the local tables");
			EnvironmentLoader.reloadLocal(brConn,applConn, getPromotionEnvironment(),tblComps);
			_log.info("Sync complete");
		} catch (Exception e) {
			throw WrapperException
					.wrap(e,"Apply/promotion is Successful but failed to update the local T000X/T000XA.\nContact your Administrator");
		}
	}

	private void syncRowCount() {
		getPromotionEnvironment().getAssistent().clearRowCountCache();
	}

	private void synchronizeCompanies() {
		getPromotionEnvironment().getAssistent().synchronizeCompanies();
	}

	private void syncRowCountForCommonTables() {
		syncRowCount();
	}

	private boolean isAuthorized(String companyCode, String tableId,
			StringBuffer errbuf) throws Exception {

		boolean authorized = userObject.isPermitted(getPromotionEnvironment().getId(),
				companyCode, tableId, PolicyConstants.UPDATE);

		if (!authorized) {
			errbuf.append("You are not authorized to modify Table ")
				.append(tableId).append(" for Company ").append(companyCode)
				.append(" in Environment ").append(getPromotionEnvironment().getId())
				.append("\n");
		}

		return authorized;
	}

	public String getPackageName() {
		return packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}
	
	public RCMStatistics getStatistics() {
		return stats;
	}

}