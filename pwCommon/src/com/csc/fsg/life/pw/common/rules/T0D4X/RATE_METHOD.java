package com.csc.fsg.life.pw.common.rules.T0D4X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

// WMA TT SPR# 71 - Perform cross-edits for Rate Method

public class RATE_METHOD extends StringRule {

	private static final String MVA_IND = "MVA_IND";

	public RATE_METHOD(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, MVA_IND);

		if (isEqual(obj, "Y")) { // WMA TT SPR# 71
			if (isEqual("-")) {
				_error.append(_column);
				_error.append(" to select rates must be chosen if ");
				_error.append(MVA_IND + " is Y.");

				return false;
			}
		}

		return true;
	}
}
