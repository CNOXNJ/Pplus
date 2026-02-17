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
 * Class NO_LIVING
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class NO_LIVING extends DoubleRule {

	private static final String L_Q_IND = "L_Q_IND";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public NO_LIVING(String table, String column) {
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

		Object obj = da.getEditValue(row, L_Q_IND);

		if (isEqual(obj, "L")) {
			if (!eval(_value > 0)) {
				_error.append(_column);
				_error.append(" must be greater than 0 when ");
				_error.append(L_Q_IND);
				_error.append(" is L ");

				return false;
			}
		}

		if (isEqual(obj, "Q")) {
			if (!eval(_value == 0.0)) {
				_error.append(_column);
				_error.append(" must be 0000000000000000 when ");
				_error.append(L_Q_IND);
				_error.append(" is Q ");

				return false;
			}
		}

		return true;
	}
}
