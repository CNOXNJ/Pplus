/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T097X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class GUAR_INT_PROJ
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class GUAR_INT_PROJ extends StringRule {

	private static final String CALC_TYPE_IND = "CALC_TYPE_IND";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public GUAR_INT_PROJ(String table, String column) {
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

		Object obj = da.getEditValue(row, CALC_TYPE_IND);

		if (isEqual(obj, "2")) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" cannot be blank when ");
				_error.append(CALC_TYPE_IND);
				_error.append(" is 2");

				return false;
			}
		}

		if (isEqual(obj, "1")) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be blank when ");
				_error.append(CALC_TYPE_IND);
				_error.append(" is 1");

				return false;
			}
		}

		return true;
	}
}
