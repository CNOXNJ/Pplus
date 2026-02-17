/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T046E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PCT_INIT_PREM_FND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PCT_INIT_PREM_FND extends IntegerRule {

	private static final String PCT_INIT_PREM_TBL = "PCT_INIT_PREM_TBL";

	/**
	 * Constructor PCT_INIT_PREM_FND
	 * 
	 * @param table
	 * @param column
	 */

	public PCT_INIT_PREM_FND(String table, String column) {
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

		Object obj = da.getEditValue(row, PCT_INIT_PREM_TBL);

		if (!isBlank(obj)) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(PCT_INIT_PREM_TBL);
				_error.append(" is entered");

				return false;
			}

			if (isEqual(da.getDefaultFund())) {

				if (!isEqual(obj, "N/A")) {

					_error.append(_column);
					_error.append(" cannot be ");
					_error.append(da.getDefaultFund() + " when ");
					_error.append(PCT_INIT_PREM_TBL);
					_error.append(" is not N/A ");

					return false;
				}

			}

		}

		return true;
	}
}
