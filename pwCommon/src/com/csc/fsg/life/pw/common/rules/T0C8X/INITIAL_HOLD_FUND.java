package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.IntegerRule;

public class INITIAL_HOLD_FUND extends IntegerRule {

	private static final String INVST_TIM_PERD = "INVST_TIM_PERD";

	public INITIAL_HOLD_FUND(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, INVST_TIM_PERD);

		if (isEqual(obj, "N")) {
			if (!isEqual(da.getDefaultFund())) {
				_error.append("If " + INVST_TIM_PERD);
				_error.append(" is N, then ");
				_error.append(_column);
				_error.append(" must be " + da.getDefaultFund());

				return false;
			}
		}

		return true;
	}

}
