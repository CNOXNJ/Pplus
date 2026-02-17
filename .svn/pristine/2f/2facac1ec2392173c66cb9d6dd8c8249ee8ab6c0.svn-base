/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TEC4Z;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MAX_WEIGHT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MAX_WEIGHT extends IntegerRule {

	private static final String MIN_WEIGHT = "MIN_WEIGHT";

	/**
	 * Constructor MAX_WEIGHT
	 * 
	 * @param table
	 * @param column
	 */

	public MAX_WEIGHT(String table, String column) {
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

		int min = IntegerRule.getEditValue(da, row, MIN_WEIGHT);

		if (eval(_value < min)) {
			_error.append(_column);
			_error.append(" must be greater than or equal to ");
			_error.append(MIN_WEIGHT);

			return false;
		}

		return true;
	}
}
