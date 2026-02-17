/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.text.ParseException;
import java.util.Hashtable;

import javax.swing.ImageIcon;
import javax.swing.table.TableCellEditor;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.common.rules.RulesMgr;

/* Modifications: T0091 */

/**
 * Class CscDateColumn
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscDateColumn extends CscColumn {

	private static CscDateRenderer _renderer = new CscDateRenderer();

	private boolean _useYYYY_MM_DD;

	private boolean _cascadeChanges;

	private int _modelIndex;

	/**
	 * Constructor CscDateColumn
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
	 * @throws ParseException
	 */

	public CscDateColumn(int modelIndex, CscTable table, String line,
	        char delim, Hashtable<String, Integer> sqlTypes, String filter, RulesMgr rulesMgr,
	        ImageIcon errorIcon) throws  
	        DataException {

		super(modelIndex, table, line, delim, sqlTypes, filter, rulesMgr,
		        errorIcon);

		_modelIndex = modelIndex;
		_cascadeChanges = _table.cascadeChanges(_name);
		_renderer.setErrorIcon(_errorIcon);

		setCellRenderer(_renderer);
		setCellEditor(createEditor());
	}

	/**
	 * Method setUseYYYY_MM_DD
	 * 
	 * @param useYYYY_MM_DD
	 */

	public void setUseYYYY_MM_DD(boolean useYYYY_MM_DD) {
		_useYYYY_MM_DD = useYYYY_MM_DD;
	}

	/**
	 * Method setCascadeChanges
	 * 
	 * @param cascadeChanges
	 */

	public void setCascadeChanges(boolean cascadeChanges) {
		_cascadeChanges = cascadeChanges;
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

		CscDate obj = null;

		try {
			obj = new CscDate(value);
			obj.setUseYYYY_MM_DD(_useYYYY_MM_DD);

			if (obj.isBlank() && isRequired() && !isHidden()) {
				throw new DataException(
				        "required field is blank or contains all spaces");
			}
		} catch (DataException e) {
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
	 */

	public void addRange(String min, String max) {
	}

	private TableCellEditor createEditor() {

		TableCellEditor editor = null;
		short len = (short) (_dbLen + 2);

		if (hasValues()) {
			editor = new CscComboBoxEditor(createComboBox(),
			        CscComboBoxEditor.TYPE_DATE, len, _table, false);
		} else {
			editor = new CscDateEditor(isRequired(), len, _cascadeChanges,
			        _modelIndex, _table);
		}

		return editor;
	}
}
