/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TH13H;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PERCENT_CHRG_BASIS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PERCENT_CHRG_BASIS extends StringRule {

	private static final String FLAT_PERCNT_SUBSET = "FLAT_PERCNT_SUBSET";

	/**
	 * Constructor PERCENT_CHRG_BASIS
	 * 
	 * @param table
	 * @param column
	 */

	public PERCENT_CHRG_BASIS(String table, String column) {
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

		Object obj_flat_percnt_subset = da
		        .getEditValue(row, FLAT_PERCNT_SUBSET);

		if (isEqual(obj_flat_percnt_subset, "N/A") && !isBlank()) {

			_error.append("Flat Percent Subset is N/A. Value must be blank.");

			return false;
		}

		if (!isEqual(obj_flat_percnt_subset, "N/A") && isBlank()) {

			_error.append("Flat percent applies. Value is required.");

			return false;
		}

		return true;
	}

}
