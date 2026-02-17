/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT04T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class REDPADUPFAMT_CALC
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class REDPADUPFAMT_CALC extends StringRule {

	private static final String NFO_CALC_IND = "NFO_CALC_IND";

	/**
	 * Constructor REDPADUPFAMT_CALC
	 * 
	 * @param table
	 * @param column
	 */

	public REDPADUPFAMT_CALC(String table, String column) {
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

		Object obj = da.getEditValue(row, NFO_CALC_IND);

		if (isEqual(obj, "A")) {
			if (isEqual("L") || isEqual("N")) {
				return true;
			}

			_error.append(_column);
			_error.append(" must be L or N when ");
			_error.append(NFO_CALC_IND);
			_error.append(" is A");

			return false;
		}

		if (isEqual(obj, "B")) {
			if (isEqual("L")) {
				_error.append(_column);
				_error.append(" cannot be L when ");
				_error.append(NFO_CALC_IND);
				_error.append(" is B");

				return false;
			}
		}

		return true;
	}
}
