/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TW53X;

/**
 * Insert the type's description here.
 * 
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class TABLE_TYPE
 */

public class TABLE_TYPE extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String TABLE_PURPOSE = "TABLE_PURPOSE";

	/**
	 * TABLE_TYPE constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public TABLE_TYPE(String table, String column) {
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

		Object obj = da.getEditValue(row, TABLE_PURPOSE);

		if (isEqual(obj, "M")) {
			if (!(isEqual("AGG") || isEqual("S&U"))) {
				_error.append(_column);
				_error.append(" must be AGG or S&U if ");
				_error.append(TABLE_PURPOSE);
				_error.append(" is M.");
				return false;
			}
		} else if (isEqual(obj, "I")) {
			if (!(isEqual("LVL") || isEqual("SEL"))) {
				_error.append(_column);
				_error.append(" must be LVL or SEL if ");
				_error.append(TABLE_PURPOSE);
				_error.append(" is I.");
				return false;
			}
		} else if (isEqual(obj, "A")) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be spaces if ");
				_error.append(TABLE_PURPOSE);
				_error.append(" is A.");
				return false;
			}
		}

		return true;
	}
}
