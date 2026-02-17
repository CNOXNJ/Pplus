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

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.common.rules.NaturalLogCalculatedField;

/**
 * Class CscDoubleEditor
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961, CCCV-E552 */

public final class CscDoubleEditor extends CscBaseCellEditor implements
		FocusListener {

	private boolean _required;

	private boolean _runCalc;

	private short _maxChars;

	private int _row;

	private int _col;

	private JTextField _tf;

	private CscDouble _obj;

	private CscTable _table;

	private VerticalTable _vtable = null;

	private String _initialValue;

	private NaturalLogCalculatedField _nlcf;

	private boolean _isProjectSame = true;

	private String _auditProject = "";

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor CscDoubleEditor
	 * 
	 * @param required
	 * @param maxChars
	 * @param table
	 * @param nlcf
	 */

	public CscDoubleEditor(boolean required, short maxChars, CscTable table,
			NaturalLogCalculatedField nlcf) {

		super(new CscTableTextField());
		_tf = (JTextField) getComponent();
		_tf.addFocusListener(this);
		_required = required;
		_maxChars = maxChars;
		_table = table;
		_nlcf = nlcf;
	}

	/**
	 * Method focusGained
	 * 
	 * @param e
	 */

	public void focusGained(FocusEvent e) {
		// _table.registerKeyboardAction(this,
		// tabStroke,JComponent.WHEN_FOCUSED);
	}

	/**
	 * Method focusLost
	 * 
	 * @param e
	 */

	public void focusLost(FocusEvent e) {

		if (!e.isTemporary()) {
			if (_obj != null) {
				_runCalc = false;

				if (_isProjectSame) {
					int sizeIncludingScale = 0;
					int noOfZeroes = 0;
					int scaleLength = _obj.getDBFormat()
							.getMaximumFractionDigits();
					try {
						String s = _tf.getText().trim();
						// remove commas
						s = s.replaceAll(",", "");
						int stringLength = s.length();
						if (stringLength != 0) {
							if (s.indexOf(".") == -1) {
								sizeIncludingScale = (stringLength )
										+ (scaleLength);
							} else {
								sizeIncludingScale = (s.substring(0,
										s.indexOf(".")).length() + 1)
										+ scaleLength;
								noOfZeroes = s.substring(s.indexOf(".") + 1)
										.length();
							}

						}

						if (s.length() == 0) {
							if (_required) {
								_tf.setText(_initialValue);
								errorDialog("This is a required field. The value cannot be empty.\nThe value is reset.");
							} else {
								_obj.setValue(0);
								_initialValue = _obj.toString();
								_tf.setText(_initialValue);
								_runCalc = true;
								_obj.setError(null);
							}
						} else if (s.startsWith("-") != true
								&& (sizeIncludingScale > _maxChars || noOfZeroes > scaleLength)) {
							_tf.setText(_initialValue);
							s = appendZeroes(s, _obj);
							if (noOfZeroes > scaleLength) {
								errorDialog("Values in decimal place of  (" + s
										+ ") > " + scaleLength
										+ "\nValue is reset.");
							} else {
								errorDialog("Size of(" + s + ") > " + _maxChars
										+ "\nValue is reset.");
							}
						} else if (s.startsWith("-") == true
								&& (sizeIncludingScale > _maxChars + 1 || noOfZeroes > scaleLength)) {
							_tf.setText(_initialValue);
							s = appendZeroes(s, _obj);
							if (noOfZeroes > scaleLength) {
								errorDialog("Values in Decimal place of  (" + s
										+ ") > " + scaleLength
										+ "\nValue is reset.");
							} else {
								errorDialog("Size of (" + s + ") > "
										+ _maxChars + "\nValue is reset.");
							}
						} else {

							// s = s.replaceAll(",", "");
							double value = Double.parseDouble(s);
							// String colName = _table.getDBColumnName(_col);

							if (_obj.isBounded()) {
								if (_obj.isValueValid(value)) {
									_obj.setValue(value);
									_initialValue = _obj.toString();
									_tf.setText(_obj.toString());
									_runCalc = true;
									_obj.setError(null);
								} else {
									_tf.setText(_initialValue);
									errorDialog("Invalid Input\n Value is reset.");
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
						errorDialog("ERROR: " + x.getMessage());
					}
				} else {
					CscModalDialog.showError("The row cannot be changed because it belongs to "
									+ _auditProject + " project.", "Project Conflict");
					(((CscTableModel) _table.getModel()).getRow(_row))
							.clearDirtyBits();
					_tf.setText(_initialValue.toString());
					_isProjectSame = true;
					_auditProject = "";
				}

				stopCellEditing();

				try {
					if ((_nlcf != null) && _runCalc) {
						_nlcf.update(_row, _table._model);
						_table._model.fireTableRowsUpdated(_row, _row);
						if (_vtable != null)
							_vtable._model.fireTableRowsUpdated(_col, _col);
					}
				} catch (Exception x) {
					_log.error(x.getMessage(), x);
				}

				if (_runCalc) {
					// fireTableDataChanged removes selection
					// _table._model.fireTableDataChanged();
					_table._model.fireTableRowsUpdated(_row, _row);
					if (_vtable != null)
						_vtable._model.fireTableRowsUpdated(_col, _col);
				}

			}
		}
	}

	private String appendZeroes(String s, CscDouble obj) {
		int maxZeroes = _obj.getDBFormat().getMaximumFractionDigits();
		if (s.indexOf(".") == -1) {
			s = s + ".";
		} else {
			maxZeroes = _obj.getDBFormat().getMaximumFractionDigits()
					- (s.substring(s.indexOf(".")).length() - 1);
		}
		for (int i = 0; i < maxZeroes; i++) {
			s = s.concat("0");
		}
		return s;
	}

//	private boolean isValidTime(String s) {
//
//		if (s.length() != 6) {
//			return false;
//		}
//		int hrs, mins, sec;
//
//		try {
//			hrs = Integer.parseInt(s.substring(0, 2));
//			mins = Integer.parseInt(s.substring(2, 4));
//			sec = Integer.parseInt(s.substring(4));
//			if ((hrs <= 23) && (mins <= 59) && (sec <= 59)) {
//				return true;
//			}
//		} catch (Exception e) {
//		}
//		return false;
//	}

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
		}

		Row rowObj = ((CscTableModel) table.getModel()).getRow(row);

		if (rowObj.hasAuditInfo()) {
			if (_table.getProject().trim().equals(rowObj.getAuditProject())) {
				_isProjectSame = true;
			} else {
				_isProjectSame = false;
				_auditProject = rowObj.getAuditProject();
			}
		}

		if ((obj != null) && (obj instanceof CscDouble)) {
			_obj = (CscDouble) obj;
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