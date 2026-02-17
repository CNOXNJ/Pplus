/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TED7Z;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class AUTO_ORDER
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AUTO_ORDER extends StringRule {

	private static final String REQUIREMENT_TYPE = "REQUIREMENT_TYPE";

	/**
	 * Constructor AUTO_ORDER
	 * 
	 * @param table
	 * @param column
	 */

	public AUTO_ORDER(String table, String column) {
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

		Object obj = da.getEditValue(row, REQUIREMENT_TYPE);

		_values.add("PO");
		_values.add("PP");

		if (isEqual(obj, _values)) {
			if (!isEqual("Y")) {
				_error.append(_column);
				_error.append(" must be Y when ");
				_error.append(REQUIREMENT_TYPE);
				_error.append(" is PO or PP");

				return false;
			}
		} else if (isEqual(obj, "MIBX")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(REQUIREMENT_TYPE);
				_error.append(" is MIBX");

				return false;
			}
		}

		return true;
	}
}
