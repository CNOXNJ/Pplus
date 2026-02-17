package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.DoubleRule;
import com.csc.fsg.life.pw.common.rules.IDataAccess;

public class LOCK_IN_PCT extends DoubleRule {

	private static final String LOCK_IN_METHOD = "LOCK_IN_METHOD";

	public LOCK_IN_PCT(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, LOCK_IN_METHOD);

		if (isEqual(obj, "N")) {
			if (!isEqual(0.0)) {
				_error.append("If " + LOCK_IN_METHOD);
				_error.append(" is N, then ");
				_error.append(_column);
				_error.append(" must be 0.00");

				return false;
			}
		}
		return true;
	}

}
