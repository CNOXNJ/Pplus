/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T049X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class SELECT_PERIOD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SELECT_PERIOD extends com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String TABLE_TYPE = "TABLE_TYPE";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public SELECT_PERIOD(String table, String column) {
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

		Object obj = da.getEditValue(row, TABLE_TYPE);

		if (isEqual(obj, "S&U")) {
			if (!eval(_value > 0)) {
				_error.append(_column);
				_error.append(" must be greater than 0 when ");
				_error.append(TABLE_TYPE);
				_error.append(" is S&U");

				return false;
			}
		}

		return true;
	}
}
