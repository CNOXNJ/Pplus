package com.csc.fsg.life.pw.common.rules.T0D4X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

// WMA TT SPR# 78 - Perform cross-edits for Guaranteed Surrender Value

public class GUAR_SURR_VAL extends StringRule {

	private static final String MVA_IND = "MVA_IND";

	private static final String TRX_CODE = "TRX_CODE";

	public GUAR_SURR_VAL(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, MVA_IND);
		Object obj1 = da.getEditValue(row, TRX_CODE);

		if (isEqual(obj, "Y")) { // WMA TT SPR# 78
			_values.add("TA");
			_values.add("PA");
			_values.add("TZ");

			if (isEqual(obj1, _values)) {
				if (isEqual("-")) {
					_error.append("For full surrenders, " + _column);
					_error.append(" selection must be Yes or No if ");
					_error.append(MVA_IND + " is Y.");

					return false;
				}
			}
		}

		return true;
	}
}
