/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

/**
 * Class VerticalRowHeaderRenderer - Render text and icon in the vertical row
 * headers
 */

public class VerticalRowHeaderRenderer extends DefaultTableCellRenderer {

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
		// Inherit the colors and font from the header component
		if (table != null) {
			JTableHeader header = table.getTableHeader();
			if (header != null) {
				setForeground(header.getForeground());
				setBackground(header.getBackground());
				setFont(header.getFont());
			}
		}

		String text;
		if (value instanceof TextAndIcon) {
			setIcon(((TextAndIcon) value).icon);
			text = ((TextAndIcon) value).text;
		} else {
			setIcon(null);
			text = (value == null) ? "" : value.toString();
		}

		setText(text);

		setBorder(UIManager.getBorder("TableHeader.cellBorder"));
		// setHorizontalAlignment(JLabel.CENTER);
		return this;
	}
}
