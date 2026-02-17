/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T035E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class AI_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AI_IND extends StringRule {

	/**
	 * Constructor AI_IND
	 * 
	 * @param table
	 * @param column
	 */

	public AI_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, ABR_METHOD);

		if (isEqual(obj, "L")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(ABR_METHOD);
				_error.append(" is equal to L");
				return false;
			}
		}

		return true;
	}

	private static final String ABR_METHOD = "ABR_METHOD";
}
