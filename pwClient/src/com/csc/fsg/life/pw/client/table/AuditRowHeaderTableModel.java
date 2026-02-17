package com.csc.fsg.life.pw.client.table;

import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.JTable;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;

/* Modifications: ENH874 */

// ENH874 - new class for audit row number headers

/**
 * class AuditRowHeaderTableModel - Table model for row headers in audit tables
 */
public class AuditRowHeaderTableModel extends DefaultTableModel implements
        TableModelListener {
	private JTable _mainTable;

	// this model is built off contents of _mainModel
	private TableModel _mainModel;

	public AuditRowHeaderTableModel(JTable mainTable) {
		super(0, 1);
		_mainTable = mainTable;
		_mainModel = _mainTable.getModel();
		// get notified when main model changes
		_mainModel.addTableModelListener(this);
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
		for (int i = 1; i <= numRows; i++)
			addRow(new Object[] { new Integer(i) });
	}

	public void cleanup() {
		setRowCount(0);
		_mainModel.removeTableModelListener(this);
	}
}
