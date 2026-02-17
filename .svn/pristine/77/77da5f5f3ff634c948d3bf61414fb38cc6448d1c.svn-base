/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T021X;

/**
 * @author Tushar Gadhave
 * @07/31/2001
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CHECK_EDITS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CHECK_EDITS extends DoubleRule {

	private static final String PRODUCT_PREFIX = "PRODUCT_PREFIX";

	private static final String MAX_AMT_AVAILABLE = "MAX_AMT_AVAILABLE";

	/**
	 * Constructor CHECK_EDITS
	 * 
	 * @param table
	 * @param column
	 */

	public CHECK_EDITS(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check
	 * 
	 * @param row
	 * @param da
	 * @param ClassName
	 * @return
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da, String ClassName)
	        throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, PRODUCT_PREFIX);

		int Max_Amt = IntegerRule.getEditValue(da, row, MAX_AMT_AVAILABLE);

		if (isEqual(obj, "T")) {

			int colId = Integer.parseInt(ClassName
			        .substring(ClassName.length() - 2));

			String checkFirst = null;
			String checkSecond = null;

			String strColId = "" + colId;

			if (strColId.length() == 1) {
				strColId = "0" + strColId;
			}

			if (ClassName.startsWith("OFFER_AGE_DUR_")) {
				checkFirst = "MAX_OFFER_PCT_" + strColId;
				checkSecond = "MINIMUM_AMT_" + strColId;
			} else if (ClassName.startsWith("MAX_OFFER_PCT_")) {
				checkFirst = "OFFER_AGE_DUR_" + strColId;
				checkSecond = "MINIMUM_AMT_" + strColId;
			} else if (ClassName.startsWith("MINIMUM_AMT_")) {
				checkFirst = "OFFER_AGE_DUR_" + strColId;
				checkSecond = "MAX_OFFER_PCT_" + strColId;
			}

			double objFirst = DoubleRule.getEditValue(da, row, checkFirst);
			double objSecond = DoubleRule.getEditValue(da, row, checkSecond);

			if (!(eval(objFirst <= 0.0) && eval(objSecond <= 0.0))) {
				if (isBlank() || eval(_value <= 0.0)) {
					_error.append(ClassName);
					_error.append("  cannot be blank when ");
					_error.append(checkFirst);
					_error.append(" or ");
					_error.append(checkSecond);
					_error.append("  is entered ");
					return false;
				}
			}

			if (ClassName.startsWith("MINIMUM_AMT_")) {
				// if( ((_value*objSecond)/100) > Max_Amt) {

				// start rpy 05/08/2002 12:40:06 PM spr 1646 fix the inequality
				if (((Max_Amt * objSecond) / 100) < _value) {
					// end rpy 05/08/2002 12:40:06 PM spr 1646 fix the
					// inequality
					_error.append(ClassName);
					_error.append("  cannot be more than ").append(
					        Double.toString(objSecond)).append(" percent of ");
					_error.append(MAX_AMT_AVAILABLE);
					return false;
				}
			}

		} // if
		return true;
	}
}
