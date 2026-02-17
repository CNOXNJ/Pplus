/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T001X1;

/**
 * Insert the type's description here. Creation date: (06/25/2001 10:53:13 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class SORT_FIELDS_TBL
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SORT_FIELDS_TBL extends
        com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String DISTRIBUTION_CODE = "DISTRIBUTION_CODE";

	/**
	 * SORT_FIELDS_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public SORT_FIELDS_TBL(String table, String column) {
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

		Object obj = da.getEditValue(row, DISTRIBUTION_CODE);

		if (isBlank(obj)) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be blank when ");
				_error.append(DISTRIBUTION_CODE);
				_error.append(" is blank");

				return false;
			}
		}

		return true;
	}
}
