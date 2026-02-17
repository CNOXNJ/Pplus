/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TH12H;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class BENE_PERIOD_AGE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BENE_PERIOD_AGE extends DoubleRule {

	private static final String BENE_PERIOD_BASIS = "BENE_PERIOD_BASIS";

	/**
	 * Constructor BENE_PERIOD_AGE
	 * 
	 * @param table
	 * @param column
	 */

	public BENE_PERIOD_AGE(String table, String column) {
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

		Object obj_bene_period_basis = da.getEditValue(row, BENE_PERIOD_BASIS);

		if (isEqual(0) && !isBlank(obj_bene_period_basis)) {

			_error
			        .append("Benefit Period Age/Years must be greater than '000' when Benefit Period Basis is selected.");

			return false;
		}
		if (!isEqual(0) && isBlank(obj_bene_period_basis)) {

			_error
			        .append("Benefit Period Age/Years must be '000' when Benefit Period Basis is blank.");

			return false;
		}

		return true;
	}

}
