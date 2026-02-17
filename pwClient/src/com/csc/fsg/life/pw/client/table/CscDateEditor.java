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

import com.csc.fsg.life.pw.client.util.CscModalDialog;

/**
 * Class CscDateEditor
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961, CCCV-E552 */

public final class CscDateEditor extends CscBaseCellEditor implements
        ActionListener, FocusListener, KeyListener {

	private boolean _required;

	private boolean _cascadeChanges;

	private boolean _valueChanged;

	private boolean _useYYYY_MM_DD;

	private short _maxChars;

	private int _col;

	private int _row;

	private JTextField _tf;

	private CscDate _obj;

	private CscDate _initialValue;

	private CscTable _table;

	private VerticalTable _vtable = null;

	private boolean _isProjectSame = true;

	private String _auditProject = "";

	ActionListener action, action1;

	KeyStroke tabStroke;

	/**
	 * Constructor CscDateEditor
	 * 
	 * @param required
	 * @param maxChars
	 * @param cascadeChanges
	 * @param col
	 * @param table
	 */

	public CscDateEditor(boolean required, short maxChars,
	        boolean cascadeChanges, int col, CscTable table) {

		super(new CscTableTextField());
		_tf = (JTextField) getComponent();
		_tf.addActionListener(this);
		_required = required;
		_maxChars = maxChars;
		_cascadeChanges = cascadeChanges;
		_col = col;
		_table = table;

		_tf.addFocusListener(this);

		tabStroke = KeyStroke.getKeyStroke(KeyEvent.VK_TAB, 0);
		action = _table.getActionForKeyStroke(tabStroke);
		// this.setClickCountToStart(1);
		_tf.addKeyListener(this);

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
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
	}

	/**
	 * Method getTableCellEditorComponent
	 * 
	 * @param table
	 * @param obj
	 * @param isSelected
	 * @param rowNo
	 * @param col
	 * @return
	 */

	public Component getTableCellEditorComponent(JTable table, Object obj,
	        boolean isSelected, int rowNo, int col) {

		Component c = super.getTableCellEditorComponent(table, obj, isSelected,
		        rowNo, col);

		if (table instanceof VerticalTable) {
			_vtable = (VerticalTable) table;
			col = rowNo;
			rowNo = _vtable.getMainRow();
			table = _vtable.getMainTable();
		} else {
			_vtable = null;
		}

		Row row = ((CscTableModel) table.getModel()).getRow(rowNo);

		if (row.hasAuditInfo()) {
			if (_table.getProject().trim().equals(row.getAuditProject())) {
				_isProjectSame = true;
			} else {
				_isProjectSame = false;
				_auditProject = row.getAuditProject();
			}
		}

		if ((obj != null) && (obj instanceof CscDate)) {
			_obj = (CscDate) obj;
			String s = _obj.toString();

			_row = rowNo;

			_initialValue = (CscDate) _obj.clone();
			_useYYYY_MM_DD = _obj.getUseYYYY_MM_DD();

			((JTextField) c).setText(s);
			if (_vtable != null)
				((JTextField) c).setHorizontalAlignment(SwingConstants.LEFT);
			else
				((JTextField) c).setHorizontalAlignment(SwingConstants.CENTER);

			//((JTextField) c).setBackground(table.getSelectionBackground());
			//((JTextField) c).setForeground(table.getSelectionForeground());
			((JTextField) c).setFont(table.getFont());
			((JTextField) c).setBorder(UIManager
			        .getBorder("Table.focusCellHighlightBorder"));
		}

		return c;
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
				if (_isProjectSame) {
					try {
						String s = _tf.getText().trim();

						if ((s == null) || (s.length() == 0)) {
							if (_required) {
								_tf.setText(_initialValue.toString());
								errorDialog("This is a required field. The value cannot be empty.\nThe value is reset.");
							} else {
								CscDate value = new CscDate("");

								value.setUseYYYY_MM_DD(_useYYYY_MM_DD);

								_obj.setValue(value);
								_initialValue = value;
								_valueChanged = true;
							}
						} else if (s.length() > _maxChars) {
							_tf.setText(_initialValue.toString());
							errorDialog("Size of (" + s + ") > " + _maxChars
							        + "\nValue is reset.");
						} else {
							CscDate value = new CscDate(s);

							value.setUseYYYY_MM_DD(_useYYYY_MM_DD);

							if (_obj.toDBString(false).equals(
							        value.toDBString(false))) {
								(((CscTableModel) _table.getModel())
								        .getRow(_row)).clearDirtyBits();
							} else if (_obj.setValue(value)) {
								_obj.setDirty(true);
								_initialValue = value;
								_tf.setText(value.toString());
								_valueChanged = true;
							} // rpy start 07/25/2002 11:15:48 AM spr none
							else if (!_obj.setValue(value)
							        && !((((CscTableModel) _table.getModel())
							                .getRow(_row)).isInserted()))
							// rpy end 07/25/2002 11:15:48 AM spr none
							{
								errorDialog("Invalid Date.\nValue is reset.");
								(((CscTableModel) _table.getModel())
								        .getRow(_row)).clearDirtyBits();
							}

						}
					} catch (Exception x) {
						_tf.setText(_initialValue.toString());
						errorDialog("Invalid Date.\nValue is reset.");
					}

					stopCellEditing();
					
					try{
						if (_valueChanged && _cascadeChanges) {
							_valueChanged= _table._model.cascadeChanges(_row, _col, _initialValue
							        .toString(),null);
						}
					}catch (Exception et) {
						CscModalDialog.showError(et.getMessage(),"");
					}

					if (_valueChanged) {
						// fireTableDataChanged removes selection
						// _table._model.fireTableDataChanged();
						_table._model.fireTableRowsUpdated(_row, _row);
						if (_vtable != null)
							_vtable._model.fireTableRowsUpdated(_col, _col);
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
			}
		}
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
		_tf.setText(_initialValue.toString());
		stopCellEditing();
	}

	/**
	 * Method keyPressed
	 * 
	 * @param e
	 */

	public void keyPressed(KeyEvent e) {
	}

	/**
	 * Method keyReleased
	 * 
	 * @param e
	 */

	public void keyReleased(KeyEvent e) {
	}

	// If key Control is down, do nothing

	/**
	 * Method keyTyped
	 * 
	 * @param e
	 */

	public void keyTyped(KeyEvent e) {
	}

}
