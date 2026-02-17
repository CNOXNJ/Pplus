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
 * Class DCLR_INT_RT_TBL
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class DCLR_INT_RT_TBL extends
        com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String INTEREST_METHOD = "INTEREST_METHOD";

	private static final String PRODUCT_PREFIX = "PRODUCT_PREFIX";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public DCLR_INT_RT_TBL(String table, String column) {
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

		Object obj1 = da.getEditValue(row, PRODUCT_PREFIX);

		if (isEqual(obj1, "A")) {
			Object obj = da.getEditValue(row, INTEREST_METHOD);

			_values.add("C");
			_values.add("M");
			_values.add("V");

			if (isEqual(obj, _values)) {
				if (!isEqual("N/A")) {
					_error.append(_column);
					_error.append(" must be N/A when ");
					_error.append(INTEREST_METHOD);
					_error.append(" is C, M or V and ");
					_error.append(PRODUCT_PREFIX);
					_error.append(" is A");
					return false;
				}
			}
		} else if (isEqual(obj1, "U")) {
			if (isEqual("N/A")) {
				_error.append(_column);
				_error.append(" can't be N/A when ");
				_error.append(PRODUCT_PREFIX);
				_error.append(" is U");
				return false;
			}
		}
		return true;

	}
}
