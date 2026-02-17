package com.csc.fsg.life.xg.ui.xgtable;

import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.DAOModelState;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.tablemodels.XGRow;

public class TransDataRow extends XGRow {

	private static final long serialVersionUID = -2432000539611338341L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private Object id = null;
	private String functionName = null;

	/**
	 * column name is the key to get Column Value Map of
	 * String(column-display-name) -> XGTableString
	 */
	private Map<String, Object> columnValues = null;

	/**
	 * List of column info for the columns in this row.
	 */
	private XGColumn[] columns = null;

	/**
	 * tells the state of the row, state could be one of these
	 * READ_FROM_DB,CREATED_IN_MEMORY,READ_FROM_DB_UPDATED, READ_FROM_DB_DELETED
	 */
	private int state;
	private boolean dirty = false;

	/**
	 * Creates a new row object with no data.
	 */
	public TransDataRow(XGColumn[] columnNames) throws Exception {
		this.columns = columnNames;
		this.state = DAOModelState.CREATED_IN_MEMORY;

		// Setup columnValues map with no data.
		columnValues = new HashMap<String, Object>();
		for (int i = 0; i < columns.length; i++) {
			columnValues.put(columns[i].getName(), columns[i].createCellObject(""));
		}
	}

	/**
	 * Creates a row object from a TLJets object that holds the data for this
	 * row.
	 */
	public TransDataRow(XGColumn[] cols, TLJets tljets) {
		this.columns = cols;
		this.state = tljets.getModelState().getState();
		setId(tljets.getId());

		// Setup columnValues Map.
		columnValues = new HashMap<String, Object>();
		Map<String, String> jetValues = tljets.getValues();
		for (int j = 0; j < cols.length; j++) {
			XGColumn column = cols[j];
			String value = jetValues.get(TLColumn.getColumnName(j + 1));
			columnValues.put(column.getName(), column.createCellObject(value));
		}
	}

	public String getColumnName(int col) {
		return columns[col].getName();
	}

	public Object getValue(int col) {

		if (columnValues != null)
			return columnValues.get(columns[col].getName());
		return null;
	}

	public boolean isBlankRow() {
		try {
			BaseObject baseObject = null;
			for (int j = 0; j < columns.length; j++) {

				baseObject = (BaseObject) (columnValues.get(columns[j].getName()));
				if (!baseObject.isBlank())
					return false;
			}
		} catch (Exception e) {
			log.error("", e);
		}
		return true;
	}

	public boolean isCompleteRow() {

		for (int i = 0; i < columns.length; i++) {

			Object valu = columnValues.get(columns[i].getName());
			if (valu == null) {
				return false;
			}
		}
		return true;
	}

	public void setValue(Object obj, int col) {
		// check the state of the row and set the dirtyness and change the
		// status too
		BaseObject baseObject = (BaseObject) obj;
		if (!dirty) {
			if (state == DAOModelState.READ_FROM_DB) {
				if (baseObject.isDirty()) {
					state = DAOModelState.READ_FROM_DB_UPDATED;
					dirty = true;
				}
			} else if (state == DAOModelState.CREATED_IN_MEMORY) {
				if (baseObject.isDirty()) {
					dirty = true;
				}
			}
		}

		columnValues.put(columns[col].getName(), obj);
		// System.out.println("IN datarow setValue : "+obj);
		// System.out.println("IN datarow setValue : "+isBlankRow());
	}

	private Integer getInteger(int i) {
		return Integer.getInteger(Integer.toString(i));
	}

	public String toString() {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < columns.length; i++) {
			sb.append(columnValues.get(columns[i].getName())).append("|");
		}
		return sb.toString();
	}

	public void resetInitialValues() throws Exception {
		BaseObject baseObject = null;
		for (int j = 0; j < columns.length; j++) {

			baseObject = (BaseObject) (columnValues.get(columns[j].getName()));
			baseObject.resetInitialValue();
		}
		state = DAOModelState.READ_FROM_DB;
		dirty = false;
	}

	public void resetValues() {
		BaseObject baseObject = null;
		for (int j = 0; j < columns.length; j++) {

			baseObject = (BaseObject) (columnValues.get(columns[j].getName()));
			baseObject.resetValue();
		}
		state = DAOModelState.READ_FROM_DB;
		dirty = false;
	}

	public String getCommaSeperatedColumns() {
		StringBuffer sb = new StringBuffer();
		for (int j = 0; j < columns.length; j++) {

			sb.append(columns[j].getName());
			if (j < (columns.length - 1))
				sb.append(",");
		}
		return sb.toString();
	}

	public String getCommaSeperatedValues() {
		StringBuffer sb = new StringBuffer();
		for (int j = 0; j < columns.length; j++) {

			sb.append(columnValues.get(columns[j].getName()));
			if (j < (columns.length - 1))
				sb.append(",");
		}
		return sb.toString();
	}

	public int getState() {
		return state;
	}

	public void setState(int state) {
		this.state = state;
	}

	public Object getId() {
		return id;
	}

	public void setId(Object id) {
		this.id = id;
	}

	public boolean isDirty() {
		return dirty;
	}

	public void setDirty(boolean dirty) {
		this.dirty = dirty;
	}

	public String getFunctionName() {
		return functionName;
	}

	public void setFunctionName(String functionName) {
		this.functionName = functionName;
	}

	/**
	 * Returns a map of Integer(column-num) -> String(column-value)
	 */
	public Map<Integer, Object> getColumnValues() {
		Map<Integer, Object> intMap = new HashMap<Integer, Object>();
		for (int i = 0; i < columns.length; i++) {
			String colName = columns[i].getName();
			Object value = columnValues.get(colName);
			intMap.put(Integer.valueOf(i + 1), (value == null ? value
					: value.toString()));
		}
		return intMap;
	}

	public void setColumnValues(Map<String, Object> columnValues) {
		this.columnValues = columnValues;
	}
}
