/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TTB1T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class FLX_RDR_METHD_CD
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FLX_RDR_METHD_CD extends StringRule {

	private static final String MAX_FLX_RDR_TO_AGE = "MAX_FLX_RDR_TO_AGE";

	private static final String FLX_RDR_NY_ATT_AGE = "FLX_RDR_NY_ATT_AGE";

	private static final String FLX_RDR_MAX_SUB_PP = "FLX_RDR_MAX_SUB_PP";

	private static final String FLX_RDR_CON_PR_YRS = "FLX_RDR_CON_PR_YRS";

	private static final String FLX_RDR_CON_AGE = "FLX_RDR_CON_AGE";

	private static final String FLX_RDR_PRM_PP = "FLX_RDR_PRM_PP";

	private static final String FLX_MIN_AMT_INSUFF = "FLX_MIN_AMT_INSUFF";

	/**
	 * Constructor FLX_RDR_METHD_CD
	 * 
	 * @param table
	 * @param column
	 */

	public FLX_RDR_METHD_CD(String table, String column) {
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

		int i = IntegerRule.getEditValue(da, row, MAX_FLX_RDR_TO_AGE);

		if (i > 0) {
			if (!isEqual("O")) {
				_error.append(_column);
				_error.append(" must be O when ");
				_error.append(MAX_FLX_RDR_TO_AGE);
				_error.append(" is greater than 0");

				return false;
			}
		}

		i = IntegerRule.getEditValue(da, row, FLX_RDR_NY_ATT_AGE);

		if (i > 0) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(FLX_RDR_NY_ATT_AGE);
				_error.append(" is greater than 0");

				return false;
			}
		}

		i = IntegerRule.getEditValue(da, row, FLX_RDR_MAX_SUB_PP);

		if (i > 0) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(FLX_RDR_MAX_SUB_PP);
				_error.append(" is greater than 0");

				return false;
			}
		}

		i = IntegerRule.getEditValue(da, row, FLX_RDR_CON_PR_YRS);

		if (i > 0) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(FLX_RDR_CON_PR_YRS);
				_error.append(" is greater than 0");

				return false;
			}
		}

		i = IntegerRule.getEditValue(da, row, FLX_RDR_CON_AGE);

		if (i > 0) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(FLX_RDR_CON_AGE);
				_error.append(" is greater than 0");

				return false;
			}
		}

		i = IntegerRule.getEditValue(da, row, FLX_RDR_PRM_PP);

		if (i > 0) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(FLX_RDR_PRM_PP);
				_error.append(" is greater than 0");

				return false;
			}
		}

		double d = DoubleRule.getEditValue(da, row, FLX_MIN_AMT_INSUFF);

		if (d > 0.0) {
			if (isBlank()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(FLX_MIN_AMT_INSUFF);
				_error.append(" is greater than 0");

				return false;
			}
		}

		return true;
	}
}
