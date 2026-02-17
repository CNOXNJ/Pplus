
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBAO;

/**
 *
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CHRBK_MAX_DUR
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class CHRBK_MAX_DUR
	extends IntegerRule {

	private static final String CHRBK_IND = "CHRBK_IND";

	/**
	 * Constructor CHRBK_MAX_DUR
	 * @param table
	 * @param column
	 */

	public CHRBK_MAX_DUR(String table, String column) {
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

		if (!isBlank(obj)) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(CHRBK_IND);
				_error.append(" is entered");
				return false;
			}

			_values.add("N");

			if (isEqual(obj, _values)) {
				if (eval(_value != 999)) {
					_error.append(_column);
					_error.append(" must be 999 ");
					_error.append(CHRBK_IND);
					_error.append(" is N ");

					return false;
				}
			}
		}

		return true;
	}
}
