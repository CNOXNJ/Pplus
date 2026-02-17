package com.csc.fsg.life.pw.common.rules.TW04X;

import com.csc.fsg.life.pw.common.rules.DoubleRule;
import com.csc.fsg.life.pw.common.rules.IDataAccess;

public class NUMBER_FREE_TRNFR extends DoubleRule {

	private static final String FUND_TRAN_IND = "FUND_TRAN_IND";

	public NUMBER_FREE_TRNFR(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, FUND_TRAN_IND);

		if (!isBlank(obj)) {
			if (isEqual(0)) {
				_error.append("If " + FUND_TRAN_IND);
				_error.append(" is not Blank, then ");
				_error.append(_column + " cannot be 0");
				return false;
			}
		}

		return true;
	}

}
