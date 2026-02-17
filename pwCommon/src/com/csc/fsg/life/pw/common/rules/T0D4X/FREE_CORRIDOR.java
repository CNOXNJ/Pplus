package com.csc.fsg.life.pw.common.rules.T0D4X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

// WMA TT SPR# 77 - Perform cross-edits for Free Corridor

public class FREE_CORRIDOR extends StringRule {

	private static final String MVA_IND = "MVA_IND";

	public FREE_CORRIDOR(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, MVA_IND);

		if (isEqual(obj, "Y")) { // WMA TT SPR# 77
			if (isEqual("-")) {
				_error.append(_column);
				_error.append(" selection must be Yes or No if ");
				_error.append(MVA_IND + " is Y.");

				return false;
			}
		}

		return true;
	}
}
