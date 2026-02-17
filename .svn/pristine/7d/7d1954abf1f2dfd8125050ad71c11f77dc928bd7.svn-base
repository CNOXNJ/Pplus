package com.csc.fsg.life.pw.common.rules.TW24X;

import com.csc.fsg.life.pw.common.rules.*;

public class FUND_NUMBER extends StringRule { // WMA TT SPR# 170

	private static final String AIR = "AIR";

	public FUND_NUMBER(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, _column);
		String fundNumber = obj.toString();

		Object airObj = da.getEditValue(row, AIR);
		String assumedIntRate = airObj.toString();

		if (assumedIntRate.equals("99.999")) {
			if (fundNumber.equals(String.valueOf(da.getDefaultFund()))) {
				_error.append("Fund Number");
				_error.append(" should be from 1 to ");
				_error.append(da.getMaxFundNumber());
				_error.append(" when " + AIR + " is 99.999");
				return false;
			}
		}

		return true;
	}

}
