package com.csc.fsg.life.pw.common.rules.TW67X;

import com.csc.fsg.life.pw.common.rules.*;

public class RESERVE_TYPE extends StringRule {

	// private static final String AGE_CALC_RULE = "AGE_CALC_RULE";

	public RESERVE_TYPE(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		// super.check(row, da);
		//
		// Object obj = da.getEditValue(row, _column);
		// String resType = obj.toString();
		// Object ageObj = da.getEditValue(row, AGE_CALC_RULE);
		// String ageCalRule = ageObj.toString();
		// if ((resType.equals("GAAP")) ||(resType.equals("IRS"))) {
		// if (!ageCalRule.equals("N") && !ageCalRule.equals("L")) {
		// _error.append(AGE_CALC_RULE);
		// _error.append(" should be N or L when " + _column + " is GAAP or
		// IRS.");
		// return false;
		// }
		// }

		return true;
	}
}
