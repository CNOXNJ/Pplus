/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TH13H;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class FLAT_AMOUNT_SUBSET
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FLAT_AMOUNT_SUBSET extends StringRule {

	private static final String FLAT_PERCNT_SUBSET = "FLAT_PERCNT_SUBSET";

	private static final String FAV_SUBSET = "FAV_SUBSET";

	private static final String AMT_PER_UNIT_SUBST = "AMT_PER_UNIT_SUBST";

	/**
	 * Constructor FLAT_AMOUNT_SUBSET
	 * 
	 * @param table
	 * @param column
	 */

	public FLAT_AMOUNT_SUBSET(String table, String column) {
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

		Object obj_fav_subset = da.getEditValue(row, FAV_SUBSET);
		Object obj_flat_percnt_subset = da
		        .getEditValue(row, FLAT_PERCNT_SUBSET);
		Object obj_amt_per_unit_subst = da
		        .getEditValue(row, AMT_PER_UNIT_SUBST);

		if (!isEqual(obj_fav_subset, "N/A") && !isEqual("N/A")) {

			_error.append("Cannot have both Flat Amount and FAV charges");

			return false;
		}

		if (!isEqual(obj_amt_per_unit_subst, "N/A") && !isEqual("N/A")) {

			_error
			        .append("Cannot have both Flat Amount and amount per unit charges");

			return false;
		}

		if (!isEqual(obj_flat_percnt_subset, "N/A") && !isEqual("N/A")) {

			_error
			        .append("Cannot have both Flat Amount and flat percent charges ");

			return false;
		}

		return true;
	}

}
