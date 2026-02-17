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
 * Class CONS_OFF_REF_ALLWD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CONS_OFF_REF_ALLWD extends
        com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String TOTAL_OFF_ALLWD = "TOTAL_OFF_ALLWD";

	private static final String TOT_REF_OFF_ALLWD = "TOT_REF_OFF_ALLWD";

	/**
	 * MAX_AMT_AVAILABLE constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public CONS_OFF_REF_ALLWD(String table, String column) {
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

		int totaloffering = IntegerRule.getEditValue(da, row, TOTAL_OFF_ALLWD);

		if (eval(_value > totaloffering)) {
			_error.append(_column);
			_error.append(" is greater than ");
			_error.append(TOTAL_OFF_ALLWD);
			return false;
		}

		int totRefOff = IntegerRule.getEditValue(da, row, TOT_REF_OFF_ALLWD);

		if (eval(_value > totRefOff)) {
			_error.append(_column);
			_error.append(" is greater than ");
			_error.append(TOT_REF_OFF_ALLWD);
			return false;
		}

		return true;
	}
}
