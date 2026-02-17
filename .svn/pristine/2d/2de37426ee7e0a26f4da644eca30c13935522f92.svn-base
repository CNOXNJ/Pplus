
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBAO;

/**
 *
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MIN_PREM_END_DUR
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class MIN_PREM_END_DUR
	extends IntegerRule {

	private static final String VARIATION_CODE_1 = "VARIATION_CODE_1";

	/**
	 * Constructor MIN_PREM_END_DUR
	 * @param table
	 * @param column
	 */

	public MIN_PREM_END_DUR(String table, String column) {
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

		Object obj = da.getEditValue(row, VARIATION_CODE_1);

		if (!isBlank(obj)) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(VARIATION_CODE_1);
				_error.append(" is entered");
				return false;
			}

			_values.add("A");
			_values.add("T");

			if (isEqual(obj, _values)) {
				if (eval(_value != 99)) {

					_error.append(_column);
					_error.append(" must be 99 when ");
					_error.append(VARIATION_CODE_1);
					_error.append(" is A or T ");

					return false;
				}
			}
		}

		return true;
	}
}
