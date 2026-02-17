package com.csc.fsg.life.pw.client.table;

import javax.swing.table.DefaultTableModel;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import com.csc.fsg.life.pw.client.table.CscTableModel;

/**
 * class CscRowHeaderTableModel - Table model for row headers in CSC tables
 */
public class CscRowHeaderTableModel extends DefaultTableModel implements
        TableModelListener {
	private CscTable _mainTable;

	// this model is built off contents of _mainModel
	private CscTableModel _mainModel;

	//private ICscTable _iTable;

	public CscRowHeaderTableModel(CscTable mainTable) {
		super(0, 1);
		_mainTable = mainTable;
		//_iTable = _mainTable.getItable();
		_mainModel = _mainTable.getCscModel();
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
		for (int i = 0; i < numRows; i++)
			addRow(new Object[] { _mainModel.getRow(i) });
	}

	public void cleanup() {
		setRowCount(0);
		_mainModel.removeTableModelListener(this);
	}
}
