package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.IntegerRule;

public class ASIAN_PERD extends IntegerRule {

	private static final String ASIAN_PERD_IND = "ASIAN_PERD_IND";

	public ASIAN_PERD(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, ASIAN_PERD_IND);

		if (isEqual(obj, "N")) {
			if (!isEqual(999)) {
				_error.append("If " + ASIAN_PERD_IND);
				_error.append(" is N, then ");
				_error.append(_column);
				_error.append(" must be 999");

				return false;
			}
		}

		return true;
	}
}
