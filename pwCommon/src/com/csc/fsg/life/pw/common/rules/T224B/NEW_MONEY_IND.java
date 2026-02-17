/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

/*
 * Rollover New Money Indicator Rollover New Money Indicator cannot be blank
 * when Rollover Frequency is equal to M or W. (blank is a valid value)
 */

package com.csc.fsg.life.pw.common.rules.T224B;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class NEW_MONEY_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class NEW_MONEY_IND extends StringRule {

	private static final String ROLLOVER_FREQUENCY = "ROLLOVER_FREQUENCY";

	/**
	 * Constructor NEW_MONEY_IND
	 * 
	 * @param table
	 * @param column
	 */

	public NEW_MONEY_IND(String table, String column) {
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
			if (isBlank()) {
				_error.append(_column);
				_error.append(" cannot be blank when ");
				_error.append(ROLLOVER_FREQUENCY);
				_error.append(" is equal to M or W");
				return false;
			}
		}
		return true;
	}
}
