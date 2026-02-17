package com.csc.fsg.life.pw.common.rules.TW15X;

import com.csc.fsg.life.pw.common.rules.*;

public class JNT_ANN_STAT extends StringRule {

	private static final String JNT_ANN_PCT = "JNT_ANN_PCT";

	public JNT_ANN_STAT(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		if (isEqual("L")) {
			// WMA TT SPR# 741
			double annPct = DoubleRule.getEditValue(da, row, JNT_ANN_PCT);

			if (annPct <= 0) {
				_error.append(JNT_ANN_PCT);
				_error.append(" should be > 0 when " + _column + " is L");
				return false;
			}

		}

		return true;

	}

}
