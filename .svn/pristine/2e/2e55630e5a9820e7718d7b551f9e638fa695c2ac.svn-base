package com.csc.fsg.life.pw.common.rules.TW04X;

import com.csc.fsg.life.pw.common.rules.*;

public class MRD_IND extends StringRule {

	private static final String MRD_NOTE_DAYS = "MRD_NOTE_DAYS";

	public MRD_IND(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);

		Object obj = da.getEditValue(row, _column);
		String mrdInd = obj.toString();

		int mrdDays = IntegerRule.getEditValue(da, row, MRD_NOTE_DAYS);

		if (mrdInd.equals("Y")) {
			if (mrdDays < 1) {
				_error.append(MRD_NOTE_DAYS);
				_error.append(" should be > 000 when " + _column + " is Y");
			}

		} else if (mrdInd.equals("N")) {
			if (mrdDays != 0) {
				_error.append(MRD_NOTE_DAYS);
				_error.append(" should be 0 when " + _column + " is N");
			}
		}

		return true;
	}

}
