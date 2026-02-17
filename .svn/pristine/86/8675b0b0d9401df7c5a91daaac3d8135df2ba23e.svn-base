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
 * Class REDAIDUPAVAIL_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class REDAIDUPAVAIL_IND extends StringRule {

	private static final String EXTTRMINSPURND_IND = "EXTTRMINSPURND_IND";

	private static final String AUTONONFORF_OPTION = "AUTONONFORF_OPTION";

	// EXTTERMINPURND_IND
	// EXTTRMINSPURND_IND

	/**
	 * Constructor REDAIDUPAVAIL_IND
	 * 
	 * @param table
	 * @param column
	 */

	public REDAIDUPAVAIL_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, EXTTRMINSPURND_IND);

		if (isEqual(obj, "N")) {
			if (!isEqual("A")) {
				_error.append(_column);
				_error.append(" must be A when ");
				_error.append(EXTTRMINSPURND_IND);
				_error.append(" is N");

				return false;
			}
		}

		obj = da.getEditValue(row, AUTONONFORF_OPTION);

		if (isEqual(obj, "R")) {
			if (!isEqual("A")) {
				_error.append(_column);
				_error.append(" must be A when ");
				_error.append(AUTONONFORF_OPTION);
				_error.append(" is R");

				return false;
			}
		}

		return true;
	}
}
