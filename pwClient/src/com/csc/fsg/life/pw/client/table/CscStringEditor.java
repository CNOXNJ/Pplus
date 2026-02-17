/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.event.*;
import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.common.util.*;

/**
 * Class CscStringEditor
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961, CCCV-E552 */

public final class CscStringEditor extends CscBaseCellEditor implements
        FocusListener, KeyListener {
	// implements FocusListener {

	private int _col;

	private int _row;

	private boolean _required;

	private boolean _cascadeChanges;

	private boolean _valueChanged;

	private short _maxChars;

	private JTextField _tf;

	private CscString _obj;

	private String _initialValue;

	private CscTable _table;

	private VerticalTable _vtable = null;

	private boolean _isProjectSame = true;

	private String _auditProject = "";

	private boolean _mixedCase = true; // WMA TT SPR# 536

	ActionListener action;

	KeyStroke tabStroke;

	// private boolean _convertAsterisksToHighValues; //SRAMAM 08/2 HIGHVALUE
	// SUPPORT

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor CscStringEditor
	 * 
	 * @param required
	 * @param maxChars
	 * @param cascadeChanges
	 * @param col
	 * @param table
	 */

	public CscStringEditor(boolean required, short maxChars,
	        boolean cascadeChanges, int col, CscTable table) {
		this(required, maxChars, cascadeChanges, col, table, false); // WMA
		// TT
		// SPR#
		// 536
	}

	// WMA TT SPR# 536 - Allow Mixed Case
	public CscStringEditor(boolean required, short maxChars,
	        boolean cascadeChanges, int col, CscTable table, boolean mixedCase) {

		super(new CscTableTextField());
		_tf = (JTextField) getComponent();

		_required = required;
		_maxChars = maxChars;
		_cascadeChanges = cascadeChanges;
		_col = col;
		_table = table;
		_mixedCase = mixedCase;
		_tf.addFocusListener(this);

		tabStroke = KeyStroke.getKeyStroke(KeyEvent.VK_TAB, 0);
		action = _table.getActionForKeyStroke(tabStroke);
		_tf.addKeyListener(this);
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

		if ((!e.isTemporary()) && (_obj != null)) {
			if (_isProjectSame) {
				try {
					String s; // WMA TT SPR# 536
					if (_mixedCase) {
						s = Utils.safeTrim(_tf.getText());
					} else {
						s = Utils.safeTrim(_tf.getText()).toUpperCase();
					}

					if ((s == null) || (s.length() == 0)) {
						if (_required) {
							_tf.setText(_initialValue);
							errorDialog("This is a required field. The value cannot be empty.\nThe value is reset.");
						} else {
							_obj.setValue(" ");
							_initialValue = " ";
							_tf.setText(" ");
							_valueChanged = true;
							_obj.setError(null);
						}
					} else if (s.length() > _maxChars) {
						_tf.setText(_initialValue);
						errorDialog("Size of (" + s + ") > " + _maxChars
						        + "\nValue is reset.");
					} else {
						if (isValid(s)) {
							_obj.setValue(s);
							// _obj.setConvertAsterisksToHighValues(_convertAsterisksToHighValues);
							// //SRAMAM 08/2 HIGHVALUE SUPPORT
							_initialValue = s;
							_valueChanged = true;
							_obj.setError(null);
						} else {
							// disallow invalid values
							_tf.setText(_initialValue);
							errorDialog("Contains invalid char(s)\n Value is reset.");
						}
					}
				} catch (Exception x) {
					_log.error(x.getMessage(), x);
					_tf.setText(_initialValue);
				}
			} else {
				CscModalDialog.showError("The row cannot be changed because it belongs to "
				                + _auditProject + " project.", "Project Conflict");
				((CscTableModel) _table.getModel()).getRow(_row)
				        .clearDirtyBits();
				_tf.setText(_initialValue.toString());
				_isProjectSame = true;
				_auditProject = "";
			}
		}
		stopCellEditing();
		try{
			if (_valueChanged && _cascadeChanges) {
				_valueChanged = _table._model.cascadeChanges(_row, _col, _initialValue,null);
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
	}

	/**
	 * Method isValid
	 * 
	 * @param value
	 * @return
	 */

	public boolean isValid(String value) {

		if (!Constants.NO_VALIDATION_ON_TABLE_COLS.contains(_table.getId()
		        + "~" + _table.getDBColumnName(_col))) {
			for (int i = 0; i < value.length(); i++) {
				if (!Character.isLetterOrDigit(value.charAt(i))
				        // start rpy 04/04/2002 10:59:53 AM spr 2252 etc
				        && (value.charAt(i) != '*') && (value.charAt(i) != ' ')
				        && (value.charAt(i) != '/' // to support N/A in table
				        // pointers
				        ) && (value.charAt(i) != '-') // for mony on
				// 05/20/2003
				// end rpy 04/04/2002 10:59:53 AM spr 2252 etc
				) {
					return false;
				}
			}
		}
		return true;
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

		Row rowObj = ((CscTableModel) table.getModel()).getRow(row);

		if (rowObj.hasAuditInfo()) {
			if (_table.getProject().trim().equals(rowObj.getAuditProject())) {
				_isProjectSame = true;
			} else {
				_isProjectSame = false;
				_auditProject = rowObj.getAuditProject();
			}
		}

		if ((obj != null) && (obj instanceof CscString)) {
			_obj = (CscString) obj;
			_initialValue = _obj.toString();
			_row = row;

			// _convertAsterisksToHighValues =
			// _obj.getConvertAsterisksToHighValues(); //SRAMAM 08/2 HIGHVALUE
			// SUPPORT

			((JTextField) c).setText(_initialValue);
			((JTextField) c).setHorizontalAlignment(SwingConstants.LEFT);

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

	// WMA TT SPR# 536 - Method stubs for keylistener
	public void keyPressed(KeyEvent ke) {
		if (ke.getModifiers()==ActionEvent.CTRL_MASK && ke.getKeyCode()==KeyEvent.VK_P){
			try{
				StringSelection s = (StringSelection)_table.getClipBoardContents();
				if (s!=null) {
					DataFlavor dataFlavor[] = s.getTransferDataFlavors();
					String obj1 = (String)s.getTransferData(dataFlavor[0]);
					// V1 SPR 62 - only do substring if > 16
					if ( obj1.length() > 16 )
						obj1 = obj1.substring(0,16);
					_tf.setText(obj1);
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public void keyReleased(KeyEvent e) {
	}

	public void keyTyped(KeyEvent e) {
	}

}
