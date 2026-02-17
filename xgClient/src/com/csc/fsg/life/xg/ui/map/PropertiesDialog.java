/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.map;

import javax.swing.*;
import javax.swing.table.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.treenodes.copybook.*;
import com.csc.fsg.life.xg.treenodes.schema.*;
import com.csc.fsg.life.xg.ui.mapper.*;

public class PropertiesDialog {

	private XGTreeNode node;
	private JTable table;
	private DNDFrame frame;
	private JApplet applet;

	public PropertiesDialog(DNDFrame parentFrame, XGTreeNode node) {
		this.frame = parentFrame;
		this.node = node;
		initComponents();
		showDialog();

	}

	public PropertiesDialog(JApplet applet, XGTreeNode node) {
		this.applet = applet;
		this.node = node;
		initComponents();
		showDialog();

	}

	private void showDialog() {
		// System.out.println("In show dialog...");
		if (frame != null) {
			JOptionPane.showInternalMessageDialog(frame, table, "Properties",
					JOptionPane.CLOSED_OPTION,frame.getParentFrame().getCscIcon());
		} else {
			JOptionPane.showMessageDialog(applet, table, "Properties",
					JOptionPane.CLOSED_OPTION,frame.getParentFrame().getCscIcon());
		}

	}

	private void initComponents() {

		table = new JTable(4, 2);

		table.setEnabled(false);

		table.setShowHorizontalLines(false);
		table.setShowVerticalLines(false);

		table.getTableHeader().setReorderingAllowed(false);

		table.setValueAt("Field Name", 0, 0);
		table.setValueAt(node.toString(), 0, 1);
		// table.getColumnModel().getColumn(1).setPreferredWidth(node.toString().length());

		table.setValueAt("Data Type", 1, 0);

		Object obj = node.getUserObject();

		if (obj instanceof ValueMutableTreeNode) {
			ValueMutableTreeNode vn = (ValueMutableTreeNode) node
					.getUserObject();

			if (node.isDroppable() || node.isDropped())
				table.setValueAt((vn.getTNode().getDataType()).toUpperCase(),
						1, 1);
			else
				table.setValueAt("N/A", 1, 1);

			table.setValueAt("Max Occurs", 2, 0);
			table.setValueAt(vn.getMaxOccursString(), 2, 1);

			table.setValueAt("Min Occurs", 3, 0);
			table.setValueAt("" + vn.getTNode().getMinOccurs(), 3, 1);
		} else if ( node instanceof CopyBookTreeNode ) {
			CopyBookTreeNode cbn = (CopyBookTreeNode) node;

			if (node.isDropped() || node.isDroppable())
				table.setValueAt(Datatypes.getLabel(cbn.getDataType()), 1, 1);
			else
				table.setValueAt("N/A", 1, 1);

			table.setValueAt("Data Length", 2, 0);
			table.setValueAt("" + cbn.getNodeLength(), 2, 1);

			table.setValueAt("Decimal Places", 3, 0);
			table.setValueAt("" + cbn.getDataScale(), 3, 1);

		} else {
			table.setValueAt("N/A", 1, 1);
			table.setValueAt("Data Length", 2, 0);
			table.setValueAt("N/A", 2, 1);
			table.setValueAt("Decimal Places", 3, 0);
			table.setValueAt("N/A", 3, 1);
		}
		adjustColumnWidth(table);
	}

	public void adjustColumnWidth(JTable table) {
		int characterWidth = table.getFontMetrics(table.getFont()).charWidth(
				'W');
		int columns = table.getModel().getColumnCount();

		TableColumn column;
		for (int i = 0; i < table.getModel().getRowCount(); i++) {
			for (int j = 0; j < columns; j++) {
				String value = (String) table.getValueAt(i, j);
				char[] chars = value.toCharArray();
				column = table.getColumnModel().getColumn(j);
				int newWidth = (chars.length) * characterWidth;
				if (newWidth > column.getPreferredWidth())
					column.setPreferredWidth(newWidth);
			}
		}
	}

}
