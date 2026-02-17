/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T224B;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ROLLOVER_PERIOD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ROLLOVER_PERIOD extends IntegerRule {

	private static final String ROLLOVER_FREQUENCY = "ROLLOVER_FREQUENCY";

	/**
	 * Constructor ROLLOVER_PERIOD
	 * 
	 * @param table
	 * @param column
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

		Object obj = da.getEditValue(row, ROLLOVER_FREQUENCY);

		_values.add("M");
		_values.add("W");

		if (isEqual(obj, _values)) {
			if (!eval(_value > 0)) {
				_error.append(_column);
				_error.append(" must be greater than zero when ");
				_error.append(ROLLOVER_FREQUENCY);
				_error.append(" is equal to M or W");
				return false;
			}
		}
		return true;
	}
}
