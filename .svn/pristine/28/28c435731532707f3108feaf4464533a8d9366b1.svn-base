/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T0C5X;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class FEE_PERCENT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FEE_PERCENT extends DoubleRule {

	private static final String FEE_AMOUNT = "FEE_AMOUNT";

	/**
	 * Constructor FEE_PERCENT
	 * 
	 * @param table
	 * @param column
	 */

	public FEE_PERCENT(String table, String column) {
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

		if (_value > 0) {

			double percent = DoubleRule.getEditValue(da, row, FEE_AMOUNT);

			if (percent > 0) {
				_error.append("Cannot have both ");
				_error.append(_column);
				_error.append(" and ");
				_error.append(FEE_AMOUNT);

				return false;
			}
		}

		return true;
	}
}
