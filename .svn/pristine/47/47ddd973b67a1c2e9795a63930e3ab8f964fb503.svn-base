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
 * Class DoubleRule
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public abstract class DoubleRule extends BaseRule {

	/**
	 * Method parseDouble
	 * 
	 * @param s
	 * @return
	 * @throws ParseException
	 */

	public static double parseDouble(String s) throws ParseException {

		NumberFormat nf = NumberFormat.getInstance();

		nf.setParseIntegerOnly(false);
		nf.setGroupingUsed(true);

		Number n = nf.parse(s);

		return n.doubleValue();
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

	public static double getEditValue(IDataAccess da, int row, String column)
	        throws Exception {

		Object obj = da.getEditValue(row, column);

		return parseDouble(obj.toString());
	}

	protected double _value;

	/**
	 * Constructor DoubleRule
	 * 
	 * @param table
	 * @param column
	 */

	public DoubleRule(String table, String column) {
		super(table, column);
	}

	/**
	 * Method setValue
	 * 
	 * @param s
	 * @throws Exception
	 */

	public void setValue(String s) throws Exception {
		_value = parseDouble(s);
	}

	/**
	 * Method setValue
	 * 
	 * @param d
	 */

	public void setValue(double d) {
		_value = d;
	}

	/**
	 * Method isEqual
	 * 
	 * @param value
	 * @return
	 */

	protected boolean isEqual(double value) {

		if (isBlank()) {
			return false;
		}

		if (_value == value) {
			return true;
		}

		return false;
	}
}
