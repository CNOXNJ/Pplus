package com.csc.fsg.life.pw.client.table;

import java.awt.event.*;
import javax.swing.JTable;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.table.action.ActionShowLocator;

/**
 * Class RowHeaderMouseListener
 */

public class RowHeaderMouseListener extends MouseAdapter {

	private CscTable _mainTable;

	private JTable _headerTable;

	private ICscTable _iTable;

//	private CscTableModel _model;

	public RowHeaderMouseListener(JTable headerTable, CscTable mainTable) {
		_headerTable = headerTable;
		_mainTable = mainTable;
		_iTable = mainTable.getItable();
//		_model = (CscTableModel) _mainTable.getModel();
	}

	/**
	 * Method mouseClicked
	 * 
	 * @param e
	 */

	public void mouseClicked(MouseEvent e) {
		if (e.getButton() == MouseEvent.BUTTON1) {
			int row = _headerTable.rowAtPoint(e.getPoint());
			//_mainTable.setRowSelectionAllowed(true);
			_mainTable.setRowSelectionInterval(row, row);
		}
		checkPopup(e);
	}

	/**
	 * Method mousePressed
	 * 
	 * @param e
	 */

	public void mousePressed(MouseEvent e) {
		checkPopup(e);
	}

	/**
	 * Method mouseReleased
	 * 
	 * @param e
	 */

	public void mouseReleased(MouseEvent e) {
		checkPopup(e);
	}

	private void checkPopup(MouseEvent e) {

		if (e.isPopupTrigger() && !_mainTable._isSelfContained) {

			if (_mainTable.getRowCount() > 0
			     //   && _mainTable.getSelectedRow() >= 0
			    ){
				// Row row = _model.getRow(table.rowAtPoint(e.getPoint()));
				// TT wmA SPR 6162 - Don't disable locator for WIP rows
				/*
				Row row = null;
				if (_mainTable.getSelectedRow() >= 0)
					row = _model.getRow(_mainTable.getSelectedRow());
				if (row!=null && row.hasAuditInfo())
					_mainTable._bcs.fireBooleanChange(this,
					        AppletConstants.BPC_LOCATOR, false);
				else
					_mainTable._bcs.fireBooleanChange(this,
					        AppletConstants.BPC_LOCATOR, true);
				*/
				buildActionData(e);
			} else {
				_mainTable._bcs.fireBooleanChange(this,
				        AppletConstants.BPC_LOCATOR, false);
			}

			_mainTable._tablePopupMenu.show(_headerTable, e.getX(), e.getY());
		}
	}

	private void buildActionData(MouseEvent e) {
		ActionShowLocator action = (ActionShowLocator) _iTable
		        .getAction(AppletConstants.BPC_LOCATOR);
		action.setSourceGridId(hashCode());
		if (_mainTable.getSelectedRow() >= 0)
			action.setClickRow(_headerTable.rowAtPoint(e.getPoint()));
	}
}
