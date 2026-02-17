package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.IntegerRule;

public class RENEWAL_HOLD_DAYS extends IntegerRule {

	private static final String RENEWAL_IND = "RENEWAL_IND";

	public RENEWAL_HOLD_DAYS(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, RENEWAL_IND);

		if (isEqual(obj, "T")) {
			if (isEqual(999)) {
				_error.append("If " + RENEWAL_IND);
				_error.append(" is T, then ");
				_error.append(_column);
				_error.append(" cannot be 999");

				return false;
			}
		}

		if (isEqual(obj, "H")) {
			if (!isEqual(999)) {
				_error.append("If " + RENEWAL_IND);
				_error.append(" is H, then ");
				_error.append(_column);
				_error.append(" must be 999");

				return false;
			}
		}

		return true;
	}

}
