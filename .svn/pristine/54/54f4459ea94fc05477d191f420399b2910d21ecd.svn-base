/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB3T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PD_UP_ADD_TBL
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PD_UP_ADD_TBL extends StringRule {

	private static final String PD_UP_ADD_DIV_OPT = "PD_UP_ADD_DIV_OPT";

	/**
	 * Constructor PD_UP_ADD_TBL
	 * 
	 * @param table
	 * @param column
	 */

	public PD_UP_ADD_TBL(String table, String column) {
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

		Object obj = da.getEditValue(row, PD_UP_ADD_DIV_OPT);

		if (isEqual(obj, "N")) {
			if (!isEqual("N/A")) {
				_error.append(_column);
				_error.append(" must be N/A when ");
				_error.append(PD_UP_ADD_DIV_OPT);
				_error.append(" is N");

				return false;
			}
		} else if (isEqual(obj, "Y")) {
			if (isEqual("N/A")) {
				_error.append(_column);
				_error.append(" cannot be N/A when ");
				_error.append(PD_UP_ADD_DIV_OPT);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
