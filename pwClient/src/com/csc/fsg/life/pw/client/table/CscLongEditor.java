/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.Component;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

/* Modifications: CCCV-E552, V-E869 */

/**
 * Class CscLongEditor
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscLongEditor extends CscBaseCellEditor implements
        FocusListener {

	private boolean _required;

	private short _maxChars;

	private int _row;

	private int _col;

	private JTextField _tf;

	private CscLong _obj;

	private String _initialValue;

	private CscTable _table;

	private VerticalTable _vtable;

	private boolean _runCalc = false;

	/**
	 * Constructor CscLongEditor
	 * 
	 * @param required
	 * @param maxChars
	 */

	public CscLongEditor(boolean required, short maxChars) {

		super(new CscTableTextField());
		_tf = (JTextField) getComponent();
		_tf.addFocusListener(this);
		_required = required;
		_maxChars = maxChars;
	}

	/**
	 * Method focusGained
	 * 
	 * @param e
	 */

	public void focusGained(FocusEvent e) {
	}

	/**
	 * Method focusLost
	 * 
	 * @param e
	 */

	public void focusLost(FocusEvent e) {

		_runCalc = false;
		if (_obj != null) {
			try {
				String s = _tf.getText().trim();
				// V-E869 - remove commas
				if ( s != null )
					s = s.replaceAll(",", "");

				if ((s == null) || (s.length() == 0)) {
					if (_required) {
						_tf.setText(_initialValue);
						errorDialog("This is a required field. The value cannot be empty.\nThe value is reset.");
					} else {
						_obj.setValue(0);
						_initialValue = "0";
						_tf.setText("0");
						_obj.setError(null);
					}
				} else if (s.startsWith("-") != true && s.length() > _maxChars) { // CCC
					// SPR#V-D145
					_tf.setText(_initialValue);
					errorDialog("Size of (" + s + ") > " + _maxChars
					        + "\nValue is reset.");
				} else if (s.startsWith("-") == true
				        && s.length() > (_maxChars + 1)) {
					_tf.setText(_initialValue);
					errorDialog("Size of (" + s + ") > " + _maxChars
					        + "\nValue is reset.");
				} else {
					long value = Long.parseLong(s);

					if (_obj.isBounded()) {
						if (_obj.isValueValid(value)) {
							_obj.setValue(value);
							_initialValue = _obj.toString();
							_tf.setText(_obj.toString());
							_runCalc = true;
							_obj.setError(null);
						} else {
							_tf.setText(_initialValue);
							errorDialog("Invalid Input.\nValue is reset.");
						}
					} else {
						_obj.setValue(value);
						_initialValue = _obj.toString();
						_tf.setText(_obj.toString());
						_runCalc = true;
						_obj.setError(null);
					}
				}
			} catch (Exception x) {
				_tf.setText(_initialValue);
				errorDialog("ERROR:" + x.getMessage());
			}

			stopCellEditing();

			if (_runCalc) {
				// fireTableDataChanged removes selection
				// _table._model.fireTableDataChanged();
				_table._model.fireTableRowsUpdated(_row, _row);
				if (_vtable != null)
					_vtable._model.fireTableRowsUpdated(_col, _col);
			}

		}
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

		if (table instanceof VerticalTable) {
			_vtable = (VerticalTable) table;
			col = row;
			row = _vtable.getMainRow();
			table = _vtable.getMainTable();
		} else {
			_vtable = null;
		}

		if ((obj != null) && (obj instanceof CscLong)) {
			_obj = (CscLong) obj;
			_initialValue = _obj.toString();
			_row = row;
			_col = col;

			((JTextField) c).setText(_initialValue);
			if (_vtable != null)
				((JTextField) c).setHorizontalAlignment(SwingConstants.LEFT);
			else
				((JTextField) c).setHorizontalAlignment(SwingConstants.RIGHT);

			//((JTextField) c).setBackground(table.getSelectionBackground());
			//((JTextField) c).setForeground(table.getSelectionForeground());
			((JTextField) c).setFont(table.getFont());
			((JTextField) c).setBorder(UIManager
			        .getBorder("Table.focusCellHighlightBorder"));

		}
		_table = (CscTable) table;

		return c;
	}

	/**
	 * Method getCellEditorValue
	 * 
	 * @return
	 */

	public Object getCellEditorValue() {

		_obj.setDirty(true);
		return _obj;
	}

	/**
	 * Resets cell value to the initial value.
	 */
	public void cancelCellEditing() {
		_tf.setText(_initialValue);
		stopCellEditing();
	}
}
