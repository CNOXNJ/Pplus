/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T021X;

/**
 * Insert the type's description here. Creation date: (06/25/2001 3:36:10 PM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MAX_AMT_AVAILABLE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MAX_AMT_AVAILABLE extends
        com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String MIN_AVAIL_UNS_OFF = "MIN_AVAIL_UNS_OFF";

	/**
	 * MAX_AMT_AVAILABLE constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public MAX_AMT_AVAILABLE(String table, String column) {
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

		int minAmount = IntegerRule.getEditValue(da, row, MIN_AVAIL_UNS_OFF);

		if (eval(_value < minAmount)) {
			_error.append(_column);
			_error.append(" can not be less than ");
			_error.append(MIN_AVAIL_UNS_OFF);
			return false;
		}

		return true;
	}
}
