package com.csc.fsg.life.pw.common.rules.T0D5X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.IntegerRule;
import com.csc.fsg.life.pw.common.rules.StringRule;

// WMA TT SPR# 80 - Perform cross-edits for Decl Int Rate Table Pointer

public class DCLR_INT_RT_TBL extends StringRule {

	private static final String DURATION = "DURATION";

	public DCLR_INT_RT_TBL(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		int intVal = IntegerRule.getEditValue(da, row, DURATION);

		if (intVal > 0) { // WMA TT SPR# 80
			if (isBlank()) {
				_error.append(_column + " is required when ");
				_error.append(DURATION + " is coded.");

				return false;
			}
		}

		return true;
	}
}
