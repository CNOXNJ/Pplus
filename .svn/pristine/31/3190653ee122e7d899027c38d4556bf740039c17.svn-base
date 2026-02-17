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
 * Class LIEN_TBL
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class LIEN_TBL extends StringRule {

	/**
	 * Constructor LIEN_TBL
	 * 
	 * @param table
	 * @param column
	 */

	public LIEN_TBL(String table, String column) {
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
			if (isEqual("N/A")) {
				_error.append(_column);
				_error.append(" must not be N/A when ");
				_error.append(ABR_METHOD);
				_error.append(" is equal to L");
				return false;
			}
		}

		return true;
	}

	private static final String ABR_METHOD = "ABR_METHOD";
}
