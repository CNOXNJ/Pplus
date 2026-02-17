package com.csc.fsg.life.pw.web.actions;

import java.sql.Connection;
import java.util.*;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.web.avm.*;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0103, T0091, T0093, HAVMENH ,T0115, WMABASEIXI-4941 */
// T0103 - IOTokenizer moved to common

public class SubsetExistsCheckAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		
		if (isSubsetAlreadyExists(req)){
			String tableSubset = getRequestParam(req, "table_subset");
			out.print(tableSubset+" subset already exists. Please enter a unique subset name.");
		}else{
			String avName = addWIPRow(req);
			
			out.print("success\t"+avName);
		}
	}
	
	private boolean isSubsetAlreadyExists(HashMap req) throws Exception {
	
		String envId = getRequestParam(req, "environment");
		String companyCode = getRequestParam(req, "company_code");
		String productPrefix = getRequestParam(req, "product_prefix");
		String tableId = getRequestParam(req, "table_id");
		String tableSubset = getRequestParam(req, "table_subset");
	
		if(EnvironmentManager.getInstance().getEnvironment(envId).isCompDesigner() && EntireTableFilterContext.getInstance().containsKey(tableId))
			companyCode = Constants.MASTER_COMPANY_CODE;
		
		Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
		TableRowCounter trc = new TableRowCounter(env);
		// TT wma SPR 6579 - use trc.subsetExists
		return trc.subsetExists(tableId, companyCode, productPrefix, tableSubset, null);
	}
	
	// T0093 - create wipConn and use IndexWIPAssistant
	private String addWIPRow(HashMap req) throws Exception{ 
		
		Connection wipConn = null;
		Connection conn = null;
		try
		{
			String envId = getRequestParam(req, "environment");
			String companyCode = getRequestParam(req, "company_code");
			String productPrefix = getRequestParam(req, "product_prefix");
			String tableId = getRequestParam(req, "table_id");
			String tableSubset = getRequestParam(req, "table_subset");
			String projectName =getRequestParam(req, "project_name");
			String userId =getRequestParam(req, "user_id");
			
			Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
			Row row = new RowManager(envId).getBlankRow(tableId);

			if(environment.isCompDesigner() && EntireTableFilterContext.getInstance().containsKey(tableId))
				companyCode = Constants.MASTER_COMPANY_CODE;

			wipConn = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.APPL);
			wipConn.setAutoCommit(false);
			conn = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.BUSINESS_RULES);
			
			TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(tableId);
			
			Vector<ColumnDescriptor> colDesc = td.getColumnDescriptors();
			
			AVKey avKey = new AVKey(environment.getId(), companyCode, productPrefix, td.getDDLName(),null,
			        null, null);
			
			StringBuffer sb = new StringBuffer();
			
			row.setCompanyCode(companyCode);
			if (td.hasTableSubset())
				row.setTableSubset(tableSubset);
			
			// TT wmA SPR 5141
			productPrefix = SpecialHandling.getInstance().getProductPrefix(td.getTableName(), productPrefix);
			
			for (int i=0;i<colDesc.size();i++){
				
				ColumnDescriptor cd = colDesc.get(i);
				
				String dbColumnName = cd.getDbColumnName();
				if (dbColumnName.equals("COMPANY_CODE") || dbColumnName.equals("TABLE_SUBSET"))
					continue;
				
				if (dbColumnName.equals("PRODUCT_PREFIX")){
					cd.setValue(row,productPrefix);
					continue;
				}
				
				if (dbColumnName.equals("PRODUCT_SUFFIX")){
					cd.setValue(row,"*");
					continue;
				}
				
				if ( isPointerColumn(cd, productPrefix) ) {
					cd.setValue(row,Constants.NA);
					continue;
				}
				
				avKey.setFieldName(dbColumnName);
				Hashtable<String, String> avValues = null;
				
				avValues = cd.getAllowableValues(avKey, new PlanTO(),conn); //Pass Empty plan to get all values
				
			
				setValue(row,cd,avValues);
			}

			WIPRows wipRows = new WIPRows();
			
			String key = row.buildKey();
			String data = row.buildData();
			//System.out.println(key+"-"+data);
			CommonWIPRow cWipRow = (CommonWIPRow) WIPRowFactory.createWIPRowOfType(Constants.COMMON_WIP);
			cWipRow.setAttrMask("0");
			cWipRow.setEnvironment(environment.getId());
			cWipRow.setCompanyCode(companyCode);
			cWipRow.setProductPrefix(productPrefix);
			cWipRow.setDdlName(td.getDDLName());
			cWipRow.setTableId(tableId);
			cWipRow.setSubsetName(tableSubset);
			cWipRow.setProjectName(projectName);
			cWipRow.setChangeUserId(userId.toUpperCase());
			cWipRow.setOperation("INSERT");
			cWipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
			cWipRow.setOldConcatKey(key);
			cWipRow.setOldData(data);
			cWipRow.setNewConcatKey(key);
			cWipRow.setNewData(data);
			
			wipRows.add(cWipRow);
			
			// save common wip row so createOrphan doesn't complain
			new WipRowsBatchSave().saveToWIPAsBatch(wipRows, wipConn);
			wipRows.clear();
			if (!environment.isCompDesigner()){
			// T0093 - create orphan using IndexWIPAssistant					
			IndexWIPAssistant iwa = new IndexWIPAssistant(envId, companyCode, productPrefix,
					projectName, userId.toUpperCase(), wipConn);
			wipRows = iwa.createOrphan(tableId, tableSubset);			
			new WipRowsBatchSave().saveToWIPAsBatch(wipRows, wipConn);
			}

			WIPRows.destroy(wipRows);
			return AVManager.getTableName(envId, td.getDDLName().trim());
		
		}catch (Exception e) {
			wipConn.rollback();
			throw WrapperException.wrap(e);
		}finally{
			if (wipConn != null) {
				wipConn.commit();
				DBConnMgr.getInstance().releaseConnection(wipConn);
			}
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}
	
//	private String padSpaces(String data, int length) throws Exception {
//
//		StringBuffer sb = new StringBuffer(data);
//		int initialLength = sb.length();
//
//		if (initialLength < length) {
//			for (int i = 0; i < (length - initialLength); i++)
//				sb.append(" ");
//		}
//
//		return sb.toString();
//	}
	
	protected void setValue(Row  row,ColumnDescriptor cd,Hashtable<String, String> av) {

		String val = " ";
		
		if (av!=null && !av.isEmpty()){
			if (ColumnDescriptor.isAVList(av)){
				TreeMap<String, String> tmap = new TreeMap<String, String>(av);
				Iterator<String> iter = tmap.keySet().iterator();
				if (tmap.keySet().size() > 0){
					if (iter.hasNext())
						val = iter.next();
				}
			}
			else{
				String minValues = av.get(AVManager.MIN_VALUES);
				if (minValues.trim().length() > 0){
					IOTokenizer minTokenizer = new IOTokenizer(minValues, AVManager.PIPE);
					val = minTokenizer.nextToken();
				}
			}
		}
		
		// V1 SPR 67 - trim
		val = val.trim();
		if (val.length()==0){
			switch (cd.getDataType()) {
				case java.sql.Types.VARCHAR:
				case java.sql.Types.CHAR:
					val = " ";
					break;
				case java.sql.Types.DATE:
					val = "1900-01-01";
					break;
				case java.sql.Types.BIGINT:
				case java.sql.Types.INTEGER:
				case java.sql.Types.SMALLINT:
					val = "0";
					break;
				case java.sql.Types.DOUBLE:
				case java.sql.Types.DECIMAL:
					val = "0.0";
					break;
				default:
					val = " ";
					break;
			}
		}
		
		cd.setValue(row,val);
	}
	

	private boolean isPointerColumn(ColumnDescriptor cd, String productPrefix) throws Exception {

		boolean isPointerColumn = false;

		if (!(cd.isKey())) {
			String[] tableIds = new String[2];
			tableIds = cd.getMetaData().getTableIdNVariation(productPrefix);
			String tableIdx = tableIds[0];
			if ( (tableIdx != null) && !(tableIdx.equals(Constants.NOKEY)) ) {
				isPointerColumn = true;
			}
		}
		return isPointerColumn;
	}

}
