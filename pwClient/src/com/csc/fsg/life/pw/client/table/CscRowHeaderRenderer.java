package com.csc.fsg.life.pw.client.table;

import java.awt.Component;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.border.Border;

/* Modifications: ENH961 */

/**
 * class CscRowHeaderRenderer - render data from CscRowHeaderTableModel in a
 * table header format
 */
public class CscRowHeaderRenderer extends DefaultTableCellRenderer {
	protected Border noFocusBorder;

	public CscRowHeaderRenderer() {
		setOpaque(true);
		setBorder(noFocusBorder);
	}

	public void updateUI() {
		super.updateUI();
		noFocusBorder = UIManager.getBorder("TableHeader.cellBorder");
	}

	public Component getTableCellRendererComponent(JTable table, Object value,
	        boolean selected, boolean focused, int rowno, int column) {
		if (table != null) {
			setBackground(table.getBackground());
			setForeground(table.getForeground());
			setFont(table.getFont());
			setEnabled(table.isEnabled());
		} else {
			setBackground(UIManager.getColor("TableHeader.background"));
			setForeground(UIManager.getColor("TableHeader.foreground"));
			setFont(UIManager.getFont("TableHeader.font"));
			setEnabled(true);
		}

		setBorder(noFocusBorder);

		if (value instanceof Row) {
			try {

				Row row = (Row) value;
				if (row.isDeleted())
					setBackground(CscTableColorRenderer.redDel);
				else if (row.isInserted())
					setBackground(CscTableColorRenderer.greenIns);
				else if (row.isUpdated()
				        && !row.toString().equals(row.getInitialValues()))
					setBackground(CscTableColorRenderer.yellowUpd);

				// ENH961 - check for cross edit errors also
				if (row.hasAVError() ||row.hasCrossEditError()) {
					setValue("X");
					//if (getBackground() == UIManager.getColor("TableHeader.background"))
						setBackground(java.awt.Color.LIGHT_GRAY);
				} else
					setValue((rowno + 1) + "");

			} catch (Exception e) {
				e.printStackTrace();
				setValue(rowno + 1 + "");
				// LOG and IGNORE EXCEPTION
			}
		} else {
			setValue(value);
		}

		return this;
	}
}
