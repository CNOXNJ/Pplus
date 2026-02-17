/*
 * Created on Feb 9, 2005
 */
package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.sql.*;
import java.util.ArrayList;

import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091, T0113 , CCCV-E768*/

public class AuditAssistent {

//	private StringBuffer auditInsertString = null;

//	private PreparedStatement auditBatchInsertPstmt = null;

	private ArrayList<AuditRow> auditRows = null;
	private String envId = null;

	public AuditAssistent(String env, ArrayList<AuditRow> auditRows) {
		super();
		envId = env;
		this.auditRows = auditRows;
	}

	public void batchSave() throws Exception {
		if ((auditRows == null) || (auditRows.size() == 0)) {
			return;
		}

		Connection conn = null;
		PreparedStatement auditBatchInsertPstmt = null;
		try {
	
	
			conn = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.APPL);
			auditBatchInsertPstmt = conn.prepareStatement(prepareQuery());
			
			if (prepareBatch(conn,auditBatchInsertPstmt)) {
				try {
					auditBatchInsertPstmt.executeBatch();
				} catch (BatchUpdateException be) {
					StringBuffer errorBuffer = new StringBuffer();
					errorBuffer.append(be.getErrorCode()+" "+be.getMessage()+"\n");
					SQLException SQLe = be.getNextException();
					while (SQLe != null) {
						errorBuffer.append(SQLe.getMessage()).append("\n");
						SQLe = SQLe.getNextException();
					}

					throw new Exception(errorBuffer.toString());
				} finally {
					auditRows.clear();
					
				}
			} else {
				throw new Exception("Batch preparation failed");
			}
		} finally {
			Utils.closePreparedStatement(auditBatchInsertPstmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}

	private String prepareQuery() throws Exception {

		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		String auditSchema = environment.getApplSchema();

		StringBuffer auditInsertString = new StringBuffer();
		auditInsertString.append("INSERT INTO ").append(auditSchema);
		auditInsertString.append(".AUDIT (");
		auditInsertString
		        .append(" PACKAGE_ID,ENVIRONMENT, COMPANY_CODE, DDLNAME, TABLE_ID, PRODUCT_PREFIX, SUBSET_NAME, "
		                + "NEW_CONCAT_KEY, NEW_DATA, OPERATION, OLD_CONCAT_KEY, OLD_DATA,PROJECT_NAME, CHANGE_USER_ID, "
		                + "PROMOTE_USER_ID, TIME_STAMP )");
		auditInsertString.append(" VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )");

		return auditInsertString.toString();
		
	}

	private boolean prepareBatch(Connection localConn,PreparedStatement auditBatchInsertPstmt) throws Exception {

		AuditRow tempAuditRow = null;

		
		String packageId = RCMObject.generatePackageID();

		for (int i = 0; i < auditRows.size(); i++) {
			tempAuditRow = auditRows.get(i);

			auditBatchInsertPstmt.setString(1, packageId.toUpperCase());
			auditBatchInsertPstmt.setString(2, tempAuditRow.getEnvironment());
			auditBatchInsertPstmt.setString(3, (tempAuditRow.getCompanyCode())
			        .toUpperCase());
			auditBatchInsertPstmt.setString(4, (tempAuditRow.getDdlName())
			        .toUpperCase());
			auditBatchInsertPstmt.setString(5, (tempAuditRow.getTableId())
			        .toUpperCase());
			auditBatchInsertPstmt.setString(6,
			        (tempAuditRow.getProductPrefix()).toUpperCase());
			auditBatchInsertPstmt.setString(7, (tempAuditRow.getSubsetName())
			        .toUpperCase());
			auditBatchInsertPstmt.setString(8, tempAuditRow.getNewConcatKey());
			auditBatchInsertPstmt.setString(9, tempAuditRow.getNewData());
			auditBatchInsertPstmt.setString(10, (tempAuditRow.getOperation())
			        .toUpperCase());
			auditBatchInsertPstmt.setString(11, tempAuditRow.getOldConcatKey());
			auditBatchInsertPstmt.setString(12, tempAuditRow.getOldData());
			auditBatchInsertPstmt.setString(13, (tempAuditRow.getProjectName())
			        .toUpperCase());
			auditBatchInsertPstmt.setString(14,
			        (tempAuditRow.getChangeUserId()).toUpperCase());
			auditBatchInsertPstmt.setString(15, (tempAuditRow
			        .getPromoteUserId()).toUpperCase());
			auditBatchInsertPstmt.setTimestamp(16, Timestamp
			        .valueOf(tempAuditRow.getTimestamp()));

			auditBatchInsertPstmt.addBatch();
		}

		return true;
	}


}
