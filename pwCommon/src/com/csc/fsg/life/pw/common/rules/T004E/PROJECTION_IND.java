/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T004E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PROJECTION_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PROJECTION_IND extends StringRule {

	private static final String SEC_GUIDELINE_IND = "SEC_GUIDELINE_IND";

	/**
	 * Constructor PROJECTION_IND
	 * 
	 * @param table
	 * @param column
	 */

	public PROJECTION_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, SEC_GUIDELINE_IND);

		if (isEqual(obj, "Y")) {
			if (!isEqual("P")) {
				_error.append(_column);
				_error.append(" must be P when ");
				_error.append(SEC_GUIDELINE_IND);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
