
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOB2O;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class EXP_ALLOW_DUR
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class EXP_ALLOW_DUR
	extends IntegerRule {

	private static final String EXP_ALLOW_RULE = "EXP_ALLOW_RULE";
	private static final String COMM_MAX_DURATION = "COMM_MAX_DURATION";

	/**
	 * Constructor EXP_ALLOW_DUR
	 * @param table
	 * @param column
	 */

	public EXP_ALLOW_DUR(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check 
	 * @param row
	 * @param da
	 * @return
	 *
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da)
		throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, EXP_ALLOW_RULE);

		_values.add("N");

		if (isEqual(obj, _values)) {
			if (eval(_value != 98)) {
				_error.append(_column);
				_error.append(" must be  98 when ");
				_error.append(EXP_ALLOW_RULE);
				_error.append(" is N");

				return false;
			}
		}

		_values.clear();
		_values.add("C");
		_values.add("P");

		if (isEqual(obj, _values)) {
			if (eval(_value == 98)) {
				_error.append(_column);
				_error.append(" cannot be  98 when ");
				_error.append(EXP_ALLOW_RULE);
				_error.append(" is C or P");

				return false;
			}
		}

		int obj1 = getEditValue(da, row, _column);
		int obj2 = getEditValue(da, row, COMM_MAX_DURATION);

		if (obj1!=98 && obj1 > obj2) {
			_error.append(_column);
			_error.append(" cannot be greater than ");
			_error.append(COMM_MAX_DURATION);

			return false;
		}

		return true;
	}
}
