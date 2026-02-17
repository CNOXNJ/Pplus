/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io.pointermaintenance;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import java.util.Vector;

import java.sql.Connection;


import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.ColumnDescriptor;
import com.csc.fsg.life.pw.web.io.CommonWIPRow;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.io.TableRowCounter;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;

/* Modifications: T0091, T0093 , V-E871*/

/**
 * This class evaluates table rows as they are being saved to the WIP Creation
 * date: (11/06/2001 11:40:12 AM)
 * 
 * @author: Fiona D'Souza
 */

public class PointerAssistant {

	private static HashMap<String, HashMap<ColumnDescriptor, String>> pointerColumns; // contains the table id and the


	/**
	 * This method iterates over all the columns of the table to builds map of
	 * ptr cols The pointer column name is the key, while a pipe separated
	 * string of table id and variation pointed to, form the value.
	 */

	// T0093 - call version taking env, pp, and table
	public static HashMap<ColumnDescriptor, String> getPointerColumns(CommonWIPRow commonRow)
	        throws Exception {
		return getPointerColumns(commonRow.getEnvironment(), commonRow.getProductPrefix(),
				commonRow.getTableId());
	}
	
	/**
	 * This method iterates over all the columns of the table to builds map of
	 * ptr cols The pointer column name is the key, while a pipe separated
	 * string of table id and variation pointed to, form the value.
	 */

	// T0093 - create version taking env, pp, and table
	public static HashMap<ColumnDescriptor, String> getPointerColumns(String envId, 
			String productPrefix, String tableId)
	        throws Exception {

		// DataNameReader dataNameReader = null;
		HashMap<ColumnDescriptor, String> pointers = null;

		if (pointerColumns == null) {
			pointerColumns = new HashMap<String, HashMap<ColumnDescriptor, String>>();
		}
		if (pointerColumns.containsKey(tableId)) {
			pointers = pointerColumns.get(tableId);
		} else {
			pointers = new HashMap<ColumnDescriptor, String>();
		
			TableDescriptor tableDesc =  EnvironmentManager.getInstance()
			.getEnvironment(envId).getTableDescMgr().getTableDescriptor(tableId);
			Vector<ColumnDescriptor> columnDescriptors = tableDesc.getColumnDescriptors();

			
				// dataNameReader = new DataNameReader();
				for (int i = 0; i < columnDescriptors.size(); i++) {
					ColumnDescriptor colDesc = columnDescriptors
					        .elementAt(i);

					// ignore key columns
					if (!(colDesc.isKey())) {

						// String[] tableIds =
						// dataNameReader.getTableId(commonRow.getDdlName(),
						// columnName, commonRow.getProductPrefix());
						// String[] tableIds =
						// colDesc.getMetaData().getTableIds();
						String[] tableIds = colDesc.getMetaData()
						        .getTableIdNVariation(productPrefix);

						String tblId = tableIds[0];
						String variation = tableIds[1];

						// pointer column
						if (!(tblId.equals(Constants.NOKEY))) {
							String pointedAt = tblId.trim() + Constants.SPIPE
							        + variation;

							pointers.put(colDesc, pointedAt);
						}
					}
				}
				pointerColumns.put(tableId, pointers);

		}
		return pointers;
	}

	/**
	 * This method parses the changedColumns string and returns the columns
	 * which have been changed
	 */

	public static final ArrayList<ColumnDescriptor> getChangedColumns(String envId,String changedColumns,
	        String tableId, String operation) {

		boolean isWIPUpdate =  changedColumns.indexOf("0")!=-1;
		
		TableDescriptor tableDesc = EnvironmentManager.getInstance()
							.getEnvironment(envId).getTableDescMgr().getTableDescriptor(tableId);
		Vector<ColumnDescriptor> columnDescriptors = tableDesc.getColumnDescriptors();

		ArrayList<ColumnDescriptor> columns = new ArrayList<ColumnDescriptor>();

		// if operation is delete or insert then all columns have changed
		if (operation.equals(Constants.UPDATE_OPERATION) || isWIPUpdate) {
			int index = 0;
			int temp = 0;

			for (int count = 0; (count < changedColumns.length())
			        && (index != -1); count++) {
				index = changedColumns.indexOf("1", temp);
				temp = index + 1;
				if (index != -1) {
					ColumnDescriptor colDesc = columnDescriptors
					        .elementAt(index);
					columns.add(colDesc);
				}
			}
		} else {
			for (int i = 0; i < columnDescriptors.size(); i++) {
				ColumnDescriptor colDesc = columnDescriptors
				        .elementAt(i);
				columns.add(colDesc);
			}
		}
		return columns;
	}

	// T0093 - rename method.  It groups by tableId, not subset
	public static Hashtable<String, ArrayList<ColumnDescriptor>> groupColsBySecTableId(HashMap<ColumnDescriptor, String> ptrColumns) {
		Hashtable<String, ArrayList<ColumnDescriptor>> groupedCols = new Hashtable<String, ArrayList<ColumnDescriptor>>();
		Set<ColumnDescriptor> keys = ptrColumns.keySet();
		Iterator<ColumnDescriptor> iter = keys.iterator();
		while (iter.hasNext()) {
			ColumnDescriptor colDesc = iter.next();
			String ptrValue = ptrColumns.get(colDesc);

			String secTableId = ptrValue.substring(0, ptrValue.indexOf("|"));
			if (groupedCols.get(secTableId.trim()) != null) {
				ArrayList<ColumnDescriptor> colGroup = groupedCols.get(secTableId.trim());
				colGroup.add(colDesc);
			} else {
				ArrayList<ColumnDescriptor> colGroup = new ArrayList<ColumnDescriptor>();
				colGroup.add(colDesc);
				groupedCols.put(secTableId, colGroup);
			}
		}
		return groupedCols;
	}

	public static boolean isSubsetFictitious(String companyCode,
	        String envId, String productPrefix, String tableId,
	        String subsetName, Connection wipConn) throws Exception {
	
		// V1 SPR 78 - look for subset in WIP
		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement(tableId);
		wtf.setTableIds(tableIds);
		wtf.setSubsetName(subsetName);
		wtf.setCompanyCode(companyCode);
		wtf.setEnvironment(envId);
		WIPRows wipRows = new WIPRows(wipConn, wtf, null, false);
		if ( wipRows.size() > 0 )
			return false;

		TableRowCounter trc = new TableRowCounter(EnvironmentManager.getInstance().getEnvironment(envId));
		// TT wma SPR 6579 - use trc.subsetExists
		return !trc.subsetExists(wipConn,tableId, companyCode, productPrefix, subsetName, null);
	}

	
	public static List getOrphanIndexWIPRows(Connection conn, String envId, String company,
			String productPrefix, String tableId, String subset) throws Exception {

		WIPTableFilter wipFilter = new WIPTableFilter();
		wipFilter.setEnvironment(envId);
		wipFilter.setCompanyCode(company);
		if (productPrefix != null)
			wipFilter.setProductPrefix(productPrefix.toUpperCase());
		
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement(Constants.SUBSET_TABLE_ID);
		wipFilter.setTableIds(tableIds);
		
		wipFilter.setParentTableId("");
		wipFilter.setParentTableSubset("");
		wipFilter.setChildTableId(tableId);
		wipFilter.setChildTableSubset(subset);
		//wipFilter.setChildTableVar(var);

		WIPRows wipRows = null;
		if ( conn != null )
			wipRows = new WIPRows(conn, wipFilter, null, false);
		else
			wipRows = new WIPRows(wipFilter, null, false);
		return wipRows;
	}
}
