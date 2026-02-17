/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T009X;

/**
 * @author Anudeep Jain
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class RFEE_SUBSET_PTR
 * 
 * @author CSC-FSG,E.Hartford
 */

public class RFEE_SUBSET_PTR extends StringRule {

	private static final String RFEE_SUBSET_PTR = "RFEE_SUBSET_PTR";
	
	private static final String FUND_TYPE = "FUND_TYPE";

	/**
	 * Constructor RFEE_SUBSET_PTR
	 * 
	 * @param table
	 * @param column
	 */
	public RFEE_SUBSET_PTR(String table, String column) {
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

		Object obj_fund = da.getEditValue(row, FUND_TYPE);
		Object obj_ptr = da.getEditValue(row, RFEE_SUBSET_PTR);
		
		if(!isEqual(obj_fund, "V") && !isEqual(obj_ptr, "N/A")){
			_error.append("When "+ FUND_TYPE);
			_error.append(" is other than 'V' ");
			_error.append(RFEE_SUBSET_PTR);
			_error.append(" must be 'N/A'");
			return false;
		}
	
		return true;
	}

}
