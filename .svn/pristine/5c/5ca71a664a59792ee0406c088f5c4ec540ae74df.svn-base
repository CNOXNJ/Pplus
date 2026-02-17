package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

public class TRX_CODE extends StringRule {

	private static final String TRX_ALLWD_IND = "TRX_ALLWD_IND";

	public TRX_CODE(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, TRX_ALLWD_IND);

		_values.add("OE");
		_values.add("TB");

		if (isEqual(obj, "W")) {
			if (!isEqual(_values)) {
				_error.append("If ");
				_error.append(TRX_ALLWD_IND);
				_error.append(" is W, then ");
				_error.append(_column);
				_error.append(" must be OE or TB");

				return false;
			}
		}

		return true;
	}
}
