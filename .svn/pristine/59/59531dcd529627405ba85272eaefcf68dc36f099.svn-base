
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOB2O;

/**
 * Insert the type's description here.
 * Creation date: (06/26/2001 9:27:47 AM)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class EXP_ALLOW_TBL
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class EXP_ALLOW_TBL
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String EXP_ALLOW_RULE = "EXP_ALLOW_RULE";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public EXP_ALLOW_TBL(String table, String column) {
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

		Object obj = da.getEditValue(row, EXP_ALLOW_RULE);

		_values.add("N");

		if (isEqual(obj, _values)) {
			if (!isEqual("N/A")) {
				_error.append(_column);
				_error.append(" must be N/A when ");
				_error.append(EXP_ALLOW_RULE);
				_error.append(" is N");

				return false;
			}
		}

		_values.clear();
		_values.add("C");
		_values.add("P");

		if (isEqual(obj, _values)) {
			if (isEqual("N/A")) {
				_error.append(_column);
				_error.append(" must not be N/A when ");
				_error.append(EXP_ALLOW_RULE);
				_error.append(" is C or P");

				return false;
			}
		}

		return true;
	}
}
