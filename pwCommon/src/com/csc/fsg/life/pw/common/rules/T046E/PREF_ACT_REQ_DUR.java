/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T046E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PREF_ACT_REQ_DUR
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PREF_ACT_REQ_DUR extends IntegerRule {

	private static final String MAX_POLICY_DUR = "MAX_POLICY_DUR";

	/**
	 * Constructor PREF_ACT_REQ_DUR
	 * 
	 * @param table
	 * @param column
	 */

	public PREF_ACT_REQ_DUR(String table, String column) {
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

		int max = getEditValue(da, row, MAX_POLICY_DUR);

		if (eval(_value > max)) {
			_error.append(_column);
			_error.append(" must be less than or equal to ");
			_error.append(MAX_POLICY_DUR);

			return false;
		}

		return true;
	}
}
