/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT04T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class EXTTERMINSFA_CALC
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class EXTTERMINSFA_CALC extends StringRule {

	private static final String EXTTERMINSAVA_IND = "EXTTERMINSAVA_IND";

	private static final String REDAIDUPAVAIL_IND = "REDAIDUPAVAIL_IND";

	private static final String NFO_CALC_IND = "NFO_CALC_IND";

	private static final String REDPADUPFAMT_CALC = "REDPADUPFAMT_CALC";

	/**
	 * Constructor EXTTERMINSFA_CALC
	 * 
	 * @param table
	 * @param column
	 */

	public EXTTERMINSFA_CALC(String table, String column) {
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

		Object obj = da.getEditValue(row, EXTTERMINSAVA_IND);

		if (isEqual(obj, "N")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(EXTTERMINSAVA_IND);
				_error.append(" is N");

				return false;
			}
		}

		_values.add("A");
		_values.add("L");

		if (isEqual(obj, _values)) {
			if (isEqual("N")) {
				_error.append(_column);
				_error.append(" cannot be N when ");
				_error.append(EXTTERMINSAVA_IND);
				_error.append(" is A or L");

				return false;
			}
		}

		obj = da.getEditValue(row, REDAIDUPAVAIL_IND);

		if (isEqual(obj, "D")) {
			if (isEqual("N")) {
				_error.append(_column);
				_error.append(" cannot be N when ");
				_error.append(EXTTERMINSAVA_IND);
				_error.append(" is D");

				return false;
			}
		}

		obj = da.getEditValue(row, NFO_CALC_IND);

		if (isEqual(obj, "B")) {
			if (isEqual("L")) {
				_error.append(_column);
				_error.append(" cannot be L when ");
				_error.append(NFO_CALC_IND);
				_error.append(" is B");

				return false;
			}
		}

		if (isEqual(obj, "A")) {
			if (isEqual("L") || isEqual("N")) {
				return true;
			}

			_error.append(_column);
			_error.append(" must be L or N when ");
			_error.append(NFO_CALC_IND);
			_error.append(" is A");

			return false;
		}

		// SPR 1340
		obj = da.getEditValue(row, REDPADUPFAMT_CALC);

		if (isEqual(obj, "D")) {
			if (isEqual("N")) {
				_error.append(_column);
				_error.append(" cannot be N when ");
				_error.append(REDPADUPFAMT_CALC);
				_error.append(" is D");

				return false;
			}
		}

		return true;
	}
}
