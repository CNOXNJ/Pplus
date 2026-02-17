package com.csc.fsg.life.pw.common.rules.TW30X;

import com.csc.fsg.life.pw.common.rules.*;

public class GUAR_PCT_INCREASE extends DoubleRule {

	private static final String CAP_PCT = "CAP_PCT";

	public GUAR_PCT_INCREASE(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		double guarPct = getEditValue(da, row, _column);
		double capPct = getEditValue(da, row, CAP_PCT);

		if (capPct < guarPct) {
			_error.append(_column);
			_error.append(" shoule be less than ");
			_error.append(CAP_PCT);
			return false;
		}

		return true;
	}

}
