package com.csc.fsg.life.pw.common.rules.TW04X;

import com.csc.fsg.life.pw.common.rules.DoubleRule;
import com.csc.fsg.life.pw.common.rules.IDataAccess;

public class MRD_NOTE_DAYS extends DoubleRule {

	private static final String MRD_IND = "MRD_IND";

	public MRD_NOTE_DAYS(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, MRD_IND);

		if (isEqual(obj, "Y")) {
			if (_value <= 0) {
				_error.append("If " + MRD_IND);
				_error.append(" is Y, then ");
				_error.append(_column + " must be > 0");
				return false;
			}
		}

		if (isEqual(obj, "N")) {
			if (!isEqual(0)) {
				_error.append("If " + MRD_IND);
				_error.append(" is N, then ");
				_error.append(_column + " must be 0");
				return false;
			}
		}

		return true;
	}

}
