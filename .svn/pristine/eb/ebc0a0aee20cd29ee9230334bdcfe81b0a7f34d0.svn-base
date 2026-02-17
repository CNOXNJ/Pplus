
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOB2O;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class COMM_MAX_DURATION
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class COMM_MAX_DURATION
	extends IntegerRule {

	private static final String EXP_ALLOW_RULE = "EXP_ALLOW_RULE";

	/**
	 * Constructor COMM_MAX_DURATION
	 * @param table
	 * @param column
	 */

	public COMM_MAX_DURATION(String table, String column) {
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

		return true;
	}
}
