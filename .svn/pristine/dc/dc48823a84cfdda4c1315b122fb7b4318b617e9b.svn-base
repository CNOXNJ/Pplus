/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T006E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CVG_TERMINATION
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CVG_TERMINATION extends IntegerRule {

	private static final String CVG_TERM_BASIS = "CVG_TERM_BASIS";

	/**
	 * Constructor CVG_TERMINATION
	 * 
	 * @param table
	 * @param column
	 */

	public CVG_TERMINATION(String table, String column) {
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

		Object obj = da.getEditValue(row, CVG_TERM_BASIS);

		if (!isBlank(obj)) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(CVG_TERM_BASIS);
				_error.append(" is entered");

				return false;
			}

			_values.add("A");
			_values.add("D");

			if (isEqual(obj, _values)) {
				if (eval(_value <= 0)) {

					_error.append(_column);
					_error.append(" must be greater than 0 when ");
					_error.append(CVG_TERM_BASIS);
					_error.append(" is A or D ");

					return false;
				}

			}

		}
		return true;
	}
}
