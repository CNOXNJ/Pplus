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
 * Class FMALE_ANN_PREMNO
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FMALE_ANN_PREMNO extends
        com.csc.fsg.life.pw.common.rules.StringRule {

	/**
	 * MALE_ULT_RATE_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public FMALE_ANN_PREMNO(String table, String column) {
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

		Object obj = da.getEditValue(row, CALC_RULE);

		if (isEqual(obj, "R")) {
			if (!isEqual("N/A")) {
				_error.append(_column);
				_error.append(" must be N/A when ");
				_error.append(CALC_RULE);
				_error.append(" is R");

				return false;
			}
		}

		return true;
	}

	private static final String CALC_RULE = "CALC_RULE";
}
