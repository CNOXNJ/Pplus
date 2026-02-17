/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TH11H;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PER_CHRG_TERM_AGE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PER_CHRG_TERM_AGE extends DoubleRule {

	private static final String PER_CHRG_TERM_BAS = "PER_CHRG_TERM_BAS";

	private static final String COV_TERM_BASIS = "COV_TERM_BASIS";

	private static final String COV_TERM_AGE = "COV_TERM_AGE";

	/**
	 * Constructor PER_CHRG_TERM_AGE
	 * 
	 * @param table
	 * @param column
	 */

	public PER_CHRG_TERM_AGE(String table, String column) {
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

		Object obj_per_chrg_term_bas = da.getEditValue(row, PER_CHRG_TERM_BAS);
		Object obj_cov_term_basis = da.getEditValue(row, COV_TERM_BASIS);
		long cov_term_age_value = LongRule.getEditValue(da, row, COV_TERM_AGE);

		if (isEqual(0) && !isBlank(obj_per_chrg_term_bas)) {

			_error
			        .append("Periodic Charge Termination Age/Years must be greater than '0' when Periodic Charge Basis is selected");

			return false;
		}

		if (!isEqual(0) && isBlank(obj_cov_term_basis)) {

			_error
			        .append("Periodic Charge Termination Age/Years must be '000' when Periodic Charge Termination Basis is blank.");

			return false;
		}

		if (obj_per_chrg_term_bas.equals(obj_cov_term_basis) && !isEqual(0)
		        && (_value > cov_term_age_value)) {

			_error
			        .append("Periodic Charge Termination greater than Coverage Termination");

			return false;
		}

		return true;
	}

}
