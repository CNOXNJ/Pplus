
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBAO;

import java.util.ArrayList;

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class CHRBK_DUR_DEF
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class CHRBK_DUR_DEF
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String VARIATION_CODE_1 = "VARIATION_CODE_1";
	private static final String CHRBK_IND = "CHRBK_IND";
	private static final String PREMIUM_IND = "PREMIUM_IND";

	protected static ArrayList _values1 = new ArrayList(8);

	/**
	 * Constructor CHRBK_DUR_DEF
	 * @param table
	 * @param column
	 */

	public CHRBK_DUR_DEF(String table, String column) {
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

		Object obj = da.getEditValue(row, CHRBK_IND);

		_values.add("N");

		if (isEqual(obj, _values)) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(CHRBK_IND);
				_error.append(" is N ");

				return false;
			}
		}

		_values.clear();
		_values.add("Y");

		Object obj1 = da.getEditValue(row, VARIATION_CODE_1);

		_values1.add("A");

		if (isEqual(obj, _values) && isEqual(obj1, _values1)) {
			if (isEqual(obj, "Y") && isEqual(obj1, _values)) {
				_error.append(_column);
				_error.append(" must not be C when ");
				_error.append(VARIATION_CODE_1);
				_error.append(" is A and ");
				_error.append(CHRBK_IND);
				_error.append(" is Y ");

				return false;
			}
		}

		obj = da.getEditValue(row, PREMIUM_IND);
		_values.clear();
		_values.add("P");

		if (isEqual(obj, _values)) {
			if (!(isEqual("I") || isEqual("N") || isEqual("P")
				|| isEqual("S"))) {
				_error.append(_column);
				_error.append(" must be I, N, P, or S when ");
				_error.append(PREMIUM_IND);
				_error.append(" is P ");

				return false;
			}
		}

		obj = da.getEditValue(row, PREMIUM_IND);
		_values.clear();
		_values.add("C");

		if (isEqual(obj, _values)) {
			if (!(isEqual("C") || isEqual("I") || isEqual("N")
				|| isEqual("P"))) {
				_error.append(_column);
				_error.append(" must be C, I, N, or P when ");
				_error.append(PREMIUM_IND);
				_error.append(" is C ");

				return false;
			}
		}

		return true;
	}
}
