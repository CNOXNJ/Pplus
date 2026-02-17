/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T064E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class INCREASE_PCT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class INCREASE_PCT extends DoubleRule {

	private static final String MTHD_OF_INCREASE = "MTHD_OF_INCREASE";

	/**
	 * Constructor INCREASE_PCT
	 * 
	 * @param table
	 * @param column
	 */

	public INCREASE_PCT(String table, String column) {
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

		Object obj = da.getEditValue(row, MTHD_OF_INCREASE);

		if (isEqual(obj, "P")) {
			if (eval(_value <= 0.0)) {
				_error.append(_column);
				_error.append(" must be greater than 0 when ");
				_error.append(MTHD_OF_INCREASE);
				_error.append(" is P ");
				return false;
			}

		}

		if (isEqual(obj, "F")) {
			if (!isEqual(0.0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(MTHD_OF_INCREASE);
				_error.append(" is F ");
				return false;
			}
		}

		return true;
	}
}
