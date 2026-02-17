/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB1T;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ABR_MAX_BASE_AMT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ABR_MAX_BASE_AMT extends DoubleRule {

	private static final String ABR_MIN_BASE_AMT = "ABR_MIN_BASE_AMT";

	/**
	 * Constructor ABR_MAX_BASE_AMT
	 * 
	 * @param table
	 * @param column
	 */

	public ABR_MAX_BASE_AMT(String table, String column) {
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

		double amt = DoubleRule.getEditValue(da, row, ABR_MIN_BASE_AMT);

		// double value = DoubleRule.parseDouble(_value);

		if (_value < amt) {
			_error.append(_column);
			_error.append(" must be greater than or equal to ");
			_error.append(ABR_MIN_BASE_AMT);
			return false;
		}
		return true;
	}
}
