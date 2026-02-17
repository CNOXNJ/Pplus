/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TE04Z;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PLAN_MAX_AMOUNT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PLAN_MAX_AMOUNT extends LongRule {

	private static final String PLAN_MIN_AMOUNT = "PLAN_MIN_AMOUNT";

	/**
	 * Constructor PLAN_MAX_AMOUNT
	 * 
	 * @param table
	 * @param column
	 */

	public PLAN_MAX_AMOUNT(String table, String column) {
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

		long min = LongRule.getEditValue(da, row, PLAN_MIN_AMOUNT);

		if (eval(_value < min)) {
			_error.append(_column);
			_error.append(" must be greater than or equal to ");
			_error.append(PLAN_MIN_AMOUNT);

			return false;
		}

		return true;
	}
}
