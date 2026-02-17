package com.csc.fsg.life.pw.web.actions.clone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.actions.rcm.beans.ApplyHelper;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import com.csc.fsg.life.pw.web.utils.TransactionAssistent;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/** Modifications: CCC#20470 (V-D938), T0103, T0091, T0094 */
// T0103 - IOTokenizer moved to common

public class CloneCommonTblAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(CloneCommonTblAction.class
			.getPackage().getName());
	
	private Connection wipConn = null;
	private Connection brConn = null;
	
	private String projectName = null;
	private String userId = null;
	private String oldCompany = null;
	private String newCompany = null;
	private String productPrefix = null;
	private String newEnvId = null;
	private String oldEnvId = null;
	
	public void process(IRequest reqObj, IResponse out) throws Exception {
		
		HashMap req = reqObj.getRequest();
		
		String tableId = getRequestParam(req, "table_id");
		projectName = getRequestParam(req, "project_name").toUpperCase();
		userId = getRequestParam(req, "user_id");
		oldCompany = getRequestParam(req, "old_company");
		newCompany = getRequestParam(req, "new_company");
		productPrefix = getRequestParam(req, "product_prefix");
		newEnvId = getRequestParam(req, "environment_new");
		oldEnvId = getRequestParam(req, "environment_old");
		
		TransactionAssistent ta = null;
		
		_log.info("User " + userId + " is cloning common table(s) " + tableId
				+ ".  old=<" + oldEnvId +"|" + oldCompany + "|" + productPrefix + ">"
				+ " new=<" + newEnvId +"|" + newCompany + "|" + productPrefix + ">"
				+ " project=" + projectName);
		try 
		{
			wipConn = DBConnMgr.getInstance().getConnection(newEnvId,DBConnMgr.APPL);
			
			brConn= DBConnMgr.getInstance().getConnection(oldEnvId, DBConnMgr.BUSINESS_RULES);
			
			ta = new TransactionAssistent(newEnvId, projectName, wipConn);
			if (EnvironmentManager.getInstance().getEnvironment(newEnvId).isCompDesigner()){
				if (tableId.indexOf("-")!=-1){
					String[] tableNSubset = tableId.split("-");
					tableId = tableNSubset[0];
					String subset = tableNSubset[1];
				}
			}
			
			IOTokenizer stTblId = new IOTokenizer(tableId, "\t");
			
			while (stTblId.hasMoreTokens()) 
			{
				String iTblId = stTblId.nextToken();
				_log.debug("Cloning Table "+iTblId);
				cloneTable(iTblId);
			}
			
			ta.commitTransaction();
			
			out.print("The common table has been successfully pasted.");
			
		}catch (Exception e) {
			if (ta!=null)
				ta.rollbackTransaction();
			throw WrapperException.wrap(e);
		}finally{
			DBConnMgr.getInstance().releaseConnection(wipConn);
			DBConnMgr.getInstance().releaseConnection(brConn);
		}

		
	}

	private void cloneTable(String tableId)   throws Exception{
		_log.info("Cloning common table " + tableId);
		Set<String> wipKeys = handleWipRows(tableId);
		handleSourceRows(tableId, wipKeys);
	}

	private Set<String> handleWipRows(String tableId) throws Exception {
		
		Set<String> wipKeys = new HashSet<String>();
		Statement stmt = null;
		ResultSet rs =null;
		
		Environment env = EnvironmentManager.getInstance().getEnvironment(oldEnvId);
		try{
			
			StringBuffer sql = new StringBuffer("SELECT * FROM ");
			sql.append(env.getApplSchema()).append(".COMMONWIP ");
			sql.append(" WHERE ENVIRONMENT = '").append(oldEnvId).append("' ");
			sql.append(" AND COMPANY_CODE = '").append(oldCompany).append("' ");
			sql.append(" AND TABLE_ID = '").append(tableId).append("' ");
			
			_log.debug("Sql to get WIP rows: "+sql.toString());
			
			stmt = wipConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			
			TableDescriptor td = env.getTableDescMgr().getTableDescriptor(tableId);
			String tableDDLName = td.getDDLName();
			
			WIPRows wipRows = new WIPRows();
			while (rs.next())
			{
				CommonWIPRow wipRow = (CommonWIPRow) WIPRowFactory.createCommonWIPRow(rs, WIPProperties.getInstance());
				boolean isDuplicate =  wipKeys.add(wipRow.getEbcdicKey(false));
				
				if (isDuplicate)
					_log.error("A duplicate wip key-?? "+wipRow.getOldConcatKey());
				
				if (wipRow.isDeleted())
					continue;
				
				Row row = (new RowManager(newEnvId)).getBlankRow(tableId);
				row.setEnvId(newEnvId);
				row.setColumns(wipRow.getKeyAndDataConcatenated(true));
				row.setCompanyCode(newCompany);
				
				CommonWIPRow newWipRow = (CommonWIPRow) WIPRowFactory.createWIPRowOfType(Constants.COMMON_WIP);
				newWipRow.setEnvironment(newEnvId);
				newWipRow.setCompanyCode(newCompany);
				newWipRow.setDdlName(tableDDLName);
				newWipRow.setTableId(tableId);
				newWipRow.setProjectName(projectName);
				newWipRow.setChangeUserId(userId);
				newWipRow.setOperation(Constants.INSERT_OPERATION);
				newWipRow.setProductPrefix(productPrefix);
				newWipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
				newWipRow.setNewConcatKey(row.buildKey());
				newWipRow.setNewData(row.buildData());
				newWipRow.setOldConcatKey(newWipRow.getNewConcatKey());
				newWipRow.setOldData(wipRow.getNewData());
				
				// 51x and 49x contains subsets
				String tableSubset = row.getTableSubset();
				if (tableSubset != null
				        && !tableSubset.trim().equals("BASECLASSNULLDATA"))
					newWipRow.setSubsetName(tableSubset);
				wipRows.add(newWipRow);
				
				if ( wipRows.size() == env.getProps().getPacketSize() ) {
					new WipRowsBatchSave().saveToWIPAsBatch(wipRows,wipConn);
					_log.info("Common clone saved  "+wipRows.size()+" wip rows");
					wipRows = new WIPRows();
				}
			}
		
			if ( wipRows.size() > 0 ) {
				new WipRowsBatchSave().saveToWIPAsBatch(wipRows,wipConn);
				_log.info("Common clone saved  "+wipRows.size()+" wip rows");
			}
					
		}finally{
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		return wipKeys;
	}
	
	private void handleSourceRows(String tableId, Set<String> wipKeys) throws Exception {
		
		
		Statement stmt = null;
		ResultSet rs =null;
		
		Environment env = EnvironmentManager.getInstance().getEnvironment(oldEnvId);
		TableDescriptor td = env.getTableDescMgr().getTableDescriptor(tableId);
		
		try{
			StringBuffer sql = new StringBuffer("SELECT * FROM ");
			sql.append(env.getSchema()).append(".").append(td.getTableName());
			sql.append(" WHERE COMPANY_CODE = '").append(oldCompany).append("' ");
			sql.append(" ORDER BY ");
			
			boolean isFirstOne = true;
			Vector<ColumnDescriptor> columnDescriptors = td.getColumnDescriptors();
			
			for (int i=0;i<columnDescriptors.size();i++){
				ColumnDescriptor cd = columnDescriptors.get(i);
				if (cd.isKey()){
					if (!isFirstOne) 
						sql.append(", ");
					sql.append(cd.getDbColumnName());
					isFirstOne = false;
				}
			}
			_log.debug("Sql to get Source rows: "+sql.toString());
						
		
			stmt = brConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
		
			
			WIPRows wipRows = new WIPRows();
			while (rs.next())
			{
				Row row = td.getNewRowObject();
				row.setTableDescriptor(td);
				row.setEnvId(oldEnvId);
				
				for (int i = 0; i < columnDescriptors.size(); i++) {
					ColumnDescriptor cd = columnDescriptors.get(i);
					cd.hydrateFrom(rs, row, oldEnvId);
				}
				
				String sourceKey = row.getEBCDICKey(false);
				if (wipKeys.contains(sourceKey)){
					_log.debug("Skipping the src row  "+sourceKey+" as it was found in the WIP");
					continue;
				}
				
				row.setEnvId(newEnvId);
				row.setCompanyCode(newCompany);
				
				CommonWIPRow newWipRow = (CommonWIPRow) WIPRowFactory.createWIPRowOfType(Constants.COMMON_WIP);
				newWipRow.setEnvironment(newEnvId);
				newWipRow.setCompanyCode(newCompany);
				newWipRow.setDdlName(td.getTableName());
				newWipRow.setTableId(tableId);
				newWipRow.setProjectName(projectName);
				newWipRow.setChangeUserId(userId);
				newWipRow.setOperation(Constants.INSERT_OPERATION);
				newWipRow.setProductPrefix(productPrefix);
				newWipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
				newWipRow.setNewConcatKey(row.buildKey());
				newWipRow.setNewData(row.buildData());
				newWipRow.setOldConcatKey(row.buildKey());
				newWipRow.setOldData(row.buildData());
				
				// 51x and 49x contains subsets
				String tableSubset = row.getTableSubset();
				if (tableSubset != null
				        && !tableSubset.trim().equals("BASECLASSNULLDATA"))
					newWipRow.setSubsetName(tableSubset);
				wipRows.add(newWipRow);
				
				if ( wipRows.size() == env.getProps().getPacketSize() ) {
					new WipRowsBatchSave().saveToWIPAsBatch(wipRows,wipConn);
					_log.info("Common clone saved  "+wipRows.size()+" source rows");
					wipRows = new WIPRows();
				}
			}
		
			if ( wipRows.size() > 0 ) {
				new WipRowsBatchSave().saveToWIPAsBatch(wipRows,wipConn);
				_log.info("Common clone saved  "+wipRows.size()+" source rows");
			}
		
		}finally{
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		
	}
	
	
	

}
