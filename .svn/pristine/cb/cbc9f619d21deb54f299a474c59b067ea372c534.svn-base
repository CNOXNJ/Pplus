/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T046E;

/**
 * Insert the type's description here. Creation date: (01/18/2002 3:05 PM)
 * 
 * @author: Ganender Middha
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PREF_LOAN_INT_TBL
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PREF_LOAN_INT_TBL extends StringRule {

	/**
	 * PREF_LOAN_INT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public PREF_LOAN_INT_TBL(String table, String column) {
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

		if (isEqual("N/A")) {
			_error.append(_column);
			_error.append(" can't be N/A ");

			return false;
		}
		return true;
	}
}
