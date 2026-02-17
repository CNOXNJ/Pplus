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
 * Class VANISH_PREM_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class VANISH_PREM_IND extends StringRule {

	private static final String VP_PUAR_AVAIL_IND = "VP_PUAR_AVAIL_IND";

	/**
	 * Constructor VANISH_PREM_IND
	 * 
	 * @param table
	 * @param column
	 */

	public VANISH_PREM_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, VP_PUAR_AVAIL_IND);

		if (isEqual(obj, "F")) {
			_values.add("B");
			_values.add("F");

			if (!isEqual(_values)) {
				_error.append(_column);
				_error.append(" must be B or F when ");
				_error.append(VP_PUAR_AVAIL_IND);
				_error.append(" is F");

				return false;
			}
		} else if (isEqual(obj, "P")) {
			_values.add("B");
			_values.add("P");

			if (!isEqual(_values)) {
				_error.append(_column);
				_error.append(" must be B or P when ");
				_error.append(VP_PUAR_AVAIL_IND);
				_error.append(" is P");

				return false;
			}
		}

		return true;
	}
}
