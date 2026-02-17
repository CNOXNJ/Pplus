/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TW53X;

/**
 * Insert the type's description here.
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class STARTING_AGE
 * 
 */

public class STARTING_AGE extends IntegerRule {

	private static final String TABLE_PURPOSE = "TABLE_PURPOSE";

	private static final String ENDING_AGE = "ENDING_AGE";

	/**
	 * STARTING_AGE constructor comment.
	 * 
	 * @param table
	 * @param column
	 */

	public STARTING_AGE(String table, String column) {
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

		int endAge = getEditValue(da, row, ENDING_AGE);

		if (eval(_value > endAge)) {
			_error.append(_column);
			_error.append(" cannot be greater than ");
			_error.append(ENDING_AGE);
			_error.append(".");

			return false;
		}

		Object obj = da.getEditValue(row, TABLE_PURPOSE);

		if (isEqual(obj, "M")) {
			if (!(_value > 0 && _value < 126)) {
				_error.append(_column);
				_error.append(" must be between 1 and 125 if ");
				_error.append(TABLE_PURPOSE);
				_error.append(" is M.");
				return false;
			}
		} else if (isEqual(obj, "A")) {
			if (_value < 1800) {
				_error.append(_column);
				_error.append(" cannot be less than 1800 if ");
				_error.append(TABLE_PURPOSE);
				_error.append(" is A.");
				return false;
			}
		} else if (isEqual(obj, "I")) {
			if (!(_value == 1)) {
				_error.append(_column);
				_error.append(" must be equal to 1 if ");
				_error.append(TABLE_PURPOSE);
				_error.append(" is I.");
				return false;
			}
		}
		return true;
	}
}
