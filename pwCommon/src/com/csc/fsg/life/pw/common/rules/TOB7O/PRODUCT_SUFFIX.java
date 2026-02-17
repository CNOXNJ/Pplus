
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOB7O;

import com.csc.fsg.life.pw.common.rules.*;
import com.csc.fsg.life.pw.common.util.*;

/**
 * Class PRODUCT_SUFFIX
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class PRODUCT_SUFFIX
	extends StringRule {

	private static final String PRODUCT_PREFIX = "PRODUCT_PREFIX";
	private static final String PRODUCT_SUFFIX = "PRODUCT_SUFFIX";

	/**
	 * Constructor PRODUCT_SUFFIX
	 * @param table
	 * @param column
	 */

	public PRODUCT_SUFFIX(String table, String column) {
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

		Object obj = da.getEditValue(row, PRODUCT_PREFIX);

		boolean isAstrick = false;
		short s = 1;
		StringInterface gotValue = new StringUtility(_value, s);
		StringInterface ValueToCheck = new StringUtility(gotValue.toDBString(true),
			s);

//		if (ValueToCheck.isHighValues()) {
//			isAstrick = true;
//		} else 
		if (isEqual("*")) {
			isAstrick = true;
		}

		_values.add("A");

		if (isEqual(obj, _values)) {

			if (!isEqual("1") && !isEqual("2") && !isEqual("3")
				&& !isEqual("4") && !isAstrick) {
				_error.append(_column);
				_error.append(" must be 1,2,3,4 or * when ");
				_error.append(PRODUCT_PREFIX);
				_error.append(" is A");
				return false;
			}
		}
		_values.clear();
		_values.add("I");

		if (isEqual(obj, _values)) {
			if (!isEqual("1") && !isEqual("2") && !isAstrick) {
				_error.append(_column);
				_error.append(" must be 1,2 or * when ");
				_error.append(PRODUCT_PREFIX);
				_error.append(" is I");

				return false;
			}
		}

		_values.clear();
		_values.add("T");
		if (isEqual(obj, _values)) {
			if (!isEqual("1")) {
				_error.append(_column);
				_error.append(" must be 1 when ");
				_error.append(PRODUCT_PREFIX);
				_error.append(" is T");

				return false;
			}
		}
		_values.clear();
		_values.add("U");
		if (isEqual(obj, _values)) {
			if (!isEqual("1") && !isEqual("2") && !isAstrick) {
				_error.append(_column);
				_error.append(" must be 1,2 or * when ");
				_error.append(PRODUCT_PREFIX);
				_error.append(" is U");

				return false;
			}
		}
		_values.clear();

		StringInterface gotVal = new StringUtility(obj.toString(), s);
		StringInterface ValToCheck = new StringUtility(gotVal.toDBString(true),
			s);

		if (ValToCheck.equals("*")) {
			if (!isAstrick) {

				_error.append(_column);
				_error.append(" must be * when ");
				_error.append(PRODUCT_PREFIX);
				_error.append(" is *");

				return false;
			}

		}

		return true;
	}
}



