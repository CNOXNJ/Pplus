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
 * Class SEVENPAYREJREM_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SEVENPAYREJREM_IND extends StringRule {

	private static final String TAMRA_TESTING_IND = "TAMRA_TESTING_IND";

	/**
	 * Constructor SEVENPAYREJREM_IND
	 * 
	 * @param table
	 * @param column
	 */

	public SEVENPAYREJREM_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, TAMRA_TESTING_IND);

		if (isEqual(obj, "S")) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(TAMRA_TESTING_IND);
				_error.append(" is S");

				return false;
			}
		} else if (isEqual(obj, "N")) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be blank when ");
				_error.append(TAMRA_TESTING_IND);
				_error.append(" is N");

				return false;
			}
		}

		return true;
	}
}
