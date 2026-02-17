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
 * Class ALLOCATN_BASIS_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ALLOCATN_BASIS_IND extends StringRule {

	private static final String PYMT_LOAD_TARG_IND = "PYMT_LOAD_TARG_IND";

	/**
	 * Constructor ALLOCATN_BASIS_IND
	 * 
	 * @param table
	 * @param column
	 */

	public ALLOCATN_BASIS_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, PYMT_LOAD_TARG_IND);

		if (isEqual(obj, "T")) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(PYMT_LOAD_TARG_IND);
				_error.append(" is T");

				return false;
			}
		}

		return true;
	}
}
