/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T033E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class RSDL_CSH_VAL
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RSDL_CSH_VAL extends DoubleRule {

	private static final String RESIDUAL_INDICATOR = "RESIDUAL_INDICATOR";

	/**
	 * Constructor RSDL_CSH_VAL
	 * 
	 * @param table
	 * @param column
	 */

	public RSDL_CSH_VAL(String table, String column) {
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

		Object obj = da.getEditValue(row, RESIDUAL_INDICATOR);

		_values.add("2");
		_values.add("3");
		_values.add("6");

		if (isEqual(obj, _values)) {
			if (!isEqual(0.0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(RESIDUAL_INDICATOR);
				_error.append(" is 2, 3, or 6");

				return false;
			}
		}

		return true;
	}
}
