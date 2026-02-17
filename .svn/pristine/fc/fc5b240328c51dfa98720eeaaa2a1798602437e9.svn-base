/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T038X;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class LOAN_INTEREST_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class LOAN_INTEREST_IND extends StringRule {

	/**
	 * Constructor LOAN_INTEREST_IND
	 * 
	 * @param table
	 * @param column
	 */

	public LOAN_INTEREST_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, ADV_ARR_IND);

		if (isEqual(obj, "ADV")) {
			if (isEqual("V")) {
				_error.append(_column);
				_error.append(" cannot equal V when ");
				_error.append(ADV_ARR_IND);
				_error.append(" is equal to ADV");

				return false;
			}
		}

		if (isEqual(obj, "ADV")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(ADV_ARR_IND);
				_error.append(" is equal to ADV");

				return false;
			}
		}

		return true;

	}

	private static final String ADV_ARR_IND = "ADV_ARR_IND";
}
