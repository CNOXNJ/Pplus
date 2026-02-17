/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TW67X;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ANNUAL_EXPENSE
 * 
 */

public class ANNUAL_EXPENSE extends DoubleRule {

	private static final String RESERVE_TYPE = "RESERVE_TYPE";

	/**
	 * Constructor ANNUAL_EXPENSE
	 * 
	 * @param table
	 * @param column
	 */

	public ANNUAL_EXPENSE(String table, String column) {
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

		if (isEqual(obj, "IRS") || isEqual(obj, "STAT")) {
			if (!isEqual(0.0)) {
				_error.append(_column);
				_error.append(" must be zeroes when ");
				_error.append(RESERVE_TYPE);
				_error.append(" is equal to IRS or STAT.");
				return false;
			}
		}

		return true;
	}
}
