/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT79T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class UNDER_PERCENT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class UNDER_PERCENT extends DoubleRule {

	private static final String TOLERANCE_RULE = "TOLERANCE_RULE";

	/**
	 * Constructor UNDER_PERCENT
	 * 
	 * @param table
	 * @param column
	 */

	public UNDER_PERCENT(String table, String column) {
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

		Object obj = da.getEditValue(row, TOLERANCE_RULE);

		if (isEqual(obj, "A")) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(TOLERANCE_RULE);
				_error.append(" is A");

				return false;
			}
		}

		return true;
	}
}
