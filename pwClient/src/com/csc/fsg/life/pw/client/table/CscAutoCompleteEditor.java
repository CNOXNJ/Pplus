package com.csc.fsg.life.pw.client.table;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;
import javax.swing.*;
import javax.swing.AbstractCellEditor;
import javax.swing.JComboBox;
import javax.swing.table.TableCellEditor;

import com.csc.fsg.life.pw.common.util.NVPair;

/*
 * class CscAutoCompleteEditor - editor for auto-complete combo boxes used
 * primarily in Wizards, i.e. not in business rule table view
 */
public class CscAutoCompleteEditor extends AbstractCellEditor implements
        ActionListener, TableCellEditor, Serializable {

	private JComboBox comboBox;
	
	private int _col;

//	private int _row;
//
//	private boolean _cascadeChanges;
	
	private CscTable _table;

//	private int _type;

	public CscAutoCompleteEditor(JComboBox comboBox,CscTable table,
	        boolean cascadeChanges,int type) {
		this.comboBox = comboBox;
		this.comboBox.putClientProperty("JComboBox.isTableCellEditor",
		        Boolean.TRUE);
		// hitting enter in the combo box should stop cellediting (see below)
		this.comboBox.addActionListener(this);
		// remove the editor's border - the cell itself already has one
		((JComponent) comboBox.getEditor().getEditorComponent())
		        .setBorder(null);
		_table = table;
	//	_cascadeChanges = cascadeChanges;
	//	_type = type;
	}
	
	public CscAutoCompleteEditor(JComboBox comboBox) {
		this.comboBox = comboBox;
		this.comboBox.putClientProperty("JComboBox.isTableCellEditor",
		        Boolean.TRUE);
		// hitting enter in the combo box should stop cellediting (see below)
		this.comboBox.addActionListener(this);
		// remove the editor's border - the cell itself already has one
		((JComponent) comboBox.getEditor().getEditorComponent())
		        .setBorder(null);
	
	}
		
	// Implementing ActionListener
	public void actionPerformed(java.awt.event.ActionEvent e) {
		// Selecting an item results in an actioncommand "comboBoxChanged".
		// We should ignore these ones.

		// Hitting enter results in an actioncommand "comboBoxEdited"
		if (e.getActionCommand().equals("comboBoxEdited")) {
			stopCellEditing();
		}
	}

	// Implementing CellEditor
	public Object getCellEditorValue() {
		// return comboBox.getSelectedItem();
		BaseObject obj = null;
		NVPair nvp = (NVPair) comboBox.getSelectedItem();
		String value = nvp.getValue();
		try {
		    CscColumn cscColumn = (CscColumn)_table.getColumnModel().getColumn(_col);
		    obj = (BaseObject)cscColumn.createCellObject(value);
		    obj. setDirty(true);
		} catch (Exception ex) {

		}
		return obj;
	}

	public boolean stopCellEditing() {
		if (comboBox.isEditable()) {
			// Notify the combo box that editing has stopped (e.g. User pressed
			// F2)
			comboBox.actionPerformed(new ActionEvent(this, 0, ""));
		}
		fireEditingStopped();
		return true;
	}

	// Implementing TableCellEditor
	public java.awt.Component getTableCellEditorComponent(
	        javax.swing.JTable table, Object value, boolean isSelected,
	        int row, int column) {
	    
	    _col = column;
	//	_row = row;
		if (value instanceof CscString) {
			CscString cscValue = (CscString) value;
			int count = comboBox.getItemCount();
			for (int i = 0; i < count; i++) {
				Object item = comboBox.getItemAt(i);
				if (item.toString().equals(cscValue.getValue())) {
					comboBox.setSelectedIndex(i);
					break;
				}
			}
		}else  if (value instanceof CscInteger) {
			
			CscInteger cscValue = (CscInteger) value;
			int count = comboBox.getItemCount();
			for (int i = 0; i < count; i++) {
				Object item = comboBox.getItemAt(i);
				if (item.toString().equals(cscValue.getValue()+"")) {
					comboBox.setSelectedIndex(i);
					break;
				}
			}
		}else  if (value instanceof CscDouble) {
		
			CscDouble cscValue = (CscDouble) value;
			int count = comboBox.getItemCount();
			for (int i = 0; i < count; i++) {
				Object item = comboBox.getItemAt(i);
				if (item.toString().equals(cscValue.getValue()+"")) {
					comboBox.setSelectedIndex(i);
					break;
				}
			}
		}else  if (value instanceof CscLong) {
			CscLong cscValue = (CscLong) value;
			int count = comboBox.getItemCount();
			for (int i = 0; i < count; i++) {
				Object item = comboBox.getItemAt(i);
				if (item.toString().equals(cscValue.getValue()+"")) {
					comboBox.setSelectedIndex(i);
					break;
				}
			}
		}
			// setValue(value);
		return comboBox;
	}

	// Implementing TreeCellEditor
	// public java.awt.Component getTreeCellEditorComponent(javax.swing.JTree
	// tree, Object value, boolean isSelected, boolean expanded, boolean leaf,
	// int row) {
	// String stringValue = tree.convertValueToText(value, isSelected, expanded,
	// leaf, row, false);
	// setValue(stringValue);
	// return comboBox;
	// }
}