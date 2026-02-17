/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T039X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MAX_LOAN_AMOUNT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MAX_LOAN_AMOUNT extends
        com.csc.fsg.life.pw.common.rules.DoubleRule {

	private static final String MINIMUM_LOAN_AMT = "MINIMUM_LOAN_AMT";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public MAX_LOAN_AMOUNT(String table, String column) {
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

		double minimumloanamount = DoubleRule.getEditValue(da, row,
		        MINIMUM_LOAN_AMT);

		if (eval(_value < minimumloanamount)) {
			_error.append(_column);
			_error.append(" is less than ");
			_error.append(MINIMUM_LOAN_AMT);

			return false;
		}

		return true;
	}
}
