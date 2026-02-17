package com.csc.fsg.life.pw.client.table;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.Serializable;
import javax.swing.*;
import javax.swing.table.TableCellEditor;

import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.common.util.NVPair;

/*
 * class CscAutoComboBoxEditor - A combination of CscAutoCompleteEditor and
 * CscComboBoxEditor. Used for auto-completion in table view combo boxes.
 */
/* Modifications: ENH961 */

public class CscAutoComboBoxEditor extends AbstractCellEditor implements
        ActionListener, ItemListener, TableCellEditor, Serializable {

	private JComboBox comboBox;

	private int _col;

	private int _row;

	private boolean _cascadeChanges;

	private String _startingValue;

	private String _initialValue;

	private CscTable _table;

	private boolean _isProjectSame = true;

	private String _auditProject = "";
	
	private int _type;

	public CscAutoComboBoxEditor(JComboBox comboBox, CscTable table,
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
		_cascadeChanges = cascadeChanges;
		_type = type;
		this.comboBox.addItemListener(this);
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

	/**
	 * Method itemStateChanged
	 * 
	 * @param e
	 */

	public void itemStateChanged(java.awt.event.ItemEvent e) {

		if (e.getStateChange() == ItemEvent.SELECTED) {
			if (!_isProjectSame) {
				Object tmpObj = comboBox.getSelectedItem();
				if ((tmpObj != null)
				        && !tmpObj.toString().equals(_startingValue)) {
					CscModalDialog.showError("The row cannot be changed because it belongs to "
					                + _auditProject + " project.", "Project Conflict");
					_isProjectSame = true; // why ???
					_auditProject = "";

					// reset to starting value
					int count = comboBox.getItemCount();
					for (int i = 0; i < count; i++) {
						Object item = comboBox.getItemAt(i);
						if (item.toString().equals(_startingValue)) {
							comboBox.setSelectedIndex(i);
							break;
						}
					}
				}
			}
		}
	}

	// Implementing CellEditor
	public Object getCellEditorValue() {
		// return comboBox.getSelectedItem();
		BaseObject obj = null;
		NVPair nvp = (NVPair) comboBox.getSelectedItem();
		String value = nvp.getValue();
		String finalValue = "";
		boolean _valueChanged;
		try {
		    
		    CscColumn cscColumn = (CscColumn)_table.getColumnModel().getColumn(_col);
		    obj = (BaseObject)cscColumn.createCellObject(value);
		    
            switch (_type) {

				case CscComboBoxEditor.TYPE_STRING:
				    
					CscString strObj = (CscString)obj;
					strObj.setTranslatedValue(nvp.getName());
					strObj.setInitialValue(_initialValue);
					finalValue = strObj.toString();
					obj = strObj;
					break;
					
				case CscComboBoxEditor.TYPE_INTEGER:
				    
				    CscInteger intObj = (CscInteger)obj;
					intObj.setTranslatedValue(nvp.getName());
					intObj.setInitialValue(_initialValue);
					finalValue = intObj.toString();
					obj = intObj;		
					break;	
					
				case CscComboBoxEditor.TYPE_LONG:
				    
					CscLong longObj =(CscLong)obj;
					longObj.setTranslatedValue(nvp.getName());
					longObj.setInitialValue(_initialValue);
					finalValue = longObj.toString();
					obj = longObj;
					break;	
					
				case CscComboBoxEditor.TYPE_DOUBLE:
				    
					CscDouble doubleObj = (CscDouble)obj;
					doubleObj.setTranslatedValue(nvp.getName());
					doubleObj.setInitialValue(_initialValue);
					finalValue = doubleObj.toString();
					obj = doubleObj;

					break;	
				default:
					break;
		    }
            
    		if (!_startingValue.equals(finalValue)) {
				_valueChanged = true;
				obj.setDirty(true);
			} else {
				_valueChanged = false;
			}

			if (_valueChanged && _cascadeChanges) {
				_valueChanged = _table._model.cascadeChanges(_row, _col, value, nvp.getName());
			}
			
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

		if (table instanceof VerticalTable) {
			VerticalTable vTable = (VerticalTable) table;
			column = row;
			row = vTable.getMainRow();
			table = vTable.getMainTable();
		}

		_col = column;
		_row = row;
		
		
		if (value instanceof CscString) {
		    
			CscString cscValue = (CscString) value;
			_startingValue = cscValue.toString();
			_initialValue = cscValue.getInitialValue();

			int count = comboBox.getItemCount();
			for (int i = 0; i < count; i++) {
				Object item = comboBox.getItemAt(i);
				if (item.toString().equals(cscValue.getTranslatedValue())) {
					comboBox.setSelectedIndex(i);
					break;
				}
			}
		}else  if (value instanceof CscInteger) {
			
				CscInteger cscValue = (CscInteger) value;
				_startingValue = cscValue.toString();
				_initialValue = cscValue.getInitialValue()+"";

				int count = comboBox.getItemCount();
				for (int i = 0; i < count; i++) {
					Object item = comboBox.getItemAt(i);
					if (item.toString().equals(cscValue.getTranslatedValue())) {
						comboBox.setSelectedIndex(i);
						break;
					}
				}
		}else  if (value instanceof CscDouble) {
		
			CscDouble cscValue = (CscDouble) value;
			_startingValue = cscValue.toString();
			_initialValue = cscValue.getInitialValue()+"";

			int count = comboBox.getItemCount();
			for (int i = 0; i < count; i++) {
				Object item = comboBox.getItemAt(i);
				if (item.toString().equals(cscValue.getTranslatedValue())) {
					comboBox.setSelectedIndex(i);
					break;
				}
			}
		}else  if (value instanceof CscLong) {
			CscLong cscValue = (CscLong) value;
			_startingValue = cscValue.toString();
			_initialValue = cscValue.getInitialValue()+"";

			int count = comboBox.getItemCount();
			for (int i = 0; i < count; i++) {
				Object item = comboBox.getItemAt(i);
				if (item.toString().equals(cscValue.getTranslatedValue())) {
					comboBox.setSelectedIndex(i);
					break;
				}
			}
	 }

		// note if row project same as table project
		Row rowObj = ((CscTableModel) table.getModel()).getRow(row);

		if (rowObj.hasAuditInfo()) {
			if (_table.getProject().trim().equals(rowObj.getAuditProject())) {
				_isProjectSame = true;
			} else {
				_isProjectSame = false;
				_auditProject = rowObj.getAuditProject();
			}
		}

		// setValue(value);
		return comboBox;
	}

	public Component getComponent() {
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