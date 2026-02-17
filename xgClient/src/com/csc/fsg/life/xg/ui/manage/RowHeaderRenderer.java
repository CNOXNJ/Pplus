package com.csc.fsg.life.xg.ui.manage;

import java.awt.*;

import javax.swing.*;
import javax.swing.table.*;

/**
 * The Class RowHeaderRenderer.
 */
public class RowHeaderRenderer extends JLabel implements ListCellRenderer {

	private static final long serialVersionUID = 4194581740852357917L;

	/**
	 * Instantiates a new row header renderer.
	 * 
	 * @param table the table
	 */
	public RowHeaderRenderer(JTable table) {
		JTableHeader header = table.getTableHeader();
		setOpaque(true);
		setBorder(UIManager.getBorder("TableHeader.cellBorder"));
		setHorizontalAlignment(CENTER);
		setForeground(header.getForeground());
		setBackground(header.getBackground());
		setFont(header.getFont());
	}

	/* (non-Javadoc)
	 * @see javax.swing.ListCellRenderer#getListCellRendererComponent(javax.swing.JList, java.lang.Object, int, boolean, boolean)
	 */
	public Component getListCellRendererComponent(JList list, Object value,
			int index, boolean isSelected, boolean cellHasFocus) {
		setText((value == null) ? "" : value.toString());
		return this;
	}
}
