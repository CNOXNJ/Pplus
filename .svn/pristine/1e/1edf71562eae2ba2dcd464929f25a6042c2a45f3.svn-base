/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT04T;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CHANGE_NFO_CODE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CHANGE_NFO_CODE extends StringRule {

	private static final String EXTTERMINSAVA_IND = "EXTTERMINSAVA_IND";

	private static final String REDAIDUPAVAIL_IND = "REDAIDUPAVAIL_IND";

	/**
	 * Constructor CHANGE_NFO_CODE
	 * 
	 * @param table
	 * @param column
	 */

	public CHANGE_NFO_CODE(String table, String column) {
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

		Object obj = da.getEditValue(row, EXTTERMINSAVA_IND);

		if (isEqual(obj, "N")) {
			if (!isEqual("D")) {
				_error.append(_column);
				_error.append(" must be D when ");
				_error.append(EXTTERMINSAVA_IND);
				_error.append(" is N");

				return false;
			}
		}

		obj = da.getEditValue(row, REDAIDUPAVAIL_IND);

		if (isEqual(obj, "N")) {
			if (!isEqual("D")) {
				_error.append(_column);
				_error.append(" must be D when ");
				_error.append(REDAIDUPAVAIL_IND);
				_error.append(" is N");

				return false;
			}
		}

		return true;
	}
}
