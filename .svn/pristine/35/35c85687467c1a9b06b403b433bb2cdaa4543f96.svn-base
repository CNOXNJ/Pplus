/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T041E;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class EXTENDED_LIMIT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class EXTENDED_LIMIT extends com.csc.fsg.life.pw.common.rules.DoubleRule {

	private static final String EXTENDED_BASIS = "EXTENDED_BASIS";

	/**
	 * EXTENDED_LIMIT constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public EXTENDED_LIMIT(String table, String column) {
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

		Object obj = da.getEditValue(row, EXTENDED_BASIS);

		if (isEqual(obj, "N")) {
			if (_value != 0) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(EXTENDED_BASIS);
				_error.append(" is N ");
				return false;
			}
		}
		if (_value == 0) {
			if (isEqual(obj, "A") || isEqual(obj, "D")) {
				_error.append(_column);
				_error.append(" can not be 0 when ");
				_error.append(EXTENDED_BASIS);
				_error.append(" is A or D ");
				return false;
			}
		}
		return true;
	}

}
