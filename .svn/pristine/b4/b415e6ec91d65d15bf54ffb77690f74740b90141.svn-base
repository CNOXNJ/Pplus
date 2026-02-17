
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBJO;

/**
 * Insert the type's description here.
 * Creation date: (06/26/2001 9:27:47 AM)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class LICENSE_ALOA1_CODE
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class LICENSE_ALOA1_CODE
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String LICENSE_ALOA2_CODE = "LICENSE_ALOA2_CODE";
	private static final String LICENSE_ALOA3_CODE = "LICENSE_ALOA3_CODE";
	private static final String LICENSE_ALOA4_CODE = "LICENSE_ALOA4_CODE";
	private static final String LICENSE_ALOA5_CODE = "LICENSE_ALOA5_CODE";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public LICENSE_ALOA1_CODE(String table, String column) {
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

		Object objALoa2 = da.getEditValue(row, LICENSE_ALOA2_CODE);
		Object objALoa3 = da.getEditValue(row, LICENSE_ALOA3_CODE);
		Object objALoa4 = da.getEditValue(row, LICENSE_ALOA4_CODE);
		Object objALoa5 = da.getEditValue(row, LICENSE_ALOA5_CODE);

		if (isBlank() && isBlank(objALoa2) && isBlank(objALoa3) && isBlank(objALoa4) && isBlank(objALoa5)) {
			_error.append("At least 1 ALOA field needs to be populated with a value");

			return false;
		}

		return true;
	}
}
