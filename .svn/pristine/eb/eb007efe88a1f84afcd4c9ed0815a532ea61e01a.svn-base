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
 * Class TERMREINPER1_DAYS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TERMREINPER1_DAYS extends IntegerRule {

	private static final String REOUTSTDPREM_IND = "REOUTSTDPREM_IND";

	/**
	 * Constructor TERMREINPER1_DAYS
	 * 
	 * @param table
	 * @param column
	 */

	public TERMREINPER1_DAYS(String table, String column) {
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

		Object obj = da.getEditValue(row, REOUTSTDPREM_IND);

		if (isEqual(obj, "T")) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(REOUTSTDPREM_IND);
				_error.append(" is T");
			}

			return false;
		}

		return true;
	}
}
