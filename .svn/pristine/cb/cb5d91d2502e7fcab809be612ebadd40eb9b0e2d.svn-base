/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T014X;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class POLICY_DUR_END
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class POLICY_DUR_END extends IntegerRule {

	private static final String POLICY_DUR_START = "POLICY_DUR_START";

	/**
	 * Constructor POLICY_DUR_END
	 * 
	 * @param table
	 * @param column
	 */

	public POLICY_DUR_END(String table, String column) {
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

		int start = IntegerRule.getEditValue(da, row, POLICY_DUR_START);

		if (eval(_value < start)) {
			_error.append(_column);
			_error.append("  must be greater than or equal to ");
			_error.append(POLICY_DUR_START);
			return false;
		}

		return true;
	}

}
