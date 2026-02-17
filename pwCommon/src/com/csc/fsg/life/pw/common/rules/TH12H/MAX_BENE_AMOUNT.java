/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TH12H;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MAX_BENE_AMOUNT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MAX_BENE_AMOUNT extends DoubleRule {

	private static final String MIN_BENE_AMOUNT = "MIN_BENE_AMOUNT";

	/**
	 * Constructor MAX_BENE_AMOUNT
	 * 
	 * @param table
	 * @param column
	 */

	public MAX_BENE_AMOUNT(String table, String column) {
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

		long min = LongRule.getEditValue(da, row, MIN_BENE_AMOUNT);

		if (eval(_value < min)) {
			_error.append(_column);
			_error.append(" less than ");
			_error.append(MIN_BENE_AMOUNT);
			return false;
		}

		return true;
	}
}
