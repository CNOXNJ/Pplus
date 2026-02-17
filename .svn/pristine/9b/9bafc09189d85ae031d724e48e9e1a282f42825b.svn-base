/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T047X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CALC_ASSUMP_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CALC_ASSUMP_IND extends
        com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String COMMUT_CALC_IND = "COMMUT_CALC_IND";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public CALC_ASSUMP_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, COMMUT_CALC_IND);

		if (isEqual(obj, "2")) {
			_values.add("1");
			_values.add("2");
			_values.add("5");
			_values.add("6");

			if (!isEqual(_values)) {
				_error.append(_column);
				_error.append(" must be 1, 2, 5, or 6 when ");
				_error.append(COMMUT_CALC_IND);
				_error.append(" is equal to 2");

				return false;
			}
		}
		
		if (isEqual("5")){
			if (!isEqual(obj, "2")){
				_error.append(COMMUT_CALC_IND);
				_error.append(" must be 2 when ");
				_error.append(_column);
				_error.append(" is equal to 5");
				return false;
			}
		}
		
		

		return true;
	}
}
