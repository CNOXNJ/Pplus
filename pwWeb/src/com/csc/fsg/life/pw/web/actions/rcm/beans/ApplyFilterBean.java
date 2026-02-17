/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.sql.Connection;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.*;

/* Modifications: T0091, CCCV-D506, ENH961, CCCV-E768 , PPLUSBASEIXX-2789*/
// ENH961 - throw InfoException

/**
 * Class ApplyFilterBean
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ApplyFilterBean extends RCMObject {

	private static Log _log = PWServerLogManager.getLog(ApplyFilterBean.class.getPackage().getName());

	private String packageName = null;

	private String thisPackageID = null;

	private boolean _isChangesOnly = false;

	public ApplyFilterBean(Environment srcEnv, Environment targetEnv,
			WIPTableFilter filter) {
		super(srcEnv, targetEnv, filter);
	}

	public void setPackageName(String pkgName) {
		this.packageName = pkgName;
	}

	public void setChangesOnly(boolean changesOnly) {
		_isChangesOnly = changesOnly;
	}

	/**
	 * Method getAuditRowsForPromotion
	 * 
	 * @return
	 * @throws Exception
	 */

	private final WIPRows getAuditRowsForPromotion(Connection conn)
	        throws Exception {

		WIPRows rows = null;

		try {
			if (packageName == null)
				packageName = thisPackageID;

			String packages = (getWIPFilter().getPackageIds() != null) ? getWIPFilter().getPackageIds().toString() : "";
			String projects = (getWIPFilter().getProjectNames() != null) ? getWIPFilter().getProjectNames().toString() : "";
			_log.info("getAuditRowsForPromotion: user=" + getCurrentUser() + " env=" + getWIPFilter().getEnvironment()
					+ " projects=<" + projects + ">"
					+ " packages=<" + packages + ">");
			
			rowCountCheck((AuditTableFilter) getWIPFilter());

			thisPackageID = generatePackageID();

			rows = new WIPRows(getWIPFilter(), getOrderByTimeStampClause(),
			        false);

			if ( rows.isEmpty())
				throw new InfoException(
				        "No Data Found in WIP for the selected filter combination");

			ArrayList<String> srcCompanyCodes = new ArrayList<String>(5);
			AuditRow auditRow = null;

			// CCCV-D506 - keep packageIds to pass to checkDuplicateKeys
			List<String> packageIds = new ArrayList<String>();

			for (int i = 0; i < rows.size(); i++) {
				auditRow = (AuditRow) rows.get(i);
				if (!srcCompanyCodes.contains(auditRow.getCompanyCode()))
					srcCompanyCodes.add(auditRow.getCompanyCode());

				if (((auditRow.getOperation()).trim())
				        .equalsIgnoreCase("DELETE"))
					auditRow.setNewData(auditRow.getOldData());

				auditRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
				
				if ( !packageIds.contains(auditRow.getPackageId()) )
					packageIds.add(auditRow.getPackageId());
			}
			
			_log.info("getAuditRowsForPromotion: included packages=<" + packageIds.toString() + ">");
							
			// CCCV-D506 - check for key conflicts
			checkDuplicateKey(rows, packageIds, conn);

			srcCompanyCodes.trimToSize();
		
			Hashtable<String, String> targetCompanyCodes = getPromotionEnvironment().getAssistent().getCompanyCodesAndNames();

			for (int i = 0; i < srcCompanyCodes.size(); i++) {
				if (!(getPromotionEnvironment().isCompDesigner() && srcCompanyCodes.get(i).equals(Constants.MASTER_COMPANY_CODE))){
					if (!targetCompanyCodes.containsKey(srcCompanyCodes.get(i)))
						throw new InfoException("Company " + srcCompanyCodes.get(i)
						        + " does not exist in the target environment.");
				}
			}
			
			rows.saveAuditToWIPAsBatch(thisPackageID, getPromotionEnvironment().getId(),
			        getCurrentUser(), true);

			// WMA TT SPR# 667 - Display proper error message for defer
			// promotion.
		} catch (WIPRowsException wre) {
			//if (conn != null)
				//conn.rollback();
			String msg = wre.getMessage();
			if (msg.indexOf("Non-atomic batch failure") != -1)
				throw WrapperException
				        .wrap(wre,
				                "Defer promotion cannot be "
				                        + "duplicated for the same project without applying changes.");
			else
				throw WrapperException.wrap(wre);
		} catch (Exception ex) {
			//if (conn != null)
				//conn.rollback();
			throw WrapperException.wrap(ex);
		}

		return rows;
	}

	// CCCV-D506 - check for key conflicts
	private void checkDuplicateKey(WIPRows rows, List<String> packageIds,
			Connection conn) throws Exception {
		if ( rows != null ) {
			for (int i=0; i < rows.size(); i++) {
				WIPRow row1 = rows.get(i);
				for (int j=0; j < i; j++) {
					WIPRow row2 =  rows.get(j);
					if ( row1.getOldConcatKey().equals(row2.getOldConcatKey())
							&& !row1.getPackageId().equals(row2.getPackageId())
							&& row1.getTableId().equals(row2.getTableId())
							&& row1.getCompanyCode().equals(row2.getCompanyCode())
							&& row1.getProductPrefix().equals(row2.getProductPrefix()) ) {
						Collections.sort(packageIds);
						StringBuffer msg = new StringBuffer();
						String pkgFirst, pkgSecond;
						if ( row1.getPackageId().compareTo(row2.getPackageId()) > 0 ) {
							pkgFirst = row2.getPackageId();
							pkgSecond = row1.getPackageId();
						} else {
							pkgFirst = row1.getPackageId();
							pkgSecond = row2.getPackageId();
						}
						msg.append("Package ").append(pkgFirst);
						msg.append(" and Package ").append(pkgSecond);
						msg.append(" contain changes with the same WIP key.");
						msg.append("<br>Please select these packages separately to view or promote.");
						msg.append("<br><br>Please promote the packages in the following order:");
						for ( String packageId : packageIds ) {
							msg.append("<br>").append(packageId);
							String packageName = PackageAssistent.getPackageName(conn, getSourceEnvironment(), packageId);
							if ( packageName != null && packageName.trim().length() > 0 )
								msg.append(" - ").append(packageName);
						}
						throw new InfoException(msg.toString());
					}
				}
			}				
		}
	}
	
	private void rowCountCheck(AuditTableFilter filter) throws Exception {

		int rowCount = WIPRows.getAuditRowCount(filter, "");

		int limit = 100000;
		if (rowCount > limit)
			throw new InfoException(
			        "The number of rows selected by your filter criteria exceeds the maximum package size ("
			                + limit
			                + " rows).\nPlease make your filter criteria more specific.");

	}

	/**
	 * Method printTreeStream
	 * 
	 * @param out
	 * @throws Exception
	 */

	public void printTreeStream(IResponse out,User user) throws Exception {

		ChangesOnlyView streamGenerator = null;

		thisPackageID = (!_isChangesOnly) ? generatePackageID()
		        : "CHANGES-ONLY";
		
		if (packageName!=null && packageName.trim().length()>0)
			out.println(thisPackageID+"-"+packageName);
		else
			out.println(thisPackageID);

		if (_isChangesOnly) {
			streamGenerator = new ChangesOnlyView(getWIPFilter(),user);
			out.println((streamGenerator.toStream("Changes Only", ""))
			        .toString());
			return;
		}

		Connection localConn = null;
		WIPRows wipRows = null;
		try {
			localConn = DBConnMgr.getInstance().getConnection(getSourceEnvironment().getId(),DBConnMgr.APPL);
// SHK
			if (getSourceEnvironment().isExtAuditEnv()) {
				localConn = DBConnMgr.getInstance().getConnection(getSourceEnvironment().getId(), DBConnMgr.BUSINESS_RULES);
			}
// SHK
			if (isPromotion()) {
				wipRows = getAuditRowsForPromotion(localConn);

				if (wipRows == null)
					throw new InfoException("Unable to get the Audit records");
			} else {
				wipRows = new WIPRows();
				wipRows.lockRowsForPromotion(getWIPFilter());
			}

			if (packageName == null)
				packageName = thisPackageID;


		} catch (Exception e) {
			//if (localConn != null)
				//localConn.rollback();
			throw e;
		} finally {
			DBConnMgr.getInstance().releaseConnection(localConn);
		}

		if (isPromotion())
			streamGenerator = new ChangesOnlyView(wipRows,user);
		else
			streamGenerator = new ChangesOnlyView(getWIPFilter(),user);

		out.println((streamGenerator.toStream(packageName, thisPackageID))
		        .toString());
	}
}
