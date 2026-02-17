
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBAO;

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class PREMIUM_IND
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class PREMIUM_IND
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String VARIATION_CODE_1 = "VARIATION_CODE_1";
	private static final String BANDING_DEF = "BANDING_DEF";

	/**
	 * Constructor PREMIUM_IND
	 * @param table
	 * @param column
	 */

	public PREMIUM_IND(String table, String column) {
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

		_values.add("A");

		if (isEqual(obj, _values)) {
			if (!isEqual("P")) {
				_error.append(_column);
				_error.append(" must be P when ");
				_error.append(VARIATION_CODE_1);
				_error.append(" is A");

				return false;
			}
		}

		obj = da.getEditValue(row, BANDING_DEF);

		_values.clear();
		_values.add("U");

		if (isEqual(obj, _values)) {
			if (!isEqual("P")) {
				_error.append(_column);
				_error.append(" must be P when ");
				_error.append(BANDING_DEF);
				_error.append(" is U");

				return false;
			}
		}

		return true;
	}
}
