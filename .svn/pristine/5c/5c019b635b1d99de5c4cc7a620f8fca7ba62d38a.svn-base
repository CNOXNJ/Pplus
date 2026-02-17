/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TW53X;

/**
 * Insert the type's description here.
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PYMT_PUR_SER_CD
 * 
 */

public class PYMT_PUR_SER_CD extends
		com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String TABLE_PURPOSE = "TABLE_PURPOSE";

	/**
	 * PYMT_PUR_SER_CD constructor comment.
	 * 
	 * @param table
	 * @param column
	 */

	public PYMT_PUR_SER_CD(String table, String column) {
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

		if (isEqual(obj, "A")) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required if ");
				_error.append(TABLE_PURPOSE);
				_error.append(" is A.");
				return false;
			}
		} else if (isEqual(obj, "M") || isEqual(obj, "I")) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be spaces if ");
				_error.append(TABLE_PURPOSE);
				_error.append(" is M or I.");
				return false;
			}
		} else if (isEqual(obj, "A")) {
			if (!isEqual("")) {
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
