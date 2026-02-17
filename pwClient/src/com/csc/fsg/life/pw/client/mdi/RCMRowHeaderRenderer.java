package com.csc.fsg.life.pw.client.mdi;

import java.awt.Component;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.border.Border;

/**
 * class CscRowHeaderRenderer - render data from CscRowHeaderTableModel in a
 * table header format
 */
public class RCMRowHeaderRenderer extends DefaultTableCellRenderer {
	protected Border noFocusBorder;

	public RCMRowHeaderRenderer() {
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

		if (rowno == 0)
			setValue("Old Image");

		if (rowno == 1)
			setValue("New Image");

		return this;
	}
}
