package com.csc.fsg.life.pw.common.rules.TW48X;

import com.csc.fsg.life.pw.common.rules.*;

public class HIGH_PUR_YEAR extends DoubleRule {

	private static final String LOW_PUR_YEAR = "LOW_PUR_YEAR";

	public HIGH_PUR_YEAR(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);
		double lpy = getEditValue(da, row, LOW_PUR_YEAR);
		double hpy = getEditValue(da, row, _column);
		if (lpy > hpy) {
			_error.append(_column);
			_error.append(" should be > " + LOW_PUR_YEAR);
			return false;
		}
		return true;
	}

}
