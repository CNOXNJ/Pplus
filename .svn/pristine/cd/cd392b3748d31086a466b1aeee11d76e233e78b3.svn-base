package com.csc.fsg.life.pw.client.mdi;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;

/**
 * class CscRowHeaderTableModel - Table model for row headers in CSC tables
 */
public class RCMRowHeaderTableModel extends DefaultTableModel implements
        TableModelListener {
	// this model is built off contents of _mainModel
	private RCMAuditTableModel _mainModel;

	public RCMRowHeaderTableModel(JTable mainTable) {
		super(0, 1);
		_mainModel = (RCMAuditTableModel) mainTable.getModel();
		buildModel();
	}

	public boolean isCellEditable(int rowIndex, int mColIndex) {
		return false;
	}

	public void tableChanged(TableModelEvent e) {
		// _mainModel changed so rebuild ourselves
		buildModel();
	}

	private void buildModel() {
		// rebuild our model based on _mainModel
		setRowCount(0);
		int numRows = _mainModel.getRowCount();
		for (int i = 0; i < numRows; i++)
			addRow(new Object[] { _mainModel.data });
	}

	public void cleanup() {
		setRowCount(0);
		_mainModel.removeTableModelListener(this);
	}
}
