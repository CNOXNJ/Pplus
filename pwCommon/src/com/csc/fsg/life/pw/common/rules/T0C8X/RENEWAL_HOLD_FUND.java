package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.IntegerRule;

public class RENEWAL_HOLD_FUND extends IntegerRule {

	private static final String RENEWAL_IND = "RENEWAL_IND";

	public RENEWAL_HOLD_FUND(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, RENEWAL_IND);

		_values.add("H");
		_values.add("T");

		if (isEqual(obj, _values)) {
			if (isEqual(da.getDefaultFund())) {
				_error.append("If " + RENEWAL_IND);
				_error.append(" is H or T, then ");
				_error.append(_column);
				_error.append(" cannot be ");
				_error.append(da.getDefaultFund());

				return false;
			}
		}

		return true;
	}

}
