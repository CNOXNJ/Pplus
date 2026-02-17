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
 * Class FLEX_PUA_CASHVALPR
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FLEX_PUA_CASHVALPR extends StringRule {

	private static final String PRTY_USAGE_TRX_CD = "PRTY_USAGE_TRX_CD";

	private static final String COMBINE_ALL_PRTY = "COMBINE_ALL_PRTY";

	/**
	 * Constructor FLEX_PUA_CASHVALPR
	 * 
	 * @param table
	 * @param column
	 */

	public FLEX_PUA_CASHVALPR(String table, String column) {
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

		if (isEqual(obj, "FLX")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(PRTY_USAGE_TRX_CD);
				_error.append(" is FLX");

				return false;
			}
		}

		obj = da.getEditValue(row, COMBINE_ALL_PRTY);

		if (isEqual(obj, "Y")) {
			_values.add("Y");
			_values.add("N");

			if (!isEqual(_values)) {
				_error.append(_column);
				_error.append(" must be Y or N when ");
				_error.append(COMBINE_ALL_PRTY);
				_error.append(" is Y");

				return false;
			}
		} else if (isEqual(obj, "N")) {
			if (isEqual("Y")) {
				_error.append(_column);
				_error.append(" cannot be Y when ");
				_error.append(COMBINE_ALL_PRTY);
				_error.append(" is N");

				return false;
			}
		}

		return true;
	}
}
