package com.csc.fsg.life.pw.client.table;

import java.awt.event.*;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.table.action.ActionShowLocator;

/**
 * Class VerticalTablePopupTrigger
 */
/* Modifications: WMABASEIXI-2580 */
public class VerticalTablePopupTrigger extends MouseAdapter implements
        MouseMotionListener {

	private VerticalTable vtable;

	private CscTable table;

	private ICscTable iTable;

	private CscTableModel _model;

	public VerticalTablePopupTrigger(VerticalTable vtable) {
		this.vtable = vtable;
		this.table = vtable.getMainTable();
		iTable = table.getItable();
		_model = (CscTableModel) table.getModel();
	}

	/**
	 * Method mouseDragged
	 * 
	 * @param e
	 */

	public void mouseDragged(MouseEvent e) {
	}

	/**
	 * Method mouseExited
	 * 
	 * @param e
	 */

	public void mouseExited(MouseEvent e) { // WMA TT SPR# 534
		iTable.restoreStatus();
	}

	/**
	 * Method mouseMoved
	 * 
	 * @param e
	 */

	public void mouseMoved(MouseEvent e) {

		String audit[];
		int rownum = vtable.getMainRow();
		Row row = _model.getRow(rownum);

		StringBuffer sb = new StringBuffer(80);

		sb.append("Row ");
		sb.append(rownum + 1);

		if ((audit = row.getAuditInfo()) != null) {
			String operation = null;

			if (row.isTargetOpInsert()) {
				operation = "INSERT";
			}
			if (row.isTargetOpUpdate()) {
				operation = "UPDATE";
			}
			if (row.isTargetOpDelete()) {
				operation = "DELETE";
			}

			sb.append(" was changed (");
			sb.append(operation);
			sb.append(") by ");
			sb.append(audit[Row.AUDIT_NAME].trim());
			// TT wmA SPR 6157 - check for empty date/time
			if ( audit[Row.AUDIT_DATE].trim().length() > 0 ) {
				sb.append(" on ");
				sb.append(audit[Row.AUDIT_DATE].trim());
			}
			sb.append(" for project ");
			sb.append(audit[Row.AUDIT_PROJECT].trim());
			sb.append(".");
		}

		iTable.getStatusBar().setText(sb.toString());
	}

	/**
	 * Method mouseClicked
	 * 
	 * @param e
	 */

	public void mouseClicked(MouseEvent e) {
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
		// TT wmA SPR 6162 - Don't disable locator for WIP rows
		/*
		Row row = _model.getRow(vtable.getMainRow());
		if (row.hasAuditInfo())
			vtable._bcs.fireBooleanChange(this, AppletConstants.BPC_LOCATOR,
			        false);
		else
			vtable._bcs.fireBooleanChange(this, AppletConstants.BPC_LOCATOR,
			        true);
		*/
		buildActionData(e);

		if (e.isPopupTrigger() && !table._isSelfContained) {
			vtable._tablePopupMenu.show(vtable, e.getX(), e.getY());
		}
		vtable.refreshMenus();
	}

	private void buildActionData(MouseEvent e) {
		ActionShowLocator action = (ActionShowLocator) iTable
		        .getAction(AppletConstants.BPC_LOCATOR);
		action.setSourceGridId(hashCode());
		action.setClickRow(vtable.getMainRow());
	}
}
