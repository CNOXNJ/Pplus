/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T006E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MAX_CVG_UNITS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MAX_CVG_UNITS extends DoubleRule {

	private static final String RIDER_BENE_TYPE = "RIDER_BENE_TYPE";

	/**
	 * Constructor MAX_CVG_UNITS
	 * 
	 * @param table
	 * @param column
	 */

	public MAX_CVG_UNITS(String table, String column) {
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

		Object obj = da.getEditValue(row, RIDER_BENE_TYPE);

		if (isEqual(obj, "WP")) {
			if (isBlank() || (_value == 0)) {
				return true;
			} else {
				_error.append(_column);
				_error.append(" must be 0 or blank when ");
				_error.append(RIDER_BENE_TYPE);
				_error.append(" is equal to WP");
				return false;
			}
		}

		return true;
	}
}
