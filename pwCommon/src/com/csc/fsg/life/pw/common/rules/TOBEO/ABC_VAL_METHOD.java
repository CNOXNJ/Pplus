
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBEO;

/**
 * Insert the type's description here.
 * Creation date: (06/26/2001 9:27:47 AM)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class ABC_VAL_METHOD
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class ABC_VAL_METHOD
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String VARIATION_CODE_1 = "VARIATION_CODE_1";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public ABC_VAL_METHOD(String table, String column) {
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

		Object obj = da.getEditValue(row, VARIATION_CODE_1);

		_values.add("T");

		if (isEqual(obj, _values)) {
			if ((isEqual("F") || isEqual("V"))) {
				_error.append(_column);
				_error.append(" must not be V or F when ");
				_error.append(VARIATION_CODE_1);
				_error.append(" is T");

				return false;
			}
		}

		return true;
	}
}
