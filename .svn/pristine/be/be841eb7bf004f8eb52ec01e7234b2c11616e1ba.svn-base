
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOB9O;

/**
 * Insert the type's description here.
 * Creation date: (06/26/2001 9:27:47 AM)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class FINRA_CODE_5
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class FINRA_CODE_5
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String FINRA_CODE_2 = "FINRA_CODE_2";
	private static final String FINRA_CODE_3 = "FINRA_CODE_3";
	private static final String FINRA_CODE_4 = "FINRA_CODE_4";
	private static final String FINRA_CODE_1 = "FINRA_CODE_1";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public FINRA_CODE_5(String table, String column) {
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

		Object objFinra2 = da.getEditValue(row, FINRA_CODE_2);
		Object objFinra3 = da.getEditValue(row, FINRA_CODE_3);
		Object objFinra4 = da.getEditValue(row, FINRA_CODE_4);
		Object objFinra1 = da.getEditValue(row, FINRA_CODE_1);

		if (isBlank() && isBlank(objFinra2) && isBlank(objFinra3) && isBlank(objFinra4) && isBlank(objFinra1)) {
			_error.append("At least 1 National Series field needs to be populated with a value");

			return false;
		}

		return true;
	}
}
