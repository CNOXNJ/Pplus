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
 * Class GUARANTEE_DURATION
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class GUARANTEE_DURATION extends
        com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String GUARANTEE_TYPE = "GUARANTEE_TYPE";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public GUARANTEE_DURATION(String table, String column) {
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

		Object obj = da.getEditValue(row, GUARANTEE_TYPE);

		if (isEqual(obj, "NONE")) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(GUARANTEE_TYPE);
				_error.append(" is equal to None");

				return false;
			}
		}

		return true;
	}
}
