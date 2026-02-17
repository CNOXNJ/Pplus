/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TA04F;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class COMPARE_PERIOD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class COMPARE_PERIOD extends IntegerRule {

	private static final String COMPARE_IND = "COMPARE_IND";

	/**
	 * Constructor COMPARE_PERIOD
	 * 
	 * @param table
	 * @param column
	 */

	public COMPARE_PERIOD(String table, String column) {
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

		Object obj = da.getEditValue(row, COMPARE_IND);

		if (isEqual(obj, "N")) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(COMPARE_IND);
				_error.append(" is N");

				return false;
			}
		} else {
			_values.add("A");
			_values.add("E");
			_values.add("I");

			if (isEqual(obj, _values)) {
				if (isBlank() || (_value <= 0)) {
					_error.append(_column);
					_error.append(" is required when ");
					_error.append(COMPARE_IND);
					_error.append(" is A, E, or I");

					return false;
				}
			}
		}

		return true;
	}
}
