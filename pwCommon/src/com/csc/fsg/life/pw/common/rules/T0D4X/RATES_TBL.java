/**
 * 
 */
package com.csc.fsg.life.pw.common.rules.T0D4X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

// WMA TT SPR# 79 - Perform cross-edits for Rates Table

public class RATES_TBL extends StringRule {

	private static final String RATE_TYPE = "RATE_TYPE";

	public RATES_TBL(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, RATE_TYPE);

		if (isEqual(obj, "D")) { // WMA TT SPR# 79
			if (isBlank()) {
				_error.append(_column);
				_error.append(" can not be blank if ");
				_error.append(RATE_TYPE + " is D.");

				return false;
			}
		}

		return true;
	}
}
