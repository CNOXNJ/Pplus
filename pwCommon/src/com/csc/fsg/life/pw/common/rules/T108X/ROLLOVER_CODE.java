/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T108X;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ROLLOVER_CODE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ROLLOVER_CODE extends StringRule {

	private static final String PRODUCT_PREFIX = "PRODUCT_PREFIX";

	/**
	 * Constructor ROLLOVER_CODE
	 * 
	 * @param table
	 * @param column
	 */

	public ROLLOVER_CODE(String table, String column) {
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

		Object obj = da.getEditValue(row, PRODUCT_PREFIX);

		if (!isEqual(obj, "A")) {
			if (isEqual("R")) {
				_error.append(_column);
				_error.append(" cannot be 'R' (Rollover) when ");
				_error.append(PRODUCT_PREFIX);
				_error.append(" is not 'A' (Annuities)");

				return false;
			}
		}
		if (!isEqual(obj, "U")) {
			if (isEqual("T") || isEqual("X")) {
				_error.append(_column);
				_error
				        .append(" cannot be 'T' or 'X' (1035 Exchanges codes) when ");
				_error.append(PRODUCT_PREFIX);
				_error.append(" is not 'U' (Universal Life)");

				return false;
			}
		}

		return true;
	}
}
