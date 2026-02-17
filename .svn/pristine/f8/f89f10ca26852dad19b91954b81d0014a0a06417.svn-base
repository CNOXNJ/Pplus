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

import com.csc.fsg.life.pw.common.util.*;

/**
 * Class IntegerRule
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public abstract class IntegerRule extends BaseRule {

	/**
	 * Method parseInt
	 * 
	 * @param s
	 * @return
	 * @throws ParseException
	 */

	public static int parseInt(String s) throws ParseException {

		NumberFormat nf = NumberFormat.getInstance();

		nf.setParseIntegerOnly(true);
		nf.setGroupingUsed(true);

		// rpy start 08/02/2002 10:45:16 AM spr 2436
		// Number n = nf.parse( s );
		Number n = nf.parse(Utils.safeTrim(s));

		// rpy end 08/02/2002 10:45:16 AM spr 2436

		return n.intValue();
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

	public static int getEditValue(IDataAccess da, int row, String column)
	        throws Exception {

		Object obj = da.getEditValue(row, column);

		return parseInt(obj.toString());
	}

	protected int _value;

	/**
	 * Constructor IntegerRule
	 * 
	 * @param table
	 * @param column
	 */

	public IntegerRule(String table, String column) {
		super(table, column);
	}

	/**
	 * Method setValue
	 * 
	 * @param s
	 * @throws Exception
	 */

	public void setValue(String s) throws Exception {
		_value = parseInt(s);
	}

	/**
	 * Method setValue
	 * 
	 * @param i
	 */

	public void setValue(int i) {
		_value = i;
	}

	/**
	 * Method isEqual
	 * 
	 * @param value
	 * @return
	 */

	protected boolean isEqual(int value) {

		if (isBlank()) {
			return false;
		}

		if (_value == value) {
			return true;
		}

		return false;
	}
}
