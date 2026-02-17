/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules;

/**
 * @author Peter Santoro
 */

import java.text.*;

/**
 * Class LongRule
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public abstract class LongRule extends BaseRule {

	/**
	 * Method parseLong
	 * 
	 * @param s
	 * @return
	 * @throws ParseException
	 */

	public static long parseLong(String s) throws ParseException {

		NumberFormat nf = NumberFormat.getInstance();

		nf.setParseIntegerOnly(true);
		nf.setGroupingUsed(true);

		Number n = nf.parse(s);

		return n.longValue();
	}

	/**
	 * Method getEditValue
	 * 
	 * @param da
	 * @param row
	 * @param column
	 * @return
	 * @throws Exception
	 */

	public static long getEditValue(IDataAccess da, int row, String column)
	        throws Exception {

		Object obj = da.getEditValue(row, column);

		return parseLong(obj.toString());
	}

	protected long _value;

	/**
	 * Constructor LongRule
	 * 
	 * @param table
	 * @param column
	 */

	public LongRule(String table, String column) {
		super(table, column);
	}

	/**
	 * Method setValue
	 * 
	 * @param s
	 * @throws Exception
	 */

	public void setValue(String s) throws Exception {
		_value = parseLong(s);
	}

	/**
	 * Method setValue
	 * 
	 * @param l
	 */

	public void setValue(long l) {
		_value = l;
	}

	/**
	 * Method isEqual
	 * 
	 * @param value
	 * @return
	 */

	protected boolean isEqual(long value) {

		if (isBlank()) {
			return false;
		}

		if (_value == value) {
			return true;
		}

		return false;
	}
}
