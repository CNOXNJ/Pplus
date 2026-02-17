/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB1T;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ABR_MIN_BASE_PCT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ABR_MIN_BASE_PCT extends StringRule {

	private static final String ABR_MIN_BASE_AMT = "ABR_MIN_BASE_AMT";

	/**
	 * Constructor ABR_MIN_BASE_PCT
	 * 
	 * @param table
	 * @param column
	 */

	public ABR_MIN_BASE_PCT(String table, String column) {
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

		/* SPR 1651 */
		double amt = DoubleRule.getEditValue(da, row, ABR_MIN_BASE_AMT);
		double value = DoubleRule.parseDouble(_value);

		if (eval(amt > 0.0)) {
			if (value <= 0.0) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(ABR_MIN_BASE_AMT);
				_error.append(" is entered ");
				return false;
			}
		}

		return true;

	}
}
