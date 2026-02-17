package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.Component;
import java.util.Vector;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;

public class XGComboBoxRenderer extends JComboBox implements TableCellRenderer {

	private static final long serialVersionUID = 3250763487633016869L;

	public XGComboBoxRenderer(Vector<?> items) {
		super(items);
	}

	public XGComboBoxRenderer() {
		super();
	}

	public XGComboBoxRenderer(DefaultComboBoxModel model) {
		super(model);
	}

	public Component getTableCellRendererComponent(JTable table, Object value,
			boolean isSelected, boolean hasFocus, int row, int column) {

		// System.out.println(row+" "+column);
		// if (isSelected) {
		// setForeground(table.getSelectionForeground());
		// super.setBackground(table.getSelectionBackground());
		// } else {
		// setForeground(table.getForeground());
		// setBackground(table.getBackground());
		// }
		//
		// // Select the current value
		setSelectedItem(value);
		return this;
	}
}