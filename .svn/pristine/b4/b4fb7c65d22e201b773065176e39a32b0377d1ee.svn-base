package com.csc.fsg.life.pw.web.io.pointermaintenance;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.exceptions.WrapperException;

import com.csc.fsg.life.pw.common.rules.*;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.io.*;

/* Modifications: T0093, T0094 */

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
 * This class is the preprocessor which gathers the (possible)
 * relationships.
 */
public class CommonWIPPreProcessor extends PPMPreProcessor {
	private CommonWIPRow changedCommonRow;
	private Set<String> associatedSubsets;
	private Set<String> disassociatedSubsets;

	public CommonWIPPreProcessor(CommonWIPRow changedCommonRow, Set<String> associatedSubsets,
			Set<String> disassociatedSubsets, Connection wipConn) {
		super(wipConn);
		this.changedCommonRow = changedCommonRow;
		this.associatedSubsets = associatedSubsets;
		this.disassociatedSubsets = disassociatedSubsets;
		init();
	}

	private void init() {
		this.environment = changedCommonRow.getEnvironment();
		this.companyCode = changedCommonRow.getCompanyCode();
		this.productPrefix = changedCommonRow.getProductPrefix();
		this.projectName = changedCommonRow.getProjectName();
		this.changeUserId = changedCommonRow.getChangeUserId();
		this.parentTable = changedCommonRow.getTableId();
		this.parentSubset = changedCommonRow.getSubsetName();
	}

	public void process() throws Exception {
		if (changedCommonRow == null)
			return;
		boolean isCommonTable = SpecialHandling.getInstance().isCommonTable(changedCommonRow.getDdlName());
		// if Common table, take no action and return control
		if (isCommonTable)
			return;

		HashMap<ColumnDescriptor, String> pointerCols = PointerAssistant.getPointerColumns(changedCommonRow);
		if (pointerCols.isEmpty())
			return;

		Hashtable<String, ArrayList<ColumnDescriptor>> groupedPointers =
			PointerAssistant.groupColsBySecTableId(pointerCols);
		
		try {
			String targetOperation = changedCommonRow.getOperation();
			int attrMask = changedCommonRow.getWipActionAttrMask();
			if ((attrMask & Constants.TABLE_ATTR_DELETE) != 0)
				targetOperation = Constants.DELETE_OPERATION;

			String changedColumns = changedCommonRow.getChangedColumns();
			
			if (targetOperation.equals(Constants.DELETE_OPERATION)) {
				String newData = UtilMethods.getDataWithDelims(changedCommonRow);
				IOTokenizer st = new IOTokenizer(newData, Constants.STAB);
				ArrayList<String> originalData = new ArrayList<String>();

				int colnum = 0;
				while (st.hasMoreTokens() && (colnum < changedColumns.length())) {
					String token = st.nextToken();
					if ( changedColumns.charAt(colnum) == '1' )
						originalData.add(token);
					colnum++;
				}
				changedCommonRow.setOriginalData(originalData);
			}

			ArrayList<ColumnDescriptor> chgdColumns = PointerAssistant.getChangedColumns(changedCommonRow
	                .getEnvironment(),changedColumns,
			        changedCommonRow.getTableId(), changedCommonRow
			                .getOperation());

			Enumeration<String> childPointers = groupedPointers.keys();
			while (childPointers.hasMoreElements()) {
				String childTableId = childPointers.nextElement();
				ArrayList<ColumnDescriptor> clGroup = groupedPointers.get(childTableId);

				for ( ColumnDescriptor ptrCol : clGroup ) {
					if (chgdColumns.contains(ptrCol)) {
						int changedColIndex = chgdColumns.indexOf(ptrCol);
						String oldValue = "N/A";
						if ( changedCommonRow.getOriginalData() != null ) 
							oldValue = (changedCommonRow.getOriginalData().get(changedColIndex));

						RowManager rowManager = new RowManager(changedCommonRow
						        .getEnvironment());
						Row row = rowManager.getBlankRow(changedCommonRow
						        .getTableId());
						row.setColumns(changedCommonRow.getKeyAndDataConcatenated(true),
						                Constants.STAB);
						Object obj = ptrCol.getValue(row);
						String newValue = obj.toString();

						String pointer = pointerCols.get(ptrCol);

						if ( targetOperation.equals("INSERT") ) {
							if ( !isNA(newValue) ) {
								String key = buildKeyForSet(pointer, newValue);
								associatedSubsets.add(key);
							}
						} else if ( targetOperation.equals("DELETE") ) {
							if ( !isNA(newValue) ) {
								String key = buildKeyForSet(pointer, newValue);
								disassociatedSubsets.add(key);
							}
						} else if ( targetOperation.equals("UPDATE") ) {
							if ( !isNA(newValue) ) {
								String key = buildKeyForSet(pointer, newValue);
								associatedSubsets.add(key);
							}
							if ( !isNA(oldValue) ) {
								String key = buildKeyForSet(pointer, oldValue);
								disassociatedSubsets.add(key);
							}
						}
					}
				}
			}
			save();
		} finally {
			try {
				cleanUp();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	private String buildKeyForSet(String pointer, String value)
	{
		String[] tokens = pointer.split("\\|");
		return environment + Constants.SPIPE
			+ companyCode + Constants.SPIPE
			+ productPrefix + Constants.SPIPE
			+ parentTable + Constants.SPIPE + parentSubset.trim() + Constants.SPIPE
			+ tokens[0] + Constants.SPIPE + tokens[1] + Constants.SPIPE
			+ value.trim();
	}
	
	protected void save() throws Exception {
		try {
			super.save();
		} catch (Exception e) {
			throw WrapperException.wrap(new Exception("PPM Failed:" + e.getMessage()));
		}
	}

	private boolean isNA(String ptrVal) {
		return (ptrVal == null) || (ptrVal.trim().length() == 0)
			|| ptrVal.trim().equalsIgnoreCase("N/A");
	}
}
