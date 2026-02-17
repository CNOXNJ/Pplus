/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T097X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class FUND_NUMBER
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FUND_NUMBER extends StringRule {

	private static final String INTEREST_SPEC = "INTEREST_SPEC";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public FUND_NUMBER(String table, String column) {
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

		Object obj = da.getEditValue(row, INTEREST_SPEC);

		if (!isEqual(obj, "N/A")) {
			if (isEqual(String.valueOf(da.getDefaultFund()))) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(INTEREST_SPEC);
				_error.append(" is entered");
				return false;
			}
		}

		if (isEqual(obj, "N/A")) {
			if (!isEqual(String.valueOf(da.getDefaultFund()))) {
				_error.append(_column);
				_error.append(" must be ");
				_error.append(da.getDefaultFund());
				_error.append(" when ");
				_error.append(INTEREST_SPEC);
				_error.append(" is N/A");

				return false;
			}
		}

		return true;
	}
}
