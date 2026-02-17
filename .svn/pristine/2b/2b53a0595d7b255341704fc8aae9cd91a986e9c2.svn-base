/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T051X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ENDING_POLICY_YEAR
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ENDING_POLICY_YEAR extends
        com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String STRT_PLCY_YY = "STRT_PLCY_YY";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public ENDING_POLICY_YEAR(String table, String column) {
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

		int startyear = IntegerRule.getEditValue(da, row, STRT_PLCY_YY);

		if (!eval(_value >= startyear)) {
			_error.append(_column);
			_error.append(" is less than ");
			_error.append(STRT_PLCY_YY);

			return false;
		}

		return true;
	}
}
