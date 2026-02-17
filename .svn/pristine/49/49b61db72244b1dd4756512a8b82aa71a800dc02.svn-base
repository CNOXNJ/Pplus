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
 * Class ONE_YR_TRM_DIV_OPT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ONE_YR_TRM_DIV_OPT extends StringRule {

	private static final String YR_TERM_INS_TBL = "YR_TERM_INS_TBL";

	/**
	 * Constructor ONE_YR_TRM_DIV_OPT
	 * 
	 * @param table
	 * @param column
	 */

	public ONE_YR_TRM_DIV_OPT(String table, String column) {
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

		Object obj = da.getEditValue(row, YR_TERM_INS_TBL);

		if (isEqual(obj, "N")) {
			if (!isEqual("N/A")) {
				_error.append(_column);
				_error.append(" must be N/A when ");
				_error.append(YR_TERM_INS_TBL);
				_error.append(" is N");

				return false;
			}
		} else if (isEqual(obj, "Y")) {
			if (isEqual("N/A")) {
				_error.append(_column);
				_error.append(" cannot be N/A ");
				_error.append(YR_TERM_INS_TBL);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
