package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

public class SPREAD_TBL extends StringRule {

	private static final String VALUATION_TYPE = "VALUATION_TYPE";

	public SPREAD_TBL(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, VALUATION_TYPE);

		if (isEqual(obj, "H")) {
			if (isEqual("N/A")) {
				_error.append(_column);
				_error.append(" cannot be N/A when ");
				_error.append(VALUATION_TYPE);
				_error.append(" is H");

				return false;
			}
		}

		return true;
	}

}
