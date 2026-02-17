
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBAO;

/**
 * Insert the type's description here.
 * Creation date: (06/26/2001 9:27:47 AM)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class CHRBK_BASIS
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class CHRBK_BASIS
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String CHRBK_IND = "CHRBK_IND";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public CHRBK_BASIS(String table, String column) {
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

		Object obj = da.getEditValue(row, CHRBK_IND);

		_values.add("N");

		if (isEqual(obj, _values)) {
			if (!isEqual("NA")) {
				_error.append(_column);
				_error.append(" must be NA when ");
				_error.append(CHRBK_IND);
				_error.append(" is N");

				return false;
			}
		}

		_values.clear();
		_values.add("Y");

		if (isEqual(obj, _values)) {
			if (!(isEqual("LIFO") || isEqual("FIFO"))) {
				_error.append(_column);
				_error.append(" must be LIFO or FIFO when ");
				_error.append(CHRBK_IND);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
