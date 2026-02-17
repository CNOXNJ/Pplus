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
 * Class RSDL_COI_MMS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RSDL_COI_MMS extends IntegerRule {

	private static final String RESIDUAL_INDICATOR = "RESIDUAL_INDICATOR";

	/**
	 * Constructor RSDL_COI_MMS
	 * 
	 * @param table
	 * @param column
	 */

	public RSDL_COI_MMS(String table, String column) {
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

		_values.add("1");
		_values.add("3");
		_values.add("5");

		if (isEqual(obj, _values)) {
			if (!isEqual(0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(RESIDUAL_INDICATOR);
				_error.append(" is 1, 3, or 5");

				return false;
			}
		}

		return true;
	}
}
