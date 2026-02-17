/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTC7T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class COMBINE_ALL_PRTY
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class COMBINE_ALL_PRTY extends StringRule {

	private static final String PRTY_USAGE_TRX_CD = "PRTY_USAGE_TRX_CD";

	/**
	 * Constructor COMBINE_ALL_PRTY
	 * 
	 * @param table
	 * @param column
	 */

	public COMBINE_ALL_PRTY(String table, String column) {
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

		Object obj = da.getEditValue(row, PRTY_USAGE_TRX_CD);

		_values.add("FLX");
		_values.add("NV");
		_values.add("TWM");

		if (isEqual(obj, _values)) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(PRTY_USAGE_TRX_CD);
				_error.append(" is FLX, NV, or TWM");

				return false;
			}
		}

		return true;
	}
}
