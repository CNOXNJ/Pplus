/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import javax.swing.event.TableModelEvent;
import javax.swing.table.AbstractTableModel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.mdi.EntireTableFilter;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.BooleanChangeSupport;
import com.csc.fsg.life.pw.client.util.CscDialog;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.common.rules.BaseRule;
import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: CCCV-D993, T0103, T0091, ENH961, ENH946, WMABASEIXI-3501 */
// ENH946 - remove UL-specific fund handling

/**
 * Class CscTableModel
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CscTableModel extends AbstractTableModel implements IDataAccess {

	protected static SpecialHandling _sh = SpecialHandling.getInstance();

	protected int _columns;

	protected int _row;

	protected CscTable _table;

	private String _name;

	protected char _delim;

	private static Log _log = PWClientLogManager.getLog();

	protected BooleanChangeSupport _bcs;

	protected ArrayList<Row> _rows = new ArrayList<Row>(8192);

	protected CscColumn _cols[];

	protected TreeSet<Integer> _rowsToBeRemoved;

	protected boolean sharedSubset = false;

	// boolean isWildCardError = false;

	/**
	 * Method sqlTypeAsString
	 * 
	 * @param type
	 * @return
	 */

	public static String sqlTypeAsString(int type) {

		String s = null;

		switch (type) {

			case java.sql.Types.ARRAY:
				s = "ARRAY";
				break;
			case java.sql.Types.BIGINT:
				s = "BIGINT";
				break;
			case java.sql.Types.BINARY:
				s = "BINARY";
				break;
			case java.sql.Types.BIT:
				s = "BIT";
				break;
			case java.sql.Types.BLOB:
				s = "BLOB";
				break;
			case java.sql.Types.CHAR:
				s = "CHAR";
				break;
			case java.sql.Types.CLOB:
				s = "CLOB";
				break;
			case java.sql.Types.DATE:
				s = "DATE";
				break;
			case java.sql.Types.DECIMAL:
				s = "DECIMAL";
				break;
			case java.sql.Types.DISTINCT:
				s = "DISTINCT";
				break;
			case java.sql.Types.DOUBLE:
				s = "DOUBLE";
				break;
			case java.sql.Types.FLOAT:
				s = "FLOAT";
				break;
			case java.sql.Types.INTEGER:
				s = "INTEGER";
				break;
			case java.sql.Types.JAVA_OBJECT:
				s = "JAVA_OBJECT";
				break;
			case java.sql.Types.LONGVARBINARY:
				s = "LONGVARBINARY";
				break;
			case java.sql.Types.LONGVARCHAR:
				s = "LONGVARCHAR";
				break;
			case java.sql.Types.NULL:
				s = "NULL";
				break;
			case java.sql.Types.NUMERIC:
				s = "NUMERIC";
				break;
			case java.sql.Types.OTHER:
				s = "OTHER";
				break;
			case java.sql.Types.REAL:
				s = "REAL";
				break;
			case java.sql.Types.REF:
				s = "REF";
				break;
			case java.sql.Types.SMALLINT:
				s = "SMALLINT";
				break;
			case java.sql.Types.STRUCT:
				s = "STRUCT";
				break;
			case java.sql.Types.TIME:
				s = "TIME";
				break;
			case java.sql.Types.TIMESTAMP:
				s = "TIMESTAMP";
				break;
			case java.sql.Types.TINYINT:
				s = "TINYINT";
				break;
			case java.sql.Types.VARBINARY:
				s = "VARBINARY";
				break;
			case java.sql.Types.VARCHAR:
				s = "VARCHAR";
				break;
		}

		return s;
	}

	/**
	 * Constructor CscTableModel
	 * 
	 * @param table
	 * @param cols
	 * @param br
	 * @param delim
	 * @param bcs
	 * @throws Exception
	 */

	public CscTableModel(CscTable table, CscColumn cols[], BufferedReader br,
			char delim, BooleanChangeSupport bcs) throws Exception {

		super();
		_table = table;
		_bcs = bcs;
		_cols = cols;
		_columns = cols.length;
		_delim = delim;
		init(br);
		if (markAVErrors())
			showAVWaring();
		performValueEdits();
	}

	private void showAVWaring() {
		StringBuffer errorString = new StringBuffer(
				"Some data in the business rule is not allowable. Please correct \n" +
				"the business rule data or update the allowable values before \n" +
				"saving the changes.\n\n" +
				"NOTE: An error icon is displayed on the errored row and next to \n" +
				"each errored field value.");
		CscModalDialog.showInfo(errorString.toString(), "Allowable Values Error");
	}

	private boolean markAVErrors() {
		boolean hasError = false;
		if (_rows != null && _rows.isEmpty())
			return hasError;

		int noOfCols = _rows.get(0).getColumnCount();
		for (int rowCount = 0; rowCount < _rows.size(); rowCount++) {
			for (int colCount = 0; colCount < noOfCols; colCount++) {
				Row row = _rows.get(rowCount);
				IError col = (IError) row.getColumn(colCount);
				if (col.hasError()) {
					hasError = true;
					_rows.get(rowCount).setHasAVError(hasError);
				}
			}
		}
		return hasError;
	}

	/**
	 * Constructor CscTableModel.
	 */
	public CscTableModel() {
		super();
	}

	/**
	 * Method cleanup
	 */

	public void cleanup() {

		_rows.clear();
		_rows = null;
		_table = null;
		_bcs = null;

		for (int i = 0; i < _cols.length; i++) {
			_cols[i] = null;
		}
	}

	/**
	 * Method getRow
	 * 
	 * @param i
	 * @return
	 */

	public Row getRow(int i) {
		return _rows.get(i);
	}

	/**
	 * Method getColumnCount
	 * 
	 * @return
	 */

	public int getColumnCount() {
		return _columns;
	}

	/**
	 * Method getColumnName
	 * 
	 * @param i
	 * @return
	 */

	public String getColumnName(int i) {
		if (_table.useDBColNames())
			return _cols[i].getName();
		return _cols[i].getDisplayName();
	}

	/**
	 * Method getDBColumnName
	 * 
	 * @param i
	 * @return
	 */

	public String getDBColumnName(int i) {
		return _cols[i].getName();
	}

	/**
	 * Method getColumnClassName
	 * 
	 * @param i
	 * @return
	 */

	public Class getColumnClassName(int i) {
		return _cols[i].getclass();
	}

	/**
	 * Method getRowCount
	 * 
	 * @return
	 */

	public int getRowCount() {
		if (_rows == null) {
			return 0;
		} else {
			return _rows.size();
		}
	}

	/**
	 * Method getValueAt
	 * 
	 * @param row
	 * @param col
	 * @return
	 */

	public Object getValueAt(int row, int col) {
		Object obj = _rows.get(row).getColumn(col);
		if (_log.isDebugEnabled()) {
			_log.debug("getValueAt (" + row + "," + col
					+ ") returning object of type " + obj.getClass().getName()
					+ "(" + obj + ")");
		}
		return obj;
	}

	/**
	 * Method setValueAt
	 * 
	 * @param value
	 * @param row
	 * @param col
	 */

	public void setValueAt(Object value, int row, int col) {

		if (_log.isDebugEnabled()) {
			_log.debug("setValueAt (" + row + "," + col
					+ ") got object of type " + value.getClass().getName()
					+ "(" + value + ")");
			_log.debug("columns: " + getColumnCount());
			_log.debug("rows: " + getRowCount());
		}

		boolean updated = _rows.get(row).setColumn(col, value);

		if (updated) {
			fireTableCellUpdated(row, col);
		}
	}

	/**
	 * Method isCellEditable
	 * 
	 * @param row
	 * @param col
	 * @return
	 */

	public boolean isCellEditable(int row, int col) {

		Row r = _rows.get(row);

		if (r.isDeleted() || r.isExcluded()) {
			return false;
		}

		return true;
	}

	/**
	 * Method deleteRow
	 * 
	 * @param i
	 */

	public void deleteRow(int i) {

		boolean isPromotion = _table._itable.getFilterType().equals(
				EnvironmentFrame.PROMOTION);
		boolean isApplyChanges = _table._itable.getFilterType().equals(
				EnvironmentFrame.APPLY_CHANGES);

		if (isPromotion || isApplyChanges) {
			_rows.remove(i);
			fireTableRowsUpdated(i, i);
			_table._itable.getEnvFrame().enableSaveButton(false);
		}
	}

	/**
	 * Method markRowDeleted
	 * 
	 * @param i
	 */

	public void markRowDeleted(int i) {

		_rows.get(i).markDeleted();
		fireTableRowsUpdated(i, i);
	}

	/**
	 * Method markRowExcluded
	 * 
	 * @param i
	 */

	public void markRowExcluded(int i) {

		_rows.get(i).markExcluded();
		fireTableRowsUpdated(i, i);
	}

	/**
	 * Method addRow
	 * 
	 * @param row
	 */

	public void addRow(Row row) {

		row.markInserted();
		_rows.add(row);

		fireTableChanged(new TableModelEvent(this, getRowCount() - 1,
				getRowCount() - 1, TableModelEvent.ALL_COLUMNS,
				TableModelEvent.INSERT));
	}

	/**
	 * Method insertRow
	 * 
	 * @param i
	 * @param row
	 */

	public void insertRow(int i, Row row) {

		row.markInserted();
		_rows.add(i, row);

		fireTableChanged(new TableModelEvent(this, i, i,
				TableModelEvent.ALL_COLUMNS, TableModelEvent.INSERT));
	}


	/**
	 * Method save
	 * 
	 * @return
	 */

	public boolean save(boolean warnOnAllocChanges) {

		int errors = 0;
		boolean bRC = false;
		HttpComm httpComm = null;
		String oldConcatKey;
		String oldData;
		String table = _table.getName();
		boolean isEntireTable = _table._itable.getFilterType().equals(
				EntireTableFilter.FILTER_TYPE);
		boolean isPromotion = _table._itable.getFilterType().equals(
				EnvironmentFrame.PROMOTION);
		boolean isApplyChanges = _table._itable.getFilterType().equals(
				EnvironmentFrame.APPLY_CHANGES);
		CscTreeNode node = _table.getTree().getSelectedNode();

		try {

			boolean isChangesOnly = _table._itable.getViewMode().trim()
					.equalsIgnoreCase("only");

			if (!isEntireTable) {

				/**
				 * 04/23/2004 -Sridhar-Permit Cross Table edits to be voilated
				 * on open..Checked while saving data.
				 */
				try {
					validateDataConstraints();
				} catch (DataException e) {
					CscModalDialog.showError(e.getMessage(), "Allowble Values Constraints");
					return false;
				}
				/** End* */

				clearCrossTableEditErrors(table);

				if (hasRequiredFields()
						&& ((errors = requiredFieldErrors()) != 0)) {
					fireTableDataChanged();
					CscModalDialog.showError("Required field value missing in " + errors + " field(s) for " +
									_table.getName()+ " table.", "Required Fields Error");
					return false;
				}

				if (hasCrossEdits() && ((errors = crossEditErrors()) != 0)) {
					fireTableDataChanged();
					CscModalDialog.showError("Cross edits failed for " + errors
									+ " field(s) in table " + _table.getName(),
							"Cross Edits Failed");
					return false;
				}

				if (_sh.hasCrossTableEdits(table)
						&& ((errors = crossTableEditErrors(table)) != 0)) {
					fireTableDataChanged();
					CscModalDialog.showError("Cross table edits failed for " + errors
									+ " field(s) in table " + _table.getName(),
							"Cross Edits Failed");
					return false;
				}

				int numOfRowsDeleted = 0;

				// SPR 2215
				if (!isChangesOnly) {

					if (node.isTableSubset()) {
						for (int count = 0; count < _rows.size(); count++) {
							Row row = _rows.get(count);

							if (row.isDirty() && row.isDeleted()) {
								numOfRowsDeleted++;
							}
						}
						if (numOfRowsDeleted == _rows.size()) {
							fireTableDataChanged();
							CscModalDialog.showError("This table subset may not be deleted until it is no longer referenced by any Plan",
											"Subset Deletion");
							return false;
						}
					}
				}
			}

			if(_table.getName().equals("T051X1")|| _table.getName().equals("TW69X1")){
				String title = "Automatic Rows Generation - "+_table.getName();
				CscModalDialog.showInfo("The rows in this business rule must be saved as a complete subset.\n"
											+"To assist you in this, changed rows for all unchanged rows will be automatically created for you when you save.\n" +
											"The values in these generated rows might change according to the values entered in changed rows."
											+"",title);
			}
			_table.getStatusBar().setText("Saving data...");

			httpComm = _table._itable.getHttpComm();
			StringBuffer sb = new StringBuffer(8192);

			// add action name
			sb.append(Actions.SaveToWipAction).append(Constants.EOL);
			// create table descriptor

			int attributes = 0;

			if (isPromotion || isApplyChanges) {
				attributes |= Constants.TABLE_ATTR_PROMOTION;
			}

			if (SpecialHandling.getInstance().isPlanRelatedSubsetTable(table)) {
				attributes |= Constants.TABLE_ATTR_DO_POINTER_MAINTENANCE;
			}

			if (sharedSubset || node.isShared()) {
				attributes |= Constants.TABLE_ATTR_SHARED;
			}

			sb.append(attributes);
			sb.append(Constants.HTAB);
			sb.append(_columns);
			sb.append(Constants.HTAB);
			sb.append(_table.getName());
			sb.append(Constants.HTAB);
			sb.append(_table.getId());
			sb.append(Constants.EOL);

			// create wip descriptor

			if (isPromotion) {
				sb.append(_table._itable.getPromotionTarget());
			} else {
				sb.append(_table._itable.getSchema());
			}

			sb.append(Constants.HTAB);
			sb.append(_table._companyCode);
			sb.append(Constants.HTAB);

			if (_table._subset != null) {
				sb.append(_table._subset);
			}

			sb.append(Constants.HTAB);

			if ((isPromotion || isApplyChanges) && (!isChangesOnly)) {
				sb.append(_table._promotionProject);
			} else {
				sb.append(_table._itable.getProject());
			}

			sb.append(Constants.HTAB);
			sb.append(_table._itable.getApplet().getUserId());

			sb.append(Constants.EOL);

			StringBuffer duplicates = new StringBuffer();

			// com.csc.fsg.life.common.util.Timer t = new
			// com.csc.fsg.life.common.util.Timer();
			if (hasDuplicates(duplicates)) {
				CscDialog dialogBox = new CscDialog(
						"Save failed (Duplicate Records)", _table._itable
								.getApplet());

				dialogBox.addInformation(duplicates.toString());
				dialogBox.show();
				return false;
			}
			// t.display();

			int validRowCount = 0;
			boolean isAllocRulesUpdated = false;
			

			for (int i = 0; i < _rows.size(); i++) {
				Row row = _rows.get(i);

				if (row.isDirty()) {
					if (row.isUpdated()
							&& row.toString().equals(row.getInitialValues())
							&& !row.isImportedRow()) {

						_log.debug("Row Operations..update = "
								+ row.isUpdated() + " Deleted "
								+ row.isDeleted() + " Inserted "
								+ row.isInserted());

						if (!row.isDeleted())
							continue;
						else
							row.clearDirtyBits();

						_log.debug("Row Operations..update = "
								+ row.isUpdated() + " Deleted "
								+ row.isDeleted() + " Inserted "
								+ row.isInserted());

					}
					if (row.fromWip() && row.isDeleted()) {

						if (table != null) {
							SpecialHandling specialH = SpecialHandling
									.getInstance();
							if (!specialH.isCommonTable(table)) {
								String naString = Constants.HTAB + "N/A"
										+ Constants.HTAB;
								if (row.toString().indexOf(naString) != -1) {
									CscModalDialog.showError(deleteNAErrorMessage(), "Operation not allowed");
									return false;
								}
							}
						}
					}

					validRowCount++;

					int viewAttrib = 0;
					if (!(isEntireTable || isChangesOnly || isPromotion || isApplyChanges)) {
						// Business rule search
						viewAttrib = Constants.TABLE_ATTR_BUS_RULE_VIEW;
					}
					boolean updated = row.isUpdated() && !row.isDeleted();
					isAllocRulesUpdated = (_table.getName().equals("TW64X") || _table.getName().equals("TW66X"))
										&& (!row.isInserted()) &&	(!row.fromWip()) &&	(row.isUpdated())	;
					if (updated && row.fromWip()) {
						attributes = Constants.TABLE_ATTR_DELETE
								| Constants.TABLE_ATTR_HAS_AUDIT_INFO;
						attributes |= viewAttrib;

						sb.append(attributes);
						sb.append(Constants.HTAB);
						sb.append(row.getExistingTargetOperation());
						sb.append(Constants.HTAB);
						sb.append(i);
						sb.append(Constants.HTAB);

						if (isPromotion || isApplyChanges) {
							sb.append(_table._productPrefix);
						} else {
							sb.append(getProductPrefix(row));
						}

						sb.append(Constants.HTAB);

						sb.append(row.getInitialValues());
						sb.append(Constants.HTAB);
						sb.append(row.getChangesMask(false));

						if ((oldConcatKey = row.getOldConcatKey()) != null) {
							sb.append(Constants.HTAB);
							sb.append(oldConcatKey);
						}

						if ((oldData = row.getOldData()) != null) {
							sb.append(Constants.HTAB);
							sb.append(oldData);
						}

						sb.append(Constants.EOL);

						attributes = Constants.TABLE_ATTR_INSERT
								| Constants.TABLE_ATTR_HAS_AUDIT_INFO;

						if (row.isTargetOpUpdate()) {
							attributes |= Constants.TABLE_ATTR_ORIGINFO;
						}

						sb.append(attributes);
						sb.append(Constants.HTAB);
						sb.append(row.getExistingTargetOperation());
						sb.append(Constants.HTAB);
						sb.append(i);
						sb.append(Constants.HTAB);

						if (isPromotion || isApplyChanges) {
							sb.append(_table._productPrefix);
						} else {
							sb.append(getProductPrefix(row));
						}

						sb.append(Constants.HTAB);

						sb.append(row.toString());
						sb.append(Constants.HTAB);
						sb.append(row.getChangesMask(false));

						if ((oldConcatKey = row.getOldConcatKey()) != null) {
							sb.append(Constants.HTAB);
							sb.append(oldConcatKey);
						}

						if ((oldData = row.getOldData()) != null) {
							sb.append(Constants.HTAB);
							sb.append(oldData);
						}

						if (row.isTargetOpUpdate()) {
							sb.append(Constants.HTAB);
							sb.append(row.getChangedColumns());
						}

						sb.append(Constants.EOL);
					} else {
						int actionAttrib = row.getWipAction();
						actionAttrib |= viewAttrib;
						sb.append(actionAttrib);
						sb.append(Constants.HTAB);
						sb.append(row.getTargetOperation());
						sb.append(Constants.HTAB);
						sb.append(i);
						sb.append(Constants.HTAB);

						if (isPromotion || isApplyChanges) {
							sb.append(_table._productPrefix);
						} else {
							sb.append(getProductPrefix(row));
						}

						sb.append(Constants.HTAB);

						sb.append(row.toString());
						sb.append(Constants.HTAB);
						sb.append(row.getChangesMask());

						if ((oldConcatKey = row.getOldConcatKey()) != null) {
							sb.append(Constants.HTAB);
							sb.append(oldConcatKey);
						}

						if ((oldData = row.getOldData()) != null) {
							sb.append(Constants.HTAB);
							sb.append(oldData);
						}
						//if the operation is not Insert then append Changed columns
						if (!row.getTargetOperation().equals(Constants.INSERT_OPERATION)) {
							sb.append(Constants.HTAB);
							sb.append(row.getChangedColumns());
						}

						sb.append(Constants.EOL);
					}
				}
			}

			if (validRowCount == 0) { // prevent no rows from being sent
				return false;
			}
			
			if(isAllocRulesUpdated && warnOnAllocChanges){
				int userSelection = CscModalDialog.askYesNo("Changes to "+_table.getName()+" will affect existing contracts. Adding new rows is recommended.\nDo you want to continue?",
						"Allocation Models Warning", CscModalDialog.WARNING_MESSAGE);

				if (userSelection != CscModalDialog.OPTION_YES) 
					 return false;
				
			}
			

			_log.debug("TABLE CHANGES FOLLOW:\n" + sb.toString());

			httpComm.addStreamData(sb.toString(), false);
			StringBuffer results = new StringBuffer(4096);
			// httpComm.addFormParameter(Actions.ACTION,
			// Actions.SaveToWipAction);
			int rc = httpComm.postStream(results, true);

			if (rc == 200) {
				bRC = true;
				parseResults(results);
			}
			// rpy
			else{
				CscModalDialog.handleErrorResponse(rc, httpComm, "Table Save error");
			}
		} catch (IOException e) {
			_log.error(e.getMessage(), e);
			CscModalDialog.showError(httpComm.getMessage(), "Error parsing result");
		} catch (AssertionException e) {
			_log.error(e.getMessage(), e);
			CscModalDialog.showError(httpComm.getMessage(), "Error parsing result");
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			CscModalDialog.showError("Error saving table changes. Please note date and time and refer to Technology Support",
							"Communication Error");
		} finally {
			httpComm = null;

			if (errors == 0 && _table!=null) {
				_table.getStatusBar().setText("");
			}
		}

		return bRC;
	}

	/*
	 * protected boolean hasDuplicates(StringBuffer duplicates) {
	 * getRowDataWithNoDeletes(); int index = -1; for (int i = 0; i <
	 * _rows.size() ; i++) { Row row = (Row) _rows.get(i); if (row.isDirty()) {
	 * if (row.isUpdated() || row.isInserted()) { index =
	 * isDuplicate(row.toString(true),i,map); if (index != -1){
	 * duplicates.append("Row :" + i + " has the same key as row:" + index +
	 * "\n"); } } } } if (duplicates.length() != 0) { return true; }
	 */

	protected boolean hasDuplicates(StringBuffer duplicates) {

		HashMap<String, Integer> newDataLst = new HashMap<String, Integer>(17);
		HashMap<String, Integer> existngDataLst = new HashMap<String, Integer>(17);
		HashMap<String, Integer> dupsNewDataLst = new HashMap<String, Integer>(17);
		Row _row = null;
		String keyData = null;
		boolean isRowDirty = false;

		for (int count = 0; (count < _rows.size()); count++) {
			_row = _rows.get(count);
			if (_row != null) {
				keyData = _row.toString(true);
				isRowDirty = _row.isDirty();
				if (!_row.isDeleted() && !isRowDirty) {
					existngDataLst.put(keyData, new Integer(count));
				} else if (isRowDirty) {
					if (!newDataLst.containsKey(keyData))
						newDataLst.put(keyData, new Integer(count));
					else
						dupsNewDataLst.put(keyData, new Integer(count));
				}
			}
		}
		duplicates = doCompareMaps(newDataLst, existngDataLst, duplicates);
		duplicates = doCompareMaps(dupsNewDataLst, newDataLst, duplicates);

		if (duplicates.length() != 0) {
			return true;
		}
		return false;
	}

	private StringBuffer doCompareMaps(HashMap<String, Integer> map1, HashMap<String, Integer> map2,
			StringBuffer duplicates) {
		if (map1 == null || map2 == null || map1.size() == 0
				|| map2.size() == 0) {
			return duplicates;
		}
		if (map1.size() > map2.size()) {
			HashMap<String, Integer> tempMap = map1;
			map1 = map2;
			map2 = tempMap;
		}

		Set<String> map1KeySet = map1.keySet();
		Iterator<String> itmap1KeySet = map1KeySet.iterator();

		while (itmap1KeySet.hasNext()) {
			String keyVal = itmap1KeySet.next().toString();
			int indexMap2 = -1, indexMap1 = -1;
			if (map2.containsKey(keyVal)) {
				indexMap2 = map2.get(keyVal).intValue() + 1; // WMA
				// TT
				// SPR#
				// 206
				indexMap1 = map1.get(keyVal).intValue() + 1;
				if (indexMap2 < indexMap1)
					duplicates.append("Row: " + indexMap2
							+ " has the same key as Row: " + indexMap1 + "\n");
				else
					duplicates.append("Row: " + indexMap1
							+ " has the same key as Row: " + indexMap2 + "\n");
			}
		}
		return duplicates;

	}

	protected boolean hasDuplicateDeletedRows(StringBuffer duplicates, Row row) {
		Row _row = null;
		String keyData = null;
		String keyData2 = row.toString(true);
		for (int count = 0; (count < _rows.size()); count++) {
			_row = _rows.get(count);
			if (_row != null) {
				if (_row.isDirty()) {
					keyData = _row.toString(true);
					if (keyData.equals(keyData2)) {
						count = count + 1;
						duplicates
								.append("To eliminate duplicate row, please delete the changed row : "
										+ count + "\n");
						return true;
					}
				}
			}
		}
		return false;
	}

	/**
	 * Method unlock
	 * 
	 * @return
	 */

	public boolean unlock() {

		StringBuffer sb = new StringBuffer(4096);

		for (int i = 0; i < _rows.size(); i++) {
			Row row = _rows.get(i);

			if (row.isExcluded()) {
				sb.append(i);
				sb.append("\t");
				sb.append(row.toString());
				sb.append("\n");
			}
		}

		_log.debug("TABLE CHANGES FOLLOW:\n" + sb.toString());

		// BUGBUG - save to WIP logic needs to be added

		return true;
	}

	/**
	 * Method isDirty
	 * 
	 * @return
	 */

	public boolean isDirty() {

		if (_rows == null) {
			return false;
		}
		for (int i = 0; i < _rows.size(); i++) {
			Row row = _rows.get(i);

			if (row.isDirty()) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Method hasRowChanged
	 * 
	 * @param i
	 * @return
	 */

	public boolean hasRowChanged(int i) {

		Row row = _rows.get(i);

		return row.isDirty();
	}

	/**
	 * Method isRowUpdated
	 * 
	 * @param i
	 * @return
	 */

	public boolean isRowUpdated(int i) {

		Row row = _rows.get(i);

		return row.isUpdated();
	}

	/**
	 * Method isRowDeleted
	 * 
	 * @param i
	 * @return
	 */

	public boolean isRowDeleted(int i) {

		Row row = _rows.get(i);

		return row.isDeleted();
	}

	/**
	 * Method isRowInserted
	 * 
	 * @param i
	 * @return
	 */

	public boolean isRowInserted(int i) {

		Row row = _rows.get(i);

		return row.isInserted();
	}

	/**
	 * Method isRowExcluded
	 * 
	 * @param i
	 * @return
	 */

	public boolean isRowExcluded(int i) {

		Row row = _rows.get(i);

		return row.isExcluded();
	}

	/**
	 * Method getAuditInfo
	 * 
	 * @param i
	 * @return
	 */

	public String[] getAuditInfo(int i) {

		Row row = _rows.get(i);

		return row.getAuditInfo();
	}

	/**
	 * Method cascadeChanges
	 * 
	 * @param row
	 * @param col
	 * @param value
	 */

	public boolean cascadeChanges(int row, int col, String value,String translation) 
	throws Exception{

		boolean _isEntireTable = _table._itable.getFilterType().equals(
				EntireTableFilter.FILTER_TYPE);
		boolean isCloneInProgress = _table._itable.getTree().isLockSetOnNode();

		if (_isEntireTable) {
			Row changedRow = _rows.get(row);
			
			String changedKey = null;
			if (_table._name.equals("T000X"))
				changedKey = getT000XPartialKey(changedRow); 
			else	
				changedKey = changedRow.getOldConcatKey();
				
			for (int j = 0; j < _rows.size(); j++) {
				Row nextRow = _rows.get(j);
				
				if (_table._name.equals("T000X"))
				{
					String key = getT000XPartialKey(nextRow); 
					if (key.equals(changedKey)) {
						nextRow.setColumn(col, value);
					}
				}else if (nextRow.getOldConcatKey().equals(changedKey)) {
					nextRow.setColumn(col, value);
				}
				if (isCloneInProgress) { // SPR2535
					nextRow.clearTargetOperations(); // SPR2243
					nextRow.markTargetOpInsert(); // SPR2378
				}
			}
		} else {
			for (int i = 0; i < _rows.size(); i++) {
				Row r = _rows.get(i);

				r.setColumn(col, value);
				if (translation!=null){
					CscString str = (CscString) r.getColumn(col);
					str.setTranslatedValue(translation);
				}
				if (isCloneInProgress) { // SPR2535
					r.clearTargetOperations(); // SPR2243
					r.markTargetOpInsert(); // SPR2378
				}
			}
		}

		boolean result = _table.clonePlanPreSave(row);
		if (!result){
			for (int i = 0; i < _rows.size(); i++) {
				Row r = _rows.get(i);
				r.clearDirtyBits();
			}
		}
		fireTableRowsUpdated(0, _rows.size() - 1);
		return result;
	}

	
	private String getT000XPartialKey(Row r) throws Exception{
		// refactor plan key
		PlanTO planRow = new PlanTO(r.toString(true), Constants.STAB);
		return planRow.getPlanKey("|");
		/*
		String  companyCode =((CscString) r.getColumn(columnNameToIndex("COMPANY_CODE"))).toDBString(true);
		String  productPrefix = ((CscString) r.getColumn(columnNameToIndex("PRODUCT_PREFIX"))).toDBString(true);
		String  productSuffix = ((CscString) r.getColumn(columnNameToIndex("PRODUCT_SUFFIX"))).toDBString(true);
		String  planCode = ((CscString) r.getColumn(columnNameToIndex("PLAN_CODE"))).toDBString(true);
		String  issueState = ((CscString) r.getColumn(columnNameToIndex("ISSUE_STATE"))).toDBString(true);
		String  lob = ((CscString) r.getColumn(columnNameToIndex("LINE_OF_BUSINESS"))).toDBString(true);
		String  effDate = ((CscDate) r.getColumn(columnNameToIndex("EFFECTIVE_DATE"))).toDBString(true, Constants.TABLE_ZERO_NAME);
		String  planType = ((CscString) r.getColumn(columnNameToIndex("PLAN_TYPE"))).toDBString(true);
		return companyCode.trim()+"|"+productPrefix.trim()+"|"+productSuffix.trim()+"|"+
		planCode.trim()+"|"+issueState.trim()+"|"+lob.trim()+"|"+effDate.trim()+"|"+planType.trim();
		*/
	}

	/**
	 * Method setEditValue
	 * 
	 * @param row
	 * @param column
	 * @param value
	 * @throws Exception
	 */

	public void setEditValue(int row, String column, String value)
			throws Exception {

		if (value != null) {
			Row r = _rows.get(row);
			int i = columnNameToIndex(column);
			if (i < 0) {
				throw new Exception(
						"setEditValue received an invalid column name: "
								+ column);
			}

			Object obj = r.getColumn(i);

			if (obj instanceof CscDouble) {
				CscDouble dbl = (CscDouble) obj;

				dbl.setValue(value);
			}
		}
	}

	/**
	 * Method getEditValue
	 * 
	 * @param row
	 * @param column
	 * @return
	 * @throws AssertionException
	 * @throws Exception
	 */

	public Object getEditValue(int row, String column)
			throws AssertionException, Exception {

		Row r = _rows.get(row);
		int i = columnNameToIndex(column);
		if (i < 0) {
			throw new Exception(
					"getEditValue received an invalid column name: " + column);
		}

		if (_cols[i].hasValues()) {
			return _cols[i].getValue(((Object) r.getColumn(i)).toString());
		}

		return r.getColumn(i);
	}

	/**
	 * Method getDefaultFund
	 * 
	 * @throws Exception
	 * @see com.csc.fsg.life.pw.common.rules.IDataAccess#getDefaultFund()
	 */
	public int getDefaultFund() throws Exception {
		return ClientConfig.getInstance().getDefaultFund();
	}

	/**
	 * Method getMaxFundNumber
	 * 
	 * @throws Exception
	 * @see com.csc.fsg.life.pw.common.rules.IDataAccess#getDefaultFund()
	 */
	public int getMaxFundNumber() throws Exception {
		return ClientConfig.getInstance().getMaxFundNumber();
	}

	/**
	 * Method getRowTargetOperation
	 * 
	 * @param i
	 * @return
	 */

	String getRowTargetOperation(int i) {

		Row row = _rows.get(i);

		return row.getTargetOperation();
	}

	protected String getProductPrefix(Row row)
			throws AssertionException, Exception {

		if (_sh.isCommonTable(_table.getName())) {
			return "C";
		}

		if (_sh.isPlanRelatedCombinedTable(_table.getName())) {
			int i = columnNameToIndex("PRODUCT_PREFIX");
			if (i < 0) {
				throw new Exception(_table.getName()
						+ " does not contain a PRODUCT_PREFIX column");
			}

			if (_cols[i].hasValues()) {
				return _cols[i]
						.getValue(((Object) row.getColumn(i)).toString());
			}

			return ((CscString) row.getColumn(i)).toDBString(false);
		} else {
			String pp = _sh.getProductPrefix(_table.getName());

			if (pp != null) {
				return pp;
			} else {
				return "N";
			}
		}
	}

	/**
	 * Method clean
	 * 
	 * @throws AssertionException
	 */

	void clean() throws AssertionException {

		String user = _table.getUserId();
		// TT wmA SPR 6157 - use empty date/time until refreshed by server
		String now = "";
		String project = _table.getProject();

		for (int i = 0; i < _rows.size(); i++) {
			Row row = _rows.get(i);

			if (row.isDeleted()) {
				_rows.remove(i);
				i--;
			}
			// rpy start 07/17/2002 1:21:34 PM spr 2221, et al
			// we only get called after a good save, so set

			/*
			 * else if ( row.isDirty() ) {
			 */

			int op = row.makeTargetOperation();

			row.setTargetOperation(op);

			// rpy start 07/17/2002 1:22:14 PM spr 2221, et al
			row.setDirty(false);
			// rpy end 07/17/2002 1:22:14 PM spr 2221, et al

			row.resetChangedColumns();
			row.clearDirtyBits();
			row.setAuditInfo(user, now, project);
			// }
			// rpy end 07/17/2002 1:21:34 PM spr 2221, et al
		}

		// rpy spr 2221 we only get called after a good save, so let's not
		// fireTableDataChanged();
	}

	protected void clearCrossTableEditErrors(String table) {

		if (_sh.hasCrossTableEdits(table)) {
			if (table.equals("T006E")) {
				int coiMethodIndex = columnNameToIndex("COI_METHOD");
				int riderBeneTypeIndex = columnNameToIndex("RIDER_BENE_TYPE");

				for (int i = 0; i < _rows.size(); i++) {
					Row row = _rows.get(i);

					if (row.isDeleted()) {
						continue;
					}

					IError err = (IError) row.getColumn(coiMethodIndex);

					err.clearError();

					err = (IError) row.getColumn(riderBeneTypeIndex);
					err.clearError();
				}
			}
		}
	}

	protected int crossTableEditErrors(String table) throws AssertionException,
			IOException, MalformedURLException, Exception {

		HttpComm httpComm = null;
		int errors = 0;

		if (_sh.hasCrossTableEdits(table)) {
			_table.getStatusBar().setText("Performing cross table edits...");

			if (table.equals("T006E")) {
				int coiMethodIndex = columnNameToIndex("COI_METHOD");
				int riderBeneTypeIndex = columnNameToIndex("RIDER_BENE_TYPE");

				StringBuffer sb = new StringBuffer(2048);
				sb.append(Actions.CrossTableEditsAction).append(Constants.EOL);
				sb.append(table);
				sb.append(Constants.HTAB);
				sb.append(_table._itable.getSchema());
				sb.append(Constants.HTAB);
				sb.append(_table.getTree().getSelectedNode().getPlanRow().getPlanKey("|"));
				sb.append(Constants.HTAB);
				sb.append("2");
				sb.append(Constants.HTAB);
				sb.append("RIDER_BENE_TYPE");
				sb.append(Constants.HTAB);
				sb.append("COI_METHOD");
				sb.append(Constants.EOL);

				for (int i = 0; i < _rows.size(); i++) {
					Row row = _rows.get(i);

					if (row.isDeleted()) {
						continue;
					}

					sb.append(i);
					sb.append(Constants.HTAB);
					sb.append(((CscString) row.getColumn(riderBeneTypeIndex))
							.toDBString(false));
					sb.append(Constants.HTAB);
					sb.append(((CscString) row.getColumn(coiMethodIndex))
							.toDBString(false));
					sb.append(Constants.EOL);
				}

				httpComm = _table._itable.getHttpComm();
				httpComm.addStreamData(sb.toString(), false);
				StringBuffer results = new StringBuffer(2048);
				// httpComm.addFormParameter(Actions.ACTION,
				// Actions.CrossTableEditsAction);
				int rc = httpComm.postStream(results, true);

				if (rc == 200) {
					int start, end;
					int e = 0;
					String line;
					BufferedReader br = new BufferedReader(new StringReader(
							results.toString()));

					try {

						line = br.readLine();
						errors = Integer.parseInt(line);

						if (errors > 0) {
							while ((line = br.readLine()) != null) {
								end = line.indexOf(Constants.HTAB);
								int rowIndex = Integer.parseInt(line.substring(
										0, end));

								start = ++end;

								end = line.indexOf(Constants.HTAB, start);
								String column = line.substring(start, end);
								int col = columnNameToIndex(column);

								start = ++end;

								String msg = line.substring(start);

								Row row = _rows.get(rowIndex);
								IError err = (IError) row.getColumn(col);

								err.setError(msg);
								e++;
							}

						}
					} finally {
						br.close();
					}
				} else{
					CscModalDialog.handleErrorResponse(rc, httpComm, "Error during cross table edits");
				}
			}
		}

		return errors;
	}

	protected int requiredFieldErrors() {

		int errors = 0;

		try {
			_table.getStatusBar().setText("Performing required field edits...");

			for (int i = 0; i < _rows.size(); i++) {
				Row row = _rows.get(i);

				if (row.isDeleted()) {
					continue;
				}

				for (int j = 0; j < _cols.length; j++) {
					if (!_cols[j].isHidden() && _cols[j].isRequired()) {
						IError err = (IError) row.getColumn(j);

						if (isBlank(((Object) err).toString())) {
							errors++;
							err.setError("required field");
						} else {
							err.clearError();
						}
					}
				}
			}
		} catch (Exception e) {
			errors++;
			_log.error(e.getMessage(), e);
			_table.getStatusBar().setText(e.getMessage());
		}

		return errors;
	}

	protected boolean isBlank(String s) {

		if ((s == null) || (s.trim().length() == 0)) {
			return true;
		}

		return false;
	}

	protected int crossEditErrors() {

		int errors = 0;
		BaseRule rule;
		IError err = null; // WMA TT SPR# 170

		try {
			if (_table.getStatusBar()!=null)
			_table.getStatusBar().setText("Performing cross field edits...");

			// ENH961 - set cross edit error indicator in row
			for (int i = 0; i < _rows.size(); i++) {
				Row row = _rows.get(i);
				row.setHasCrossEditError(false);

				if (row.isDeleted()) {
					continue;
				}

				for (int j = 0; j < _cols.length; j++) {
					if (!_cols[j].isHidden()
							&& ((rule = _cols[j].getRule()) != null)) {
						err = (IError) row.getColumn(j);

						if (!rule.check(i, this)) {
							errors++;
							err.setError(rule.getErrorMessage());
							row.setHasCrossEditError(true);
						} else {
							err.clearError();
						}
					}
				}
			}
		} catch (Exception e) {
			errors++;
			if (err != null)
				err.setError(e.getMessage()); // WMA TT SPR# 170

			if (_table.getStatusBar()!=null)
				_table.getStatusBar().setText(e.getMessage());
			_log.error(e.getMessage(), e);

		}

		return errors;
	}

	// ENH961 - parse oldData value and pass to cleanRow
	protected void parseResults(StringBuffer results) throws Exception {

		int start, end;
		String line;
		BufferedReader br = new BufferedReader(new StringReader(results
				.toString()));
		StringBuffer sb = new StringBuffer(
				"Saved row(s) encountered the following error(s):"
						+ Constants.SEOL);
		String errorMessage = null;
		String messages = null;
		boolean disableSave = true;
		boolean shouldExplodeNode = false;

		_rowsToBeRemoved = new TreeSet<Integer>();

		try {
			// parse stream header
			line = br.readLine();

			end = line.indexOf(Constants.HTAB);
			int errorCount = Integer.parseInt(line.substring(0, end));

			start = ++end;
			errorMessage = line.substring(start);

			if ((errorCount != -1) && (errorCount != -2) && (errorCount != -3)) {
				while ((line = br.readLine()) != null) {
					// parse key
					end = line.indexOf(Constants.HTAB);
					String errorInd = line.substring(0, end);

					start = ++end;
					end = line.indexOf(Constants.HTAB, start);
					int rowIndex = Integer.parseInt(line.substring(start, end));
					
					if (rowIndex>=_rows.size())
						continue; //rows outside the view-?
					Row row = _rows.get(rowIndex);

					if (errorInd.equalsIgnoreCase(Constants.SUCCESSFUL_SAVE)) {
						start = ++end;
						end = line.indexOf(Constants.HTAB, start);
						String oldConcatKey = line.substring(start, end);

						start = ++end;
						String oldData = line.substring(start);

						// T0093 - rows only successful if errorCount == 0 
						if ( errorCount == 0 ) {
							// if we deleted an update we need to get original row back from server
							if ( row.isDeleted() && row.isTargetOpUpdate() )
								shouldExplodeNode = true;
							cleanRow(row, rowIndex, oldConcatKey, oldData);
						}
					} else {
						start = ++end;
						String result = line.substring(start);

						// convert to 1-based index
						sb.append("Row " + (rowIndex + 1) + ": " + result
								+ Constants.SEOL);
					}
				}
			}
			messages = sb.toString();
			sb = null;

			if (errorCount == 0)
			// rpy
			{
				// rpy start 07/16/2002 12:06:32 PM spr 2221, et al
				//_table._itable.enableSaveButton(false); // SPR2221
				// rpy end 07/16/2002 12:06:32 PM spr 2221, et al
				// original line
				CscModalDialog.showInfo("The table save was successful.", "Save Successful");
			} else if (errorCount == -1) {
				disableSave = false;
				CscModalDialog.showInfo(errorMessage, "Table Save Unsuccessful");
			} else if (errorCount == -2) {
				CscTreeNode node = _table.getTree().getSelectedNode();

				node.setShared(true);
				errorMessage += Constants.EOL
						+ "Do you want to save the changes?";
				int option = CscModalDialog.askYesNo(errorMessage, "Table Save", CscModalDialog.WARNING_MESSAGE);

				if (option == CscModalDialog.OPTION_YES) {
					sharedSubset = true;
					disableSave = save(false);
				} else {
					disableSave = false;
				}
			}else if (errorCount == -3) {
				disableSave = false;
				CscDialog dialog = new CscDialog("Table Save Unsuccessful", _table._itable.getApplet(), true);
				dialog.setBounds(20, 20, 800, 400);
				// WMABASEIXI-3501 - use "start" to index results
				dialog.addInformation(results.toString().substring(start));
				dialog.show();
			} else
			// rpy
			{
				// rpy start 07/16/2002 12:06:32 PM spr 2221, et al
				//_table._itable.enableSaveButton(false); // SPR2221
				// rpy end 07/16/2002 12:06:32 PM spr 2221, et al
				// original line
				// T0093 - save is all or nothing.  No "success with errors".
				disableSave = false;
				CscModalDialog.showInfo(messages, "Table Save Unsuccessful");
			}	

		} catch (AssertionException e) {
			throw e;
		} finally {
			//we need to check that because after we call explodeNode , it cleans up the 
			//table and sets it to null
			if(_table !=null){
			if (_rowsToBeRemoved.size() > 0) {
				removeRows();
			}
			}
			// rpy 2221 we parsed the return, so don't do this
			// fireTableDataChanged();
			// dpd - but row header needs to know it changed
			//msingh7- Since we do explodeNode in case if T051X1 table we dont need this.
//			if(!_table.getName().equals("T051X1")){
			fireTableDataChanged();
//			}
			if(_table.getName().equals("T051X1") || _table.getName().equals("TW69X1")){
				//if not reset the _rows it promts user to save again
				_rows=new ArrayList<Row>(8192);
				_table.getStatusBar().setText("");
				 _table.getTree().explodeNode();
			} else if ( shouldExplodeNode ) {
				EnvironmentFrame frame = _table.getItable().getEnvFrame();
				_table.getTree().explodeNode();
				_table = frame.getTable();
			}

			// _table._itable.enableSaveButton( false ); //SPR2221, previous,
			// not rpy
			
			// CCCV-D993 disable save must be after fireTableDataChanged
			if ( disableSave )
				_table._itable.enableSaveButton( false );
			
			br.close();
		}
	}

	// ENH961 - set oldData and oldRow values
	protected void cleanRow(Row row, int rowIndex, String oldConcatKey, String oldData)
			throws Exception {

		String user = _table.getUserId();
		// TT wmA SPR 6157 - use empty date/time until refreshed by server
		String now = "";
		String project = _table.getProject();

		if (row.isDeleted()) {
			// _rows.remove( rowIndex );
			_rowsToBeRemoved.add(new Integer(rowIndex));
		}

		// rpy 2221 we only cleanRow after save, so we should set

		/*
		 * else if ( row.isDirty() ) {
		 */

		int op = row.makeTargetOperation();

		row.setTargetOperation(op);
		row.resetChangedColumns();
		row.clearDirtyBits();
		row.setDirty(false); // SPR2221
		row.setAuditInfo(user, now, project);
		row.setOldConcatKey(oldConcatKey);
		row.setOldData(oldData);
		row.setOldRow();
		// }
	}

	// CCCV-D993
	public void removeRows(Set<Integer> rows) {
		_rowsToBeRemoved = new TreeSet<Integer>(rows);
		removeRows();
		fireTableDataChanged();
	}
	
	protected void removeRows() {

		Integer rowIndex = null;
		Object[] rowIndices = _rowsToBeRemoved.toArray();

		for (int i = rowIndices.length - 1; i > -1; i--) {
			rowIndex = (Integer) rowIndices[i];
			_rows.remove(rowIndex.intValue());
		}
		_rowsToBeRemoved.clear();
	}

	private int columnNameToIndex(String name) {

		for (int i = 0; i < _cols.length; i++) {
			if (_cols[i].getName().equals(name)) {
				return i;
			}
		}

		return -1;
	}

	protected boolean hasRequiredFields() {

		for (CscColumn _col : _cols) {
			if (_col.isRequired()) {
				return true;
			}
		}

		return false;
	}

	protected boolean hasCrossEdits() {

		for (CscColumn _col : _cols) {
			if (_col.getRule() != null) {
				return true;
			}
		}

		return false;
	}

	private void init(BufferedReader br) throws Exception {

		String line;
		Row row = null;
		try {
			while ((line = br.readLine()) != null) // WARNING - never use CR/LF
			// streams with this method
			{
				row = new Row(_table, _columns, _cols, line, _delim);
				_rows.add(row);
				if (_row == 0) {
					_table.setFirstPagingKey(row.getOldConcatKey());
				}

				_row++;
			}

			if (row != null)
				_table.setLastPagingKey(row.getOldConcatKey());
			else {
				CscModalDialog.showInfo("No row to display.", "Empty Table");
			}

			_log.debug("table rows: " + _rows.size());

			// rows.trimToSize();
		} catch (Exception e) {
			_log.error(e.getMessage(), e);

			throw e;
		}
	}

	private void validateDataConstraints() throws DataException,
			AssertionException {
		boolean errors = false;
		for (int rowCount = 0; rowCount < _rows.size(); rowCount++) {
			Row row = _rows.get(rowCount);

			row.setHasAVError(false);
			if (row.isDeleted())
				continue;

			CscColumn[] columns = row.getColumns();
			boolean errorCol = false;

			for (int colCount = 0; colCount < row.getColumnCount(); colCount++) {
				errorCol = false;
				CscColumn column = columns[colCount];
				if (column.isHidden()) // No constraints for hidden columns
					continue;

				Object columnValue = getValueAt(rowCount, colCount);

				if (columnValue instanceof CscString) {
					CscString strColumn = (CscString) columnValue;
					if (column.hasValues()) {
						String value = strColumn.toDBString(row.isDeleted());
						if (ClientConfig.getInstance().isCompDesigner()){
							if(column._name.equalsIgnoreCase("COMPANY_CODE")){
								if(!value.equalsIgnoreCase(Constants.MASTER_COMPANY_CODE)){
	                              					String transValue = column.getTranslation(value);
				       	                        	if (transValue == null)
							                     errorCol = true;
				                            	}
							}
						}
					}
				} else if (columnValue instanceof CscLong) {
					CscLong longColumn = (CscLong) columnValue;
					if (longColumn.isBounded()) {
						String value = longColumn.toDBString(row.isDeleted());
						if (!longColumn.isValueValid(CscLong.toLong(value)))
							errorCol = true;
					}else if (column.hasValues()) {
						long value = (row.isDeleted()) ? longColumn.getInitialValue() : longColumn.getValue();
						String transValue = column.getTranslation(value+"");
						if (transValue == null)
							errorCol = true;
					}
				} else if (columnValue instanceof CscDouble) {
					CscDouble doubColumn = (CscDouble) columnValue;
					if (doubColumn.isBounded()) {
						String value = doubColumn.toDBString(row.isDeleted());
						if (!doubColumn.isValueValid(CscDouble.toDouble(value)))
							errorCol = true;
					}else if (column.hasValues()) {
					    double value = (row.isDeleted()) ? doubColumn.getInitialValue() : doubColumn.getValue();
						String transValue = column.getTranslation(value+"");
						if (transValue == null)
							errorCol = true;
					}
				} else if (columnValue instanceof CscInteger) {
					CscInteger intColumn = (CscInteger) columnValue;
					if (intColumn.isBounded()) {
						String value = intColumn.toDBString(row.isDeleted());
						if (!intColumn.isValueValid(CscInteger.toInt(value)))
							errorCol = true;
					}else if (column.hasValues()) {
					    int value = (row.isDeleted()) ? intColumn.getInitialValue() : intColumn.getValue();
						String transValue = column.getTranslation(value+"");
						if (transValue == null)
							errorCol = true;
					}
				}

				if (errorCol) {
					IError err = (IError) row.getColumn(colCount);
					err.setError("AV Error");
					errors = true;
					row.setHasAVError(errors);
				}
			}
		}

		fireTableDataChanged();

		if (errors) {
			DataException e = new DataException(
					"Some business rule data is not allowable.\n\nPlease correct all table errors before the changes can be saved.");
			e.setColName(_name);
			e.setColType(CscTableModel.sqlTypeAsString(1));
			throw e;
		}
	}

	private String deleteNAErrorMessage() {
		return "You are trying to delete a change that is already in the Work-in-Progress Table.\n"
				+ "Because the update includes an 'N/A' subset pointer, the delete cannot be processed.\n"
				+ "To undo your change to this row you can either:\n"
				+ "1. Change the values back to their original values and Save.\n"
				+ "					  or\n"
				+ "2. Delete the project containing this change.";
	}
	
	public void performValueEdits(){
		HashMap<String,String> rowEdits = SpecialHandling.getInstance().getRowEdits();
		if (rowEdits!=null && rowEdits.keySet().contains(_table.getName()) ){
			String condition = rowEdits.get(_table.getName());
			String[] colNValue = condition.split("=");
			for (int i = 0; i < _rows.size(); i++) {
				Row row = _rows.get(i);
				row.performValueEdits(colNValue[0],colNValue[1]);
			}
		}
	}
}
