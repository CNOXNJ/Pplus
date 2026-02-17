/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T004E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ATTND_AGE_CORR_TBL
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ATTND_AGE_CORR_TBL extends StringRule {

	private static final String TEFRA_INDICATOR = "TEFRA_INDICATOR";

	/**
	 * Constructor ATTND_AGE_CORR_TBL
	 * 
	 * @param table
	 * @param column
	 */

	public ATTND_AGE_CORR_TBL(String table, String column) {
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

		Object obj = da.getEditValue(row, TEFRA_INDICATOR);

		if (isEqual(obj, "T")) {
			if (isBlank() || isEqual("N/A")) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(TEFRA_INDICATOR);
				_error.append(" is T");

				return false;
			}
		}

		return true;
	}
}
