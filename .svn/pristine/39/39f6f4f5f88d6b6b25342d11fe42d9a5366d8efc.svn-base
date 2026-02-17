/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T071X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class END_AGE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class END_AGE extends com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String START_AGE = "START_AGE";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public END_AGE(String table, String column) {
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

		int startage = IntegerRule.getEditValue(da, row, START_AGE);

		if (!eval(_value >= startage)) {
			_error.append(_column);
			_error.append(" is less than ");
			_error.append(START_AGE);

			return false;
		}

		return true;
	}
}
