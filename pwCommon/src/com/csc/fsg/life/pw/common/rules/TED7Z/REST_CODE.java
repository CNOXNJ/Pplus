/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TED7Z;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class REST_CODE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class REST_CODE extends StringRule {

	private static final String REQUIREMENT_TYPE = "REQUIREMENT_TYPE";

	/**
	 * Constructor REST_CODE
	 * 
	 * @param table
	 * @param column
	 */

	public REST_CODE(String table, String column) {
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

		Object obj = da.getEditValue(row, REQUIREMENT_TYPE);

		_values.add("PI");
		_values.add("PU");

		if (isEqual(obj, _values)) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(REQUIREMENT_TYPE);
				_error.append(" is PI or PU");

				return false;
			}
		}

		return true;
	}
}
