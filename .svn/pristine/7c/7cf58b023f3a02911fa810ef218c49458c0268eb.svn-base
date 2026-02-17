/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T112X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class STD_DEDUCT_MAX_AMT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class STD_DEDUCT_MAX_AMT extends DoubleRule {

	private static final String TAX_METHOD = "TAX_METHOD";

	private static final String STD_DEDUCT_MIN_AMT = "STD_DEDUCT_MIN_AMT";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public STD_DEDUCT_MAX_AMT(String table, String column) {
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

		Object obj = da.getEditValue(row, TAX_METHOD);

		if (isEqual(obj, "M")) {
			if (!eval(_value == 0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(TAX_METHOD);
				_error.append(" is M");

				return false;
			}
		}

		double minamount = DoubleRule.getEditValue(da, row, STD_DEDUCT_MIN_AMT);

		if (!eval(_value >= minamount)) {
			_error.append(_column);
			_error.append(" is less than ");
			_error.append(STD_DEDUCT_MIN_AMT);

			return false;
		}

		return true;
	}
}
