/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TAB1F;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ADMIN_FEE_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ADMIN_FEE_IND extends StringRule {

	private static final String TRX_CODE = "TRX_CODE";

	/**
	 * Constructor ADMIN_FEE_IND
	 * 
	 * @param table
	 * @param column
	 */

	public ADMIN_FEE_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, TRX_CODE);

		if (!isEqual(obj, "TA")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(TRX_CODE);
				_error.append(" is not TA");

				return false;
			}
		}

		return true;
	}
}
