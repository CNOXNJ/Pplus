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
 * Class LOAN_DIV_ADJ_PCT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class LOAN_DIV_ADJ_PCT extends DoubleRule {

	private static final String LN_ADJUSTMENT_IND = "LN_ADJUSTMENT_IND";

	/**
	 * Constructor LOAN_DIV_ADJ_PCT
	 * 
	 * @param table
	 * @param column
	 */

	public LOAN_DIV_ADJ_PCT(String table, String column) {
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

		Object obj = da.getEditValue(row, LN_ADJUSTMENT_IND);

		if (isEqual(obj, "N")) {
			if (!isEqual(0.0)) {
				_error.append(_column);
				_error.append(" must be zero when ");
				_error.append(LN_ADJUSTMENT_IND);
				_error.append(" is N");

				return false;
			}
		} else if (isEqual(obj, "A")) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(LN_ADJUSTMENT_IND);
				_error.append(" is A");

				return false;
			} else if (eval(_value <= 0.00)) {
				_error.append(_column);
				_error.append(" must be greater than 0 when ");
				_error.append(LN_ADJUSTMENT_IND);
				_error.append(" is equal to A");

				return false;
			}

		}

		return true;
	}
}
