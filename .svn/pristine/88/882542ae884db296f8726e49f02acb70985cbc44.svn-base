package com.csc.fsg.life.pw.common.rules.T0C8X;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

public class DISCOUNT_MTHD extends StringRule {

	private static final String VALUATION_TYPE = "VALUATION_TYPE";

	public DISCOUNT_MTHD(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, VALUATION_TYPE);

		if (isEqual(obj, "H")) {
			if (!isEqual("C")) {
				_error.append("If " + VALUATION_TYPE);
				_error.append(" is H, then ");
				_error.append(_column);
				_error.append(" must be C");

				return false;
			}
		}

		_values.add("P");
		_values.add("D");

		if (isEqual(obj, _values)) {
			if (!isEqual("A")) {
				_error.append("If " + VALUATION_TYPE);
				_error.append(" is P or D, then ");
				_error.append(_column);
				_error.append(" must be A");

				return false;
			}
		}

		return true;
	}

}
