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
 * Class EXTTERM_INS_RATING
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class EXTTERM_INS_RATING extends DoubleRule {

	private static final String EXTTERMINSAVA_IND = "EXTTERMINSAVA_IND";

	/**
	 * Constructor EXTTERM_INS_RATING
	 * 
	 * @param table
	 * @param column
	 */

	public EXTTERM_INS_RATING(String table, String column) {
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

		Object obj = da.getEditValue(row, EXTTERMINSAVA_IND);

		_values.add("A");
		_values.add("N");

		if (isEqual(obj, _values)) {
			if (!isEqual(0.0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(EXTTERMINSAVA_IND);
				_error.append(" is A or N");

				return false;
			}
		}

		return true;
	}
}
