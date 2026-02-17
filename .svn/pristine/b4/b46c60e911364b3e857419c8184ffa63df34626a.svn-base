package com.csc.fsg.life.pw.common.rules.T0D4X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

// WMA TT SPR# 72 - Perform cross-edits for Rate Type

public class RATE_TYPE extends StringRule {

	private static final String MVA_IND = "MVA_IND";

	public RATE_TYPE(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, MVA_IND);

		if (isEqual(obj, "Y")) { // WMA TT SPR# 72
			// WMA-PH1-1399 When Default value is selected NVPair
			// has Value as "" and Values as -Not Applicable so checking for
			// blank.
			if (isBlank()) {
				_error.append(_column);
				_error.append(" must be chosen if ");
				_error.append(MVA_IND + " is Y.");

				return false;
			}
		}

		return true;
	}
}
