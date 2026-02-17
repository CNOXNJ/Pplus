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
 * Class REINSMINFUT_MONTHS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class REINSMINFUT_MONTHS extends IntegerRule {

	private static final String REINST_MONTHS = "REINST_MONTHS";

	/**
	 * Constructor REINSMINFUT_MONTHS
	 * 
	 * @param table
	 * @param column
	 */

	public REINSMINFUT_MONTHS(String table, String column) {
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

		int months = IntegerRule.getEditValue(da, row, REINST_MONTHS);

		if (eval(_value > months)) {
			_error.append(_column);
			_error.append(" must be less than or equal to ");
			_error.append(REINST_MONTHS);

			return false;
		}

		return true;
	}
}
