/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TXW1X;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class WITHD_TAX_PCT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class WITHD_TAX_PCT extends DoubleRule {

	private static final String TAX_TYPE_IND = "TAX_TYPE_IND";

	/**
	 * Constructor WITHD_TAX_PCT
	 * 
	 * @param table
	 * @param column
	 */

	public WITHD_TAX_PCT(String table, String column) {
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

		if (!isEqual(0)) {
			Object obj = da.getEditValue(row, TAX_TYPE_IND);

			if (isEqual(obj, "A")) {
				_error.append(_column);
				_error.append(" must be zero when ");
				_error.append(TAX_TYPE_IND);
				_error.append(" is equal to A ");
				return false;
			}
		}

		return true;
	}
}
