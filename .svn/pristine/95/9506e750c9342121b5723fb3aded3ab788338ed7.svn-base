/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB1T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class LEVEL_PREM_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class LEVEL_PREM_IND extends StringRule {

	private static final String INS_CLASS_CODE = "INS_CLASS_CODE";

	/**
	 * Constructor LEVEL_PREM_IND
	 * 
	 * @param table
	 * @param column
	 */

	public LEVEL_PREM_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, INS_CLASS_CODE);

		if (isEqual(obj, "R")) {
			if (isEqual("L")) {
				_error.append(_column);
				_error.append(" cannot be L when ");
				_error.append(INS_CLASS_CODE);
				_error.append(" is R");

				return false;
			}
		}

		return true;
	}
}
