/*
 * Created on Jan 9, 2007
 *
 * TODO To change the template for this generated file go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
package com.csc.fsg.life.pw.common.rules.TT04T;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;


public class TAMRA_1035_EXC_IND extends StringRule {

	private static final String TAMRA_TESTING_IND = "TAMRA_TESTING_IND";

	/**
	 * Constructor TAMRA_1035_EXC_IND
	 * @param table
	 * @param column
	 */

	public TAMRA_1035_EXC_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, TAMRA_TESTING_IND);
		
		if (isEqual("Y")) {
			if (!isEqual(obj, "S")) {
					_error.append(_column);
					_error.append(" is only applicable when ");
					_error.append(TAMRA_TESTING_IND);
					_error.append(" is S");
					return false;
				}
		}
		
		return true;
	}
}
