/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT04T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class VP_PUAR_AVAIL_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class VP_PUAR_AVAIL_IND extends StringRule {

	private static final String VANISH_PREM_IND = "VANISH_PREM_IND";

	/**
	 * Constructor VP_PUAR_AVAIL_IND
	 * 
	 * @param table
	 * @param column
	 */

	public VP_PUAR_AVAIL_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, VANISH_PREM_IND);

		if (!isEqual(obj, "N")) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(VANISH_PREM_IND);
				_error.append(" is not N");

				return false;
			}
		} else {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be blank when ");
				_error.append(VANISH_PREM_IND);
				_error.append(" is N");

				return false;
			}
		}

		_values.add("F");
		_values.add("N");
		_values.add("P");

		if (isEqual(obj, _values)) {
			if (isEqual("B")) {
				_error.append(_column);
				_error.append(" cannot be B when ");
				_error.append(VANISH_PREM_IND);
				_error.append(" is F, N, or P");

				return false;
			}
		}

		return true;
	}
}
