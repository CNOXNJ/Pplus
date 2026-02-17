package com.csc.fsg.life.pw.client.table;

import java.awt.Component;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.border.Border;

/* Modifications: ENH874 */

// ENH874 - new class for audit row number headers

/**
 * class AuditRowHeaderRenderer - render data from AuditRowHeaderTableModel in a
 * table header format
 */
public class AuditRowHeaderRenderer extends DefaultTableCellRenderer {
	protected Border noFocusBorder;

	public AuditRowHeaderRenderer() {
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

		if (value instanceof Integer) {
			Integer iValue = (Integer) value;
			setValue(iValue.toString());
		} else {
			setValue(value);
		}

		return this;
	}
}
