package com.csc.fsg.life.pw.common.rules.T0D4X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

// WMA TT SPR# 67 and 68 - Perform cross-edits for Calculation Type

public class CALC_TYPE extends StringRule {

	private static final String MVA_IND = "MVA_IND";

	public CALC_TYPE(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, MVA_IND);

		if (isEqual(obj, "N")) { // WMA TT SPR# 67
			// WMA-PH1-1399 When Default value is selected NVPair
			// has Value as "" and Values as -Not Applicable so checking for
			// blank.
			if (!isBlank()) {
				_error.append(_column + " must be BLANK when ");
				_error.append(MVA_IND + " is N.");

				return false;
			}
		}

		if (isEqual(obj, "Y")) { // WMA TT SPR# 68
			if (isBlank()) {
				_error.append(_column + " can not be BLANK when ");
				_error.append(MVA_IND + " is Y.");

				return false;
			}
		}

		return true;
	}
}
