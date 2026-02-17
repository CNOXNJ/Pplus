
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBAO;

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class BANDING_DEF
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class BANDING_DEF
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String BANDING_METHOD = "BANDING_METHOD";
	private static final String HIGH_WATER_IND = "HIGH_WATER_IND";

	/**
	 * Constructor BANDING_DEF
	 * @param table
	 * @param column
	 */

	public BANDING_DEF(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check 
	 * @param row
	 * @param da
	 * @return
	 *
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da)
		throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, BANDING_METHOD);

		_values.add("S");

		if (isEqual(obj, _values)) {
			if (isEqual("A")) {
				_error.append(_column);
				_error.append(" cannot be A when ");
				_error.append(BANDING_METHOD);
				_error.append(" is S");

				return false;
			}
		}

		obj = null;
		_values.clear();

		obj = da.getEditValue(row, HIGH_WATER_IND);

		_values.add("Y");

		if (isEqual(obj, _values)) {
			if (!isEqual("U")) {
				_error.append(_column);
				_error.append(" must be U when ");
				_error.append(HIGH_WATER_IND);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
