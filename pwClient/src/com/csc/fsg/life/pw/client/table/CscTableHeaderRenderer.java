/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.Component;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/**
 * Class CscTableHeaderRenderer
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

// WMA TT SPR# 568 - Made class public to use in Audit Log
public class CscTableHeaderRenderer extends DefaultTableCellRenderer {

	private boolean _multilineHeader = true;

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

		if (_multilineHeader) {
			// Construct a multiline header out of text words.
			// Use HTML to get multiline JLabel.
			// No more than three lines, each line smaller than IDEAL_WIDTH
			String[] words = text.split(" ");
			StringBuffer sb = new StringBuffer();
			sb.append("<html>");

			final int IDEAL_WIDTH = 23;
			int lineNum = 0;
			int wordNum = 0;
			while (lineNum < 3 && wordNum < words.length) {
				String line = words[wordNum++]; // at least one word per line
				while (wordNum < words.length) {
					if ((line.length() + 1 + words[wordNum].length()) > IDEAL_WIDTH) {
						break; // this word won't fit, go add line as is
					} else {
						line += " " + words[wordNum++];
					}
				}
				if (lineNum > 0)
					sb.append("<br>");
				sb.append(line);
				lineNum++;
			}

			sb.append("</html>");
			setText(sb.toString());
		} else {
			setText(text);
		}

		setBorder(UIManager.getBorder("TableHeader.cellBorder"));
		setHorizontalAlignment(SwingConstants.CENTER);
		return this;
	}

	public boolean getMultilineHeader() {
		return _multilineHeader;
	}

	public void setMultilineHeader(boolean multi) {
		_multilineHeader = multi;
	}
}
