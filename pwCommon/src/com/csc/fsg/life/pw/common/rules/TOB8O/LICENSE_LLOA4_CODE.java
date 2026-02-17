
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOB8O;

/**
 * Insert the type's description here.
 * Creation date: (06/26/2001 9:27:47 AM)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class LICENSE_LLOA4_CODE
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class LICENSE_LLOA4_CODE
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String LICENSE_LLOA2_CODE = "LICENSE_LLOA2_CODE";
	private static final String LICENSE_LLOA3_CODE = "LICENSE_LLOA3_CODE";
	private static final String LICENSE_LLOA1_CODE = "LICENSE_LLOA1_CODE";
	private static final String LICENSE_LLOA5_CODE = "LICENSE_LLOA5_CODE";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public LICENSE_LLOA4_CODE(String table, String column) {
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

		Object objLLoa2 = da.getEditValue(row, LICENSE_LLOA2_CODE);
		Object objLLoa3 = da.getEditValue(row, LICENSE_LLOA3_CODE);
		Object objLLoa1 = da.getEditValue(row, LICENSE_LLOA1_CODE);
		Object objLLoa5 = da.getEditValue(row, LICENSE_LLOA5_CODE);

		if (isBlank() && isBlank(objLLoa2) && isBlank(objLLoa3) && isBlank(objLLoa1) && isBlank(objLLoa5)) {
			_error.append("At least 1 LLOA field needs to be populated with a value");

			return false;
		}

		return true;
	}
}
