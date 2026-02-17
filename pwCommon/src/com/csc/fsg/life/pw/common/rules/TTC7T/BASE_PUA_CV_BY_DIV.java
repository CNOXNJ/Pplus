/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTC7T;

import com.csc.fsg.life.pw.common.rules.*;


/* Modifications: T0091 */

/**
 * Class BASE_PUA_CV_BY_DIV
 * 
 */

public class BASE_PUA_CV_BY_DIV extends StringRule {

	private static final String COMBINE_ALL_PRTY = "COMBINE_ALL_PRTY";

	/**
	 * Constructor BASE_PUA_CV_BY_DIV
	 * 
	 * @param table
	 * @param column
	 */

	public BASE_PUA_CV_BY_DIV(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check
	 * 
	 * @param row
	 * @param da
	 * @return
	 * 
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);
		Object obj = da.getEditValue(row, COMBINE_ALL_PRTY);
		if (isEqual(obj, "Y")) 
		{
			for (int i=1;i<10;i++)
				_values.add(i+"");
			
			if (isEqual(_values)) {
				_error.append(_column);
				_error.append(" must be Y or N when ");
				_error.append(COMBINE_ALL_PRTY);
				_error.append(" is Y");
				return false;
			}
		}

		return true;
	}
}
