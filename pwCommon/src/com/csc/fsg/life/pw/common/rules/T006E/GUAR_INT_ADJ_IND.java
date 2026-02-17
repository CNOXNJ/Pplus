/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T006E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class GUAR_INT_ADJ_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class GUAR_INT_ADJ_IND extends StringRule {

	private static final String COI_METHOD = "COI_METHOD";

	/**
	 * Constructor GUAR_INT_ADJ_IND
	 * 
	 * @param table
	 * @param column
	 */

	public GUAR_INT_ADJ_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, COI_METHOD);

		if (isEqual(obj, "F")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(COI_METHOD);
				_error.append(" is equal to F");
				return false;
			}
		}

		return true;
	}
}
