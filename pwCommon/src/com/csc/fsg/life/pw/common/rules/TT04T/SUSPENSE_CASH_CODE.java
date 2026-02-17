/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT04T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class SUSPENSE_CASH_CODE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SUSPENSE_CASH_CODE extends StringRule {

	private static final String REDPDUPMINFACE_AMT = "REDPDUPMINFACE_AMT";

	/**
	 * Constructor SUSPENSE_CASH_CODE
	 * 
	 * @param table
	 * @param column
	 */

	public SUSPENSE_CASH_CODE(String table, String column) {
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

		double amt = DoubleRule.getEditValue(da, row, REDPDUPMINFACE_AMT);

		if (amt > 0.0) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(REDPDUPMINFACE_AMT);
				_error.append(" is greater than zero");

				return false;
			}
		}

		if (amt == 0.0) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be blank when ");
				_error.append(REDPDUPMINFACE_AMT);
				_error.append(" is zero");

				return false;
			}
		}

		return true;
	}
}
