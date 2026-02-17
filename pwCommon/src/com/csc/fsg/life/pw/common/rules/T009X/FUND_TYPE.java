/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T009X;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/* Modifications: ENH915 */

/**
 * Class FUND_TYPE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FUND_TYPE extends StringRule {

	private static final String REBALANCING_IND = "REBALANCING_IND";

	/**
	 * Constructor FUND_TYPE
	 * 
	 * @param table
	 * @param column
	 */

	public FUND_TYPE(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check
	 * 
	 * @param row
	 * @param da
	 * @return
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, REBALANCING_IND);

		// ENH915 - add type "A"
		if (isEqual(obj, "Y")) {
			_values.add("C");
			_values.add("D");
			_values.add("L");
			// temporarily remove ENH915
			// _values.add("A");
			// _values.add("M"); #SPR 961

			if (isEqual(_values)) {
				_error.append(_column);
				// temporarily remove ENH915
				// _error.append(" cannot be A, C, D or L when ");
				_error.append(" cannot be C, D or L when ");
				_error.append(REBALANCING_IND);
				_error.append(" is Y");
				return false;
			}
		}

		return true;
	}
}
