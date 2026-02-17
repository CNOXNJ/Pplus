/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TAB2F;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class BAIL_OUT_MONTHS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BAIL_OUT_MONTHS extends IntegerRule {

	private static final String BAIL_OUT_IND = "BAIL_OUT_IND";

	/**
	 * Constructor BAIL_OUT_MONTHS
	 * 
	 * @param table
	 * @param column
	 */

	public BAIL_OUT_MONTHS(String table, String column) {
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

		Object obj = da.getEditValue(row, BAIL_OUT_IND);

		if (isEqual(obj, "L")) {
			if (isEqual(0)) {
				_error.append(_column);
				_error.append(" cannot be 0 when ");
				_error.append(BAIL_OUT_IND);
				_error.append(" is L");

				return false;
			}
		}

		return true;
	}
}
