/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB3T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class DIV_PD_UP_ADD_PCT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class DIV_PD_UP_ADD_PCT extends DoubleRule {

	/**
	 * Constructor DIV_PD_UP_ADD_PCT
	 * 
	 * @param table
	 * @param column
	 */

	public DIV_PD_UP_ADD_PCT(String table, String column) {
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

		Object obj = da.getEditValue(row, DIV_PD_UP_ADD_IND);

		_values.add("N");
		_values.add("T");

		if (isEqual(obj, _values)) {
			if (!isEqual(0.0)) {
				_error.append(_column);
				_error.append(" must be zero when ");
				_error.append(DIV_PD_UP_ADD_IND);
				_error.append(" is N or T");

				return false;
			}
		} else if (isEqual(obj, "P")) {
			if (eval(_value <= 0.0)) {
				_error.append(_column);
				_error.append(" must be greater than zero when ");
				_error.append(DIV_PD_UP_ADD_IND);
				_error.append(" is P");

				return false;
			}
		}

		return true;
	}

	private static final String DIV_PD_UP_ADD_IND = "DIV_PD_UP_ADD_IND";
}
