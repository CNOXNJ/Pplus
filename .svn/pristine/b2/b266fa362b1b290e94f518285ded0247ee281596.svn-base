
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTC1T;

/**
 *
 * @author Smasarur
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ETI_EXPIR_MEC_REV
 *
 * @author CSC-FSG,E.Hartford
 * @version 
 */

public class ETI_EXPIR_MEC_REV
	extends IntegerRule {

	private static final String REINSTAT_MATL_CHG = "REINSTAT_MATL_CHG";

	/**
	 * Constructor ETI_EXPIR_MEC_REV
	 * @param table
	 * @param column
	 */

	public ETI_EXPIR_MEC_REV(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check 
	 * @param row
	 * @param da
	 * @return
	 *
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da)
		throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, REINSTAT_MATL_CHG);

		if (isBlank()) {
				_error.append(_column);
				_error.append(" is required ");
				
				return false;
			}
		if (isEqual(obj, "Y")) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(REINSTAT_MATL_CHG);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
