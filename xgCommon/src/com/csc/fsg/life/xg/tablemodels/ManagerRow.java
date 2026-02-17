/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.tablemodels;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class ManagerRow implements Serializable, Comparable<ManagerRow> {

	private static final long serialVersionUID = 3462965980738316801L;
	/**
	 * column name is the key to get Column Value Map of
	 * String(column-display-name) -> XGTableString
	 */
	private Map<String, Object> columnValues = null;
	private Map<String, Object> hiddenValues = null;
	/**
	 * List of column info for the columns in this row.
	 */
	private String[] columnNames = null;
	private String[] hiddenCols = null;

	// Use values from DAOModel.
	private int dbOperation;

	/**
	 * Creates a new row object with no data.
	 */
	public ManagerRow(String[] columnNames) {

		this.columnNames = columnNames;
		columnValues = new HashMap<String, Object>(columnNames.length);
	}

	/**
	 * Creates a new row object with no data.
	 */
	public ManagerRow(String[] columnNames, String[] hiddenCols) {

		this.columnNames = columnNames;
		this.hiddenCols = hiddenCols;
		columnValues = new HashMap<String, Object>(columnNames.length);
		hiddenValues = new HashMap<String, Object>(hiddenCols.length);
	}

	public String getColumnName(int col) {

		return columnNames[col];
	}

	public String getHiddenColumnName(int col) {

		return hiddenCols[col];
	}

	public Object getValue(int col) {

		if (columnValues != null)
			return columnValues.get(columnNames[col]);
		return null;
	}

	public Object getHiddenValue(int col) {

		if (hiddenValues != null)
			return hiddenValues.get(hiddenCols[col]);
		return null;
	}

	public void setValue(Object obj, int col) {

		columnValues.put(columnNames[col], obj);
	}

	public void setHiddenValue(Object obj, int col) {

		hiddenValues.put(hiddenCols[col], obj);
	}

	public String toString() {

		return getDelimitedValues(", ");
	}

	public String getDelimitedColumns(String delimiter) {

		StringBuffer sb = new StringBuffer();
		for (int j = 0; j < columnNames.length; j++) {

			sb.append(columnNames[j]);
			if (j < (columnNames.length - 1))
				sb.append(delimiter);
		}
		return sb.toString();
	}

	public String getDelimitedValues(String delimiter) {

		StringBuffer sb = new StringBuffer();
		for (int j = 0; j < columnNames.length; j++) {

			sb.append(columnValues.get(columnNames[j]));
			if (j < (columnNames.length - 1))
				sb.append(delimiter);
		}
		return sb.toString();
	}

	/**
	 * Returns a map of Integer(column-num) -> String(column-value)
	 */
	public Map<Integer, Object> getHiddenValues() {

		Map<Integer, Object> intMap = new HashMap<Integer, Object>();
		for (int i = 0; i < hiddenCols.length; i++) {
			Object value = hiddenValues.get(hiddenCols[i]);
			intMap.put(Integer.valueOf(i + 1), (value == null ? value
					: value.toString()));
		}
		return intMap;
	}

	public void setHiddenValues(HashMap<String, Object> columnValues) {

		this.hiddenValues = columnValues;
	}

	/**
	 * Returns a map of Integer(column-num) -> String(column-value)
	 */
	public Map<Integer, Object> getColumnValues() {

		Map<Integer, Object> intMap = new HashMap<Integer, Object>();
		for (int i = 0; i < columnNames.length; i++) {
			Object value = columnValues.get(columnNames[i]);
			intMap.put(Integer.valueOf(i + 1), (value == null ? value
					: value.toString()));
		}
		return intMap;
	}

	public void setColumnValues(HashMap<String, Object> columnValues) {

		this.columnValues = columnValues;
	}

	/**
	 * @return the dbOperation
	 */
	public int getDbOperation() {

		return dbOperation;
	}

	/**
	 * @param dbOperation the dbOperation to set
	 */
	public void setDbOperation(int dbOperation) {

		this.dbOperation = dbOperation;
	}

	/**
	 * compareTo()
	 * @param ManagerRow comparator
	 * @return int
	 */
	public int compareTo(ManagerRow comparator) {
		if (comparator == null)
			return 1;
		return toString().compareTo(comparator.toString());
	}
}
