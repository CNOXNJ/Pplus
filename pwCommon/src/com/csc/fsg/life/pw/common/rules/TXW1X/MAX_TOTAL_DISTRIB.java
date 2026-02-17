/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TXW1X;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MAX_TOTAL_DISTRIB
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MAX_TOTAL_DISTRIB extends IntegerRule {

	private static final String MIN_TOTAL_DISTRIB = "MIN_TOTAL_DISTRIB";

	/**
	 * Constructor MAX_TOTAL_DISTRIB
	 * 
	 * @param table
	 * @param column
	 */

	public MAX_TOTAL_DISTRIB(String table, String column) {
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

		int MinValue = getEditValue(da, row, MIN_TOTAL_DISTRIB);

		if (eval(_value < MinValue)) {
			_error.append(_column);
			_error.append(" is less than ");
			_error.append(MIN_TOTAL_DISTRIB);
			return false;
		}
		return true;
	}
}
