/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Vector;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.actions.rcm.AuditEnvironmentsAction;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.CommonWIPRow;
import com.csc.fsg.life.pw.web.io.IWIPRows;
import com.csc.fsg.life.pw.web.io.IndexWIPRow;
import com.csc.fsg.life.pw.web.io.PlanWIPRow;
import com.csc.fsg.life.pw.web.io.WIPRow;
import com.csc.fsg.life.pw.web.io.WIPRowException;
import com.csc.fsg.life.pw.web.io.WIPRowFactory;
import com.csc.fsg.life.pw.web.utils.SqlPW;

/* Modifications: ENH874, T0113 */

/**
 * Insert the type's description here. Creation date: (10/10/2001 9:40:12 AM)
 * 
 * @author: Carl Ericksen
 */

public class AuditRow extends WIPRow {

	private String oldData = "";

	private String newData = "";

	private String newConcatKey = "";
	/**
	 * Constructor for AuditRow. DO NOT USE! Use WIPRowFactory instead.
	 */

	public AuditRow() {
		super();
	}

	/**
	 * This method builds a selects statement given the passed parameters.
	 * Creation date: (10/11/2001 1:18:49 PM)
	 * 
	 * @return String[][][]
	 * @param filter
	 *            com.csc.fsg.life.pw.web.io.AuditTableFilter
	 * @param orderBy
	 *            String
	 * @throws WIPRowException
	 */

	public static String buildSelectSQL(AuditTableFilter filter, String orderBy)
	        throws WIPRowException {
	
		StringBuffer sql = new StringBuffer();
		WIPProperties wipProps = WIPProperties.getInstance();
		Environment environmentObj = EnvironmentManager.getInstance().getEnvironment(filter.getEnvironment());
		String auditSchema = environmentObj.getApplSchema();
	//	if (environmentObj.isRemoteAudit())
		//	auditSchema= filter.getEnvironment();
// SHK
		if (environmentObj.isExtAuditEnv()) {
			auditSchema = environmentObj.getSchema();
		}
// SHK
		sql.append("SELECT * FROM " + auditSchema + ".AUDIT ");
		// ENH874 - pass orderBy to buildWhereSQL to support paging
		sql.append(buildWhereSQL(environmentObj,filter,orderBy));
		//sql.append(" " + orderBy);

		return sql.toString();
	}

	public static String buildRowCountSQL(Environment envObj,AuditTableFilter filter,
	        String orderBy) throws WIPRowException {

		StringBuffer sql = new StringBuffer();
		WIPProperties wipProps = WIPProperties.getInstance();
		
		String auditSchema = envObj.getApplSchema();
	//	if (envObj.isRemoteAudit())
		//	auditSchema= filter.getEnvironment();
// SHK
		if (envObj.isExtAuditEnv()) {
			auditSchema= envObj.getSchema();
		}
// SHK
		sql.append("SELECT count(*) FROM " + auditSchema + ".AUDIT");
		// ENH874 - pass orderBy to buildWhereSQL to support paging
		sql.append(buildWhereSQL(envObj,filter,null));
		//sql.append(" " + orderBy);
		return sql.toString();
	}

	// ENH874 - new method to support audit purge
	public static String buildDeleteSQL(Environment envObj, AuditTableFilter filter) throws WIPRowException {

		StringBuffer sql = new StringBuffer();
		WIPProperties wipProps = WIPProperties.getInstance();
		
		String auditSchema = envObj.getApplSchema();
	//	if (envObj.isRemoteAudit())
		//	auditSchema = filter.getEnvironment();
		
		sql.append("DELETE FROM " + auditSchema + ".AUDIT");
		sql.append(buildWhereSQL(envObj,filter,null));
		return sql.toString();
	}

	/**
	 * This method creates the where clause based on the passed filter and
	 * orderBy parms. Creation date: (10/25/2001 4:19:43 PM)
	 * 
	 * @param filter
	 *            com.csc.fsg.life.pw.web.io.WIPTableFilter
	 * @return
	 * @throws WIPRowException
	 */

	// ENH874 - rewrite to support paging
	public static String buildWhereSQL(Environment environment, AuditTableFilter filter, String orderBy)
	        throws WIPRowException {

		String envId = environment.getId();
		if (environment.isExtAuditEnv())
			envId = environment.getId().substring(AuditEnvironmentsAction.EXT_AUDIT_PREFIX.length());
		
		String sqlStr = null;
		String where = " WHERE ENVIRONMENT = '" + envId + "'";
		StringBuffer sql = new StringBuffer();
		WIPProperties wipProps = WIPProperties.getInstance();
	
		sql.append(where);
		if (filter.getCompanyCode() != null) {
			sql.append(" AND ");
			sql.append(wipProps.getCompanyCode(Constants.AUDIT_LOG)
			        + " = '" + filter.getCompanyCode() + "' ");
		}
		if (filter.getProductPrefix() != null) {
			sql.append(" AND ");
			sql.append(wipProps.getProductPrefix(Constants.AUDIT_LOG)
			        + " = '" + filter.getProductPrefix() + "' ");
		}

		if (filter.getSubsetName() != null) {
			sql.append(" AND ");
			sql.append(wipProps.getSubsetName(Constants.AUDIT_LOG) + " = '"
			        + filter.getSubsetName() + "' ");
		}

		if (filter.getStartDate() != null) {
			sql.append(" AND ");
			sql.append(wipProps.getTimeStamp(Constants.AUDIT_LOG) + " >= '"
			        + filter.getStartDate().toString() + "-00.00.00.00' ");
		}

		if (filter.getEndDate() != null) {
			sql.append(" AND ");
			sql.append(wipProps.getTimeStamp(Constants.AUDIT_LOG) + " <= '"
			        + filter.getEndDate().toString() + "-23.59.59.00' ");
		}

		Vector tableIds = filter.getTableIds();

		if (tableIds != null) {
			if (tableIds.size() == 0) {
				throw new WIPRowException("Empty request vector");
			}
			sql.append(" AND ");
			String tableId = null;
			int count = 0;

			for (int i = 0; i < tableIds.size(); i++) {
				tableId = (String) tableIds.elementAt(i);
				if (count == 0) {
					sql.append(" ( "
					        + wipProps.getTableId(Constants.AUDIT_LOG)
					        + " = '" + tableId + "' ");
				} else {
					sql.append(" OR "
					        + wipProps.getTableId(Constants.AUDIT_LOG)
					        + " = '" + tableId + "' ");
				}
				count++;
			}
			sql.append(" ) ");
		}

		Vector changeUserIds = filter.getChangeUserIds();

		if (changeUserIds != null) {
			if (changeUserIds.size() == 0) {
				throw new WIPRowException("Empty request vector");
			}
			sql.append(" AND ");
			for (int j = 0; j < changeUserIds.size(); j++) {
				if (j == 0) {
					sql.append(" ( "
					        + wipProps.getChangeUserId(Constants.AUDIT_LOG)
					        + " = '" + (String) changeUserIds.elementAt(j)
					        + "' ");
				} else {
					sql.append(" OR "
					        + wipProps.getChangeUserId(Constants.AUDIT_LOG)
					        + " = '" + (String) changeUserIds.elementAt(j)
					        + "' ");
				}
			}
			sql.append(" ) ");
		}

		Vector packageIds = filter.getPackageIds();

		if (packageIds != null) {
			if (packageIds.size() == 0) {
				throw new WIPRowException("Empty request vector");
			}
			sql.append(" AND ");
			for (int k = 0; k < packageIds.size(); k++) {
				if (k == 0) {
					sql.append(" ( "
					        + wipProps.getPackageId(Constants.AUDIT_LOG)
					        + " = '" + (String) packageIds.elementAt(k)
					        + "' ");
				} else {
					sql.append(" OR "
					        + wipProps.getPackageId(Constants.AUDIT_LOG)
					        + " = '" + (String) packageIds.elementAt(k)
					        + "' ");
				}
			}
			sql.append(" ) ");
		}

		Vector projectNames = filter.getProjectNames();

		if (projectNames != null) {
			if (projectNames.size() == 0) {
				throw new WIPRowException("Empty request vector");
			}
			sql.append(" AND ");
			for (int l = 0; l < projectNames.size(); l++) {
				if (l == 0) {
					sql.append(" ( "
					        + wipProps.getProjectName(Constants.AUDIT_LOG)
					        + " = '" + (String) projectNames.elementAt(l)
					        + "' ");
				} else {
					sql.append(" OR "
					        + wipProps.getProjectName(Constants.AUDIT_LOG)
					        + " = '" + (String) projectNames.elementAt(l)
					        + "' ");
				}
			}
			sql.append(" ) ");
		}

		Vector dbSequence = filter.getDbSequence();

		if (dbSequence != null) {
			if (dbSequence.size() == 0) {
				throw new WIPRowException("Empty request vector");
			}
			sql.append(" AND ");
			for (int m = 0; m < dbSequence.size(); m++) {
				if (m == 0) {
					sql.append(" ( "
					        + wipProps.getDBSequence(Constants.AUDIT_LOG)
					        + " = '" + dbSequence.elementAt(m) + "' ");
				} else {
					sql.append(" OR "
					        + wipProps.getDBSequence(Constants.AUDIT_LOG)
					        + " = '" + dbSequence.elementAt(m) + "' ");
				}
			}
			sql.append(" ) ");
		}

		String[] columnNames = filter.getSortColumns();
		String[] sortOrder = filter.getSortOrder();
		
		String pagingWhere = "";
		if ( filter.getPagingMode() != null ) {
			String[] pagingTokens = filter.getKeyForPaging().split("\\|");
			pagingWhere = getPagingWhere(columnNames, sortOrder,
					pagingTokens, filter.getPagingMode());
		}
		sql.append(pagingWhere);

		if ( orderBy != null && orderBy.length() > 0 ) {
			// invert sort order for previous paging
			if ( (filter.getPagingMode() != null)
					&& filter.getPagingMode().equalsIgnoreCase(Constants.PAGING_PREV) ) {
				StringBuffer tmpOrder = new StringBuffer();
				tmpOrder.append(" ORDER BY");
				for (int i=0; i < columnNames.length; i++) {
					tmpOrder.append(" " + columnNames[i]);
					if ( sortOrder[i].equalsIgnoreCase("ASC") )
						tmpOrder.append(" DESC");
					else
						tmpOrder.append(" ASC");
					if ( i < columnNames.length-1 )
						tmpOrder.append(",");
				}
				orderBy = tmpOrder.toString();
			}
			sql.append(orderBy);
		}
		
		return sql.toString();
	}

	// ENH874 - new method to support paging
	private static String getPagingWhere(String[] columnNames, String[] sortOrder,
			String[] pagingTokens, String pagingMode) {
		StringBuffer pagingWhere = new StringBuffer();
		
		pagingWhere.append(" AND (");
		for (int i=0; i < columnNames.length; i++) {
			pagingWhere.append(" (");
			
			for (int j=0; j < i; j++) {
				pagingWhere.append(columnNames[j]);
				pagingWhere.append(" = ");
				pagingWhere.append("'" + pagingTokens[j] + "'");
				pagingWhere.append(" AND ");
			}
			
			pagingWhere.append(columnNames[i]);
			if ( pagingMode.equals(Constants.PAGING_NEXT) ) {
				if ( sortOrder[i].equalsIgnoreCase("desc") )
					pagingWhere.append(" < ");
				else
					pagingWhere.append(" > ");
			} else {
				if ( sortOrder[i].equalsIgnoreCase("desc") )
					pagingWhere.append(" > ");
				else
					pagingWhere.append(" < ");
			}
			pagingWhere.append("'" + pagingTokens[i] + "'");

			pagingWhere.append(")");			
			if ( i < columnNames.length-1 )
				pagingWhere.append(" OR ");
		}
		pagingWhere.append(" )");
		
		return pagingWhere.toString();
	}

	/**
	 * This method must be implemented due to abstracted method on super but
	 * should not be used. Consumer should use batch update protocol when
	 * writing to the Audit Log. Creation date: (10/10/2001 9:50:04 AM)
	 * 
	 * @param stmt
	 * @param action
	 * @param wipRows
	 * @throws WIPRowException
	 */

	public void save(PreparedStatement stmt, String action, IWIPRows wipRows)
	        throws WIPRowException {

		try {
			int sqlTag = SqlPW.SQL_OTHER;
			if (action.equals(Constants.INSERT_OPERATION)) {
				setValuesForInsert(stmt);
				sqlTag = SqlPW.SQL_WIP_INSERT;
			} else {
				throw new WIPRowException("Invalid action for Audit Row");
			}

			int count = SqlPW.update(sqlTag, stmt);

			if (count == 0) {
				throw new WIPRowException(Constants.ROW_NOT_FOUND_MSG);
			}
		} catch (Exception e) {
			String message = "";

			if (e.getMessage().indexOf("SQL0803N") != -1) {
				message = Constants.DUPLICATE_ROW_MSG;
			} else {
				message = e.getMessage();
			}
			throw WrapperException.wrap(e);
		}
	}

	/**
	 * This method will create a save SQL string using PreparedStatement syntax
	 * for the passed wipAction. Creation date: (10/12/2001 11:22:19 AM)
	 * 
	 * @return String
	 * @param wipAction
	 *            String
	 * @throws WIPRowException
	 */

	public static String buildSaveSQL(Environment env,String wipAction) throws Exception{

		StringBuffer sql = new StringBuffer();
		String sqlStr = new String();
		WIPProperties wipProps = WIPProperties.getInstance();

		
		if (wipAction.equals(Constants.INSERT_OPERATION)) {
			buildSaveInsertSQL(env,sql, wipProps);
		} else {
			throw new WIPRowException("Invalid action for Audit Row");
		}
		sqlStr = sql.toString();
		
		return sqlStr;
	}

	private static void buildSaveInsertSQL(Environment env,StringBuffer sql,
	        WIPProperties wipProps) throws Exception {

		String auditSchema = env.getApplSchema();
		//if (env.isRemoteAudit())
		//	auditSchema= env.getSchema();
		
		sql.append("INSERT INTO ");
		sql.append( auditSchema + "."
		        + wipProps.getTableName(Constants.AUDIT_LOG));
		sql.append(" ( " + wipProps.getEnvironment(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getDDLName(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getTableId(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getCompanyCode(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getProductPrefix(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getSubsetName(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getNewConcatKey(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getNewData(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getOperation(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getOldConcatKey(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getOldData() + ",");
		sql.append(wipProps.getProjectName(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getChangeUserId(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getPromoteUserId(Constants.AUDIT_LOG) + ",");
		sql.append(wipProps.getTimeStamp(Constants.AUDIT_LOG) + ")");
		sql.append("VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
	}

	/**
	 * Method setValuesForInsert
	 * 
	 * @param stmt
	 * @throws SQLException
	 */

	protected void setValuesForInsert(PreparedStatement stmt) throws Exception {

		stmt.setString(1, getEnvironment());
		stmt.setString(2, getDdlName());
		stmt.setString(3, getTableId());
		stmt.setString(4, getCompanyCode());
		stmt.setString(5, getProductPrefix());
		stmt.setString(6, getSubsetName());
		stmt.setString(7, getNewConcatKey());
		stmt.setString(8, getNewData());
		stmt.setString(9, getOperation());
		stmt.setString(10, getOldConcatKey());
		stmt.setString(11, getOldData());
		stmt.setString(12, getProjectName());
		stmt.setString(13, getChangeUserId());
		stmt.setString(14, getPromoteUserId());
		stmt.setString(15, getTimestamp());
	}

	/**
	 * This method transforms an AuditRow to into a CommonWIPRow object.
	 * Creation date: (10/12/2001 1:32:03 PM)
	 * 
	 * @return com.csc.fsg.life.pw.web.io.CommonWIPRow
	 */

	public CommonWIPRow transformToCommon() {

		CommonWIPRow commonRow = (CommonWIPRow) WIPRowFactory
		        .createWIPRowOfType(Constants.COMMON_WIP);

		commonRow.setAttrMask(getAttrMask());
		commonRow.setChangeUserId(getChangeUserId());
		commonRow.setCompanyCode(getCompanyCode());
		commonRow.setDdlName(getDdlName());
		commonRow.setEnvironment(getEnvironment());
		commonRow.setErrorIndicator(getErrorIndicator());
		commonRow.setNewConcatKey(getNewConcatKey());

		if (getOperation() == Constants.DELETE_OPERATION) {
			commonRow.setNewData(getOldData());
		} else {
			commonRow.setNewData(getNewData());
		}
		commonRow.setNumberOfColumns(getNumberOfColumns());

		commonRow.setOldConcatKey(getOldConcatKey());
		commonRow.setOldData(getOldData());

		commonRow.setOperation(getOperation());
		commonRow.setOriginalData(getOriginalData());
		commonRow.setPackageId(getPackageId());
		commonRow.setProductPrefix(getProductPrefix());
		commonRow.setProjectName(getProjectName());
		commonRow.setPromoteUserId(getPromoteUserId());
		commonRow.setPromotionLock(getPromotionLock());
		commonRow.setRowIndex(getRowIndex());
		commonRow.setSubsetName(getSubsetName());
		commonRow.setTableId(getTableId());
		commonRow.setTimestamp(getTimestamp());
		commonRow.setDbSequence(getDbSequence());
		commonRow.setWipActionAttrMask(getWipActionAttrMask());
		return commonRow;
	}

	/**
	 * This method transforms an AuditRow to into a WIPRow of the appropriate
	 * subtype. Creation date: (10/12/2001 1:32:03 PM)
	 * 
	 * @param newPackageId
	 * @param newTargetEnv
	 * @param newPromoteUserId
	 * @param lockRows
	 * @return com.csc.fsg.life.pw.web.io.WIPRow
	 */

	public WIPRow transformToWIPRow(String newPackageId, String newTargetEnvId,
	        String newPromoteUserId, boolean lockRows) {

		WIPRow wipRow = null;

		// create the appropriate WIPRow & set values which are unique to it

		if (getDdlName().trim().equalsIgnoreCase(Constants.TABLE_ZERO_NAME)) {
			PlanWIPRow pRow = (PlanWIPRow) WIPRowFactory
			        .createWIPRowOfType(Constants.PLAN_WIP);
			wipRow = pRow;
		} else if (getDdlName().trim().equalsIgnoreCase(
		        Constants.SUBSET_TABLE_NAME)) {
			IndexWIPRow iRow = (IndexWIPRow) WIPRowFactory
			        .createWIPRowOfType(Constants.INDEX_WIP);
			wipRow = iRow;
		} else {
			CommonWIPRow cRow = (CommonWIPRow) WIPRowFactory
			        .createWIPRowOfType(Constants.COMMON_WIP);
			cRow.setDdlName(getDdlName().trim());
			cRow.setSubsetName(getSubsetName().trim());
			cRow.setTableId(getTableId().trim());
			wipRow = cRow;
		}
		// set values which are common across ALL WIP tables
		wipRow.setDbSequence(getDbSequence());
		wipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
		wipRow.setChangeUserId(getChangeUserId().trim());
		wipRow.setCompanyCode(getCompanyCode().trim());
		wipRow.setEnvironment(newTargetEnvId);
		wipRow.setNewConcatKey(getNewConcatKey());
		if (getOperation() == Constants.DELETE_OPERATION) {
			wipRow.setNewData(getOldData());
		} else {
			wipRow.setNewData(getNewData());
		}
		wipRow.setOldConcatKey(getOldConcatKey());
		wipRow.setOldData(getOldData());
		wipRow.setOperation(getOperation());
		wipRow.setPackageId(newPackageId);
		wipRow.setProductPrefix(getProductPrefix());
		wipRow.setProjectName(getProjectName());
		wipRow.setPromoteUserId(newPromoteUserId);
		if (lockRows) {
			wipRow.setPromotionLock(Constants.LOCKED);
		}
		// wipRow.setTimestamp(getTimestamp()); //bugbug - should we do this?

		return wipRow;
	}

	/**
	 * This method returns a deep clone of the target WIPRow.
	 * 
	 * @return
	 * @throws CloneNotSupportedException
	 */

	public Object clone() throws CloneNotSupportedException {

		AuditRow auditRow = null;

		try {
			auditRow = (AuditRow) super.clone();
			if (getOriginalData() != null) {
				System.arraycopy(getOriginalData(), 0, auditRow
				        .getOriginalData(), 0, auditRow.getOriginalData()
				        .size());
			}
		} catch (CloneNotSupportedException e) {
			throw WrapperException.wrap(e, e.getMessage());
		}
		return auditRow;
	}

	/**
	 * ********************* GETTERS **********************
	 * 
	 * @return
	 */

	public String getNewConcatKey() {
		return newConcatKey;
	}

	/**
	 * Method getNewData
	 * 
	 * @return
	 */

	public String getNewData() {
		return newData;
	}

	/**
	 * Method getOldData
	 * 
	 * @return
	 */

	public String getOldData() {
		return oldData;
	}

	/**
	 * Method getOldConcatKey
	 * 
	 * @return
	 */

	public String getOldConcatKey() {
		return oldConcatKey;
	}

	/**
	 * ********************* SETTERS **********************
	 * 
	 * @param newNewConcatKey
	 */

	public void setNewConcatKey(String newNewConcatKey) {
		newConcatKey = newNewConcatKey;
	}

	/**
	 * Method setNewData
	 * 
	 * @param newNewData
	 */

	public void setNewData(String newNewData) {
		newData = newNewData;
	}

	/**
	 * Method setOldData
	 * 
	 * @param newOldData
	 */

	public void setOldData(String newOldData) {
		oldData = newOldData;
	}

}
