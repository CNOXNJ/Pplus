/*
 * Created on Jan 9, 2007
 *
 * TODO To change the template for this generated file go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
package com.csc.fsg.life.pw.common.rules.TTB1T;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;


public class PUAR_1035_BILL_IND extends StringRule {

	private static final String PAR_FLX_SEP_BL_IND = "PAR_FLX_SEP_BL_IND";

	/**
	 * Constructor PUAR_1035_BILL_IND
	 * @param table
	 * @param column
	 */

	public PUAR_1035_BILL_IND(String table, String column) {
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
		Object obj = da.getEditValue(row, PAR_FLX_SEP_BL_IND);
		
		if (isEqual("Y")){
			if (isEqual(obj, "N"))
			{
				_error.append("Separate Billing is required for Special Billing");
				return false;
			}
		}
			
		return true;
	}
}
