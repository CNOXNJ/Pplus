/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/* Modifications: CCCV-E552 */

/**
 * Class CscBooleanEditor
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscBooleanEditor extends CscBaseCellEditor implements
        ActionListener {

	private JCheckBox _checkbox;

	private CscBoolean _obj;

	/**
	 * Constructor CscBooleanEditor
	 */

	public CscBooleanEditor() {

		super(new JCheckBox());
		_checkbox = (JCheckBox) getComponent();
		_checkbox.addActionListener(this);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		if (_obj != null) {
			_obj.setValue(_checkbox.isSelected());
		}

		stopCellEditing();
	}

	/**
	 * Method getTableCellEditorComponent
	 * 
	 * @param table
	 * @param obj
	 * @param isSelected
	 * @param row
	 * @param col
	 * @return
	 */

	public Component getTableCellEditorComponent(JTable table, Object obj,
	        boolean isSelected, int row, int col) {

		Component c = super.getTableCellEditorComponent(table, obj, isSelected,
		        row, col);

		if ((obj != null) && (obj instanceof CscBoolean)) {
			_obj = (CscBoolean) obj;

			((JCheckBox) c).setSelected(_obj.getValue());
			if (table instanceof VerticalTable)
				((JCheckBox) c).setHorizontalAlignment(SwingConstants.LEFT);
			else
				((JCheckBox) c).setHorizontalAlignment(SwingConstants.CENTER);

			//((JCheckBox) c).setBackground(table.getSelectionBackground());
			//((JCheckBox) c).setForeground(table.getSelectionForeground());
			// ( (JCheckBox) c).setBackground( isSelected ?
			// table.getSelectionBackground() : table.getBackground() );
			// ( (JCheckBox) c).setForeground( isSelected ?
			// table.getSelectionForeground() : table.getForeground() );
			// ( (JCheckBox) c).setFont( table.getFont() );
			((JCheckBox) c).setBorder(UIManager
			        .getBorder("Table.focusCellHighlightBorder"));
		}

		return c;
	}

	/**
	 * Method getCellEditorValue
	 * 
	 * @return
	 */

	public Object getCellEditorValue() {
		return _obj;
	}

	/**
	 * Method isCellEditable
	 * 
	 * @param e
	 * @return
	 */

	public boolean isCellEditable(EventObject e) {

		if (e instanceof MouseEvent) {
			if (((MouseEvent) e).getClickCount() >= getClickCountToStart()) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Method shouldSelectCell
	 * 
	 * @param e
	 * @return
	 */

	public boolean shouldSelectCell(EventObject e) {
		return true;
	}

	/**
	 * Method stopCellEditing
	 * 
	 * @return
	 */

	public boolean stopCellEditing() {

		fireEditingStopped();
		return true;
	}

	/**
	 * Method cancelCellEditing
	 */

	public void cancelCellEditing() {
	}
}
