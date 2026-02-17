/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TH13H;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CHARGE_FREQUENCY
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CHARGE_FREQUENCY extends StringRule {

	private static final String AMT_PER_UNIT_SUBST = "AMT_PER_UNIT_SUBST";

	private static final String FLAT_AMOUNT_SUBSET = "FLAT_AMOUNT_SUBSET";

	private static final String FLAT_PERCNT_SUBSET = "FLAT_PERCNT_SUBSET";

	/**
	 * Constructor CHARGE_FREQUENCY
	 * 
	 * @param table
	 * @param column
	 */

	public CHARGE_FREQUENCY(String table, String column) {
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
		Object obj_amt_per_unit_subst = da
		        .getEditValue(row, AMT_PER_UNIT_SUBST);

		if (!isEqual("NA") && isEqual(obj_flat_amount_subset, "N/A")
		        && isEqual(obj_flat_percnt_subset, "N/A")
		        && isEqual(obj_amt_per_unit_subst, "N/A")) {
			_error
			        .append("Frequency must be NA when amount per unit, flat amount and flat percent are N/A. ");
			return false;
		}

		return true;
	}

}
