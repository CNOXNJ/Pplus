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
 * Class MIN_DEC_AN_DVD_PER
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MIN_DEC_AN_DVD_PER extends DoubleRule {

	private static final String LN_ADJUSTMENT_IND = "LN_ADJUSTMENT_IND";

	/**
	 * Constructor MIN_DEC_AN_DVD_PER
	 * 
	 * @param table
	 * @param column
	 */

	public MIN_DEC_AN_DVD_PER(String table, String column) {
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

		_values.add("A");
		_values.add("B");
		_values.add("N");

		if (isEqual(obj, _values)) {
			if (!isEqual(0.0)) {
				_error.append(_column);
				_error.append(" must be zero when ");
				_error.append(LN_ADJUSTMENT_IND);
				_error.append(" is A, B, or N");

				return false;
			}
		}

		return true;
	}
}
