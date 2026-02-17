package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.rcm.service.RemoteService;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderPLANWIP;

/* Modifications: ENH874, T0103, T0091, CCCV-E365, CCCV-E366, T0094, CCCV-D506, ENH959, T0115, ENH961 , CCCV-E768 */
// ENH959 - use task.failed(Throwable t)
// ENH961 - rework exception handling

public class ApplyHelper {

	private static Log _log = PWServerLogManager.getLog(ApplyHelper.class
			.getPackage().getName());

	// apply status bit flags
	public static final int STATUS_APPLIED = 0x0001;

	public static final int STATUS_COMPANY_VALIDATION_BYPASSED = 0x0002;

	public static final int STATUS_RESERVERS_REGENERATED = 0x0004;

	public static final int STATUS_REGEN_RESERVERS_BYPASSED = 0x0008;
	
	public static final int STATUS_COMMUTATIONS_REGENERATED = 0x0010;

	// ENH874
	public static final String TIMESTAMP_FORMAT = "yyyy-MM-dd-HH.mm.ss.SSS";

	static final String UPDATE = "UPDATE";

	static final String INSERT = "INSERT";

	static final String DELETE = "DELETE";

	private long packetSize = 32000;

	private Environment environment = null;

	private String packageId = null;
	
	private String packageName = null;

	private Connection localConn = null;

	private Connection mfConn = null;

	private Map<Long, String> erroredRows = new TreeMap<Long, String>();

	private ArrayList<String> errorSequences = new ArrayList<String>();

	private HashMap<String, WIPRow> rowsToEventTable = new HashMap<String, WIPRow>();

	private HashSet<String> companiesToValidate = new HashSet<String>();

	private HashSet<String> companiesToRegenReservers = new HashSet<String>();
	
	private HashSet<String> companiesToRegenCommutations = new HashSet<String>();

//	private HashMap<String, String> tableConCacheKeys = new HashMap<String, String>();
	
	private RemoteService remoteService = null;
	
	private String userId = null;
	
	private Set<String> changedTables = new HashSet<String>(); 
	
	// ENH874
	private long currentTimestamp = 0;
	private int uniqueMicrosecond = 0;
	
	// ENH959 - keep statistics
	private RCMStatistics stats = new RCMStatistics();
	
	public ApplyHelper(Environment environment, String pkgID, String pkgName, Connection localConn,
			Connection mfConn,String userId) {

		this.environment = environment;
		this.packageId = pkgID;
		this.packageName = pkgName;
		this.localConn = localConn;
		this.mfConn = mfConn;
		packetSize = environment.getProps().getPacketSize();
		this.userId = userId;
		remoteService = new RemoteService(environment, packageId, userId);
	}

	public void transferToBusinessRules(HashMap<String, ArrayList<WIPRow>> rowsToApply) throws Exception {

		ArrayList<WIPRow> rowsToInsert = new ArrayList<WIPRow>();
		ArrayList<WIPRow> rowsToDelete = new ArrayList<WIPRow>();
		ArrayList<WIPRow> rowsToUpdate = new ArrayList<WIPRow>();

		Iterator<String> keysIter = rowsToApply.keySet().iterator();

		while (keysIter.hasNext()) // for each table..
		{
			String tableId = keysIter.next();
			ArrayList<WIPRow> rows = rowsToApply.get(tableId);
			if (rows.size() > 0) {
				WIPRow wipRow = rows.get(0);
				changedTables.add(wipRow.getEnvironment()+"\t"+wipRow.getCompanyCode()+"\t"+wipRow.getDdlName());
				_log.info("User " + userId + " is applying " + rows.size() + " row(s) to table "
					+ tableId + " for package " + packageId + " (project "
					+ wipRow.getProjectName().trim() + ")");
			}

			rowsToInsert.clear();
			rowsToDelete.clear();
			rowsToUpdate.clear();

			for (int i = 0; i < rows.size(); i++) {
				WIPRow wipRow = rows.get(i);

				prepareEventRows(wipRow);

				checkForCompanyValidation(wipRow);
				checkForRegenReservers(wipRow);
				checkForRegenCommutation(wipRow);

				if (wipRow.getOperation().equals(UPDATE))
					rowsToUpdate.add(wipRow);

				else if (wipRow.getOperation().equals(INSERT))
					rowsToInsert.add(wipRow);

				else if (wipRow.getOperation().equals(DELETE))
					rowsToDelete.add(wipRow);

			}

			TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(tableId);
			performDeletes(rowsToDelete, td);
			stats.totalDeleted += rowsToDelete.size();
			performUpdates(rowsToUpdate, td);
			stats.totalUpdated += rowsToUpdate.size();
			performInserts(rowsToInsert, td);
			stats.totalInserted += rowsToInsert.size();
			_log.info(tableId + " apply complete with " + erroredRows.size() + " errors.");
		}
	
	}

	public boolean isTransferToBusinessRulesSuccess() {
		return erroredRows.isEmpty();
	}

	public boolean isReservesRegenRequired() {
		return (companiesToRegenReservers.size() > 0);
	}
	
	public boolean isCommutationRegenRequired() {
		return (companiesToRegenCommutations.size() > 0);
	}

	public void transferToEventTable() throws Exception {

		String delSql = "DELETE FROM "
				+ environment.getSchema()
				+ ".TPWEV WHERE ENVIRONMENT=? AND DDLNAME=? AND COMPANY_CODE=? "
				+ "AND PRODUCT_PREFIX=? AND SUBSET_NAME=? ";

		String insSql = "Insert into " + environment.getSchema()
				+ ".TPWEV (ENVIRONMENT, DDLNAME, COMPANY_CODE, "
				+ "PRODUCT_PREFIX, SUBSET_NAME ) VALUES(?, ?, ?, ?, ? )";

		updateEventTable(delSql);
		updateEventTable(insSql);

		_log.debug("Transferred to Event Table");
	}

	private void updateEventTable(String sql) throws Exception {

		StringBuffer errorMsg = new StringBuffer(
				"Event table update is failed.Rolled back all the applied changes. Error is \n");
		PreparedStatement ps = null;
		try {
			ps = mfConn.prepareStatement(sql);
			Iterator<String> keysIter = rowsToEventTable.keySet().iterator();

			int count = 0;
			while (keysIter.hasNext()) {
				String key = keysIter.next();
				WIPRow wipRow = rowsToEventTable.get(key);
				ps.setObject(1, wipRow.getEnvironment());
				ps.setObject(2, wipRow.getDdlName());
				ps.setObject(3, wipRow.getCompanyCode());
				ps.setObject(4, HighValueHandler.convertAsteriskToHV(wipRow
						.getProductPrefix(), wipRow.getEnvironment()));
				ps.setObject(5, wipRow.getSubsetName());
				ps.addBatch();
				count++;

				if (count != 0 && count % packetSize == 0)
					executeBatch(ps);

			}

			executeBatch(ps);

		} catch (SQLException ex) {
			if (!sql.startsWith("DELETE")) 
				throw WrapperException.wrap(ex,"Event Table Update Failed ");
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		} finally {
			Utils.closePreparedStatement(ps);
		}

	}

	public void transferToErrorTable() throws Exception {

		String sql = "Insert into "
				+ environment.getApplSchema()
				+ ".ERROR (ENVIRONMENT,PACKAGE_ID, ERROR_SEQUENCE, ERROR_NUMBER_TEXT) VALUES(?, ?, ?, ?)";

		PreparedStatement ps = null;
		try {
			ps = localConn.prepareStatement(sql);
			Iterator<Long> keysIter = erroredRows.keySet().iterator();

			int count = 0;
			while (keysIter.hasNext()) {
				Long dbSeq = keysIter.next();
				String msg = erroredRows.get(dbSeq);
				if (msg.length() > 200)
					msg = msg.substring(0, 200);

				// CCCV-E365 - code was using schema instead of ID
				ps.setObject(1, environment.getId());
				ps.setObject(2, packageId);
				ps.setObject(3, dbSeq.longValue() + "");
				ps.setObject(4, msg);
				ps.addBatch();
				count++;
				errorSequences.add(dbSeq.longValue() + "");
				if (count != 0 && count % packetSize == 0)
					executeBatch(ps);

			}
			executeBatch(ps);
			_log.debug("Transferred to Error Table");
		} finally {
			Utils.closePreparedStatement(ps);
		}
	}

	// CCCV-D506
	public void transferToErrorMessage(StringBuffer err, Connection localConn) throws Exception {
		Iterator<Long> keysIter = erroredRows.keySet().iterator();

		StringBuffer oldImage = new StringBuffer();
		StringBuffer newImage = new StringBuffer();
		
		int count = 1;
		while (keysIter.hasNext()) {
			Long dbSeq = keysIter.next();
			String msg = erroredRows.get(dbSeq);
			if (msg.length() > 200)
				msg = msg.substring(0, 200);
		
			getErrorRowImages(dbSeq, oldImage, newImage, localConn);

			err.append("error " + count + ": " + msg + "\n");
			err.append("    Old image: " + oldImage + "\n");
			err.append("    New image: " + newImage + "\n");

			count++;
			if ( count >= 20 ) {
				err.append("More...\n");
				break;
			}
		}
	}
	
	// CCCV-D506
	private void getErrorRowImages(Long dbSeq, StringBuffer oldImage,
			StringBuffer newImage, Connection localConn) throws Exception {
		oldImage.setLength(0);
		newImage.setLength(0);
		
		WIPTableFilter filter = new WIPTableFilter();
		filter.setEnvironment(environment.getId());
		Vector<Long> dbSeqs = new Vector<Long>();
		dbSeqs.add(dbSeq);
		filter.setDbSequence(dbSeqs);
		
		WIPRows wipRows = new WIPRows(localConn, filter, "", false);
		if ( wipRows.size() > 0 ) {
			WIPRow wipRow = wipRows.get(0);
			oldImage.append(UtilMethods.getAuditDataWithDelims(wipRow,
					wipRow.getKeyAndDataConcatenated(false), true));
			if ( !wipRow.getOperation().equals("DELETE") ) {
				newImage.append(UtilMethods.getAuditDataWithDelims(wipRow,
						wipRow.getKeyAndDataConcatenated(true), true));
			}
		}
	}

	// ENH874 - rewrite transferToAuditTable such that audit timestamps are unique
	/*
	public void transferToAuditTable() throws Exception {
		Statement stmt = null;
		
		String timestamp = new Timestamp((new java.util.Date()).getTime()).toString();
		
		String insertSql = "INSERT INTO "+ environment.getApplSchema()+ ".AUDIT ";
		//spr 2615 promote user id not getting populated. 
		String commonWIPSql = " ( Select ENVIRONMENT, DDLNAME, TABLE_ID, COMPANY_CODE, PRODUCT_PREFIX, "
				+ " SUBSET_NAME, NEW_CONCAT_KEY, NEW_DATA, OPERATION, OLD_CONCAT_KEY, OLD_DATA , "
				+ " PROJECT_NAME, CHANGE_USER_ID,'"+userId.toUpperCase()+"' as PROMOTE_USER_ID, '"+timestamp+"' as TIME_STAMP, '"
				+ packageId + "' FROM " + environment.getApplSchema()
				+ ".COMMONWIP " + " WHERE PROMOTION_LOCK = 'L' )";

		String indexWIPSql = "( Select ENVIRONMENT ,'T000XA' as DDLNAME, '00X' AS TABLE_ID,  COMPANY_CODE,  " +
				"PRODUCT_PREFIX, '' AS SUBSET_NAME,  COMPANY_CODE CONCAT PRODUCT_PREFIX CONCAT PRIMARY_TABLE_ID " +
				"CONCAT PRIMARY_PTR_SUBSET CONCAT SECONDARY_TABLE_ID CONCAT SECNDRY_PTR_SUBSET CONCAT " +
				"SECNDRY_TABLE_VAR AS NEW_CONCAT_KEY,'' AS NEW_DATA,  OPERATION,  OLD_CONCAT_KEY, '' AS OLD_DATA,  " +
				"PROJECT_NAME,  CHANGE_USER_ID,  '"+userId.toUpperCase()+"' as PROMOTE_USER_ID, '"+timestamp+"' as TIME_STAMP,  PACKAGE_ID  FROM " 
				+ environment.getApplSchema()+".INDEXWIP " + " WHERE PROMOTION_LOCK = 'L' )";
		
		String planWIPSql = "( Select ENVIRONMENT ,'T000X' as DDLNAME, '000' AS TABLE_ID,  COMPANY_CODE, " +
				"PRODUCT_PREFIX, '' AS SUBSET_NAME, COMPANY_CODE CONCAT PRODUCT_PREFIX CONCAT PRODUCT_SUFFIX " +
				" CONCAT PLAN_CODE CONCAT ISSUE_STATE CONCAT LINE_OF_BUSINESS CONCAT CHAR(EFFECTIVE_DATE) " +
				" CONCAT PLAN_TYPE CONCAT TABLE_PTR_ID CONCAT TABLE_PTR_VAR CONCAT TABLE_PTR_SUBSET " +
				" AS NEW_CONCAT_KEY,  '' AS NEW_DATA,  OPERATION,   OLD_COMPANY_CODE " +
				"CONCAT OLD_PRODUCT_PREFIX CONCAT OLD_PRODUCT_SUFFIX CONCAT OLD_PLAN_CODE CONCAT  " +
				"OLD_ISSUE_STATE  CONCAT  OLD_LOB CONCAT  CHAR(OLD_EFFECTIVE_DATE) " +
				" CONCAT OLD_PLAN_TYPE CONCAT OLD_PTR_ID CONCAT OLD_PTR_VAR CONCAT OLD_PTR_SUBSET " +
				" AS OLD_CONCAT_KEY, '' AS OLD_DATA,  PROJECT_NAME, CHANGE_USER_ID, " +
				"'"+userId.toUpperCase()+"' as PROMOTE_USER_ID, '"+timestamp+"' as TIME_STAMP, PACKAGE_ID  from "+ environment.getApplSchema()+".PLANWIP"+ 
				" WHERE PROMOTION_LOCK = 'L' )";

		try {
			stmt = localConn.createStatement();
			_log.debug("CommonWIP rows SQL "+commonWIPSql);
			stmt.executeUpdate(insertSql+commonWIPSql);
			if (!environment.isCompDesigner()){
			_log.debug("CommonWIP rows SQL "+indexWIPSql);
			stmt.executeUpdate(insertSql+indexWIPSql);
			_log.debug("CommonWIP rows SQL "+planWIPSql);
			stmt.executeUpdate(insertSql+planWIPSql);
			}
			_log.info("Copied WIP rows to Audit table ");
		} catch (Exception e) {
			throw WrapperException.wrap(e," Audit Table insert is failed. Rolled back the applied changes Error is "
							+ e.getMessage());
		} finally {
			Utils.closeStatement(stmt);
		}

	}
	*/
	
	public boolean insertPackageInfo(Connection connection, Environment env,
	        String packageId, String packageName) throws Exception {

		StringBuffer insertsb = new StringBuffer();
		insertsb.append("INSERT INTO ").append(env.getApplSchema()).append(
		        ".PACKAGE_NAME ");
		insertsb
		        .append("(ENVIRONMENT, PACKAGE_ID, PACKAGE_NAME) VALUES (?, ?, ?) ");
		PreparedStatement insertPreparedStmt = null;
		
			
		try {
			insertPreparedStmt = connection.prepareStatement(insertsb
			        .toString());
			insertPreparedStmt.setString(1, env.getId());
			insertPreparedStmt.setString(2, packageId);
			insertPreparedStmt.setString(3, packageName);

			int count = insertPreparedStmt.executeUpdate();
			if (count != 1)
				return false;

		}  finally {
			Utils.closePreparedStatement(insertPreparedStmt);
		}
		return true;
	}
	
	public void transferToAuditTable() throws Exception {
		String insertSql = "INSERT INTO "+ environment.getApplSchema()+ ".AUDIT "
			+ " ( ENVIRONMENT, DDLNAME, TABLE_ID, COMPANY_CODE, PRODUCT_PREFIX, "
			+ " SUBSET_NAME, NEW_CONCAT_KEY, NEW_DATA, OPERATION, OLD_CONCAT_KEY, OLD_DATA,"
			+ " PROJECT_NAME, CHANGE_USER_ID, PROMOTE_USER_ID, TIME_STAMP, PACKAGE_ID )"
			+ " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		String commonWIPSql = "Select ENVIRONMENT, DDLNAME, TABLE_ID, COMPANY_CODE, PRODUCT_PREFIX, "
			+ " SUBSET_NAME, NEW_CONCAT_KEY, NEW_DATA, OPERATION, OLD_CONCAT_KEY, OLD_DATA , "
			+ " PROJECT_NAME, CHANGE_USER_ID,'"+userId.toUpperCase()+"' as PROMOTE_USER_ID, "
			+ "'" + packageId + "' as PACKAGE_ID"
			+ " FROM " + environment.getApplSchema() + ".COMMONWIP "
			+ " WHERE PROMOTION_LOCK = 'L'";

		String indexWIPSql = "Select ENVIRONMENT ,'T000XA' as DDLNAME, '00X' AS TABLE_ID,  COMPANY_CODE,  " +
			"PRODUCT_PREFIX, '' AS SUBSET_NAME,  COMPANY_CODE CONCAT PRODUCT_PREFIX CONCAT PRIMARY_TABLE_ID " +
			"CONCAT PRIMARY_PTR_SUBSET CONCAT SECONDARY_TABLE_ID CONCAT SECNDRY_PTR_SUBSET CONCAT " +
			"SECNDRY_TABLE_VAR AS NEW_CONCAT_KEY,'' AS NEW_DATA,  OPERATION,  OLD_CONCAT_KEY, '' AS OLD_DATA,  " +
			"PROJECT_NAME,  CHANGE_USER_ID,  '"+userId.toUpperCase()+"' as PROMOTE_USER_ID, "
			+ "'" + packageId + "' as PACKAGE_ID"
			+ " FROM " + environment.getApplSchema()+".INDEXWIP "
			+ " WHERE PROMOTION_LOCK = 'L'";
		
		// plan key
		String planWIPSql = new SQLBuilderPLANWIP(environment.getId()).buildSelectForAudit(userId, packageId);
/*
		String planWIPSql = "Select ENVIRONMENT ,'T000X' as DDLNAME, '000' AS TABLE_ID,  COMPANY_CODE, " +
			"PRODUCT_PREFIX, '' AS SUBSET_NAME, COMPANY_CODE CONCAT PRODUCT_PREFIX CONCAT PRODUCT_SUFFIX " +
			" CONCAT PLAN_CODE CONCAT ISSUE_STATE CONCAT LINE_OF_BUSINESS CONCAT CHAR(EFFECTIVE_DATE) " +
			" CONCAT PLAN_TYPE CONCAT TABLE_PTR_ID CONCAT TABLE_PTR_VAR CONCAT TABLE_PTR_SUBSET " +
			" AS NEW_CONCAT_KEY,  '' AS NEW_DATA,  OPERATION,   OLD_COMPANY_CODE " +
			"CONCAT OLD_PRODUCT_PREFIX CONCAT OLD_PRODUCT_SUFFIX CONCAT OLD_PLAN_CODE CONCAT  " +
			"OLD_ISSUE_STATE  CONCAT  OLD_LOB CONCAT  CHAR(OLD_EFFECTIVE_DATE) " +
			" CONCAT OLD_PLAN_TYPE CONCAT OLD_PTR_ID CONCAT OLD_PTR_VAR CONCAT OLD_PTR_SUBSET " +
			" AS OLD_CONCAT_KEY, '' AS OLD_DATA,  PROJECT_NAME, CHANGE_USER_ID, " +
			"'"+userId.toUpperCase()+"' as PROMOTE_USER_ID, PACKAGE_ID  from "+ environment.getApplSchema()+".PLANWIP"+ 
			" WHERE PROMOTION_LOCK = 'L'";
*/

		PreparedStatement pstmt = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			stmt = localConn.createStatement();
			pstmt = localConn.prepareStatement(insertSql);
			
			int count = 0;
			rs = stmt.executeQuery(commonWIPSql);
			count = insertAuditValues(pstmt, rs, count);
			Utils.closeResultSet(rs);

			if (!environment.isCompDesigner()){
				rs = stmt.executeQuery(indexWIPSql);
				count = insertAuditValues(pstmt, rs, count);
				Utils.closeResultSet(rs);
	
				rs = stmt.executeQuery(planWIPSql);
				count = insertAuditValues(pstmt, rs, count);
			}
			executeBatch(pstmt);
		} catch (Exception e) {
			throw WrapperException.wrap(e," Audit Table insert failed. Rolled back the applied changes. Error is "
							+ e.getMessage());
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			Utils.closePreparedStatement(pstmt);
		}

	}
	
	// ENH874 - include unique timestamp in sql.
	private int insertAuditValues(PreparedStatement pstmt, ResultSet rs, int count)
			throws Exception {	
		
		while ( rs.next() ) {
			
			long now = System.currentTimeMillis();
			if ( now != currentTimestamp ) {
				currentTimestamp = now;
				uniqueMicrosecond = 0;
			} else {
				uniqueMicrosecond++;
			}
			SimpleDateFormat displayFmt = new SimpleDateFormat(TIMESTAMP_FORMAT);
			String sTimestamp = displayFmt.format(new java.util.Date(currentTimestamp));
			String unique = "00" + uniqueMicrosecond;
			unique = unique.substring(unique.length()-3);
			sTimestamp += unique;

			pstmt.setString(1, rs.getString("ENVIRONMENT"));
			pstmt.setString(2, rs.getString("DDLNAME"));
			pstmt.setString(3, rs.getString("TABLE_ID"));
			pstmt.setString(4, rs.getString("COMPANY_CODE"));
			pstmt.setString(5, rs.getString("PRODUCT_PREFIX"));
			pstmt.setString(6, rs.getString("SUBSET_NAME"));
			pstmt.setString(7, rs.getString("NEW_CONCAT_KEY"));
			pstmt.setString(8, rs.getString("NEW_DATA"));
			pstmt.setString(9, rs.getString("OPERATION"));
			pstmt.setString(10, rs.getString("OLD_CONCAT_KEY"));
			pstmt.setString(11, rs.getString("OLD_DATA"));
			pstmt.setString(12, rs.getString("PROJECT_NAME"));
			pstmt.setString(13, rs.getString("CHANGE_USER_ID"));
			pstmt.setString(14, rs.getString("PROMOTE_USER_ID"));
			pstmt.setString(15, sTimestamp);
			pstmt.setString(16, packageId);
			pstmt.addBatch();
			count++;
			if (count % packetSize == 0)
				executeBatch(pstmt);
		}
		return count;
	}
	
	private void prepareEventRows(WIPRow wipRow) {
		StringBuffer wipInfo = new StringBuffer();
		wipInfo.append(wipRow.getEnvironment());
		wipInfo.append(wipRow.getTableId());
		wipInfo.append(wipRow.getCompanyCode());
		wipInfo.append(wipRow.getProductPrefix());
		wipInfo.append(wipRow.getSubsetName());

		if (!rowsToEventTable.containsKey(wipInfo.toString().trim()))
			rowsToEventTable.put(wipInfo.toString().trim(), wipRow);

	}

	private void checkForCompanyValidation(WIPRow wipRow) {
		String tableName = wipRow.getDdlName();
		if (SpecialHandling.getInstance().isPlanRelatedSubsetTable(tableName)
				|| SpecialHandling.getInstance().isTableZeroOrXA(tableName)) {
			companiesToValidate.add(wipRow.getCompanyCode());
		}
	}

	private void checkForRegenReservers(WIPRow wipRow) {
		String tableId = wipRow.getTableId();
		if (SpecialHandling.getInstance().isRegenReserversTable(tableId)) {
			companiesToRegenReservers.add(wipRow.getCompanyCode());
		}
	}
	
	private void checkForRegenCommutation(WIPRow wipRow) {
		String tableId = wipRow.getTableId();
		if (SpecialHandling.getInstance().isRegenCommutationTable(tableId)) {
			companiesToRegenCommutations.add(wipRow.getCompanyCode());
		}
	}
	
	public void regenCommutation(StringBuffer errors) {
	
		Iterator<String> it = companiesToRegenCommutations.iterator();
		try {
			while (it.hasNext()) {
				String companyCode = it.next();
				errors.setLength(0);
				remoteService.regenerateCommutation(mfConn, companyCode, errors);
				if (errors.length() > 0)
					break;
			}
		} catch (Exception e) {
			//e.printStackTrace();
			_log.info(Utils.getStackTrace(e));
			errors.append(Utils.getStackTrace(e));
		}
	}

	public void regenReservers(StringBuffer errors) {
	
		Iterator<String> it = companiesToRegenReservers.iterator();

		try {
			while (it.hasNext()) {
				String companyCode = it.next();
				errors.setLength(0);
				remoteService.regenerateReservers(mfConn, companyCode, errors);
				if (errors.length() > 0)
					break;
			}
		} catch (Exception e) {
			//e.printStackTrace();
			_log.info(Utils.getStackTrace(e));
			errors.append(Utils.getStackTrace(e));
		}
	}

	private void performInserts(ArrayList<WIPRow> rowsToInsert, TableDescriptor td)
			throws SQLException, Exception {

		if (rowsToInsert.isEmpty())
			return;

		PreparedStatement ps = null;
		try {
			String sql = td.prepareInsertStmt(environment.getSchema());
			ps = mfConn.prepareStatement(sql);
			WIPRow wipRow = null;

			ArrayList<Long> dbSeq = new ArrayList<Long>();
			for (int i = 0; i < rowsToInsert.size(); i++) {
				wipRow = rowsToInsert.get(i).transformToCommon();
				setValues(ps, td.getColumnDescriptors(),wipRow.getKeyAndDataConcatenated(true) , 0);
				ps.addBatch();
				dbSeq.add(new Long(wipRow.getDbSequence()));
				if (i != 0 && i % packetSize == 0) {
					executeBatch(ps, dbSeq);
					dbSeq.clear();
				}
			}
			_log.debug("Applying Inserts for table "+td.getDDLName());
			executeBatch(ps, dbSeq);
		} finally {
			Utils.closePreparedStatement(ps);
		}
	}

	private void performUpdates(ArrayList<WIPRow> rowsToUpdate, TableDescriptor td)
			throws SQLException, Exception {

		if (rowsToUpdate.isEmpty())
			return;

		PreparedStatement ps = null;
		try {
			String sql = td.prepareUpdateStmt(environment.getSchema());
			ps = mfConn.prepareStatement(sql);
			WIPRow wipRow = null;
			ArrayList<Long> dbSeq = new ArrayList<Long>();
			for (int i = 0; i < rowsToUpdate.size(); i++) {
				wipRow = rowsToUpdate.get(i).transformToCommon();
				String oldKey = wipRow.getOldConcatKey();
				setValues(ps, td.getColumnDescriptors(),wipRow.getKeyAndDataConcatenated(true) , 0);
				setValues(ps, td.getKeyColumnDescriptors(), oldKey, td
						.getColumnDescriptors().size());
				ps.addBatch();
				dbSeq.add(new Long(wipRow.getDbSequence()));
				if (i != 0 && i % packetSize == 0) {
					executeBatch(ps, dbSeq);
					dbSeq.clear();
				}
			}
			_log.debug("Applying updates for table "+td.getDDLName());
			executeBatch(ps, dbSeq);
		} finally {
			Utils.closePreparedStatement(ps);
		}
	}

	private void performDeletes(ArrayList<WIPRow> rowsToDelete, TableDescriptor td)
			throws SQLException, Exception {
		if (rowsToDelete.isEmpty())
			return;

		PreparedStatement ps = null;

		try {
			String sql = td.prepareDeleteStmt(environment.getSchema());
			ps = mfConn.prepareStatement(sql);

			WIPRow wipRow = null;
			ArrayList<Long> dbSeq = new ArrayList<Long>();
			for (int i = 0; i < rowsToDelete.size(); i++) {
				wipRow = rowsToDelete.get(i).transformToCommon();
				String oldKeyData = wipRow.getOldConcatKey();
				setValues(ps, td.getKeyColumnDescriptors(), oldKeyData, 0);
				ps.addBatch();
				dbSeq.add(new Long(wipRow.getDbSequence()));
				if (i != 0 && i % packetSize == 0) {
					executeBatch(ps, dbSeq);
					dbSeq.clear();
				}

			}
			_log.debug("Applying deletes for table "+td.getDDLName());
			executeBatch(ps, dbSeq);
		} finally {
			Utils.closePreparedStatement(ps);
		}
	}

	private void setValues(PreparedStatement ps, Vector<ColumnDescriptor> columndescriptors,
			String data, int startIndex) throws Exception {
		int start = 0;
		int end = 0;
		String value = null;

		for (int count = 0; count < columndescriptors.size(); count++) {
			ColumnDescriptor cd = columndescriptors
					.get(count);
			int dataType = cd.getDataType();
			int originalColumnLength = cd.getColumnSize();
			end = end + originalColumnLength;

			if (isNumeric(dataType)) {
				start++;
				end++;
				value = data.substring(start, end);
				int decimalDigits = cd.getDecimalDigits();
				if (decimalDigits > 0) {
					int decimalPostion = value.length() - decimalDigits;
					value = value.substring(0, decimalPostion) + "."
							+ value.substring(decimalPostion);
				}
			} else {
				value = data.substring(start, end);
				if (cd.isKey() && value.indexOf("*") != -1)
					value = HighValueHandler.convertAsteriskToHV(value, environment.getId());
			}

			switch (dataType) {
				case 1: // CHAR
					ps.setString((startIndex + count + 1), value);
					break;
				case 3: // DOUBLE
				case 5: // SHORT
					ps.setObject((startIndex + count + 1), new Double(value));
					break;
				case 91: // DATE
					ps.setObject((startIndex + count + 1), value);
					break;
				default:
					throw new Exception("UNKNOWN DATATYPE (" + dataType + ")");
			}

			start = start + originalColumnLength;
		}

	}

	private boolean isNumeric(int dataType) {
		switch (dataType) {
			case java.sql.Types.BIGINT:
			case java.sql.Types.INTEGER:
			case java.sql.Types.SMALLINT:
			case java.sql.Types.DOUBLE:
			case java.sql.Types.DECIMAL:
				return true;
		}
		return false;
	}

	private void executeBatch(PreparedStatement ps)
			throws BatchUpdateException, SQLException {
		executeBatch(ps, null);
	}

	// CCCV-E366 (SPR 6234) - improve batch error handling
	private void executeBatch(PreparedStatement ps, ArrayList<Long> dbseq)
			throws BatchUpdateException, SQLException {

		boolean recordErrors = (dbseq != null);

		try {
			_log.debug("Executing batch...........");
			 int updateCounts[] = ps.executeBatch();
			 
			for (int i=0; i < updateCounts.length; i++) { 
				if (updateCounts[i] < 0)
					_log.debug("**Warning: Update Count unknown***");
				// TT wmA SPR 6234, 6235 - MFE bug: no key match does not throw an exception
				if ( recordErrors && (updateCounts[i] == 0) ) 
					erroredRows.put(dbseq.get(i), "No row with the matching key was found for UPDATE or DELETE.");
			}
						 
			_log.debug("batch Execution done");

		} catch (BatchUpdateException bex) {

			_log.debug("Batch exception....");
			_log.debug("Error Code...."+bex.getErrorCode());
			_log.debug("SQL State...."+bex.getSQLState());
			_log.debug("Error Message...."+bex.getMessage());
			
			int[] updateCounts = bex.getUpdateCounts();
			_log.debug("Update counts...."+updateCounts.length);
			
			SQLException nextException = bex.getNextException();
			
			if (nextException==null){ //MFE Driver bug-not returning batch errors;
				String msg = bex.getMessage();
				if ( bex.getErrorCode() == -18 )
					msg = "Duplicate key value specified.";
				throw new SQLException("<HTML>The process was aborted because of an error in one or more rows." +
						"<br>"+msg);
			}
			
			for (int i = 0; i < updateCounts.length; i++) 
			{
				if (updateCounts[i] >= 0) {  //V-D645
				}else if (updateCounts[i] == Statement.SUCCESS_NO_INFO || 
						updateCounts[i] == Statement.EXECUTE_FAILED){
				
					int errorCode = -1;
					String errorMessage =  "Unknown";
					
					if (nextException!=null){
						errorMessage = nextException.getMessage();
						errorCode = nextException.getErrorCode();
						String sqlState = nextException.getSQLState();
						_log.debug(errorCode+"-"+errorMessage+"-"+sqlState);
						nextException = nextException.getNextException();
					}
				
					 
					boolean abortErr = true;
					if ( errorCode == -803 || errorCode == -18 ) {
						abortErr = false;
						errorMessage = "Row " + (i+1) + ": Duplicate key value specified.";
					}
					if ( errorCode == -100 ) {
						abortErr = false;
					}

					if (recordErrors && !abortErr) 
						erroredRows.put(dbseq.get(i), errorMessage);
					else {
						if (dbseq!=null){
							_log.debug("Abort Error for WIP Row with DBSequence number "+dbseq.get(i)+"," +
									" Error Code is "+errorCode+" and Error Message is "+errorMessage);
						}
						
						throw new SQLException("<HTML>The process was aborted because of an error in one or more rows." +
								"<br>Row "+(i+1)+": "+errorMessage);
					}

				}
			}
		} catch (SQLException exception) {
			throw WrapperException.wrap(exception);
		} catch (Throwable e) {
			throw WrapperException.wrap(e);
		}
	}

	public ArrayList<String> getErrorSequences() {
		return errorSequences;
	}

		
	public void setuserId(String uid){
		userId = uid;
	}
	public void transferToRemoteAuditTable() throws Exception {
		
		Statement stmt = null;
		
		String timestamp = new Timestamp((new java.util.Date()).getTime()).toString();
		
		String insertSql = "INSERT INTO "
				+ environment.getSchema()
				+ ".AUDIT (ENVIRONMENT,DDLNAME,TABLE_ID,COMPANY_CODE,PRODUCT_PREFIX,SUBSET_NAME," +
						"NEW_CONCAT_KEY,NEW_DATA,OPERATION,OLD_CONCAT_KEY,OLD_DATA,PROJECT_NAME," +
						"CHANGE_USER_ID,PROMOTE_USER_ID,TIME_STAMP, PACKAGE_ID) " +
						"VALUES ( ? , ? , ? , ? , ? , ? , ? , ? , ? , ? , ? , ?, ?, ?, ?, ? )";
		
	 
		String commonWIPSql = "Select ENVIRONMENT, DDLNAME, TABLE_ID, COMPANY_CODE, PRODUCT_PREFIX, "
				+ " SUBSET_NAME, NEW_CONCAT_KEY, NEW_DATA, OPERATION, OLD_CONCAT_KEY, OLD_DATA , "
				+ " PROJECT_NAME, CHANGE_USER_ID,'"+userId.toUpperCase()+"' as PROMOTE_USER_ID, '"+timestamp+"' as TIME_STAMP, '"
				+ packageId + "' AS PACKAGE_ID FROM " + environment.getApplSchema()
				+ ".COMMONWIP " + " WHERE PROMOTION_LOCK = 'L' ";

		String indexWIPSql = "( Select ENVIRONMENT ,'T000XA' as DDLNAME, '00X' AS TABLE_ID,  COMPANY_CODE,  " +
				"PRODUCT_PREFIX, '' AS SUBSET_NAME,  COMPANY_CODE CONCAT PRODUCT_PREFIX CONCAT PRIMARY_TABLE_ID " +
				"CONCAT PRIMARY_PTR_SUBSET CONCAT SECONDARY_TABLE_ID CONCAT SECNDRY_PTR_SUBSET CONCAT " +
				"SECNDRY_TABLE_VAR AS NEW_CONCAT_KEY,'' AS NEW_DATA,  OPERATION,  OLD_CONCAT_KEY, '' AS OLD_DATA,  " +
				"PROJECT_NAME,  CHANGE_USER_ID,  '"+userId.toUpperCase()+"' as PROMOTE_USER_ID, '"+timestamp+"' as TIME_STAMP,  PACKAGE_ID  FROM " 
				+ environment.getApplSchema()+".INDEXWIP " + " WHERE PROMOTION_LOCK = 'L' )";
		
		// refactor plan key
		String planWIPSql = new SQLBuilderPLANWIP(environment.getId()).buildSelectForAudit(userId, packageId);

		PreparedStatement insertPs = null;
		ResultSet wipRs = null;
		
		try {
			stmt = localConn.createStatement();
			
			wipRs = stmt.executeQuery(commonWIPSql);
			insertPs = mfConn.prepareStatement(insertSql);
			
			while (wipRs.next()) {
				insertPs.setString(1, wipRs.getString("ENVIRONMENT"));
				insertPs.setString(2, wipRs.getString("DDLNAME") );
				insertPs.setString(3, wipRs.getString("TABLE_ID") );
				insertPs.setString(4, wipRs.getString("COMPANY_CODE") );
				insertPs.setString(5, wipRs.getString("PRODUCT_PREFIX") );
				insertPs.setString(6, wipRs.getString("SUBSET_NAME") );
				insertPs.setString(7, wipRs.getString("NEW_CONCAT_KEY") );
				insertPs.setString(8, wipRs.getString("NEW_DATA") );
				insertPs.setString(9, wipRs.getString("OPERATION") );
				insertPs.setString(10,wipRs.getString("OLD_CONCAT_KEY") );
				insertPs.setString(11,wipRs.getString("OLD_DATA") );
				insertPs.setString(12,wipRs.getString("PROJECT_NAME") );
				insertPs.setString(13,wipRs.getString("CHANGE_USER_ID") );
				insertPs.setString(14,wipRs.getString("PROMOTE_USER_ID") );
				insertPs.setTimestamp(15,wipRs.getTimestamp("TIME_STAMP") );
				insertPs.setString(16,wipRs.getString("PACKAGE_ID") );
				insertPs.addBatch();
			}
			Utils.closeResultSet(wipRs);
			SqlPW.batch(SqlPW.SQL_AUDIT_FILTER, insertPs);
			Utils.closePreparedStatement(insertPs);
			
			
			wipRs = stmt.executeQuery(indexWIPSql);
			insertPs = mfConn.prepareStatement(insertSql);
			while (wipRs.next()) {
				insertPs.setString(1, wipRs.getString("ENVIRONMENT"));
				insertPs.setString(2, wipRs.getString("DDLNAME") );
				insertPs.setString(3, wipRs.getString("TABLE_ID") );
				insertPs.setString(4, wipRs.getString("COMPANY_CODE") );
				insertPs.setString(5, wipRs.getString("PRODUCT_PREFIX") );
				insertPs.setString(6, wipRs.getString("SUBSET_NAME") );
				insertPs.setString(7, wipRs.getString("NEW_CONCAT_KEY") );
				insertPs.setString(8, wipRs.getString("NEW_DATA") );
				insertPs.setString(9, wipRs.getString("OPERATION") );
				insertPs.setString(10,wipRs.getString("OLD_CONCAT_KEY") );
				insertPs.setString(11,wipRs.getString("OLD_DATA") );
				insertPs.setString(12,wipRs.getString("PROJECT_NAME") );
				insertPs.setString(13,wipRs.getString("CHANGE_USER_ID") );
				insertPs.setString(14,wipRs.getString("PROMOTE_USER_ID") );
				insertPs.setTimestamp(15,wipRs.getTimestamp("TIME_STAMP") );
				insertPs.setString(16,wipRs.getString("PACKAGE_ID") );
				insertPs.addBatch();
			}
			Utils.closeResultSet(wipRs);
			SqlPW.batch(SqlPW.SQL_AUDIT_FILTER, insertPs);
			Utils.closePreparedStatement(insertPs);
			
			wipRs = stmt.executeQuery(planWIPSql);
			insertPs = mfConn.prepareStatement(insertSql);
			while (wipRs.next()) {
				insertPs.setString(1, wipRs.getString("ENVIRONMENT"));
				insertPs.setString(2, wipRs.getString("DDLNAME") );
				insertPs.setString(3, wipRs.getString("TABLE_ID") );
				insertPs.setString(4, wipRs.getString("COMPANY_CODE") );
				insertPs.setString(5, wipRs.getString("PRODUCT_PREFIX") );
				insertPs.setString(6, wipRs.getString("SUBSET_NAME") );
				insertPs.setString(7, wipRs.getString("NEW_CONCAT_KEY") );
				insertPs.setString(8, wipRs.getString("NEW_DATA") );
				insertPs.setString(9, wipRs.getString("OPERATION") );
				insertPs.setString(10,wipRs.getString("OLD_CONCAT_KEY") );
				insertPs.setString(11,wipRs.getString("OLD_DATA") );
				insertPs.setString(12,wipRs.getString("PROJECT_NAME") );
				insertPs.setString(13,wipRs.getString("CHANGE_USER_ID") );
				insertPs.setString(14,wipRs.getString("PROMOTE_USER_ID") );
				insertPs.setTimestamp(15,wipRs.getTimestamp("TIME_STAMP") );
				insertPs.setString(16,wipRs.getString("PACKAGE_ID") );
				insertPs.addBatch();
			}
			Utils.closeResultSet(wipRs);
			SqlPW.batch(SqlPW.SQL_AUDIT_FILTER, insertPs);
			Utils.closePreparedStatement(insertPs);
		} catch (Exception e) {
			throw WrapperException.wrap(e," Audit Table insert is failed. Rolled back the applied changes Error is "
							+ e.getMessage());
		} finally {
			Utils.closeResultSet(wipRs);
			Utils.closeStatement(stmt);
			Utils.closePreparedStatement(insertPs);
		}

	}
	
	public RCMStatistics getStatistics() {
		return stats;
	}

	public Set<String> getChangedTables() {
		return changedTables;
	}
}