
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT04T;

/**
 *
 * @author smasarur
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CVG_LEVEL_ACCT_IND
 *
 */

public class CVG_LEVEL_ACCT_IND
	extends StringRule {

	private static final String NET_ANN_PREM_IND = "NET_ANN_PREM_IND";

	/**
	 * Constructor NET_ANN_PREM_IND
	 * @param table
	 * @param column
	 */

	public CVG_LEVEL_ACCT_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, NET_ANN_PREM_IND);

		if (isEqual(obj, "Y")) {
			_values.add("Y");
			if (!isEqual(_values)) {
				_error.append(_column);
				_error.append(" must be Y when ");
				_error.append(NET_ANN_PREM_IND);
				_error.append(" is Y");

				return false;
			}
		}
		return true;
	}
}
