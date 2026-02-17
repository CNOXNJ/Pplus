package com.csc.fsg.life.xg.ui.xgtable;

import java.awt.Component;
import java.awt.event.*;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.clientutils.JTextFieldFilter;

public final class XGIntegerEditor
	extends DefaultCellEditor
	implements FocusListener {

	private static final long serialVersionUID = -5190738007912798023L;
	private TableEditorComponent tf = null;
	private short maxChars;
	//private XGInteger xgInteger = null;
	private XGTableString xgInteger = null;
	private String initialValue = null;
	private int row, col;

	public XGIntegerEditor(short maxChars) {
		super(new TableEditorComponent());
		this.maxChars = maxChars;
		init();
	}
	private void init() {
		setClickCountToStart(1);
		tf = (TableEditorComponent) getComponent();
		JTextFieldFilter doc = new JTextFieldFilter(JTextFieldFilter.NUMERIC);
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
			xgInteger = (XGTableString) obj;
			initialValue = xgInteger.toString();
			this.row = row;

			((TableEditorComponent) component).setText(initialValue);
			((TableEditorComponent) component).setHorizontalAlignment(
				SwingConstants.RIGHT);
			((TableEditorComponent) component).setFont(table.getFont());
			((TableEditorComponent) component).setBorder(
				UIManager.getBorder("Table.focusCellHighlightBorder"));
		}
		return component;
	}
	public Object getCellEditorValue() {
		Object obj = super.getCellEditorValue();
		//		System.out.println("Int obj :[" + obj + "]");

		if (obj.toString().trim().length() > 0) {
			xgInteger.setValue(obj.toString());
		} else {
			xgInteger.setValue("");
		}
		return xgInteger;
	}
	public void focusGained(FocusEvent e) {
	}

	public void focusLost(FocusEvent e) {
		//		System.out.println("Lost");
		stopCellEditing();
	}
}
