/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TH11H;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class COV_TERM_AGE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class COV_TERM_AGE extends DoubleRule {

	private static final String COV_TERM_BASIS = "COV_TERM_BASIS";

	/**
	 * Constructor COV_TERM_AGE
	 * 
	 * @param table
	 * @param column
	 */

	public COV_TERM_AGE(String table, String column) {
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

		Object obj_cov_term_basis = da.getEditValue(row, COV_TERM_BASIS);

		if (isEqual(0) && !isBlank(obj_cov_term_basis)) {

			_error
			        .append("Coverage Termination Age/Years must be greater than 0 when Coverage Termination Basis is selected.");

			return false;
		}

		if (!isEqual(0) && isBlank(obj_cov_term_basis)) {

			_error
			        .append("Coverage Termination Age/Years must be '000' when Coverage Termination Basis is blank.");

			return false;
		}

		return true;
	}

}
