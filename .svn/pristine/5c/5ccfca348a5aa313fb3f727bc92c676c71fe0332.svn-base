package com.csc.fsg.life.xg.tablemodels;

import java.io.Serializable;
import java.util.Vector;

import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableModel;

public abstract class XGTableModel extends AbstractTableModel implements
		Serializable {

	private static final long serialVersionUID = -8411291718813993458L;

	protected Vector<IXgRow> rowObjects = null;
	protected String[] columnNames = null;

	/**
	 * Constructor for XGTableModel
	 */
	public XGTableModel(Vector<IXgRow> rowObjects) {
		super();
		this.rowObjects = rowObjects;
	}

	public XGTableModel(Vector<IXgRow> rowObjects, Vector<String> columnNames) {
		this(rowObjects, columnNames.toArray(new String[columnNames.size()]));
	}

	public XGTableModel(Vector<IXgRow> rowObjects, String[] columnNames) {
		this.rowObjects = rowObjects;
		this.columnNames = columnNames;
	}

	public XGTableModel() {
		super();
	}

	/**
	 * @see TableModel#getRowCount()
	 */
	public int getRowCount() {
		if (rowObjects == null)
			return 0;
		return rowObjects.size();
	}

	/**
	 * @see TableModel#getColumnCount()
	 */
	public abstract int getColumnCount();

	public int getNextBlankRowIndex() {
		int rowCount = 0;
		for (; rowCount < rowObjects.size(); rowCount++) {
			if (rowObjects.elementAt(rowCount).isBlankRow())
				return rowCount;
		}
		return -1;
	}

	public IXgRow getNextBlankRow() {
		int blankIndex = getNextBlankRowIndex();
		if (blankIndex != -1)
			return rowObjects.elementAt(blankIndex);
		return null;
	}

	// redundant method
	public boolean isAnyRowPartiallyFilled() {
		int rowCount = 0;
		for (; rowCount < rowObjects.size(); rowCount++) {
			IXgRow temp = rowObjects.elementAt(rowCount);
			if ((!temp.isBlankRow()) && (!temp.isCompleteRow()))
				return true;
		}
		return false;
	}

	public int getPartiallyFilledRowIndex() {
		int rowCount = 0;
		for (; rowCount < rowObjects.size(); rowCount++) {
			IXgRow temp = rowObjects.elementAt(rowCount);
			if ((!temp.isBlankRow()) && (!temp.isCompleteRow()))
				return rowCount;
		}
		return -1;
	}

	/**
	 * @see TableModel#getValueAt(int, int)
	 */
	public Object getValueAt(int row, int col) {

		return rowObjects.elementAt(row).getValue(col);
	}

	public void setValueAt(Object obj, int row, int col) {
		rowObjects.elementAt(row).setValue(obj, col);
		fireTableCellUpdated(row, col);
	}

	public void clearAllRows() {
		for (int rowCount = 0; rowCount < rowObjects.size(); rowCount++) {
			IXgRow row = rowObjects.elementAt(rowCount);
			row.clear();
		}
		fireTableDataChanged();

	}

	public Vector<IXgRow> getRowsVector() {
		return rowObjects;
	}

	public IXgRow getRow(int index) {
		return rowObjects.elementAt(index);
	}

	public String getColumnName(int columnIndex) {
		return columnNames[columnIndex];
	}

	public void setRowsVector(Vector<IXgRow> rowObjects) {
		this.rowObjects = rowObjects;
	}

	public void removeRow(int row) {
		rowObjects.remove(row);
		fireTableRowsDeleted(row, row);
	}
}
