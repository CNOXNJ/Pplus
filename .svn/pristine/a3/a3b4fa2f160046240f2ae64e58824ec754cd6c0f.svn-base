/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io.pointermaintenance;


import java.sql.Connection;
import java.sql.ResultSet;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import com.csc.fsg.life.exceptions.WrapperException;

import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.tree.IndexMergeAssistent;
import com.csc.fsg.life.pw.web.actions.tree.PlanMergeAssistent;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.ColumnDescriptor;
import com.csc.fsg.life.pw.web.io.IndexWIPAssistant;
import com.csc.fsg.life.pw.web.io.IndexWIPRow;
import com.csc.fsg.life.pw.web.io.PlanWIPRow;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.io.UtilMethods;
import com.csc.fsg.life.pw.web.io.WIPRow;
import com.csc.fsg.life.pw.web.io.WIPRowFactory;
import com.csc.fsg.life.pw.web.io.WIPRows;

import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderMERGEDX;

/* Modifications: T0103, T0093, T0091, ENH959, CCCV-E768 */
// ENH959 - keep statistics and remove commented code

/**
 * Used by RenameSubsetAssistent to handle PPM.
 */

public class PlanPointerManager {

	public PlanPointerManager() {
	}

	/**
	 * This method invokes a method to merge T000XA and create a temp T000XA of
	 * merged data, and query the temp table, looking for a combination of
	 * Company, Prefix, Secondary TableId, and Secondary Subset. The result
	 * (excluding orphans) are the parent table subsets which must be updated.
	 * Consumer: Rename Subset
	 * 
	 * @param envSchema
	 * @param companyCode
	 * @param productPrefix
	 * @param childTableId
	 * @param childTableSubset
	 * @return
	 * @throws PlanPointerManagerException
	 */

	public ArrayList<ParentTableSubsets> findParentTables(String envSchema, String companyCode,
	        String productPrefix, String childTableId, String childTableSubset)
	        throws Exception {

		Connection connection = null;
		IndexMergeAssistent ima = null;
		String sqlStr = null;
		Statement stmt = null;
		ResultSet rs = null;
		StringBuffer sql = null;
		ArrayList<ParentTableSubsets> parentTableSubsets = null;

		try {
			connection = DBConnMgr.getInstance().getConnection(envSchema,DBConnMgr.APPL);

			HashMap treeKey = new HashMap(3);

			treeKey.put("schema", envSchema);
			treeKey.put("company_code", companyCode);
			treeKey.put("product_prefix", productPrefix);

			ima = new IndexMergeAssistent(connection, treeKey, false, "with");

			sql = new StringBuffer();

			sql.append("SELECT DISTINCT " + "primary_table_id, "
			        + "primary_ptr_subset " + " FROM ");
			sql.append(" SESSION.MERGEDXA ");
			sql.append(" WHERE ");
			sql.append("LENGTH(LTRIM(primary_table_id)) <> 0 and ");
			sql.append("LENGTH(LTRIM(primary_ptr_subset)) <> 0 and ");
			sql.append("secondary_table_id ='" + childTableId + "' and ");
			sql.append("secndry_ptr_subset = '" + childTableSubset + "'");
			sqlStr = sql.toString();

			stmt = connection.createStatement();
			rs = stmt.executeQuery(sqlStr);

			while (rs.next()) {
				if (parentTableSubsets == null) {
					parentTableSubsets = new ArrayList<ParentTableSubsets>();
				}
				String parentTableId = rs.getString(1);
				String parentTableSubset = rs.getString(2);

				parentTableSubsets = addParent(parentTableSubsets,
				        parentTableId, parentTableSubset);
			}

		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);

			try {
				if (ima != null)
					ima.clean(connection);
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			} finally {
				DBConnMgr.getInstance().releaseConnection(connection);
			}
		}
		return parentTableSubsets;
	}


	/**
	 * This method will find and update references for a given Table Subset to a
	 * new Table Subset name provided by the user. It will obtain a merged view
	 * of T000X and T000XA for a given Company and Product Prefix, and search
	 * for the passed Table Id and Table Subset. Both primary and secondary
	 * columns in table TEMP.T000XA are searched. A WIPRow is created for each
	 * old subset found. The WIPRows collection is used to hold the WIPRow
	 * objects and saveToWIPAsBatch() is called to put the WIPRows to the WIP.
	 * 
	 * @param envSchema
	 * @param companyCode
	 * @param productPrefix
	 * @param tableId
	 * @param oldSubsetName
	 * @param newSubsetName
	 * @param projectName
	 * @param userId
	 * @throws PlanPointerManagerException
	 */

	// ENH959 - set plan row statistics
	public void renameSubset(String envSchema, String companyCode,
	        String productPrefix, String tableId, String oldSubsetName,
	        String newSubsetName, String projectName, String userId,
	        RenameSubsetStatistics stats)
	        throws Exception {

		Connection connection = null;
		IndexMergeAssistent ima = null;
		PlanMergeAssistent pma = null;
		ArrayList<WIPRow> wRows = new ArrayList<WIPRow>();

		try {
			connection = DBConnMgr.getInstance().getConnection(envSchema,DBConnMgr.APPL);

			// refactor plan key.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO();
			planCriteria.setEnvironment(envSchema);
			planCriteria.setCompanyCode(companyCode);
			planCriteria.setProductPrefix(productPrefix);
			planCriteria.setTablePtrId(tableId);
			planCriteria.setViewChanges(true);
			
			pma = new PlanMergeAssistent(connection, planCriteria);
			ima = new IndexMergeAssistent(connection, planCriteria.toHashMap(), false, "with");
			renamePlanRow(connection, envSchema, companyCode,
					productPrefix, tableId, oldSubsetName, newSubsetName,
					projectName, userId, wRows, stats);

			renameIndexRow(connection, envSchema, companyCode, productPrefix,
			        tableId, oldSubsetName, newSubsetName, projectName, userId,
			        wRows);
			if (!wRows.isEmpty()) {
				WIPRows wipRows = new WIPRows(wRows);

				wipRows.saveToWIPAsBatch();
			}

	
		} finally {
	
				if (pma != null) {
					pma.clean(connection);
				}
				if (ima != null) {
					ima.clean(connection);
				}
				 
				DBConnMgr.getInstance().releaseConnection(connection);
				
	
		}
	}

	private ArrayList<ParentTableSubsets> addParent(ArrayList<ParentTableSubsets> parentTableSubsets,
	        String parentTableId, String parentTableSubset) {

		boolean exists = false;

		for (int i = 0; i < parentTableSubsets.size(); i++) {
			ParentTableSubsets pts = parentTableSubsets
			        .get(i);
			String tableId = pts.getTableId();

			if (parentTableId.equals(tableId)) {
				pts.addSubset(parentTableSubset);
				exists = true;
				break;
			}
		}
		if (!exists) {
			ArrayList<String> subsets = new ArrayList<String>();

			subsets.add(parentTableSubset);
			ParentTableSubsets pts = new ParentTableSubsets(parentTableId,
			        subsets);

			parentTableSubsets.add(pts);
		}

		return parentTableSubsets;
	}

	private void renamePlanRow(Connection connection, String envSchema,
	        String companyCode, String productPrefix, String tableId,
	        String oldSubsetName, String newSubsetName, String projectName,
	        String userId, ArrayList<WIPRow> wRows,
	        RenameSubsetStatistics stats) throws Exception {

		StringBuffer sql = null;
		String sqlStr = null;
		Statement stmt = null;
		ResultSet rs = null;
		PlanWIPRow planWIPRow = null;
		int numRowsUpdated = 0;

		try {
			// refactor plan sql.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO();
			planCriteria.setTablePtrId(tableId);
			planCriteria.setTablePtrSubset(oldSubsetName);
			sqlStr = new SQLBuilderMERGEDX(planCriteria.getEnvironment(),planCriteria).buildSelectWhereTablePtrsStatement();

			stmt = connection.createStatement();
			rs = stmt.executeQuery(sqlStr);

			while (rs.next()) {
				// refactor plan key.
				PlanRowTO planRowOld = new PlanRowTO(rs);
				planRowOld.setEnvironment(envSchema);

				WIPTableFilter wipFilter = new WIPTableFilter();
				// refactor plan key.
				wipFilter.setData(new PlanCriteriaTO(planRowOld));
				Vector<String> tableIds = new Vector<String>();

				tableIds.addElement(Constants.TABLE_ZERO_ID);
				wipFilter.setTableIds(tableIds);

				WIPRows wipRows = new WIPRows(wipFilter, null, false);

				if (wipRows.isEmpty()) {
					planWIPRow = (PlanWIPRow) WIPRowFactory.createWIPRowOfType(Constants.PLAN_WIP);
					planWIPRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
					// refactor plan key.
					planWIPRow.setDataOld(planRowOld);
					PlanRowTO planRowNew = new PlanRowTO(planRowOld);
					planRowNew.setTablePtrSubset(newSubsetName);
					planWIPRow.setDataNew(planRowNew);

					planWIPRow.setOperation(Constants.UPDATE_OPERATION);
					planWIPRow.setProjectName(projectName);
					planWIPRow.setChangeUserId(userId);
					stats.planRowsInserted++;
				} else {

					planWIPRow = (PlanWIPRow) wipRows.get(0);
					if (!planWIPRow.getProjectName().trim().equals(projectName))    // trim???
					{
						String errMsg = "Rename Subset cannot be "
						        + "processed because of a conflict "
						        + " with T000X table change under project "
										+ planWIPRow.getProjectName();

						throw new PlanPointerManagerException(errMsg);
					}
					planWIPRow.setWipActionAttrMask(Constants.TABLE_ATTR_UPDATE);
					String oldNewConcatKey = planWIPRow.getNewData();

					planWIPRow.setOldNewConcatKey(oldNewConcatKey);
					planWIPRow.setTablePtrSubset(newSubsetName);
					planWIPRow.setChangeUserId(userId);
					stats.planRowsUpdated++;
				}
				wRows.add(planWIPRow);
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
	}

	private void renameIndexRow(Connection connection, String envId,
	        String companyCode, String productPrefix, String tableId,
	        String oldSubsetName, String newSubsetName, String projectName,
	        String userId, List<WIPRow> wRows) throws Exception {

		StringBuffer sql = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			IndexWIPAssistant iwa = new IndexWIPAssistant(envId, companyCode, productPrefix,
					projectName, userId, connection);

			stmt = connection.createStatement();
			sql = new StringBuffer();
			sql.append(" SELECT secondary_table_id, secndry_ptr_subset, secndry_table_var");
			sql.append(" FROM SESSION.MERGEDXA WHERE");
			sql.append(" primary_table_id ='" + tableId + "' and "
			        + "primary_ptr_subset ='" + oldSubsetName.trim() // Trim???
			        + "'");
			rs = stmt.executeQuery(sql.toString());
			while (rs.next()) {
				String secondary_table_id = rs.getString("SECONDARY_TABLE_ID");
				String secndry_ptr_subset = rs.getString("SECNDRY_PTR_SUBSET");
				String secndry_table_var = rs.getString("SECNDRY_TABLE_VAR");

				WIPRows tempRows = iwa.deleteRelationship(tableId, oldSubsetName,
						secondary_table_id, secndry_ptr_subset, secndry_table_var);
				wRows.addAll(tempRows);
				tempRows = iwa.createRelationship(tableId, newSubsetName,
						secondary_table_id, secndry_ptr_subset, secndry_table_var);
				wRows.addAll(tempRows);
			}
			Utils.closeResultSet(rs);
			
			sql.setLength(0);
			sql.append(" SELECT primary_table_id, primary_ptr_subset, secndry_table_var");
			sql.append(" FROM SESSION.MERGEDXA WHERE");
			sql.append(" secondary_table_id ='" + tableId + "' and "
			        + "secndry_ptr_subset ='" + oldSubsetName.trim() // Trim???
			        + "'");
			rs = stmt.executeQuery(sql.toString());
			while (rs.next()) {
				String parent_table_id = rs.getString("PRIMARY_TABLE_ID");
				String parent_table_subset = rs.getString("PRIMARY_PTR_SUBSET");
				String secndry_table_var = rs.getString("SECNDRY_TABLE_VAR");

				WIPRows tempRows = iwa.deleteRelationship(parent_table_id, parent_table_subset,
						tableId, oldSubsetName, secndry_table_var);
				wRows.addAll(tempRows);
				tempRows = iwa.createRelationship(parent_table_id, parent_table_subset,
						tableId, newSubsetName, secndry_table_var);
				wRows.addAll(tempRows);
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}

	}

	private Vector<ColumnDescriptor> getColumnDescriptors(String envId,String tableId) {
	
		TableDescriptor td = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
		        .getTableDescriptor(tableId);

		return td.getColumnDescriptors();
	}
}
