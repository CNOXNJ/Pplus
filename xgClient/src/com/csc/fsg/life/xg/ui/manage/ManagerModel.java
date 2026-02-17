package com.csc.fsg.life.xg.ui.manage;

import java.util.Vector;

import javax.swing.table.*;

import com.csc.fsg.life.xg.tablemodels.*;

/**
 * The Class ManagerModel.
 */
public class ManagerModel extends DefaultTableModel {

	private static final long serialVersionUID = 6028941133876159697L;

	/** The row objects. */
	protected Vector<ManagerRow> rowObjects = null;

	/** The column names. */
	protected String[] columnNames = null;

	/**
	 * The Constructor.
	 * 
	 * @param rowObjects the row objects
	 * @param columnNames the column names
	 */
	public ManagerModel(Vector<ManagerRow> rowObjects, String[] columnNames) {
		this.rowObjects = rowObjects;
		this.columnNames = columnNames;
	}

	/**
	 * Gets the row count.
	 * 
	 * @return the row count
	 * 
	 * @see TableModel#getRowCount()
	 */
	public int getRowCount() {

		if (rowObjects == null)
			return 0;
		return rowObjects.size();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.swing.table.DefaultTableModel#getColumnCount()
	 */
	public int getColumnCount() {

		return columnNames.length;
	}

	/**
	 * Gets the data row.
	 * 
	 * @param index the index
	 * 
	 * @return the data row
	 */
	public ManagerRow getDataRow(int index) {

		return getRow(index);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.swing.table.DefaultTableModel#setValueAt(java.lang.Object,
	 *      int, int)
	 */
	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {

//		super.setValueAt(aValue, rowIndex, columnIndex);
		rowObjects.elementAt(rowIndex).setValue(aValue, columnIndex);
		fireTableCellUpdated(rowIndex, columnIndex);

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.swing.table.DefaultTableModel#isCellEditable(int, int)
	 */
	public boolean isCellEditable(int rowIndex, int columnIndex) {
		return false;
	}

	/**
	 * Gets the value at.
	 * 
	 * @param row the row
	 * @param col the col
	 * 
	 * @return the value at
	 * 
	 * @see TableModel#getValueAt(int, int)
	 */
	public Object getValueAt(int row, int col) {

		return rowObjects.elementAt(row).getValue(col);
	}

	/**
	 * Clear all rows.
	 */
	public void clearAllRows() {

		for (int rowCount = 0; rowCount < rowObjects.size(); rowCount++) {
			IXgRow row = (IXgRow) rowObjects.elementAt(rowCount);
			row.clear();
		}
		fireTableDataChanged();
	}

	/**
	 * Gets the rows vector.
	 * 
	 * @return the rows vector
	 */
	public Vector<ManagerRow> getRowsVector() {

		return rowObjects;
	}

	/**
	 * Gets the row.
	 * 
	 * @param index the index
	 * 
	 * @return the row
	 */
	public ManagerRow getRow(int index) {

		return rowObjects.elementAt(index);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.swing.table.DefaultTableModel#getColumnName(int)
	 */
	public String getColumnName(int columnIndex) {

		return columnNames[columnIndex];
	}

	/**
	 * Sets the rows vector.
	 * 
	 * @param rowObjects the rows vector
	 */
	public void setRowsVector(Vector<ManagerRow> rowObjects) {

		this.rowObjects = rowObjects;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.swing.table.DefaultTableModel#removeRow(int)
	 */
	public void removeRow(int row) {

		rowObjects.remove(row);
		fireTableRowsDeleted(row, row);
	}

	/**
	 * Adds the row.
	 * 
	 * @param aValue the a value
	 */
	public void addRow(ManagerRow aValue) {

		rowObjects.add(aValue);
		fireTableDataChanged();
	}

	/**
	 * Gets the column names.
	 * 
	 * @return the columnNames
	 */
	public String[] getColumnNames() {

		return columnNames;
	}
}
