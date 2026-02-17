
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB1T;

/**
 *
 * Modification CCC SPR V-E885
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class FLEX_PUAR_REINST_I
 *
 * @author CSC-FSG,E.Hartford
 * @version 
 */

public class FLEX_PUAR_REINST_I
	extends StringRule {

	private static final String FLX_RDR_METHD_CD = "FLX_RDR_METHD_CD";

	/**
	 * Constructor FLEX_PUAR_REINST_I
	 * @param table
	 * @param column
	 */

	public FLEX_PUAR_REINST_I(String table, String column) {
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

		Object obj = da.getEditValue(row, FLX_RDR_METHD_CD);
		
		if (isEqual(obj, "L") && !isEqual("Y")) {
			_error.append(_column);
			_error.append(" should be Y when ");
			_error.append(FLX_RDR_METHD_CD);
			_error.append(" is L");
			return false;
		}
		
//		if (isEqual("Y")) {
//			if (!isEqual(obj, "L")) {
//				_error.append(_column);
//				_error.append(" should be Y when ");
//				_error.append(FLX_RDR_METHD_CD);
//				_error.append(" is L");
//
//				return false;
//			}
//		}

		return true;
	}
}
