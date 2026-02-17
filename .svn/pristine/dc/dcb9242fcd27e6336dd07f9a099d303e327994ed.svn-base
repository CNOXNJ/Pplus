/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TW67X;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class AGE_CALC_RULE
 * 
 * @author CSC-FSG,E.Hartford
 */

public class AGE_CALC_RULE extends StringRule {

	private static final String RESERVE_TYPE = "RESERVE_TYPE";

	/**
	 * Constructor AGE_CALC_RULE
	 * 
	 * @param table
	 * @param column
	 */

	public AGE_CALC_RULE(String table, String column) {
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

		Object obj = da.getEditValue(row, RESERVE_TYPE);

		if (isEqual(obj, "GAAP") || isEqual(obj, "IRS")) {
			if (!(isEqual("N") || isEqual("L"))) {
				_error.append(_column);
				_error.append(" must be N or L when ");
				_error.append(RESERVE_TYPE);
				_error.append(" is GAAP or IRS.");
				return false;
			}
		}
		return true;
	}
}
