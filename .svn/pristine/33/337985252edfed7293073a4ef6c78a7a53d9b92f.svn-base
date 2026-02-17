/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TH13H;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class AMT_PER_UNIT_SUBST
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AMT_PER_UNIT_SUBST extends StringRule {

	private static final String FLAT_AMOUNT_SUBSET = "FLAT_AMOUNT_SUBSET";

	private static final String FLAT_PERCNT_SUBSET = "FLAT_PERCNT_SUBSET";

	/**
	 * Constructor AMT_PER_UNIT_SUBST
	 * 
	 * @param table
	 * @param column
	 */

	public AMT_PER_UNIT_SUBST(String table, String column) {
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

		Object obj_flat_amount_subset = da
		        .getEditValue(row, FLAT_AMOUNT_SUBSET);
		Object obj_flat_percnt_subset = da
		        .getEditValue(row, FLAT_PERCNT_SUBSET);

		if (!isEqual(obj_flat_amount_subset, "N/A") && !isEqual("N/A")) {

			_error
			        .append("Cannot have both Amount per Unit and a flat amount charge ");

			return false;
		}

		if (!isEqual(obj_flat_percnt_subset, "N/A") && !isEqual("N/A")) {

			_error
			        .append("Cannot have both Amount per Unit and a flat percent charge ");

			return false;
		}

		return true;
	}

}
