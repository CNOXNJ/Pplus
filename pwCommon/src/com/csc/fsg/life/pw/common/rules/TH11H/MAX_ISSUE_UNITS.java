/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TH11H;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MAX_ISSUE_UNITS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MAX_ISSUE_UNITS extends DoubleRule {

	private static final String MIN_ISSUE_UNITS = "MIN_ISSUE_UNITS";

	/**
	 * Constructor MAX_ISSUE_UNITS
	 * 
	 * @param table
	 * @param column
	 */

	public MAX_ISSUE_UNITS(String table, String column) {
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

		long min = LongRule.getEditValue(da, row, MIN_ISSUE_UNITS);

		if (eval(_value < min)) {
			_error.append(_column);
			_error.append(" less than ");
			_error.append(MIN_ISSUE_UNITS);
			return false;
		}

		return true;
	}
}
