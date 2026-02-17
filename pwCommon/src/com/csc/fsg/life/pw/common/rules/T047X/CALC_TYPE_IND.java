/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T047X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CALC_TYPE_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CALC_TYPE_IND extends com.csc.fsg.life.pw.common.rules.StringRule {

	
	private static final String PRODUCT_PREFIX = "PRODUCT_PREFIX";
	private static final String CALC_TYPE_IND = "CALC_TYPE_IND";

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public CALC_TYPE_IND(String table, String column) {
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

		Object calctype = da.getEditValue(row, CALC_TYPE_IND);
		Object prefix = da.getEditValue(row, PRODUCT_PREFIX);

	
		if (prefix.equals("T")) {
			if (!calctype.equals("A") && !calctype.equals("N") && !calctype.equals("T") && !calctype.equals("*")  ){
				_error.append(CALC_TYPE_IND);
				_error.append(" must be A or N or T or * for product T ");
				return false;
			}

		}
		
		if (prefix.equals("U")) {
			if (!calctype.equals("G") && !calctype.equals("T") &&  !calctype.equals("*")  ){
				_error.append(CALC_TYPE_IND);
				_error.append(" must be G or T or * for product U ");
				return false;
			}
		}
		
		return true;
	}
}
