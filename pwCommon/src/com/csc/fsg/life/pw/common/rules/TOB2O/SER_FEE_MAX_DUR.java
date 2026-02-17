
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOB2O;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class SER_FEE_MAX_DUR
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class SER_FEE_MAX_DUR
	extends IntegerRule {

	private static final String COMM_MAX_DURATION = "COMM_MAX_DURATION";

	/**
	 * Constructor SER_FEE_MAX_DUR
	 * @param table
	 * @param column
	 */

	public SER_FEE_MAX_DUR(String table, String column) {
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

		Object obj = da.getEditValue(row, COMM_MAX_DURATION);

		// start rpy 03/19/2002 9:02:16 AM spr 185
		// _values.add(new Integer(99));
		_values.add("99");
		// end   rpy 03/19/2002 9:02:16 AM spr 185

		if (isEqual(obj, _values)) {
			if (eval(_value != 98)) {
				_error.append(_column);
				_error.append(" must be  98 when ");
				_error.append(COMM_MAX_DURATION);
				_error.append(" is 99");

				return false;
			}
		}

		int obj1 = getEditValue(da, row, _column);
		int obj2 = getEditValue(da, row, COMM_MAX_DURATION);

		if (obj1!=98 && obj1 <= obj2) {
			_error.append(_column);
			_error.append(" must be greater than ");
			_error.append(COMM_MAX_DURATION);

			return false;
		}

		return true;
	}
}
