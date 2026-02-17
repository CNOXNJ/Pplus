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
 * Class DEATH_BEN_AMT_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class DEATH_BEN_AMT_IND extends StringRule {

	private static final String LEVEL_PREM_IND = "LEVEL_PREM_IND";

	/**
	 * Constructor DEATH_BEN_AMT_IND
	 * 
	 * @param table
	 * @param column
	 */

	public DEATH_BEN_AMT_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, LEVEL_PREM_IND);

		if (isEqual(obj, "L")) {
			_values.add("1");
			_values.add("6");
			_values.add("X");

			if (!isEqual(_values)) {
				_error.append(_column);
				_error.append(" must be 1, 6, or X when ");
				_error.append(LEVEL_PREM_IND);
				_error.append(" is L");

				return false;
			}
		}

		return true;
	}
}
