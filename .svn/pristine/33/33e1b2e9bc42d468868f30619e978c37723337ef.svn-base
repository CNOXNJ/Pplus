/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T058X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class AP_CALC_TYPE_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AP_CALC_TYPE_IND extends
        com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String AP_PW_CVG_IND = "AP_PW_CVG_IND";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public AP_CALC_TYPE_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, AP_PW_CVG_IND);

		if (isEqual(obj, "A")) {
			if (!isEqual("P")) {
				_error.append(_column);
				_error.append(" must be P when ");
				_error.append(AP_PW_CVG_IND);
				_error.append(" is equal to A");

				return false;
			}
		}

		_values.add("R");
		_values.add("T");

		if (isEqual(obj, _values)) {
			if (!isEqual("R")) {
				_error.append(_column);
				_error.append(" must be R when ");
				_error.append(AP_PW_CVG_IND);
				_error.append(" is equal to R ot T");

				return false;
			}
		}

		return true;
	}
}
