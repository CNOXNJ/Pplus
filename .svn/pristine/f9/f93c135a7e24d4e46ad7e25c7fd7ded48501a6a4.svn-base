package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.IntegerRule;

public class REN_NOTIC_INC_DAYS extends IntegerRule {

	private static final String REN_NOTIC_DAYS = "REN_NOTIC_DAYS";

	public REN_NOTIC_INC_DAYS(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		int renNoticeDays = IntegerRule.getEditValue(da, row, REN_NOTIC_DAYS);

		if (eval(_value >= renNoticeDays)) {
			_error.append(_column);
			_error.append(" must be less than ");
			_error.append(REN_NOTIC_DAYS);

			return false;
		}

		return true;
	}

}
