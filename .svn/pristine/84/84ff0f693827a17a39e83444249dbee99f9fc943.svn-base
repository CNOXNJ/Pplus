package com.csc.fsg.life.pw.web.io;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.stream.UnregisteredSubsetBean;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.controller.PWTask;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;

/* Modifications: ENH992, CCCV-E768 */
// ENH992 - added class

public class SubsetAssistant {
	
	private Connection brConn = null;
	private Connection wipConn = null;
	private Environment environment = null;
	private String company = null;
	private String productPrefix = null;
	private PWTask task = null;
	
	private int numCommonWIPRows = 0;
	private int numIndexWIPRows = 0;
		
	public SubsetAssistant(Connection brConn, Connection wipConn, Environment environment, String company,
			String productPrefix, PWTask task) {
		this.brConn = brConn;
		this.wipConn = wipConn;
		this.environment = environment;		
		this.company = company;
		this.productPrefix = productPrefix;
		this.task = task;		
	}
	
	public boolean isDataInWIP() throws Exception {
		boolean dataInWIP = false;
		
		Statement stmt = null;
		ResultSet rs = null;

		try {			
			stmt = wipConn.createStatement();
		
			String sql = "SELECT * FROM " + environment.getApplSchema() + ".COMMONWIP"
				+ " WHERE ENVIRONMENT = '"+environment.getId()+"'"
				+ " AND COMPANY_CODE = '"+company+"'"
				+ " AND PRODUCT_PREFIX = '"+productPrefix+"'";
			
			rs = stmt.executeQuery(sql);
			if ( rs.next() )
				dataInWIP = true;

			if ( !dataInWIP ) {
				Utils.closeResultSet(rs);
				sql = "SELECT * FROM " + environment.getApplSchema() + ".INDEXWIP"
					+ " WHERE ENVIRONMENT = '"+environment.getId()+"'"
					+ " AND COMPANY_CODE = '"+company+"'"
					+ " AND PRODUCT_PREFIX = '"+productPrefix+"'";
			
				rs = stmt.executeQuery(sql);
				if ( rs.next() )
					dataInWIP = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		
		return dataInWIP;
	}
	
	public List<UnregisteredSubsetBean> getUnregisteredSubsets() throws Exception {
		List<UnregisteredSubsetBean> unregisteredSubsets = new ArrayList<UnregisteredSubsetBean>();

		SpecialHandling sh = SpecialHandling.getInstance();
		List<String> tables = new ArrayList<String>();
		List<String> tmp = sh.getSubsetTables();
		for ( String ddlName : tmp ) {
			if ( productPrefix.equals(sh.getProductPrefix(ddlName)) ) {
				tables.add(ddlName);
			}
		}
		List<String> combined = sh.getPlanRelatedCombinedTables();
		combined.remove("T000X");
		tables.addAll(combined);
		Collections.sort(tables);
		
		for (int i=0; i < tables.size(); i++) {
			String ddlName = tables.get(i);
			task.setStatus((int)((double)i / tables.size() * 95.0) , "Searching Table " + ddlName);
			Set<String> subsetsInTable = getDistinctSubsetsFromTable(ddlName);
			Set<String> subsetsInXnXA = getDistinctSubsetsFromXandXA(ddlName);
			for (String subset : subsetsInTable ) {
				if (!subsetsInXnXA.contains(subset)){
					UnregisteredSubsetBean bean = new UnregisteredSubsetBean();
					bean.setTableDDLName(ddlName);
					bean.setTableName(AVManager.getTableName(environment.getId(), ddlName).trim());
					bean.setTableSubset(subset);
					bean.setHasChildren(hasChildren(ddlName, subset));
					task.setStatus((int)((double)i / tables.size() * 95.0) ,
							" Found unregistered orphan subset " + ddlName + "~" + subset.trim());
					unregisteredSubsets.add(bean);
				}
			}
		}

		return unregisteredSubsets;
	}
	
	private Set<String> getDistinctSubsetsFromTable(String ddlName) throws Exception {
		
		Set<String> subsets = new TreeSet<String>();
		Statement stmt = null;
		ResultSet rs = null;

		try {
			
			stmt = brConn.createStatement();
		
			String sql = " SELECT DISTINCT(TABLE_SUBSET) FROM " + environment.getSchema()
				+ "."+ ddlName + " WHERE COMPANY_CODE = '"+company+"' ";
			if ( SpecialHandling.getInstance().isPlanRelatedCombinedTable(ddlName) )
				sql += " AND PRODUCT_PREFIX = '" + productPrefix + "'";
			
			rs = stmt.executeQuery(sql);
			while (rs.next())
				subsets.add(rs.getString(1));
		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		
		return subsets;
	}
	

	private Set<String> getDistinctSubsetsFromXandXA(String ddlName) throws Exception{

		Statement stmt = null;
		ResultSet rs = null;
		
		Set<String> subsets = new TreeSet<String>();
		
		try {		
			stmt = brConn.createStatement();
			
			String tableId = ddlName.substring(ddlName.length() - 4, ddlName.length() - 1);
			
			String sql = " SELECT DISTINCT(TABLE_PTR_SUBSET) FROM "+environment.getSchema()+".T000X WHERE COMPANY_CODE = '"+company+"'" +
					" and PRODUCT_PREFIX = '"+productPrefix+"' and TABLE_PTR_ID = '"+tableId+"' ";
			
			rs = stmt.executeQuery(sql);
			while (rs.next())
				subsets.add(rs.getString(1));

			Utils.closeResultSet(rs);
							
			sql = " SELECT  DISTINCT(SECNDRY_PTR_SUBSET) FROM "+environment.getSchema()+".T000XA  WHERE COMPANY_CODE =  '"+company+"'" +
					" and PRODUCT_PREFIX = '"+productPrefix+"' and SECONDARY_TABLE_ID = '"+tableId+"' ";
			
			rs = stmt.executeQuery(sql);
			while (rs.next())
				subsets.add(rs.getString(1));
			
	
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		
		return subsets;
	}
	
	private boolean hasChildren(String ddlName, String subset) throws Exception {
		Statement stmt = null;
		ResultSet rs = null;
		
		boolean hasChildren = false;
		try {		
			stmt = brConn.createStatement();
			
			String tableId = TableDescriptor.ddlNameToId(ddlName);
			
			String sql = "SELECT * FROM "+environment.getSchema()+".T000XA  WHERE COMPANY_CODE =  '"+company+"'"
				+ " and PRODUCT_PREFIX = '"+productPrefix + "'"
				+ " and PRIMARY_TABLE_ID = '" + tableId + "'"
				+ " and PRIMARY_PTR_SUBSET = '" + subset + "'";
			
			rs = stmt.executeQuery(sql);
			if ( rs.next() )
				hasChildren = true;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		return hasChildren;
	}
	
	public void deleteSubsets(List<UnregisteredSubsetBean> subsets,
			String project, String userId) throws Exception {
		for (int i=0; i < subsets.size(); i++) {
			UnregisteredSubsetBean bean = subsets.get(i);
			int percentDone = (int)((double)i / subsets.size() * 95.0);
			task.setStatus(percentDone,	"Deleting unregistered orphan subset " + bean.getTableDDLName() + "~" + bean.getTableSubset().trim());
			TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(TableDescriptorManager.getTableId(bean.getTableDDLName()));
			TableFilter filter = new TableFilter();
			filter.setCompanyCode(company);
			filter.setProductPrefix(productPrefix);
			filter.setTableSubset(bean.getTableSubset());
			Vector<Row> tableRows = td.getTableRows(brConn, environment, filter);
			WIPRows wipRows = new WIPRows();
			for ( Row row : tableRows ) {
				CommonWIPRow newWipRow = (CommonWIPRow) WIPRowFactory.createWIPRowOfType(Constants.COMMON_WIP);
				newWipRow.setEnvironment(environment.getId());
				newWipRow.setCompanyCode(company);
				newWipRow.setDdlName(td.getTableName());
				newWipRow.setTableId(td.getTableId());
				newWipRow.setProjectName(project);
				newWipRow.setChangeUserId(userId);
				newWipRow.setOperation(Constants.DELETE_OPERATION);
				newWipRow.setProductPrefix(productPrefix);
				newWipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
				newWipRow.setNewConcatKey(row.buildKey());
				newWipRow.setNewData(row.buildData());
				newWipRow.setOldConcatKey(row.buildKey());
				newWipRow.setOldData(row.buildData());
				wipRows.add(newWipRow);
				if ( wipRows.size() == environment.getProps().getPacketSize() ) {
					task.setStatus(percentDone,	" Saving " + wipRows.size() + " WIP row(s) for " + bean.getTableDDLName() + "~" + bean.getTableSubset().trim());
					new WipRowsBatchSave().saveToWIPAsBatch(wipRows,wipConn);
					numCommonWIPRows += wipRows.size();
					wipRows = new WIPRows();
				}
			}
			if ( wipRows.size() > 0 ) {
				task.setStatus(percentDone,	" Saving " + wipRows.size() + " WIP row(s) for " + bean.getTableDDLName() + "~" + bean.getTableSubset().trim());
				new WipRowsBatchSave().saveToWIPAsBatch(wipRows,wipConn);
				numCommonWIPRows += wipRows.size();
			}
			
			wipRows.clear();
			deleteRelationships(bean, project, userId, wipRows);
			if ( wipRows.size() > 0 ) {
				task.setStatus(percentDone,	" Saving " + wipRows.size() + " T000XA WIP row(s) for " + bean.getTableDDLName() + "~" + bean.getTableSubset().trim());
				new WipRowsBatchSave().saveToWIPAsBatch(wipRows,wipConn);
				numIndexWIPRows += wipRows.size();
			}
		}
	}
	
	private void deleteRelationships(UnregisteredSubsetBean bean, String project, String userId, WIPRows wipRows) throws Exception {
		Statement stmt = null;
		ResultSet rs = null;
		try {		
			stmt = brConn.createStatement();
			
			String tableId = TableDescriptor.ddlNameToId(bean.getTableDDLName());
			String subset = bean.getTableSubset();
			
			String sql = "SELECT * FROM "+environment.getSchema()+".T000XA  WHERE COMPANY_CODE =  '"+company+"'"
				+ " and PRODUCT_PREFIX = '"+productPrefix + "'"
				+ " and PRIMARY_TABLE_ID = '" + tableId + "'"
				+ " and PRIMARY_PTR_SUBSET = '" + subset + "'";
			
			rs = stmt.executeQuery(sql);
			IndexWIPAssistant iwa = new IndexWIPAssistant(environment.getId(), company, productPrefix,
					project, userId.toUpperCase(), wipConn);
			while ( rs.next() ) {
				String childTableId = rs.getString("SECONDARY_TABLE_ID");
				String childTableSubset = rs.getString("SECNDRY_PTR_SUBSET");
				String childTableVar = rs.getString("SECNDRY_TABLE_VAR");
				WIPRows tmpRows = new WIPRows();
				tmpRows = iwa.deleteRelationship(tableId, subset, childTableId, childTableSubset, childTableVar);
				wipRows.addAll(tmpRows);
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
	}
	
	public void registerSubsets(List<UnregisteredSubsetBean> subsets,
			String project, String userId) throws Exception {
		WIPRows indexWIPRows = new WIPRows();
		for (int i=0; i < subsets.size(); i++) {
			UnregisteredSubsetBean bean = subsets.get(i);
			task.setStatus((int)((double)i / subsets.size() * 95.0),
					"Registering orphan subset " + bean.getTableDDLName() + "~" + bean.getTableSubset().trim());
			IndexWIPAssistant iwa = new IndexWIPAssistant(environment.getId(), company, productPrefix,
					project, userId.toUpperCase(), wipConn);
			String tableId = TableDescriptor.ddlNameToId(bean.getTableDDLName());
			WIPRows tempRows = iwa.createOrphan(tableId, bean.getTableSubset());
			indexWIPRows.addAll(tempRows);
		}
		if ( indexWIPRows.size() > 0 ) {
			task.setStatus(96, "Saving " + indexWIPRows.size() + " WIP row(s) for Subset Index Table T000XA");
			indexWIPRows.saveToWIPAsBatch(wipConn);
			numIndexWIPRows = indexWIPRows.size();
		}
	}
	
	public int getNumCommonWIPRows() {
		return numCommonWIPRows;
	}
	
	public int getNumIndexWIPRows() {
		return numIndexWIPRows;
	}
}
