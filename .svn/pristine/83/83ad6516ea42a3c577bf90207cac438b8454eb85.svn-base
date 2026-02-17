/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JComboBox;
import javax.swing.JTable;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.common.util.NVPair;

/**
 * Class CscComboBoxEditor
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961 */

public final class CscComboBoxEditor extends CscBaseCellEditor implements
        MouseListener, ActionListener, ItemListener {

	public static final int TYPE_STRING = 0;

	public static final int TYPE_INTEGER = 1;

	public static final int TYPE_LONG = 2;

	public static final int TYPE_DOUBLE = 3;

	public static final int TYPE_DATE = 4;

	public static final int TYPE_BOOLEAN = 5;

	private JComboBox _cb;

	private int _type;

	private int _col;

	private int _row;

	private short _maxChars;

	private static Log _log = PWClientLogManager.getLog();

	private CscString _obj;

	private boolean _valueChanged;

	private boolean _cascadeChanges;

	// private boolean _convertAsterisksToHighValues;

	private String _startingValue;

	private String _initialValue;

	private CscTable _table;

//	private String transValue = "";

	NVPair XL = null;

	private boolean isProjectSame = true;

	private String _auditProject = "";

	private boolean isWildCardColumn = false;

	/**
	 * Constructor CscComboBoxEditor
	 * 
	 * @param cb
	 * @param type
	 * @param maxChars
	 * @param table
	 * @param cascadeChanges
	 */

	public CscComboBoxEditor(JComboBox cb, int type, short maxChars,
	        CscTable table, boolean cascadeChanges) {

		super(cb);
		_cb = cb;
		_type = type;
		_maxChars = maxChars;
		_table = table;
		_cascadeChanges = cascadeChanges;
		_cb.addItemListener(this);
		// _cb.addActionListener(this);
	}

	public CscComboBoxEditor(JComboBox cb, int type, short maxChars,
	        CscTable table, boolean cascadeChanges, boolean isWildCardColumn) {
		super(cb);
		_cb = cb;
		_type = type;
		_maxChars = maxChars;
		_table = table;
		_cascadeChanges = cascadeChanges;
		_cb.addItemListener(this);
		// _cb.addActionListener(this);
		this.isWildCardColumn = isWildCardColumn;
	}

	/**
	 * Method mouseClicked
	 * 
	 * @param e
	 */

	public void mouseClicked(MouseEvent e) {
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
	}

	/**
	 * Method itemStateChanged
	 * 
	 * @param e
	 */

	public void itemStateChanged(java.awt.event.ItemEvent e) {

		if ((e.getStateChange() == ItemEvent.SELECTED) && (XL != null)) {
			if (!isProjectSame) {
				CscModalDialog.showError("The row cannot be changed because it belongs to "
				                + _auditProject + " project.", "Project Conflict");
				_cb.removeItemListener(this);
				_cb.setSelectedItem(XL);
				_cb.addItemListener(this);
				isProjectSame = true;
				_auditProject = "";
			} else {
				NVPair nvp = (NVPair) _cb.getSelectedItem();
				String value = nvp.getValue();
				if (value.length() > _maxChars) {
					errorDialog("Size of (" + value.length() + ") > "
					        + _maxChars + "\nVALUE IS RESET");
					_cb.removeItemListener(this);
					_cb.setSelectedItem(XL);
					_cb.addItemListener(this);
				}
			}
		}
	}

	/**
	 * Method mouseEntered
	 * 
	 * @param e
	 */

	public void mouseEntered(MouseEvent e) {
	}

	/**
	 * Method mouseExited
	 * 
	 * @param e
	 */

	public void mouseExited(MouseEvent e) {
	}

	/**
	 * Method mousePressed
	 * 
	 * @param e
	 */

	public void mousePressed(MouseEvent e) {
	}

	/**
	 * Method mouseReleased
	 * 
	 * @param e
	 */

	public void mouseReleased(MouseEvent e) {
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
			VerticalTable vTable = (VerticalTable) table;
			col = rowNo;
			rowNo = vTable.getMainRow();
			table = vTable.getMainTable();
		}

		if ((obj != null) && (obj instanceof CscString)) {
			_col = col;
			_row = rowNo;
			_obj = (CscString) obj;
			_startingValue = _obj.toString();
			_initialValue = _obj.getInitialValue();
			// _convertAsterisksToHighValues = _obj
			// .getConvertAsterisksToHighValues();
			NVPair nvp = (NVPair) _cb.getItemAt(0);

			nvp.setName(_obj.getTranslatedValue());
			nvp.setValue(_obj.getValue());
			_cb.setSelectedIndex(0);

			//transValue = nvp.getName();
			XL = nvp;

			Row row = ((CscTableModel) table.getModel()).getRow(rowNo);

			if (row.hasAuditInfo()) {
				if (_table.getProject().trim().equals(row.getAuditProject())) {
					isProjectSame = true;
				} else {
					isProjectSame = false;
					_auditProject = row.getAuditProject();
				}
			}

			// 
			// if( _log != null )
			// _log.write( CscTable.LOG_INDEX, "CscComboBoxEditor initial value:
			// " + _initialValue );
		}

		return c;
	}

	/**
	 * Method getCellEditorValue
	 * 
	 * @return
	 */

	public Object getCellEditorValue() {

		if (_cb.getSelectedIndex() == 0) {
			return _obj;
		}

		Object obj = null;
		NVPair nvp = (NVPair) _cb.getSelectedItem();
		String value = nvp.getValue();
		String translation = nvp.getName();
		String str = "";

		try {
			switch (_type) {

				case TYPE_STRING:
					CscString o1 = new CscString(value, _maxChars,
					        isWildCardColumn);

					o1.setTranslatedValue(translation);
					o1.setInitialValue(_initialValue);
					// o1
					// .setConvertAsterisksToHighValues(_convertAsterisksToHighValues);
					String finalValue = o1.toDBString(false);
					String initialValue = o1.toDBString(true);

					_log.debug("CscComboBoxEditor final value: " + finalValue);
					_log.debug("CscComboBoxEditor initial value: "
					        + initialValue);

					if (!_startingValue.equals(finalValue)) {
						_valueChanged = true;
						o1.setDirty(true);
					} else {
						_valueChanged = false;
					}

					obj = o1;

					str = o1.getInitialValue();

					if (_valueChanged && _cascadeChanges) {
						_valueChanged = _table._model.cascadeChanges(_row, _col, value,
						        translation);
					}
					break;
				default:
					break;
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);

		}
		return obj;
	}
}
