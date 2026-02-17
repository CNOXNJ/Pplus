/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T012X;

/**
 * Insert the type's description here. Creation date: (06/25/2001 11:25:18 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class FMALE_ULT_GRN_RATE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FMALE_ULT_GRN_RATE extends
        com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String SELECT_PERIOD = "SELECT_PERIOD";

	/**
	 * MALE_ULT_RATE_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public FMALE_ULT_GRN_RATE(String table, String column) {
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

		int period = IntegerRule.getEditValue(da, row, SELECT_PERIOD);

		if (eval(period == 99)) {
			if (!isEqual("N/A")) {
				_error.append(_column);
				_error.append(" must be N/A when ");
				_error.append(SELECT_PERIOD);
				_error.append(" is 99");

				return false;
			}
		}

		return true;
	}
}
