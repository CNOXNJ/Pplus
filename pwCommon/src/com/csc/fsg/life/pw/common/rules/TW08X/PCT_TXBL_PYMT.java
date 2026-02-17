package com.csc.fsg.life.pw.common.rules.TW08X;

import com.csc.fsg.life.pw.common.rules.*;

public class PCT_TXBL_PYMT extends DoubleRule {

	private static final String BKUP_WTHHLD_CODE = "BKUP_WTHHLD_CODE";

	public PCT_TXBL_PYMT(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		// WMA TT SPR#45
		if (isEqual(0)) {
			Object obj = da.getEditValue(row, BKUP_WTHHLD_CODE);
			String bkupWthhldCode = obj.toString();

			if (isEqual(bkupWthhldCode, "Y")) {
				_error.append("If " + BKUP_WTHHLD_CODE + " is Y, ");
				_error.append(_column + " cannot be BLANK \n");
				return false;
			}

		}

		return true;

	}
}
