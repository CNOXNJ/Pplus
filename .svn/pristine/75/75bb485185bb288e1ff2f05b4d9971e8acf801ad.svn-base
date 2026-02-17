/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TED7Z;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class NO_OF_FOLLOWUPS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class NO_OF_FOLLOWUPS extends IntegerRule {

	private static final String CALL_DAYS = "CALL_DAYS";

	/**
	 * Constructor NO_OF_FOLLOWUPS
	 * 
	 * @param table
	 * @param column
	 */

	public NO_OF_FOLLOWUPS(String table, String column) {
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

		int days = IntegerRule.getEditValue(da, row, CALL_DAYS);

		if (days == 99) {
			if (!isEqual(99)) {
				_error.append(_column);
				_error.append(" must be 99 when ");
				_error.append(CALL_DAYS);
				_error.append(" is 99");

				return false;
			}
		}

		return true;
	}
}
