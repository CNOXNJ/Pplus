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
 * Class STD_DEDUCT_AMT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class STD_DEDUCT_AMT extends DoubleRule {

	private static final String TAX_METHOD = "TAX_METHOD";

	private static final String STD_DEDUCT_PCT = "STD_DEDUCT_PCT";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public STD_DEDUCT_AMT(String table, String column) {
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

		if (!isEqual(obj, "O")) {
			// if(!isBlank(STD_DEDUCT_PCT)) {

			double stdPct = DoubleRule.getEditValue(da, row, STD_DEDUCT_PCT);

			if (eval(_value > 0.0) && eval(stdPct > 0.0)) {
				_error
				        .append("Can only have both Standard Deduction Percent and Amount when Tax Method is equal to O");
				return false;
			}
			// }
		}

		if (isEqual(obj, "M")) {
			if (!eval(_value == 0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(TAX_METHOD);
				_error.append(" is M");

				return false;
			}
		}

		return true;
	}
}
