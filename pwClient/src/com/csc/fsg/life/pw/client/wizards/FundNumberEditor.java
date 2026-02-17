package com.csc.fsg.life.pw.client.wizards;

import java.awt.Component;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;

import com.csc.fsg.life.pw.client.table.CscBaseCellEditor;
import com.csc.fsg.life.pw.client.table.CscString;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.table.CscTableModel;
import com.csc.fsg.life.pw.client.table.Row;
import com.csc.fsg.life.pw.client.util.CscModalDialog;

/* Modifications: ENH961 */

public class FundNumberEditor extends CscBaseCellEditor implements
        FocusListener {

	private static final int COMPANY_COL = 0;

	private int _row;

	private JTextField _tf;

	private FundMainPage _page;

	private CscTable _table;

	private CscString _obj;

	/**
	 * Constructor FundNumberEditor
	 * 
	 * @param required
	 * @param maxChars
	 * @param cascadeChanges
	 * @param col
	 * @param table
	 */

	public FundNumberEditor(FundMainPage page, CscTable table) {

		super(new JTextField());
		_tf = (JTextField) getComponent();
		_page = page;
		_table = table;
		_tf.addFocusListener(this);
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

		if (!e.isTemporary()) {
			Row rowObj = ((CscTableModel) _table.getModel()).getRow(_row);
			String company = ((CscString) rowObj.getColumn(COMPANY_COL))
			        .getValue();
			String sFund = _tf.getText().trim();
			if (sFund.length() > 0) {
				int start = Integer.parseInt(sFund);

				// check against max
				if (start > _page.maxFundNum) {
					int first = _page.getNextFundNum(company, 1);
					if (first == -1) {
						CscModalDialog.showError("No Fund numbers are available.",
						        "Add New Fund Wizard");
					} else {
						String sFirstNum = Integer.toString(first);
						CscModalDialog.showError("The maximum fund number is " + _page.maxFundNum + ".\n"
						                        + "The Fund Number field will be filled in with the first available fund number ("
						                        + sFirstNum + ").",
						                "Add New Fund Wizard");
						_tf.setText(sFirstNum);
						sFund = sFirstNum;
					}
				} else {
					// ensure fund doesn't exist
					int next = _page.getNextFundNum(company, start);
					if (next == -1) {
						CscModalDialog.showError("No Fund numbers are available.",
						        "Add New Fund Wizard");
					} else if (next != start) {
						String sNextNum = Integer.toString(next);
						CscModalDialog.showError("The fund number " + sFund + " already exists.\n"
						                        + "The Fund Number field will be filled in with the next available fund number ("
						                        + sNextNum + ").", "Add New Fund Wizard");
						_tf.setText(sNextNum);
						sFund = sNextNum;
					}
				}
			}
			_obj.setValue(sFund);
			((CscTableModel) (_table.getModel())).fireTableDataChanged();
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

		if ((obj != null) && (obj instanceof CscString)) {
			_obj = (CscString) obj;
			_row = row;

			((JTextField) c).setBackground(table.getSelectionBackground());
			((JTextField) c).setForeground(table.getSelectionForeground());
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

}
