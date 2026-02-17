/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T005E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MX_ATAN_AGE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MX_ATAN_AGE extends IntegerRule {

	private static final String MIN_ATAN_AGE = "MIN_ATAN_AGE";

	/**
	 * Constructor MX_ATAN_AGE
	 * 
	 * @param table
	 * @param column
	 */

	public MX_ATAN_AGE(String table, String column) {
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

		int min = getEditValue(da, row, MIN_ATAN_AGE);

		if (eval(_value < min)) {
			_error.append(_column);
			_error.append(" must be greater than or equal to ");
			_error.append(MIN_ATAN_AGE);

			return false;
		}

		return true;
	}
}
