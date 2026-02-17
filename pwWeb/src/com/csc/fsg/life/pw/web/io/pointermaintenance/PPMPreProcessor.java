/*
 * Created on Dec 15, 2004
 */
package com.csc.fsg.life.pw.web.io.pointermaintenance;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.Vector;


import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.tree.IndexMergeAssistent;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.ColumnDescriptor;
import com.csc.fsg.life.pw.web.io.IndexWIPRow;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.io.UtilMethods;
import com.csc.fsg.life.pw.web.io.WIPRow;
import com.csc.fsg.life.pw.web.io.WIPRowFactory;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.io.InfoException;

/* Modifications: T0091, T0093, ENH961 */
// ENH961 - throw InfoException

/**
 * @author mgandham
 */
public class PPMPreProcessor {

	private static final String PROJECT_CONFLICT = "SAVE EFFECTS EXISTING INDEX WIP RECORDS OF DIFFERENT PROJECT:";

	// T0093 - local connection passed in constructor
	//protected static DBConnMgr dbconn;

	protected static final boolean THIS_COLUMN_ONLY = true;

	protected static final boolean ALL_VARIANTS = false;

	protected static final boolean FOR_ORPHANS = true;

	protected static final boolean NOT_FOR_ORPHANS = false;

	protected String environment;

	protected String companyCode;

	protected String productPrefix;

	protected String projectName;

	protected String changeUserId;

	protected WIPRows finalSet = new WIPRows();

	// key is '~' delimited ChileTableId and ChildTableSubset
	// value would be an IndexWipRow instance
	protected Hashtable toBeOrphansList = new Hashtable();

	protected Hashtable toBeDeletedOrphans = new Hashtable();

	protected IndexMergeAssistent ima = null;

	protected Connection localConnection = null;

	// ONLY FOR COMMONROW CHANGES
	protected String parentTable = null;

	protected String parentSubset = null;

	public PPMPreProcessor(Connection wipConn) {
		this.localConnection = wipConn;
	}
	
	protected void processTableRelationhips(String envId,
	        String companyCode, String productPrefix,
	        TreeMap<String, String> tableRelationships, String auditProject, String auditUserId)
	        throws Exception {

		try { 
			
		Set<String> keys = tableRelationships.keySet();
		// T0093 - Merge assistents must be created before calling.
		// Done in saveToWIP() for PlanChangesPreProcessor.
		//initIndexAndPlanMergeAssistents(envId, companyCode, productPrefix);
		for (String key : keys) {
			String relationShip = tableRelationships.get(key);

			// KEY WILL BE IN THIS FORM
			// Constants.ADOPT + Constants.SPIPE + tableId + Constants.SPIPE +
			// tableSubset OR
			// Constants.ORPHAN + Constants.SPIPE + tableId + Constants.SPIPE +
			// tableSubset OR
			// INSERT + Constants.SPIPE + tableId + Constants.SPIPE +
			// tableSubset OR
			StringTokenizer st = new StringTokenizer(key, Constants.SPIPE);
			while (st.hasMoreTokens()) {
				String op = st.nextToken();
				String tableId = st.nextToken();
				String tableSubset = st.nextToken();

				StringBuffer oldOCK = new StringBuffer();
				TableDescriptor td = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
				        .getTableDescriptor(Constants.SUBSET_TABLE_ID);
				Vector<ColumnDescriptor> columndescriptors = td.getColumnDescriptors();

				// TT wmA SPR 5141
				TableDescriptor tdOrphan = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
		        	.getTableDescriptor(tableId);
				String modifiedProductPrefix = SpecialHandling.getInstance().getProductPrefix(tdOrphan.getTableName(), productPrefix);

				StringBuffer retValue = null;

				ColumnDescriptor cd = columndescriptors
				        .get(0);
				retValue = setColumnLengths(cd, envId, companyCode);
				oldOCK.append(retValue.toString());

				cd = columndescriptors.get(1);
				retValue = setColumnLengths(cd, envId, modifiedProductPrefix);
				oldOCK.append(retValue.toString());

				if (op.equals("INSERT")) {
					cd = columndescriptors.get(2);
					retValue = setColumnLengths(cd, envId, tableId);
					oldOCK.append(retValue.toString());

					cd = columndescriptors.get(3);
					retValue = setColumnLengths(cd, envId, tableSubset);
					oldOCK.append(retValue.toString());

					StringTokenizer valueTokens = new StringTokenizer(
					        relationShip, Constants.SPIPE);
					while (valueTokens.hasMoreTokens()) {
						String tempKey = oldOCK.toString();
						String childTableId = valueTokens.nextToken();
						String childTableSubset = valueTokens.nextToken();
						String childTableVar = valueTokens.nextToken();

						cd = columndescriptors.get(4);
						retValue = setColumnLengths(cd, envId, childTableId);
						oldOCK.append(retValue.toString());

						cd = columndescriptors.get(5);
						retValue = setColumnLengths(cd, envId,
						        childTableSubset);
						oldOCK.append(retValue.toString());

						cd = columndescriptors.get(6);
						retValue = setColumnLengths(cd, envId,
						        childTableVar);
						oldOCK.append(retValue.toString());

						IndexWIPRow indexRow = (IndexWIPRow) WIPRowFactory
						        .createWIPRowOfType(Constants.INDEX_WIP);
						indexRow.setEnvironment(envId);
						indexRow.setCompanyCode(companyCode);
						indexRow.setProductPrefix(modifiedProductPrefix);
						indexRow.setProjectName(auditProject);
						indexRow.setChangeUserId(auditUserId);

						indexRow.setParentTableId(tableId);
						indexRow.setParentTableSubset(tableSubset);
						indexRow.setChildTableId(childTableId);
						indexRow.setChildTableSubset(childTableSubset);
						indexRow.setChildTableVar(childTableVar);
						indexRow.setOldConcatKey(oldOCK.toString());
						indexRow
						        .setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
						indexRow.setOperation("INSERT");
						finalSet.add(indexRow);

						// ORPHANS TO BE DELETED
						addOrphansToBeDeleted(childTableId.trim()
						        + Constants.SPIPE + childTableVar,
						        childTableSubset.trim());
						oldOCK = new StringBuffer(tempKey);
					}
				} else {
					cd = columndescriptors.get(2);
					retValue = setColumnLengths(cd, envId, "");
					oldOCK.append(retValue.toString());

					cd = columndescriptors.get(3);
					retValue = setColumnLengths(cd, envId, "");
					oldOCK.append(retValue.toString());

					cd = columndescriptors.get(4);
					retValue = setColumnLengths(cd, envId, tableId);
					oldOCK.append(retValue.toString());

					cd = columndescriptors.get(5);
					retValue = setColumnLengths(cd, envId, tableSubset);
					oldOCK.append(retValue.toString());

					cd = columndescriptors.get(6);
					retValue = setColumnLengths(cd, envId, "");
					oldOCK.append(retValue.toString());

					IndexWIPRow indexRow = (IndexWIPRow) WIPRowFactory
					        .createWIPRowOfType(Constants.INDEX_WIP);
					indexRow.setEnvironment(envId);
					indexRow.setCompanyCode(companyCode);
					indexRow.setProductPrefix(modifiedProductPrefix);
					indexRow.setProjectName(auditProject);
					indexRow.setChangeUserId(auditUserId);

					indexRow.setParentTableId("");
					indexRow.setParentTableSubset("");
					indexRow.setChildTableId(tableId);
					indexRow.setChildTableSubset(tableSubset);

					String childTableVar = " ";
					indexRow.setChildTableVar(childTableVar);
					
					if (op.equals(Constants.ORPHAN)) {
						indexRow
						        .setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
						indexRow.setOperation("INSERT");
					} else if (op.equals(Constants.ADOPT)) {
						indexRow
						        .setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
						indexRow.setOperation("DELETE");
					}
					indexRow.setOldConcatKey(oldOCK.toString());
					
					List indexWipRows = PointerAssistant.getOrphanIndexWIPRows(null, environment, companyCode, modifiedProductPrefix, tableId, tableSubset);
					if (indexWipRows.size()>0){
						Iterator it = indexWipRows.iterator();
						if ( it.hasNext() ) {
							IndexWIPRow wipRow = (IndexWIPRow) it.next();
							if ( !wipRow.getProjectName().trim().equals(projectName.trim()) ) {
								throw new InfoException(tableId + " subset " + tableSubset.trim() + " has existing WIP changes under another project.");
							}
							// delete opposite operation to cancel it
							if ( (indexRow.getOperation().equals("INSERT") && wipRow.getOperation().equals("DELETE")) 
									|| (indexRow.getOperation().equals("DELETE") && wipRow.getOperation().equals("INSERT")) ) {
								wipRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
								finalSet.add(wipRow);
							} // else row we want is already there.  Do Nothing.
						}
					} else {
						finalSet.add(indexRow);
					}
				}
			}
		}
		
		} finally {
			cleanUp();
		}
	}

	protected void initIndexAndPlanMergeAssistents(String env, String cc,
	        String pp) throws Exception {
		HashMap treeKey = new HashMap(3);
		treeKey.put("schema", env);
		treeKey.put("company_code", cc);
		treeKey.put("product_prefix", pp);

		// T0093 - local connection passed in constructor
		//dbconn = DBConnMgr.getInstance();
		//localConnection = dbconn.getConnection(env,DBConnMgr.APPL);
		ima = new IndexMergeAssistent(localConnection, treeKey, false, "with");
	}

	protected void initIndexAndPlanMergeAssistents() throws Exception {
		initIndexAndPlanMergeAssistents(environment, companyCode, productPrefix);
	}

	protected void cleanUp() throws Exception {
		if (ima != null)
			ima.clean(localConnection);
	}

	protected final StringBuffer setColumnLengths(ColumnDescriptor cd,
	        String envSchema, String columnValue) throws Exception {

		StringBuffer retValue = new StringBuffer();
	
		int originalColumnLength = cd.getColumnSize();
		int apendType = UtilMethods
		        .getAppendType(cd.getDataType());

		if (apendType == UtilMethods.APPEND_ZEROS)
			UtilMethods.appendLeadingZeros(retValue, columnValue,
			        originalColumnLength);
		else
			UtilMethods.appendTrailingSpaces(retValue, columnValue,
			        originalColumnLength);
		
		return retValue;
	}

	protected void save() throws Exception {
		if (!finalSet.isEmpty()) {
			// for (Iterator iter = finalSet.iterator(); iter.hasNext();) {
			// WIPRow element = (WIPRow) iter.next();
			// }
			// TT wmA SPR 6362 - pass wip conn to save
			finalSet.saveToWIPAsBatch(localConnection);
		}
	}

	protected void checkProjectConflict(WIPRow changedRow, WIPRow existingRow)
	        throws Exception {
		String cPrj = changedRow.getProjectName().trim();
		checkProjectConflict(cPrj, existingRow);
	}

	protected void checkProjectConflict(String cPrj, WIPRow existingRow)
	        throws Exception {
		String ePrj = existingRow.getProjectName().trim();

		if (!cPrj.equals(ePrj))
			throw new InfoException(PROJECT_CONFLICT + ePrj);

	}

	protected IndexWIPRow buildNewIndexWIPRow() {
		IndexWIPRow indexRow = (IndexWIPRow) WIPRowFactory
		        .createWIPRowOfType(Constants.INDEX_WIP);
		indexRow.setEnvironment(environment);
		indexRow.setCompanyCode(companyCode);
		indexRow.setProductPrefix(productPrefix);
		indexRow.setProjectName(projectName);
		indexRow.setChangeUserId(changeUserId);
		return indexRow;
	}

	protected void addOrphansToBeDeleted(String pointer, String value)
	        throws Exception {
		// CHECK IF THIS AN ORPHAN
		String childTableId = pointer.substring(0, pointer
		        .indexOf(Constants.SPIPE));
		// IS THIS AN ORPHAN ?
		boolean isOrphan = isOrphan(childTableId, value.trim());
		if (isOrphan) {
			String oldOCK = buildOldConcatKeyForOrphans(
			        childTableId + Constants.SPIPE, value, FOR_ORPHANS)
			        .toString();
			// DELETE ORPHAN
			IndexWIPRow tempIndexRow = getIndexRowFromWIP(oldOCK, FOR_ORPHANS);
			if (tempIndexRow != null) {
				checkProjectConflict(projectName.trim(), tempIndexRow);
				tempIndexRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
				finalSet.add(tempIndexRow);
				return;
			}
			if (toBeDeletedOrphans.get(childTableId.trim() + Constants.STILDE
			        + value.trim()) != null)
				return; // ORPHAN ALREADY ADDED

			IndexWIPRow indexRow = buildNewIndexWIPRow();
			indexRow.setParentTableId("");
			indexRow.setParentTableSubset("");
			indexRow.setChildTableId(childTableId);
			indexRow.setChildTableSubset(value);
			indexRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
			indexRow.setOperation("DELETE");
			indexRow.setOldConcatKey(oldOCK);

			toBeDeletedOrphans.put(childTableId.trim() + Constants.STILDE
			        + value.trim(), indexRow);
			finalSet.add(indexRow);
		}
	}

	protected StringBuffer buildOldConcatKeyForOrphans(String pointer,
	        String value, boolean forOrphans) throws Exception{

		StringBuffer oldConcatKey = new StringBuffer();
		TableDescriptor td =  EnvironmentManager.getInstance().getEnvironment(environment).getTableDescMgr()
		        .getTableDescriptor(Constants.SUBSET_TABLE_ID);
		Vector<ColumnDescriptor> columndescriptors = td.getColumnDescriptors();

		String ptrTable = pointer
		        .substring(0, pointer.indexOf(Constants.SPIPE));
		String ptrVar = pointer.substring(pointer.indexOf(Constants.SPIPE) + 1);

		StringBuffer retValue = null;

		ColumnDescriptor cd = columndescriptors.get(0);
		retValue = setColumnLengths(cd, environment, companyCode);
		oldConcatKey.append(retValue.toString());

		cd = columndescriptors.get(1);
		retValue = setColumnLengths(cd, environment, productPrefix);
		oldConcatKey.append(retValue.toString());

		String parentTableId = "";
		String parentSubsetName = "";
		if (!forOrphans) {
			parentTableId = parentTable;
			parentSubsetName = parentSubset;
		}
		cd = columndescriptors.get(2);
		retValue = setColumnLengths(cd, environment, parentTableId);
		oldConcatKey.append(retValue.toString());

		cd = columndescriptors.get(3);
		retValue = setColumnLengths(cd, environment, parentSubsetName);
		oldConcatKey.append(retValue.toString());

		cd = columndescriptors.get(4);
		retValue = setColumnLengths(cd, environment, ptrTable);
		oldConcatKey.append(retValue.toString());

		cd = columndescriptors.get(5);
		retValue = setColumnLengths(cd, environment, value);
		oldConcatKey.append(retValue.toString());

		cd = columndescriptors.get(6);
		retValue = setColumnLengths(cd, environment, ptrVar);
		oldConcatKey.append(retValue.toString());

		return oldConcatKey;
	}

	protected IndexWIPRow getIndexRowFromWIP(String oldConcatKey,
	        boolean orphanCheck) throws Exception{

		WIPTableFilter wipFilter = new WIPTableFilter();

		wipFilter.setEnvironment(environment);
		wipFilter.setCompanyCode(companyCode);
		wipFilter.setProductPrefix(productPrefix);
		if (orphanCheck) {
			wipFilter.setParentTableId("");
			wipFilter.setParentTableSubset("");
		} else {
			wipFilter.setParentTableId(parentTable);
			wipFilter.setParentTableSubset(parentSubset);
		}

		wipFilter.setOldConcatKey(oldConcatKey);
		Vector<String> tableIds = new Vector<String>();

		tableIds.addElement(Constants.SUBSET_TABLE_ID);
		wipFilter.setTableIds(tableIds);
		IndexWIPRow indexRow = null;

	
			WIPRows wipRows = new WIPRows(wipFilter, null, false);
			if (wipRows.size() != 0)
				indexRow = (IndexWIPRow) wipRows.get(0);
	
		return indexRow;
	}

	protected boolean isOrphan(String childTableId, String childTableSubset)
	        throws Exception {

		StringBuffer sql = new StringBuffer();
		String sqlStr = null;
		Statement stmt = null;
		ResultSet rs = null;
		boolean isOrphan = false;

		try {
			sql.append("SELECT " + " count(*) " + " FROM ");
			sql.append(" SESSION.MERGEDXA ");
			sql.append(" WHERE ");
			sql.append("LENGTH(LTRIM(RTRIM(primary_table_id))) = 0 and ");
			sql.append("LENGTH(LTRIM(RTRIM(primary_ptr_subset))) = 0 and ");
			sql.append("LTRIM(RTRIM(secondary_table_id)) ='"
			        + childTableId.trim() + "' and ");
			sql.append("LTRIM(RTRIM(secndry_ptr_subset)) = '"
			        + childTableSubset.trim() + "'");
			sqlStr = sql.toString();

			stmt = localConnection.createStatement();
			rs = stmt.executeQuery(sqlStr);
			int count = 0;
			if (rs.next())
				count = rs.getInt(1);
			if (count == 1)
				isOrphan = true;

	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		return isOrphan;
	}
}
