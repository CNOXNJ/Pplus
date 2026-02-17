
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBAO;

/**
 * Insert the type's description here.
 * Creation date: (06/26/2001 9:27:47 AM)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class HIGH_WATER_IND
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class HIGH_WATER_IND
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String PREMIUM_IND = "PREMIUM_IND";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public HIGH_WATER_IND(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check 
	 * @param row
	 * @param da
	 * @return
	 *
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da)
		throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, PREMIUM_IND);

		_values.add("C");

		if (isEqual(obj, _values)) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(PREMIUM_IND);
				_error.append(" is C");

				return false;
			}
		}

		return true;
	}
}
