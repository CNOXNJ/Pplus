/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T088X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PERCENT_COI_METHOD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PERCENT_COI_METHOD extends StringRule {

	private static final String JOINT_EQ_AGE_CALC = "JOINT_EQ_AGE_CALC";

	private static final String COST_OF_INSUR_METH = "COST_OF_INSUR_METH";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public PERCENT_COI_METHOD(String table, String column) {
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

		Object obj = da.getEditValue(row, JOINT_EQ_AGE_CALC);

		if (isEqual(obj, "N")) {
			if (isEqual("J")) {
				_error.append(_column);
				_error.append(" cannot be J when ");
				_error.append(JOINT_EQ_AGE_CALC);
				_error.append(" is N");

				return false;
			}
		}

		obj = da.getEditValue(row, COST_OF_INSUR_METH);

		if (isEqual(obj, "J")) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be blank when ");
				_error.append(COST_OF_INSUR_METH);
				_error.append(" is J");

				return false;
			}
		}

		return true;
	}
}
