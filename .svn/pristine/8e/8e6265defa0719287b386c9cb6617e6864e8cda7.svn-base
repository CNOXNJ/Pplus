package com.csc.fsg.life.pw.common.rules.T0D4X;

import com.csc.fsg.life.pw.common.rules.DoubleRule;
import com.csc.fsg.life.pw.common.rules.IDataAccess;

// WMA TT SPR# 69 and 70 - Perform cross-edits for Rate Basis Adjustment

public class RATE_BASIS_ADJ extends DoubleRule {

	private static final String MVA_IND = "MVA_IND";

	public RATE_BASIS_ADJ(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, MVA_IND);

		if (isEqual(obj, "N")) { // WMA TT SPR# 70
			if (!isEqual(0)) {
				_error.append(_column + " must be 0.0000 when ");
				_error.append(MVA_IND + " is N.");

				return false;
			}
		}

		if (isEqual(obj, "Y")) { // WMA TT SPR# 69
			if (isEqual(0)) {
				_error.append(_column + " must be between ");
				_error.append("0.0000 and 9.9999 when ");
				_error.append(MVA_IND + " is Y.");

				return false;
			}
		}

		return true;
	}
}
