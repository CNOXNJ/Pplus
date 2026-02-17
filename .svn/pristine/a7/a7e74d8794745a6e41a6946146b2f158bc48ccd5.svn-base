package com.csc.fsg.life.xg.tablemodels.translation;

import java.awt.Component;
import java.awt.event.*;
import java.util.EventObject;

import javax.swing.*;

public final class XGBooleanEditor extends DefaultCellEditor implements
		ActionListener {

	private static final long serialVersionUID = -6564535490781631221L;
	private JCheckBox checkbox;

	public XGBooleanEditor() {
		super(new JCheckBox());
		checkbox = (JCheckBox) getComponent();
		checkbox.addActionListener(this);
	}

	public void actionPerformed(ActionEvent e) {

		stopCellEditing();
	}

	public Component getTableCellEditorComponent(JTable table, Object obj,
			boolean isSelected, int row, int col) {
		Component c = super.getTableCellEditorComponent(table, obj, isSelected, row, col);

		if ((obj != null)) {

			JCheckBox chkBox = (JCheckBox) c;
			chkBox.setHorizontalAlignment(SwingConstants.CENTER);
			chkBox.setBackground(table.getSelectionBackground());
			chkBox.setForeground(table.getSelectionForeground());
			chkBox.setBorder(UIManager.getBorder("Table.focusCellHighlightBorder"));
		}
		return c;
	}

	public boolean isCellEditable(EventObject e) {
		if (e instanceof MouseEvent) {
			if (((MouseEvent) e).getClickCount() >= getClickCountToStart())
				return true;
		}

		return false;
	}

	public boolean shouldSelectCell(EventObject e) {
		return true;
	}

	public boolean stopCellEditing() {
		fireEditingStopped();
		return true;
	}

	public void cancelCellEditing() {
	}
}