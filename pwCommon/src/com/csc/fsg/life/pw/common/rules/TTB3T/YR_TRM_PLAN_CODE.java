/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB3T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class YR_TRM_PLAN_CODE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class YR_TRM_PLAN_CODE extends StringRule {

	private static final String ONE_YR_TRM_DIV_OPT = "ONE_YR_TRM_DIV_OPT";

	/**
	 * Constructor YR_TRM_PLAN_CODE
	 * 
	 * @param table
	 * @param column
	 */

	public YR_TRM_PLAN_CODE(String table, String column) {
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

		Object obj = da.getEditValue(row, ONE_YR_TRM_DIV_OPT);

		if (isEqual(obj, "N")) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be blank when ");
				_error.append(ONE_YR_TRM_DIV_OPT);
				_error.append(" is N");

				return false;
			}
		} else if (isEqual(obj, "Y")) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(ONE_YR_TRM_DIV_OPT);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
