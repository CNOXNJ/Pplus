package com.csc.fsg.life.pw.client.table;

import java.awt.event.*;
import javax.swing.JTable;

/* Modifications: ENH874 */

// ENH874 - new class for audit row number headers

/**
 * Class AuditRowHeaderMouseListener
 */

public class AuditRowHeaderMouseListener extends MouseAdapter {

	private JTable _mainTable;

	private JTable _headerTable;

	public AuditRowHeaderMouseListener(JTable headerTable, JTable mainTable) {
		_headerTable = headerTable;
		_mainTable = mainTable;
	}

	/**
	 * Method mouseClicked
	 * 
	 * @param e
	 */

	public void mouseClicked(MouseEvent e) {
		if (e.getButton() == MouseEvent.BUTTON1) {
			int row = _headerTable.rowAtPoint(e.getPoint());
			_mainTable.setRowSelectionAllowed(true);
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
	}
}
