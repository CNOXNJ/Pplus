/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB1T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class NSP_DAYS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class NSP_DAYS extends IntegerRule {

	private static final String PUAR_NSP_RULE = "PUAR_NSP_RULE";

	/**
	 * Constructor NSP_DAYS
	 * 
	 * @param table
	 * @param column
	 */

	public NSP_DAYS(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check
	 * 
	 * @param row
	 * @param da
	 * @return
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, PUAR_NSP_RULE);

		if (isEqual(obj, "D")) {
			if (eval((_value < 1) || (_value > 365))) {
				_error.append(_column);
				_error.append(" must be 1-365 when ");
				_error.append(PUAR_NSP_RULE);
				_error.append(" is D");

				return false;
			}
		} else if (isEqual(obj, "I")) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(PUAR_NSP_RULE);
				_error.append(" is I");

				return false;
			}
		}

		return true;
	}
}
