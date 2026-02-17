package com.csc.fsg.life.pw.web.io;

import java.sql.*;
import java.util.*;




import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.pointermaintenance.PointerAssistant;

import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

/* Modifications: T0093, ENH961, V-E871 */
// T0093 - added class to centralize certain Index WIP operations
// ENH961 - throw InfoException

public class IndexWIPAssistant {
	
	private String envId = null;
	private String companyCode = null;
	private String productPrefix = null;
	private String project = null;
	private String user = null;
	private Connection wipConn = null;
	
	/*private static Log _log = PWServerLogManager.getLog(IndexWIPAssistant.class
	        .getPackage().getName());*/

	public IndexWIPAssistant(PlanCriteriaTO plan, Connection wipConn) {
		this.envId = plan.getEnvironment();
		this.companyCode = plan.getCompanyCode();
		this.productPrefix = plan.getProductPrefix();
		this.project = plan.getProjectName();
		this.user = plan.getUserName();
		this.wipConn = wipConn;
	}

	public IndexWIPAssistant(String envId, String companyCode, String productPrefix,
			String project, String user, Connection wipConn) {
		this.envId = envId;
		this.companyCode = companyCode;
		this.productPrefix = productPrefix;
		this.project = project;
		this.user = user;
		this.wipConn = wipConn;
	}
	
	public WIPRows createOrphan(String tableId, String subset) throws Exception {
		return createRelationship("", "", tableId, subset, "");
	}
	
	public WIPRows createRelationship(String parentTableId, String parentTableSubset,
			String childTableId, String childTableSubset, String childTableVar) throws Exception {
		
		boolean subsetFictitious = PointerAssistant.isSubsetFictitious(companyCode,
                envId, productPrefix, childTableId,
                childTableSubset, wipConn);
		if (subsetFictitious){
			TableDescriptorManager tableDescMgr = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr();
			String ddlName = tableDescMgr.getDDLName(childTableId);
			throw new InfoException("'"+ ddlName +" ("+ childTableSubset +")'" + " subset does not exist.");
		}
		WIPRows wipRows = new WIPRows();
		IndexWIPRow wipRow = constructNewIndexRow(parentTableId, parentTableSubset, 
				childTableId, childTableSubset, childTableVar);
		wipRow.setOperation("INSERT");
		wipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
		
		IndexWIPRow existingRow = getIndexRowFromWIP(wipRow.getNewConcatKey(), childTableId);
		if ( existingRow != null ) {
			checkProjectConflict(existingRow);
			if ( existingRow.getOperation().equals("DELETE") ) {
				// inverse operation.  Just remove existing row.
				existingRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
				wipRows.add(existingRow);
			} else if ( existingRow.getOperation().equals("INSERT") ) {
				// insert already there.  No rows needed.
			}
		} else {
			if ( !isPointerInXA(parentTableId, parentTableSubset, childTableId,
					childTableSubset, childTableVar) ) {
				wipRows.add(wipRow);
			}
		}
		return wipRows;
	}
	
	public WIPRows deleteOrphan(String tableId, String subset) throws Exception {
		return deleteRelationship("", "", tableId, subset, "");
	}
	
	public WIPRows deleteRelationship(String parentTableId, String parentTableSubset,
			String childTableId, String childTableSubset, String childTableVar) throws Exception {
		WIPRows wipRows = new WIPRows();
		
		IndexWIPRow wipRow = constructNewIndexRow(parentTableId, parentTableSubset, 
				childTableId, childTableSubset, childTableVar);
		wipRow.setOperation("DELETE");
		wipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
		
		IndexWIPRow existingRow = getIndexRowFromWIP(wipRow.getNewConcatKey(), childTableId);
		if ( existingRow != null ) {
			checkProjectConflict(existingRow);
			if ( existingRow.getOperation().equals("INSERT") ) {
				// inverse operation.  Just remove existing row.
				existingRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
				wipRows.add(existingRow);
			} else if ( existingRow.getOperation().equals("DELETE") ) {
				// orphan delete already there.  No rows needed.
			}
		} else {
			if ( isPointerInXA(parentTableId, parentTableSubset, childTableId,
					childTableSubset, childTableVar) ) {
				wipRows.add(wipRow);
			}
		}
		return wipRows;
	}
	
	public IndexWIPRow constructNewIndexRow(String parentTableId, String parentSubset,
			String childTableId, String childSubset, String childVar) {
		IndexWIPRow wipRow = null;
		wipRow = (IndexWIPRow) WIPRowFactory.createWIPRowOfType(Constants.INDEX_WIP);
		wipRow.setEnvironment(envId);
		wipRow.setCompanyCode(companyCode);
		
		// TT wmA SPR 5141
		TableDescriptorManager tableDescMgr = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr();
		String ddlName = tableDescMgr.getDDLName(childTableId);
		String modifiedProductPrefix = SpecialHandling.getInstance().getProductPrefix(ddlName, productPrefix); 
		wipRow.setProductPrefix(modifiedProductPrefix);
		
		wipRow.setProjectName(project);
		wipRow.setChangeUserId(user);
		
		wipRow.setParentTableId(parentTableId);
		wipRow.setParentTableSubset(parentSubset);
		wipRow.setChildTableId(childTableId);
		wipRow.setChildTableSubset(childSubset);
		wipRow.setChildTableVar(childVar);
		
		wipRow.setOldConcatKey(wipRow.getNewConcatKey());
		
		return wipRow;
	}

	public IndexWIPRow getIndexRowFromWIP(String oldConcatKey, String childTableId) throws Exception{

		WIPTableFilter wipFilter = new WIPTableFilter();
		
		// TT wmA SPR 5141
		TableDescriptorManager tableDescMgr = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr();
		String ddlName = tableDescMgr.getDDLName(childTableId);
		String modifiedProductPrefix = SpecialHandling.getInstance().getProductPrefix(ddlName, productPrefix); 

		wipFilter.setEnvironment(envId);
		wipFilter.setCompanyCode(companyCode);
		wipFilter.setProductPrefix(modifiedProductPrefix);
		wipFilter.setOldConcatKey(oldConcatKey);
		
		Vector tableIds = new Vector();
		tableIds.addElement(Constants.SUBSET_TABLE_ID);
		wipFilter.setTableIds(tableIds);
		
		IndexWIPRow indexRow = null;

	
			WIPRows wipRows = new WIPRows(wipConn,wipFilter, null, false);
			if (wipRows.size() != 0)
				indexRow = (IndexWIPRow) wipRows.get(0);
	
		return indexRow;
	}

	private void checkProjectConflict(IndexWIPRow existingRow) throws Exception
	{
		if ( !existingRow.getProjectName().trim().equals(project.trim()) )
			throw new InfoException("The operation conflicts with the " + existingRow.getProjectName().trim() + " project.");
	}
	
	public boolean isPointerInXA(String parentTableId, String parentTableSubset,
			String childTableId, String childTableSubset, String childTableVar) throws Exception
	{
		Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
		ResultSet rs = null;
		Statement stmt = null;
		
		// TT wmA SPR 5141
		TableDescriptorManager tableDescMgr = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr();
		String ddlName = tableDescMgr.getDDLName(childTableId);
		String modifiedProductPrefix = SpecialHandling.getInstance().getProductPrefix(ddlName, productPrefix); 

		StringBuffer sql = new StringBuffer();
		try {
			sql.append("SELECT * FROM " + env.getApplSchema() + ".T000XA");
			sql.append(" WHERE ");
			sql.append("environment ='" + envId + "' and ");
			sql.append("company_code ='" + companyCode + "' and ");
			sql.append("product_prefix ='" + modifiedProductPrefix + "' and ");
			sql.append("primary_table_id ='" + parentTableId + "' and ");
			sql.append("primary_ptr_subset = '" + parentTableSubset + "' and ");
			sql.append("secondary_table_id = '" + childTableId + "' and ");
			sql.append("secndry_ptr_subset = '" + childTableSubset + "' and ");
			// TT wmA SPR 6646 - consider variation 
			sql.append("secndry_table_var = '" + childTableVar + "'");
			stmt = wipConn.createStatement();
			rs = stmt.executeQuery(sql.toString());

			if ( rs.next() )
				return true;
			return false;
		
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
	}
}
