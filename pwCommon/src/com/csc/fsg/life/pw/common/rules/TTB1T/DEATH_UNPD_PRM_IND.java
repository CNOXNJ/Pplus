/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB1T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class DEATH_UNPD_PRM_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class DEATH_UNPD_PRM_IND extends StringRule {

	private static final String UNERND_PRM_DTH_IND = "UNERND_PRM_DTH_IND";

	/**
	 * Constructor DEATH_UNPD_PRM_IND
	 * 
	 * @param table
	 * @param column
	 */

	public DEATH_UNPD_PRM_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, UNERND_PRM_DTH_IND);

		if (isEqual(obj, "D")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(UNERND_PRM_DTH_IND);
				_error.append(" is D");

				return false;
			}
		}

		return true;
	}
}
