/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.util.Vector;

import javax.swing.table.AbstractTableModel;

/* Modifications: T0091 */

/**
 * Class RCMAuditTableModel
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

class RCMAuditTableModel extends AbstractTableModel {

	Vector<String> columnNames = null;

	Vector<Vector<String>> data = null;

	/**
	 * Constructor RCMAuditTableModel
	 */

	RCMAuditTableModel() {
	}

	/**
	 * Constructor RCMAuditTableModel
	 * 
	 * @param colNames
	 * @param data
	 */

	RCMAuditTableModel(String[] colNames, Object[][] data) {
	}

	/**
	 * Constructor RCMAuditTableModel
	 * 
	 * @param colNames
	 * @param data
	 */

	RCMAuditTableModel(Vector<String> colNames, Vector<Vector<String>> data) {

		this.columnNames = colNames;
		this.data = data;
	}

	/**
	 * Method getColumnCount
	 * 
	 * @return
	 */

	public int getColumnCount() {
		return columnNames.size();
	}

	/**
	 * Method getRowCount
	 * 
	 * @return
	 */

	public int getRowCount() {
		return data.size();
	}

	/**
	 * Method getColumnName
	 * 
	 * @param col
	 * @return
	 */

	public String getColumnName(int col) {
		return columnNames.elementAt(col);
	}

	/**
	 * Method getValueAt
	 * 
	 * @param row
	 * @param col
	 * @return
	 */

	public Object getValueAt(int row, int col) {

		Vector<String> cell = data.elementAt(row);

		return cell.elementAt(col);
	}

	/*
	 * JTable uses this method to determine the default renderer editor for each
	 * cell. If we didn't implement this method, then the last column would
	 * contain text ("true"/"false"), rather than a check box.
	 */

	/**
	 * Method getColumnClass
	 * 
	 * @param c
	 * @return
	 */

	public Class<? extends Object> getColumnClass(int c) {
		return getValueAt(0, c).getClass();
	}

	/*
	 * Don't need to implement this method unless your table's editable.
	 */

	/**
	 * Method isCellEditable
	 * 
	 * @param row
	 * @param col
	 * @return
	 */

	public boolean isCellEditable(int row, int col) {
		return false;
	}

	/**
	 * Method setValueAt
	 * 
	 * @param value
	 * @param row
	 * @param col
	 */

	public void setValueAt(Object value, int row, int col) {

		data.elementAt(row).insertElementAt(String.valueOf(value), col);
		fireTableCellUpdated(row, col);
	}
}
