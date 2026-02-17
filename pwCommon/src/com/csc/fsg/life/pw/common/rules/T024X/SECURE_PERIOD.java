/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T024X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class SECURE_PERIOD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SECURE_PERIOD extends com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String INCLUSION_PERIOD = "INCLUSION_PERIOD";

	private static final String EXCLUSION_PERIOD = "EXCLUSION_PERIOD";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public SECURE_PERIOD(String table, String column) {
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

		int exclusion_period = IntegerRule.getEditValue(da, row,
		        EXCLUSION_PERIOD);
		int inclusion_period = IntegerRule.getEditValue(da, row,
		        INCLUSION_PERIOD);

		if (eval(inclusion_period > 0) || eval(exclusion_period > 0)) {
			if (isEqual(0)) {
				_error.append(_column);
				_error.append(" is required when either ");
				_error.append(INCLUSION_PERIOD);
				_error.append(" or ");
				_error.append(EXCLUSION_PERIOD);
				_error.append(" is enterd");

				return false;
			}
		}

		return true;
	}
}
