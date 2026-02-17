/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TAB1F;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class SUR_PNLTY_METHOD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SUR_PNLTY_METHOD extends StringRule {

	private static final String USER_METHOD = "USER_METHOD";

	/**
	 * Constructor SUR_PNLTY_METHOD
	 * 
	 * @param table
	 * @param column
	 */

	public SUR_PNLTY_METHOD(String table, String column) {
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

		Object obj = da.getEditValue(row, USER_METHOD);

		for (int i = 1; i < 10; i++) {
			_values.add("0" + i);
		}

		_values.add("10");

		if (!isBlank(obj) && (isEqual(obj, _values))) {
			if (!isEqual("99")) {
				_error.append(_column);
				_error.append(" must be 99 when ");
				_error.append(USER_METHOD);
				_error.append(" is entered");

				return false;
			}
		}

		return true;
	}
}
