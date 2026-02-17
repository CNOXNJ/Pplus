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
 * Class PCT_INIT_PREM
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PCT_INIT_PREM extends DoubleRule {

	private static final String PCT_INIT_PREM_TBL = "PCT_INIT_PREM_TBL";

	/**
	 * Constructor PCT_INIT_PREM
	 * 
	 * @param table
	 * @param column
	 */

	public PCT_INIT_PREM(String table, String column) {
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

		if (!isBlank()) {
			Object obj = da.getEditValue(row, PCT_INIT_PREM_TBL);

			if (!isBlank(obj) && (!isEqual(obj, "N/A"))) {

				double pctTbl = getEditValue(da, row, PCT_INIT_PREM_TBL);

				if (eval(pctTbl != 0.0) && (!isEqual(0.0))) {
					_error.append(_column);
					_error.append(" and ");
					_error.append(PCT_INIT_PREM_TBL);
					_error.append(" cannot both have values");

					return false;
				}
			}
		}

		return true;
	}
}
