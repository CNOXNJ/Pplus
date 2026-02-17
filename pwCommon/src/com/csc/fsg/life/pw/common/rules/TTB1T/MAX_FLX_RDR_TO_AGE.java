/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB1T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MAX_FLX_RDR_TO_AGE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MAX_FLX_RDR_TO_AGE extends IntegerRule {

	private static final String FLX_RDR_METHD_CD = "FLX_RDR_METHD_CD";

	/**
	 * Constructor MAX_FLX_RDR_TO_AGE
	 * 
	 * @param table
	 * @param column
	 */

	public MAX_FLX_RDR_TO_AGE(String table, String column) {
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

		Object obj = da.getEditValue(row, FLX_RDR_METHD_CD);

		if (isEqual(obj, "O")) {
			if (isBlank() || eval(_value <= 0)) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(FLX_RDR_METHD_CD);
				_error.append(" is O");

				return false;
			}
		}

		return true;
	}
}
