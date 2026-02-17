package com.csc.fsg.life.pw.web.io.pointermaintenance;

import java.sql.*;
import java.util.*;



import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.actions.tree.IndexMergeAssistent;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.environment.*;

/* Modifications: T0093, T0094, V-E868 */

/**
 * New Common WIP PPM philosophy is to gather relationships
 * during preprocessor and handle relationship PPM using a
 * postprocessor once all rows are saved.
 * 
 * If an error occurs, all changes are rolled back.
 * 
 * (As opposed to the old philosophy which did PPM one row at
 * a time in the preprocessor and only rolled back errored rows.)
 * 
 * This class is the postprocessor which does the actual PPM.
 */
public class CommonWIPPostProcessor {
	private Connection wipConn = null;
	private String project = null;
	private String user = null;
	protected IndexMergeAssistent ima = null;
	
	public CommonWIPPostProcessor(Connection wipConn, String project, String user) {
		this.wipConn = wipConn;
		this.project = project;
		this.user = user;
	}
	
	public void handleRelationships(Set<String> associatedSubsets,
			Set<String> disassociatedSubsets) throws Exception {
		handleDisassociations(disassociatedSubsets);
		handleAssociations(associatedSubsets);
	}
	
	public void handleAssociations(Set<String> associatedSubsets) throws Exception {
	
		WIPRows wipRows = new WIPRows();
		for ( String s : associatedSubsets ) {
			String[] tokens = s.split("\\|");
			String envId = tokens[0];
			String companyCode = tokens[1];
			String productPrefix = tokens[2];
			String parentTable = tokens[3];
			String parentSubset = tokens[4];
			String childTable = tokens[5];
			String childVar = tokens[6];
			String childSubset = tokens[7];
			
			IndexWIPAssistant iwa = new IndexWIPAssistant(envId, companyCode, productPrefix,
					project, user, wipConn);

			WIPRows tempRows = iwa.createRelationship(parentTable, parentSubset,
					childTable, childSubset, childVar);
			wipRows.addAll(tempRows);
			tempRows = iwa.deleteOrphan(childTable, childSubset);
			wipRows.addAll(tempRows);
		}
		if ( wipRows.size() > 0 )
			wipRows.saveToWIPAsBatch(wipConn);
	
	}
	
	public void handleDisassociations(Set<String> disassociatedSubsets) throws Exception {
		
			WIPRows wipRows = new WIPRows();
			for ( String s : disassociatedSubsets ) {
				String[] tokens = s.split("\\|");
				String envId = tokens[0];
				String companyCode = tokens[1];
				String productPrefix = tokens[2];
				String parentTable = tokens[3];
				String parentSubset = tokens[4];
				String childTable = tokens[5];
				String childVar = tokens[6];
				String childSubset = tokens[7];
				
				HashMap<ColumnDescriptor, String> pointerCols = 
					PointerAssistant.getPointerColumns(envId, productPrefix, parentTable);
				if (pointerCols.isEmpty())
					continue;

				Hashtable<String, ArrayList<ColumnDescriptor>> groupedPointers =
					PointerAssistant.groupColsBySecTableId(pointerCols);

				ArrayList<ColumnDescriptor> clGroup = groupedPointers.get(childTable);

				Collection<Object> mergedRows = getMergedRows(envId, companyCode, parentTable, parentSubset);
				
				int referenceCount = countRows(envId, productPrefix, parentTable,
						childSubset, childVar, clGroup, mergedRows);
				if ( referenceCount == 0 ) {
					// V-E868 - do shared check before delete relationship
					Environment env = EnvironmentManager.getInstance().getEnvironment(envId.trim());
					WhereUsedAssistent wua = new WhereUsedAssistent(env);
					PlanCriteriaTO plan = new PlanCriteriaTO();
					plan.setEnvironment(envId);
					plan.setCompanyCode(companyCode);
					plan.setProductPrefix(productPrefix);
					plan.setTablePtrId(childTable);
					plan.setTablePtrSubset(childSubset);
					plan.setViewChanges(true);
					boolean subsetShared = wua.isSharedSubset(wipConn, plan);

					IndexWIPAssistant iwa = new IndexWIPAssistant(envId, companyCode, productPrefix,
							project, user, wipConn);	
					WIPRows tempRows = iwa.deleteRelationship(parentTable, parentSubset,
							childTable, childSubset, childVar);
					wipRows.addAll(tempRows);
					
					if ( !subsetShared ) {
						tempRows = iwa.createOrphan(childTable, childSubset);
						wipRows.addAll(tempRows);
					}
				}
			}
			if ( wipRows.size() > 0 )
				wipRows.saveToWIPAsBatch(wipConn);
		
	}

	private Collection getMergedRows(String envId, String companyCode,
			String parentTable, String parentSubset) throws Exception {
	
			WIPTableFilter wtf = new WIPTableFilter();
			Vector<String> tableIds = new Vector<String>();

			tableIds.addElement(parentTable);
			wtf.setTableIds(tableIds);
			wtf.setSubsetName(parentSubset);
			wtf.setCompanyCode(companyCode);
			wtf.setEnvironment(envId);
			MergedDataAssistent mda = new MergedDataAssistent();
			return mda.getAllMergedRows(wipConn, wtf);
	
	}

	private int countRows( String envId, String productPrefix, String parentTableId,
			String childSubset, String childVar, ArrayList<ColumnDescriptor> clGroup,
	        Collection<Object> mergedRows) throws Exception {
		Row row = null;
		int returnCount = 0;
		for ( Object obj : mergedRows ) {
			if (obj instanceof Row) {
				row = (Row) obj;
			} else if (obj instanceof CommonWIPRow) {

				CommonWIPRow crow = (CommonWIPRow) obj;
				if (crow.getOperation().equals("DELETE"))
					continue;

				row = (new RowManager(envId)).getBlankRow(parentTableId);
				row.setColumns(crow.getKeyAndDataConcatenated(true));
			}
			boolean productPrefixMatched = true;

			if (!row.getProductPrefix().trim().equals("BASECLASSNULLDATA")) {
				if (row.getProductPrefix().trim().equals(productPrefix.trim())) {
					productPrefixMatched = true;
				} else {
					productPrefixMatched = false;
				}
			}
			if (!productPrefixMatched)
				continue;

			for ( ColumnDescriptor currentCol : clGroup ) {
				Object value = currentCol.getValue(row);
				// SPR 6646 - consider variation
				String var = currentCol.getMetaData().getTableZeroVariation(productPrefix);
				// SPR 6648 - handle null variation
				if ( var == null )
					var = " ";
				if (childSubset.trim().equalsIgnoreCase(value.toString().trim())
						&& childVar.trim().equalsIgnoreCase(var.trim())) {
					returnCount++;
				}
			}
		}

		return returnCount;
	}
}