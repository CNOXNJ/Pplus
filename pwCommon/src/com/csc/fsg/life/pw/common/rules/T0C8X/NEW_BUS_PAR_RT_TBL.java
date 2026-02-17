/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */
package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

public class NEW_BUS_PAR_RT_TBL extends StringRule {

	private static final String VALUATION_TYPE = "VALUATION_TYPE";

	/**
	 * @param table
	 * @param column
	 */
	public NEW_BUS_PAR_RT_TBL(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, VALUATION_TYPE);

		_values.add("P");
		_values.add("D");

		if (isEqual(obj, _values)) {
			if (isEqual("N/A")) {
				_error.append(_column);
				_error.append(" cannot be N/A when ");
				_error.append(VALUATION_TYPE);
				_error.append(" is P or D");

				return false;
			}
		}

		return true;
	}

}
