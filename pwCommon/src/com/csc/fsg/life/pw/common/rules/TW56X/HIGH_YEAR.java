package com.csc.fsg.life.pw.common.rules.TW56X;

import com.csc.fsg.life.pw.common.rules.*;

public class HIGH_YEAR extends DoubleRule {

	private static final String LOW_YEAR = "LOW_YEAR";

	public HIGH_YEAR(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		double high = getEditValue(da, row, _column);
		double low = getEditValue(da, row, LOW_YEAR);

		if (high < low) {
			_error.append(_column);
			_error.append(" shoule be greater than ");
			_error.append(LOW_YEAR);
			return false;
		}

		return true;
	}
}
