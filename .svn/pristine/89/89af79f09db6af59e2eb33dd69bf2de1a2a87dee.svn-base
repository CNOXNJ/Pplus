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
 * Class TERM_DIV_DUR
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TERM_DIV_DUR extends IntegerRule {

	private static final String TERM_DIV_TBL = "TERM_DIV_TBL";

	/**
	 * Constructor TERM_DIV_DUR
	 * 
	 * @param table
	 * @param column
	 */

	public TERM_DIV_DUR(String table, String column) {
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

		Object obj = da.getEditValue(row, TERM_DIV_TBL);

		if (isEqual(obj, "N/A")) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must be zero when ");
				_error.append(TERM_DIV_TBL);
				_error.append(" is N/A");

				return false;
			}
		} else if (!isBlank(obj)) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(TERM_DIV_TBL);
				_error.append(" is entered");

				return false;
			} else if (eval(_value <= 0)) {
				int termdivtbl = IntegerRule.parseInt(obj.toString());

				if (termdivtbl > 0) {
					_error.append(_column);
					_error.append(" must be greater than 0 when ");
					_error.append(TERM_DIV_TBL);
					_error.append(" is greater than 0");

					return false;
				}

			}

		}

		return true;
	}
}
