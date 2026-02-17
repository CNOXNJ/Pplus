/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.text.ParseException;
import java.util.Hashtable;

import javax.swing.*;
import javax.swing.table.TableCellEditor;

import com.csc.fsg.life.common.util.*;
import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.util.AutoCompletion;
import com.csc.fsg.life.pw.common.rules.RulesMgr;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.AssertionException;

/* Modifications: T0091, WMABASEIXI-3501 */

public final class CscStringColumn extends CscColumn {

	private boolean _cascadeChanges;

	private int _modelIndex;

	public CscStringColumn(int modelIndex, CscTable table, String line,
	        char delim, Hashtable<String, Integer> sqlTypes, String filter, RulesMgr rulesMgr,
	        ImageIcon errorIcon) throws IllegalArgumentException,
	         DataException {

		super(modelIndex, table, line, delim, sqlTypes, filter, rulesMgr,
		        errorIcon);

		_modelIndex = modelIndex;
		_cascadeChanges = _table.cascadeChanges(_name);

		CscStringRenderer renderer = new CscStringRenderer(getTooltip());

		renderer.setErrorIcon(_errorIcon);
		setCellRenderer(renderer);

		setCellEditor(createEditor());
	}

	public void setCascadeChanges(boolean cascadeChanges) {
		_cascadeChanges = cascadeChanges;
	}

	public Object createCellObject(String value) throws ParseException,
	        NumberFormatException, IllegalArgumentException, DataException,
	        AssertionException {

		if (value == "") {
			value = " ";
		}

		CscString obj = new CscString(value, _dbLen, false);
		if (obj.isBlank() && isRequired()) {
			DataException e = new DataException("required field is blank");
			e.setColName(_name);
			e.setColType(CscTableModel.sqlTypeAsString(_type));
			throw e;
		}

		if (hasValues()) {
			if (ClientConfig.getInstance().isCompDesigner()){
				if(_name.equalsIgnoreCase("COMPANY_CODE")){
					if(value.equalsIgnoreCase(Constants.MASTER_COMPANY_CODE)){
						obj.setTranslatedValue(Constants.MASTER_COMPANY_CODE);
						return obj;
					}
				}
			}
				
			String transValue = getTranslation(value);

			if (transValue == null && !isHidden()) {
				obj.setError("Allowable Value Constraints");
				obj.setTranslatedValue(value);
			} else
				obj.setTranslatedValue(transValue);
		}

		return obj;
	}

	public void addRange(String min, String max) {
	}

	private TableCellEditor createEditor() {

		TableCellEditor editor = null;

		if (hasValues()) {
			JComboBox combo = createComboBox();
			// WMABASEIXI-3501 - remove WizAutoComplete logic, add isNoAutoComplete logic
			if (isNoAutoComplete()) {
				combo.removeItemAt(0);
				editor = new CscComboBoxEditor(combo,
						CscComboBoxEditor.TYPE_STRING, _dbLen, _table,
						_cascadeChanges);
			} else {
				// all drop-list combo-boxes are now auto-complete.
				combo.removeItemAt(0);
				AutoCompletion.enable(combo);
				editor = new CscAutoComboBoxEditor(combo, _table,
				        _cascadeChanges,CscComboBoxEditor.TYPE_STRING);
			}

		} else { // WMA TT SPR# 536 - Allow mixed case
			editor = new CscStringEditor(isRequired(), _dbLen, _cascadeChanges,
			        _modelIndex, _table, isMixedCase());
		}

		return editor;
	}

}
