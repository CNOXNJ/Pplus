/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T065E;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class VAR_FND_PRJ_03
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class VAR_FND_PRJ_03 extends StringRule {

	private static final String COI_IND_03 = "COI_IND_03";

	/**
	 * Constructor VAR_FND_PRJ_03
	 * 
	 * @param table
	 * @param column
	 */

	public VAR_FND_PRJ_03(String table, String column) {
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

		Object obj = da.getEditValue(row, COI_IND_03);

		if (isBlank(obj)) {
			if (!isEqual("N/A")) {
				_error.append(_column);
				_error.append(" must be N/A when ");
				_error.append(COI_IND_03);
				_error.append(" is blank");
				return false;
			}
		}

		return true;
	}
}
