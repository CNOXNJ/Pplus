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
import com.csc.fsg.life.pw.common.rules.NaturalLogCalculatedField;
import com.csc.fsg.life.pw.common.rules.RulesMgr;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;

/* Modifications: T0091, WMABASEIXI-3501 */

/**
 * Class CscDoubleColumn
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscDoubleColumn extends CscColumn {

	private NumberFormat _format;

	private NumberFormat _dbformat;

	/**
	 * Constructor CscDoubleColumn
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

	public CscDoubleColumn(int modelIndex, CscTable table, String line,
			char delim, Hashtable<String, Integer> sqlTypes, String filter, RulesMgr rulesMgr,
			ImageIcon errorIcon) throws IllegalArgumentException,
			 DataException {

		super(modelIndex, table, line, delim, sqlTypes, filter, rulesMgr,
				errorIcon);

		int left = _dbLen - _scale;
		SpecialHandling sh = SpecialHandling.getInstance();
		boolean useGrouping = sh.isGroupingAllowed(_table.getName(), _name);

		_format = NumberFormat.getNumberInstance();
		_format.setGroupingUsed(useGrouping);
		_format.setMinimumFractionDigits(_scale);
		_format.setMaximumFractionDigits(_scale);
		_format.setMaximumIntegerDigits(left);

		_dbformat = NumberFormat.getNumberInstance();
		_dbformat.setGroupingUsed(false);
		_dbformat.setMinimumFractionDigits(_scale);
		_dbformat.setMaximumFractionDigits(_scale);
		_dbformat.setMaximumIntegerDigits(left);
		_dbformat.setMinimumIntegerDigits(left);

		String tooltip = getTooltip();

		if (isTimeField(_table.getName(), _name)) {
			tooltip = "max length:6 format: hhmmss";
		}
		CscDoubleRenderer r = new CscDoubleRenderer(tooltip);

		r.setErrorIcon(_errorIcon);
		setCellRenderer(r);

		NaturalLogCalculatedField nlcf = null;//sh.getNaturalLogCalculation(_table.getName(), _name);

		setCellEditor(createEditor(nlcf));
	}

	private boolean isTimeField(String ddl, String colName) {

		if (ddl.equals("T116X") && colName.equals("END_OF_DAY")) {
			return true;
		}
		return false;
	}

	/**
	 * Method createCellObject
	 * 
	 * @param value
	 * @return
	 * @throws AssertionException
	 * @throws DataException
	 * @throws DataException
	 * @throws IllegalArgumentException
	 * @throws NumberFormatException
	 * @throws ParseException
	 */

	public Object createCellObject(String value) throws ParseException,
			NumberFormatException, IllegalArgumentException, DataException,
			AssertionException, DataException {

		CscDouble obj = null;

		try {
			if (isBounded()) {
				obj = new CscDouble(value, _format, _dbformat, _ranges);
				if (isHidden() && obj.hasError())
					obj.setError(null); // NO constraints for hidden columns
			}
			 else if( hasValues() )
			 {
				    obj = new CscDouble(value, _dbformat, _format);
					String transValue = getTranslation(value);

					if (transValue == null && !isHidden()) {
						obj.setError("Allowable Value Constraints");
						obj.setTranslatedValue(value);
					} else
						obj.setTranslatedValue(transValue);
			 }
			else {
				obj = new CscDouble(value, _format, _dbformat);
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
	 * @throws DataException
	 */

	public void addRange(String min, String max) throws DataException {
		_ranges.add(new DoubleRange(min, max, _dbLen, _scale));
	}

	/**
	 * Method getTooltip
	 * 
	 * @return
	 */

	protected String getTooltip() {
		short len;
		if (isReadOnly() || hasValues()) {
			return null;
		}

		StringBuffer sb = new StringBuffer(160);
		// account for decimal point and commas
		if (_scale > 0)
			len = (short) (_dbLen + 1);
		else
			len = _dbLen;
		sb.append("max size: ");
		sb.append(len);

		if (_ranges != null) {
			sb.append(", valid range(s): ");

			int size = _ranges.size();

			for (int i = 0; i < size; i++) {
				Object obj = _ranges.get(i);

				sb.append(obj.toString());

				if (i < size - 1) {
					sb.append(", ");
				}
			}
		}

		return sb.toString();
	}

	private TableCellEditor createEditor(NaturalLogCalculatedField nlcf) {

		TableCellEditor editor = null;
		short len;
		// account for decimal point and commas
		if (_scale > 0)
			len = (short) (_dbLen + 1);
		else
			len = _dbLen;

		if (hasValues()) {
			// WMABASEIXI-3501 - remove WizAutoComplete logic
			JComboBox combo = createComboBox();
			// all drop-list combo-boxes are now auto-complete.
			combo.removeItemAt(0);
			AutoCompletion.enable(combo);
			editor = new CscAutoComboBoxEditor(combo, _table,
			        false,CscComboBoxEditor.TYPE_DOUBLE);
		} else {
			editor = new CscDoubleEditor(isRequired(), len, _table, nlcf);
		}

		return editor;
	}
}
