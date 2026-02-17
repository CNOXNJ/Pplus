package com.csc.fsg.life.pw.client.table;

import java.awt.event.*;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.table.action.ActionShowLocator;

/**
 * Class TablePopupTrigger
 * 
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class TablePopupTrigger extends MouseAdapter implements
        MouseMotionListener {

	private CscTable table;

	private ICscTable iTable;

	private CscTableModel _model;

	public TablePopupTrigger(CscTable table) {
		this.table = table;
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
		int i = table.rowAtPoint(e.getPoint());

		if (i < 0) {
			return;
		}

		Row row = _model.getRow(i);

		StringBuffer sb = new StringBuffer(80);

		sb.append("Row ");
		sb.append(i + 1);

		/*
		 * info overload. Just show audit info below if (row.isExcluded()) {
		 * sb.append(" (EXCLUDED"); trailer = ")"; } else if (row.isDeleted() &&
		 * row.isInserted()) { sb.append(" (TRASH"); trailer = ")"; } else if
		 * (row.isDeleted()) { sb.append(" (DELETED"); trailer = ")"; } else if
		 * (row.isInserted()) { sb.append(" (INSERTED"); trailer = ")"; } else
		 * if (row.isUpdated()) { sb.append(" (UPDATED"); trailer = ")"; }
		 * String targetOp = row.getTargetOperation(); if ((targetOp != null) &&
		 * (targetOp.length() > 0)) { sb.append(", target operation is ");
		 * sb.append(targetOp); } sb.append(trailer);
		 */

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
		} else if (row.isUpdated())
			sb.append(" has been inserted/updated/deleted but not saved."); // WMA
		// TT
		// SPR
		// #257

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

		// WMA TT SPR# 208-214 - restructured if-else

		if (table.getRowCount() > 0 
				//&& table.getSelectedRow() >= 0
				) {
			table.buildMenuEditTable();
			Row row = null;
			if (table.getSelectedRow() >= 0)
				row = _model.getRow(table.getSelectedRow());
		/** SPR 4963- Locator in Changes Only view */
//			// WMA TT SPR# 283 - Disable locator action if row has Audit Info
//			if (row!=null && row.hasAuditInfo())
//				table._bcs.fireBooleanChange(this, AppletConstants.BPC_LOCATOR,
//				        false);

			buildActionData(e);
		} else {
			table._bcs.fireBooleanChange(this, AppletConstants.BPC_LOCATOR,
			        false);
		}

		if (e.isPopupTrigger() && !table._isSelfContained) {
			table._tablePopupMenu.show(table, e.getX(), e.getY());
		}
	}

	private void buildActionData(MouseEvent e) {
		ActionShowLocator action = (ActionShowLocator) iTable
		        .getAction(AppletConstants.BPC_LOCATOR);
		action.setSourceGridId(hashCode());
		if (table.getSelectedRow() >= 0)
			action.setClickRow(table.rowAtPoint(e.getPoint()));
	}
}
