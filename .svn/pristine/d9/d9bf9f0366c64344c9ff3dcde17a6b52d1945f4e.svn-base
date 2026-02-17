package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

public class INVST_DD_2 extends StringRule {

	private static final String INVST_TIM_PERD = "INVST_TIM_PERD";

	public INVST_DD_2(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, INVST_TIM_PERD);

		if (!isEqual(obj, "M")) {
			if (!isBlank()) {
				_error.append("If " + INVST_TIM_PERD);
				_error.append(" is not M, then ");
				_error.append(_column);
				_error.append(" must be blank");

				return false;
			}
		}

		return true;
	}

}
