/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T114X;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PRODUCT_CODE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PRODUCT_CODE extends StringRule {

	private static final String AMOUNT_TYPE = "AMOUNT_TYPE";

	/**
	 * Constructor PRODUCT_CODE
	 * 
	 * @param table
	 * @param column
	 */

	public PRODUCT_CODE(String table, String column) {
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

		Object obj = da.getEditValue(row, AMOUNT_TYPE);

		if (isEqual(obj, "F")) {
			_values.add("U1");
			_values.add("U2");

			if (!isBlank()) {
				if (!((_value.equalsIgnoreCase("U1")) || (_value
				        .equalsIgnoreCase("U2")))) {
					_error.append(_column);
					_error.append(" must be U1 or U2 when ");
					_error.append(AMOUNT_TYPE);
					_error.append(" is equal to F");
					return false;
				}
			}
		}
		return true;
	}
}
