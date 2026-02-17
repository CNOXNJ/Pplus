/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB3T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class LN_DIV_DL_INT_RTE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class LN_DIV_DL_INT_RTE extends StringRule {

	private static final String LN_ADJUSTMENT_IND = "LN_ADJUSTMENT_IND";

	/**
	 * Constructor LN_DIV_DL_INT_RTE
	 * 
	 * @param table
	 * @param column
	 */

	public LN_DIV_DL_INT_RTE(String table, String column) {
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

		Object obj = da.getEditValue(row, LN_ADJUSTMENT_IND);

		// _values.add("A");
		// _values.add("N");

		if (isEqual(obj, "N")) {
			if (!isEqual("N/A")) {
				_error.append(_column);
				_error.append(" must be N/A when ");
				_error.append(LN_ADJUSTMENT_IND);
				_error.append(" is  N");

				return false;
			}
		}

		_values.add("B");
		_values.add("C");

		if (isEqual(obj, _values)) {
			if (isEqual("N/A")) {
				_error.append(_column);
				_error.append(" cannot be N/A when ");
				_error.append(LN_ADJUSTMENT_IND);
				_error.append(" is B or C");

				return false;
			}
		}

		return true;
	}
}
