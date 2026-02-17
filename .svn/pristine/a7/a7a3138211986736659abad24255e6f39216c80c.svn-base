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
 * Class EXTENDED_BASIS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class EXTENDED_BASIS extends StringRule {

	public static final String DEFAULT_OPTION = "DEFAULT_OPTION";

	/**
	 * EXTENDED_BASIS constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public EXTENDED_BASIS(String table, String column) {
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

		Object obj = da.getEditValue(row, DEFAULT_OPTION);

		if (isEqual(obj, "E")) {
			if (isEqual("A") || isEqual("D")) {
				return true;
			} else {
				_error.append(_column);
				_error.append(" must be A or D when ");
				_error.append(DEFAULT_OPTION);
				_error.append(" is E");
				return false;

			}
		}
		return true;
	}
}
