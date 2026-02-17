/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import javax.swing.table.AbstractTableModel;

/* Modifications: T0091 */

/**
 * Class VerticalTableModel - table model for vertical tables Defer to main
 * table model
 */

public class VerticalTableModel extends AbstractTableModel {

	CscTable _mainTable;

	CscTableModel _mainModel;

	int _mainRow;

	protected VerticalTable _table;

	protected CscColumn _cols[];

	public VerticalTableModel(VerticalTable table, CscTable mainTable,
	        int mainRow) throws Exception {

		super();
		_table = table;
		_mainTable = mainTable;
		_mainModel = _mainTable.getCscModel();
		_mainRow = mainRow;
	}

	public int getRowCount() {
		if (_mainTable != null)
			return _mainTable.getColumnModel().getColumnCount();
		return 0;
	}

	public int getColumnCount() {
		return 1;
	}

	public String getColumnName(int columnIndex) {
		return "Row " + _mainRow;
	}

	public Class<Object> getColumnClass(int columnIndex) {
		return Object.class;
	}

	public boolean isCellEditable(int rowIndex, int columnIndex) {
		if (_mainTable != null) {
			int colIndex = _mainTable.convertColumnIndexToModel(rowIndex);
			return _mainModel.isCellEditable(_mainRow, colIndex);
		}
		return false;
	}

	public Object getValueAt(int rowIndex, int columnIndex) {
		if (_mainTable != null) {
			int colIndex = _mainTable.convertColumnIndexToModel(rowIndex);
			return _mainModel.getValueAt(_mainRow, colIndex);
		}
		return null;
	}

	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
		if (_mainTable != null) {
			int colIndex = _mainTable.convertColumnIndexToModel(rowIndex);
			_mainModel.setValueAt(aValue, _mainRow, colIndex);
		}
	}

	public void setMainRow(int row) {
		_mainRow = row;
		fireTableDataChanged();
	}
}
