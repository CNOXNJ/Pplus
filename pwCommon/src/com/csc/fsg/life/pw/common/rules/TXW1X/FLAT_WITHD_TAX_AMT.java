/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TXW1X;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class FLAT_WITHD_TAX_AMT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FLAT_WITHD_TAX_AMT extends DoubleRule {

	private static final String TAX_TYPE_IND = "TAX_TYPE_IND";

	/**
	 * Constructor FLAT_WITHD_TAX_AMT
	 * 
	 * @param table
	 * @param column
	 */

	public FLAT_WITHD_TAX_AMT(String table, String column) {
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

		Object obj = da.getEditValue(row, TAX_TYPE_IND);

		_values.add("A");
		_values.add("C");

		if (isEqual(obj, _values)) {
			if (!isEqual(0)) {

				_error.append(_column);
				_error.append(" must be zero when ");
				_error.append(TAX_TYPE_IND);
				_error.append(" is equal to A or C");

				return false;
			}
		}

		return true;
	}
}
