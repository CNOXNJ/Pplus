/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Hashtable;

import javax.swing.*;
import javax.swing.table.TableCellEditor;

import com.csc.fsg.life.pw.client.util.AutoCompletion;
import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.common.rules.*;

/* Modifications: T0091, WMABASEIXI-3501 */

/**
 * Class CscIntegerColumn
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscIntegerColumn extends CscColumn {

	private NumberFormat _format;

	private NumberFormat _dbformat;

	/**
	 * Constructor CscIntegerColumn
	 * 
	 * @param modelIndex
	 * @param table
	 * @param line
	 * @param delim
	 * @param sqlTypes
	 * @param filter
	 * @param rulesMgr
	 * @param errorIcon
	 * @throws AssertionException
	 * @throws DataException
	 * @throws IllegalArgumentException
	 */

	public CscIntegerColumn(int modelIndex, CscTable table, String line,
	        char delim, Hashtable<String, Integer> sqlTypes, String filter, RulesMgr rulesMgr,
	        ImageIcon errorIcon) throws IllegalArgumentException,
	         DataException {

		super(modelIndex, table, line, delim, sqlTypes, filter, rulesMgr,
		        errorIcon);

		_dbformat = NumberFormat.getNumberInstance();
		_dbformat.setParseIntegerOnly(true);
		_dbformat.setGroupingUsed(false);
		_dbformat.setMaximumIntegerDigits(_dbLen);
		_dbformat.setMinimumIntegerDigits(_dbLen);

		SpecialHandling sh = SpecialHandling.getInstance();
		boolean useGrouping = sh.isGroupingAllowed(_table.getName(), _name);
		_format = NumberFormat.getNumberInstance();
		_format.setGroupingUsed(useGrouping);
		_format.setParseIntegerOnly(true);

		CscIntegerRenderer r = new CscIntegerRenderer(getTooltip());

		r.setErrorIcon(_errorIcon);
		setCellRenderer(r);

		setCellEditor(createEditor());
	}

	/**
	 * Method createCellObject
	 * 
	 * @param value
	 * @return
	 * @throws AssertionException
	 * @throws DataException
	 * @throws IllegalArgumentException
	 * @throws NumberFormatException
	 * @throws ParseException
	 */

	public Object createCellObject(String value) throws ParseException,
	        NumberFormatException, IllegalArgumentException, DataException,
	        AssertionException {

		CscInteger obj = null;

		try {
			if (isBounded()) {
				obj = new CscInteger(value, _dbformat, _format, _ranges);
			}else if (hasValues()) {
			   
			    obj = new CscInteger(value, _dbformat, _format);
				String transValue = getTranslation(value);

				if (transValue == null && !isHidden()) {
					obj.setError("Allowable Value Constraints");
					obj.setTranslatedValue(value);
				} else
					obj.setTranslatedValue(transValue);
			}
			else {
				obj = new CscInteger(value, _dbformat, _format);
			}
		} catch (DataException e) {
			e.printStackTrace();
			e.setColName(_name);
			e.setColType(CscTableModel.sqlTypeAsString(_type));
			throw e;
		}

		return obj;
	}

	/**
	 * Method addRange
	 * 
	 * @param min
	 * @param max
	 * @throws DataException
	 */

	public void addRange(String min, String max) throws DataException {
		_ranges.add(new IntegerRange(min, max));
	}

	private TableCellEditor createEditor() {

		TableCellEditor editor = null;

		if (hasValues()) {
			// WMABASEIXI-3501 - remove WizAutoComplete logic
			JComboBox combo = createComboBox();
			// all drop-list combo-boxes are now auto-complete.
			combo.removeItemAt(0);
			AutoCompletion.enable(combo);
			editor = new CscAutoComboBoxEditor(combo, _table,
			        false,CscComboBoxEditor.TYPE_INTEGER);
		} else {
			editor = new CscIntegerEditor(isRequired(), _dbLen);
		}

		return editor;
	}
}
