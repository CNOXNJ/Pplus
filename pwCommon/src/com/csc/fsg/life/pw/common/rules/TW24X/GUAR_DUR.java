package com.csc.fsg.life.pw.common.rules.TW24X;

import com.csc.fsg.life.pw.common.rules.*;

// WMA TT SPR# 154, 155 - Added this class to perform cross-edits.
public class GUAR_DUR extends StringRule {

	private static final String GUAR_TYPE = "GUAR_TYPE";

	public GUAR_DUR(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);
		Object obj = da.getEditValue(row, _column);
		String guarDur = obj.toString();
		String guarType = StringRule.getEditValue(da, row, GUAR_TYPE);

		if (guarType.equalsIgnoreCase("N") && !guarDur.equalsIgnoreCase("0")) {
			_error.append("If ");
			_error.append(GUAR_TYPE);
			_error.append(" is N-None, then ");
			_error.append(_column);
			_error.append(" must be 000.");
			return false;
		}

		return true;
	}

}
