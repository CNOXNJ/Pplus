/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

/*
 * Newly Added in SpecialHandling class ht = new Hashtable( 1 ); ht.put(
 * "PENSION_LMPSUM_IND", "PENSION_LMPSUM_IND" ); _htAsterisks.put( "TAC1F", ht );
 */

package com.csc.fsg.life.pw.common.rules.TAC1F;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class PENSION_LMPSUM_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PENSION_LMPSUM_IND extends StringRule {

	private static final String PROVINCE_CODE = "PROVINCE_CODE";

	/**
	 * Constructor PENSION_LMPSUM_IND
	 * 
	 * @param table
	 * @param column
	 */

	public PENSION_LMPSUM_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, PROVINCE_CODE);

		_values.add("FED");
		_values.add("FEQ");
		_values.add("PQ");

		if (isEqual(obj, _values)) {

			// boolean isHighValueAllowed =
			// handleHighValue.convertAsterisksToHighValues("TAC1F",
			// this.getClass().getName());

			boolean isAstrick = false;

			// if (isHighValueAllowed && ValueToCheck.isHighValues()) {
			// isAstrick = true;
			// } else
			if (isEqual("*")) {
				isAstrick = true;
			}

			if (!isAstrick) {
				_error.append(_column);
				_error.append(" must be * when ");
				_error.append(PROVINCE_CODE);
				_error.append(" is FED, FEQ, or PQ");

				return false;
			}
		}

		return true;
	}
}
