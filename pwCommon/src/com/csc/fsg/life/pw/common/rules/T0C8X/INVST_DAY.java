package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

public class INVST_DAY extends StringRule {

	private static final String INVST_TIM_PERD = "INVST_TIM_PERD";

	public INVST_DAY(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, INVST_TIM_PERD);

		if (isEqual(obj, "N")) {
			if (!isBlank()) {
				_error.append("If " + INVST_TIM_PERD);
				_error.append(" is N, then ");
				_error.append(_column);
				_error.append(" must be blank");

				return false;
			}
		}

		if (isEqual(obj, "W")) {
			if (isBlank()) {
				_error.append("If " + INVST_TIM_PERD);
				_error.append(" is W, then ");
				_error.append(_column);
				_error.append(" cannot be blank");

				return false;
			}
		}

		return true;
	}

}
