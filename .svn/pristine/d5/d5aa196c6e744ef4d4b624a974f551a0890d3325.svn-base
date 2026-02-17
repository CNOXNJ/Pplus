package com.csc.fsg.life.pw.common.rules.T0D4X;

import com.csc.fsg.life.pw.common.rules.DoubleRule;
import com.csc.fsg.life.pw.common.rules.IDataAccess;

// WMA TT SPR# 73 - Perform cross-edits for Market Value Factor Adjustment

public class MKT_VAL_FACT_ADJ extends DoubleRule {

	private static final String MVA_IND = "MVA_IND";

	public MKT_VAL_FACT_ADJ(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, MVA_IND);

		if (isEqual(obj, "N")) { // WMA TT SPR# 73
			if (!isEqual(0)) {
				_error.append(_column + " must be 0.0000 when ");
				_error.append(MVA_IND + " is N.");

				return false;
			}
		}

		return true;
	}
}
