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
 * Class ROLLOVER_PERIOD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ROLLOVER_PERIOD extends
        com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String INTEREST_METHOD = "INTEREST_METHOD";

	private static final String ROLLOVER_FREQUENCY = "ROLLOVER_FREQUENCY";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public ROLLOVER_PERIOD(String table, String column) {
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

		Object obj = da.getEditValue(row, INTEREST_METHOD);

		_values.add("C");
		_values.add("M");
		_values.add("V");

		if (isEqual(obj, _values)) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(INTEREST_METHOD);
				_error.append(" is C, M or V");

				return false;
			}
		}

		obj = da.getEditValue(row, ROLLOVER_FREQUENCY);

		if (isEqual(obj, "A")) {
			if (isEqual(0)) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(ROLLOVER_FREQUENCY);
				_error.append(" is A");

				return false;
			}
		}

		if (isEqual(obj, "N")) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(ROLLOVER_FREQUENCY);
				_error.append(" is N");

				return false;
			}
		}

		_values.clear();

		_values.add("M");
		_values.add("W");

		if (isEqual(obj, _values)) {
			if (isEqual(0)) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(ROLLOVER_FREQUENCY);
				_error.append(" is M or W");

				return false;
			}
		}

		return true;
	}
}
