/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB1T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class RENEWAL_PERIOD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RENEWAL_PERIOD extends IntegerRule {

	private static final String INS_CLASS_CODE = "INS_CLASS_CODE";

	private static final String LEVEL_PREM_IND = "LEVEL_PREM_IND";

	/**
	 * Constructor RENEWAL_PERIOD
	 * 
	 * @param table
	 * @param column
	 */

	public RENEWAL_PERIOD(String table, String column) {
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

		Object obj = da.getEditValue(row, INS_CLASS_CODE);

		if (isEqual(obj, "R")) {
			if (eval(_value <= 0)) {
				_error.append(_column);
				_error.append(" must be greater than 0 when ");
				_error.append(INS_CLASS_CODE);
				_error.append(" is R");

				return false;
			}
		} else {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must equal 0 when ");
				_error.append(INS_CLASS_CODE);
				_error.append(" is not R");

				return false;
			}
		}

		obj = da.getEditValue(row, LEVEL_PREM_IND);

		if (isEqual(obj, "L")) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must equal 0 when ");
				_error.append(LEVEL_PREM_IND);
				_error.append(" is L");

				return false;
			}
		}

		return true;
	}
}
