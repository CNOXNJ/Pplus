/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT73T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class COLL_FEE_AMT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class COLL_FEE_AMT extends DoubleRule {

	private static final String COLL_FEE_RULE = "COLL_FEE_RULE";

	/**
	 * Constructor COLL_FEE_AMT
	 * 
	 * @param table
	 * @param column
	 */

	public COLL_FEE_AMT(String table, String column) {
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

		Object obj = da.getEditValue(row, COLL_FEE_RULE);

		_values.add("B");
		_values.add("C");

		if (isEqual(obj, _values)) {
			if (eval(_value <= 0)) {
				_error.append(_column);
				_error.append(" must be greater than 0 when ");
				_error.append(COLL_FEE_RULE);
				_error.append(" is B or C");

				return false;
			}
		}

		return true;
	}
}
