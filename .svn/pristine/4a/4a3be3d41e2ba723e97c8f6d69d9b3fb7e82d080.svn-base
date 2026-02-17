/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T024X;

/**
 * Insert the type's description here. Creation date: (01/18/2002 1:27:47 PM)
 * 
 * @author: Ganender Middha
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class GUAR_INT_RT_TBL
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class GUAR_INT_RT_TBL extends StringRule {

	private static final String PRODUCT_PREFIX = "PRODUCT_PREFIX";

	/**
	 * GUAR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public GUAR_INT_RT_TBL(String table, String column) {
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

		Object obj = da.getEditValue(row, PRODUCT_PREFIX);

		_values.add("A");
		_values.add("U");

		if (isEqual(obj, _values)) {
			if (isEqual("N/A")) {
				_error.append(_column);
				_error.append(" can't be N/A when ");
				_error.append(PRODUCT_PREFIX);
				_error.append(" is A or U");

				return false;
			}
		}
		return true;
	}
}
