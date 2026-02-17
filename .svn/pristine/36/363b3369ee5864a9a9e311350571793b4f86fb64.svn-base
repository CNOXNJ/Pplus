/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/* Modifications: T0111, ENH961, CCCV-E552 */

/**
 * Class CscTableColorRenderer
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

class CscTableColorRenderer extends DefaultTableCellRenderer {

	public static final Color redDel = new Color(255, 106, 106, 255);

	public static final Color MWhite = new Color(245, 245, 245);

	public static final Color yellowUpd = new Color(255, 236, 139, 255);
	
	// ENH961 - color for changed cell in updated row
	public static final Color yellowUpdChanged = new Color(255, 236, 200, 255);

	public static final Color greenIns = new Color(155, 205, 155, 255);

	private String changedToolTip = null;
	protected String defaultToolTip = null;
	
	/**
	 * Method getTableCellRendererComponent
	 * 
	 * @param table
	 * @param value
	 * @param isSelected
	 * @param hasFocus
	 * @param rowNo
	 * @param column
	 * @return
	 */

	public Component getTableCellRendererComponent(JTable table, Object value,
			boolean isSelected, boolean hasFocus, int rowNo, int column) {

		super.getTableCellRendererComponent(table, value, isSelected, hasFocus,
				rowNo, column);

		if (table instanceof VerticalTable) {
			VerticalTable vTable = (VerticalTable) table;
			column = rowNo;
			rowNo = vTable.getMainRow();
			table = vTable.getMainTable();
		}

		Row row = ((CscTableModel) table.getModel()).getRow(rowNo);
		
		// ENH961 - set color and tool tip for changed cell in updated row
		changedToolTip = null;
		boolean changed = false;
		if ( row.isTargetOpUpdate() && (row.getAuditInfo() != null) ) {
			int modelColumn = table.convertColumnIndexToModel(column);
			changed = !row.getColumn(modelColumn).equals(row.getOldColumn(modelColumn));
			if ( changed )
				changedToolTip = "[Old value: " + row.getOldColumn(modelColumn).toString() + "]";
		}
		String tooltip = null; 
		if ((value != null) && (value instanceof IError)) {
			String error = ((IError) value).getErrorMessage();

			if (error != null) {
				tooltip = error;
			} else if ( changedToolTip != null ) {
				tooltip = changedToolTip;
				if ( defaultToolTip != null )
					tooltip += " " + defaultToolTip;
			} else {
				tooltip = defaultToolTip;
			}
			setToolTipText(tooltip);
		}

		if (isSelected) {
			if (row.isTargetOpUpdate()) {
				// ENH961 - set color for changed cell in updated row
				if ( changed ) {
					setForeground(yellowUpd);
					setFont(table.getFont().deriveFont(Font.BOLD).deriveFont(12.0f));
				}
			}
		} else {
			if (row.getAuditInfo() == null) {
				setBackground(MWhite);
				setForeground(Color.black);

			} else {
				setColorToAuditRow(row, column, table, changed);
			}
		}
		return this;
	}

	/**
	 * Method setColorToAuditRow
	 * 
	 * @param row
	 * @param table
	 */

	public void setColorToAuditRow(Row row, int column, JTable table, boolean changed) {

		if (row.isTargetOpUpdate()) {
			// ENH961 - set color for changed cell in updated row
			if ( changed ) {
				setBackground(table.getSelectionBackground());
				setForeground(yellowUpd);
				setFont(table.getFont().deriveFont(Font.BOLD).deriveFont(12.0f));
			} else {
				setBackground(yellowUpd);
				setForeground(Color.black);
				setFont(table.getFont().deriveFont(Font.ITALIC).deriveFont(12.0f));
			}
		} else if (row.isTargetOpInsert()) {
			setBackground(greenIns);
			setForeground(Color.black);
			setFont(table.getFont().deriveFont(Font.ITALIC).deriveFont(12.0f));
		} else if (row.isTargetOpDelete()) {
			setBackground(redDel);
			setForeground(Color.black);
			setFont(table.getFont().deriveFont(Font.ITALIC).deriveFont(12.0f));
		}
	}

}