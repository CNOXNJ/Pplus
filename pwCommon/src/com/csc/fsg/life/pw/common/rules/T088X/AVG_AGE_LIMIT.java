/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T088X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class AVG_AGE_LIMIT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AVG_AGE_LIMIT extends IntegerRule {

	private static final String JOINT_EQ_AGE_CALC = "JOINT_EQ_AGE_CALC";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public AVG_AGE_LIMIT(String table, String column) {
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

		Object obj = da.getEditValue(row, JOINT_EQ_AGE_CALC);

		if (isEqual(obj, "N")) {
			if (!eval(_value == 0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(JOINT_EQ_AGE_CALC);
				_error.append(" is N");

				return false;
			}
		}

		return true;
	}
}
