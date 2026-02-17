/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TXW1X;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class TAX_WITHD_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TAX_WITHD_IND extends StringRule {

	private static final String TRANSACTION_CODE = "TRANSACTION_CODE";

	/**
	 * Constructor TAX_WITHD_IND
	 * 
	 * @param table
	 * @param column
	 */

	public TAX_WITHD_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, TRANSACTION_CODE);

		if (!isEqual(obj, "NFX")) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" is only allowed when the ");
				_error.append(TRANSACTION_CODE);
				_error.append(" is equal to NFX");
				return false;
			}
		}
		return true;
	}
}
