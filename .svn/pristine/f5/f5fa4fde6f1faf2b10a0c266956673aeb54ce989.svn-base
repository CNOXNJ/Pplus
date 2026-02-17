/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T064E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class INCREASE_FLAT_AMT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class INCREASE_FLAT_AMT extends DoubleRule {

	private static final String MTHD_OF_INCREASE = "MTHD_OF_INCREASE";

	/**
	 * Constructor INCREASE_FLAT_AMT
	 * 
	 * @param table
	 * @param column
	 */

	public INCREASE_FLAT_AMT(String table, String column) {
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

		Object obj = da.getEditValue(row, MTHD_OF_INCREASE);

		if (isEqual(obj, "F")) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(MTHD_OF_INCREASE);
				_error.append(" is F");
				return false;
			}

			if (eval(_value <= 0.0)) {

				_error.append(_column);
				_error.append(" must be greater than zero when ");
				_error.append(MTHD_OF_INCREASE);
				_error.append(" is F");
				return false;
			}

		} else if (isEqual(obj, "P")) {
			if (!isEqual(0.0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(MTHD_OF_INCREASE);
				_error.append(" is P");
				return false;
			}
		}

		return true;
	}
}
