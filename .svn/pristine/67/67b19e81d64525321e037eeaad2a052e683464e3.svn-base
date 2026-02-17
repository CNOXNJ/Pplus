package com.csc.fsg.life.pw.common.rules.T0D4X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

// WMA TT SPR# 76 - Perform cross-edits for Include Taxes

public class INCLUDE_TAX extends StringRule {

	private static final String MVA_IND = "MVA_IND";

	public INCLUDE_TAX(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, MVA_IND);

		if (isEqual(obj, "Y")) { // WMA TT SPR# 76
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
