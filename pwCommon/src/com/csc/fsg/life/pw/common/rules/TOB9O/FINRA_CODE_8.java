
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
 * Class FINRA_CODE_8
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class FINRA_CODE_8
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String FINRA_CODE_7 = "FINRA_CODE_7";
	private static final String FINRA_CODE_6 = "FINRA_CODE_6";
	private static final String FINRA_CODE_9 = "FINRA_CODE_9";
	private static final String FINRA_CODE_10 = "FINRA_CODE_10";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public FINRA_CODE_8(String table, String column) {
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

		Object objFinra7 = da.getEditValue(row, FINRA_CODE_7);
		Object objFinra6 = da.getEditValue(row, FINRA_CODE_6);
		Object objFinra9 = da.getEditValue(row, FINRA_CODE_9);
		Object objFinra10 = da.getEditValue(row, FINRA_CODE_10);

		_values.add("");

		if (isBlank() && isBlank(objFinra7) && isBlank(objFinra6) && isBlank(objFinra9) && isBlank(objFinra10)) {
			_error.append("At least 1 State Series field needs to be populated with a value");

			return false;
		}

		return true;
	}
}
