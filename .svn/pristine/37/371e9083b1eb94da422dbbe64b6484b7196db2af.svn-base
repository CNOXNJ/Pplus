package com.csc.fsg.life.xg.ui.xgtable;

import java.awt.Component;
import java.awt.event.*;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.clientutils.JTextFieldFilter;

public final class XGStringEditor
	extends DefaultCellEditor
	implements FocusListener {

	private static final long serialVersionUID = 6685937064329044673L;
	private short maxChars;
	private TableEditorComponent tf;
	private XGTableString xgTableString;
	private String initialValue;
	private int row, col;

	public XGStringEditor(short maxChars) {
		super(new TableEditorComponent());
		this.maxChars = maxChars;
		init();
	}
	private void init() {
		setClickCountToStart(1);
		tf = (TableEditorComponent) getComponent();
		JTextFieldFilter doc =
			new JTextFieldFilter(
				JTextFieldFilter.ALPHA_NUMERIC + "~!@#$%^&*()_+-:; .,?");
		doc.setMaximunLength(maxChars);
		tf.setDocument(doc);
		tf.addFocusListener(this);
	}

	public Component getTableCellEditorComponent(
		JTable table,
		Object obj,
		boolean isSelected,
		int row,
		int col) {

		Component component =
			super.getTableCellEditorComponent(table, obj, isSelected, row, col);

		if ((obj != null) && (obj instanceof XGTableString)) {
			this.xgTableString = (XGTableString) obj;
			initialValue = this.xgTableString.toString();
			this.row = row;

			((TableEditorComponent) component).setText(initialValue);
			((TableEditorComponent) component).setHorizontalAlignment(
				SwingConstants.LEFT);
			((TableEditorComponent) component).setFont(table.getFont());
			((TableEditorComponent) component).setBorder(
				UIManager.getBorder("Table.focusCellHighlightBorder"));
		}
		return component;
	}
	public Object getCellEditorValue() {
		Object obj = super.getCellEditorValue();
		//		System.out.println("String obj :[" + obj + "]");
		xgTableString.setValue(obj.toString());
		return xgTableString;
	}
	public void focusGained(FocusEvent e) {
	}

	public void focusLost(FocusEvent e) {
		//		System.out.println("Lost");
		stopCellEditing();
	}

}
