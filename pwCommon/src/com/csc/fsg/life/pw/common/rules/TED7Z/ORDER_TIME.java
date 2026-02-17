/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TED7Z;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ORDER_TIME
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ORDER_TIME extends StringRule {

	private static final String REQUIREMENT_TYPE = "REQUIREMENT_TYPE";

	private static final String REQUIREMENT_ID = "REQUIREMENT_ID";

	private static final String AUTO_ORDER = "AUTO_ORDER";

	/**
	 * Constructor ORDER_TIME
	 * 
	 * @param table
	 * @param column
	 */

	public ORDER_TIME(String table, String column) {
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

		Object obj = da.getEditValue(row, REQUIREMENT_TYPE);

		_values.add("PO");
		_values.add("PP");

		if (isEqual(obj, _values)) {
			if (isEqual("S")) {
				_error.append(_column);
				_error.append(" cannot be S when ");
				_error.append(REQUIREMENT_TYPE);
				_error.append(" is PO or PP");

				return false;
			}
		}

		_values.clear();
		_values.add("PI");
		_values.add("PU");

		if (isEqual(obj, _values)) {
			if (isEqual("I")) {
				_error.append(_column);
				_error.append(" cannot be I when ");
				_error.append(REQUIREMENT_TYPE);
				_error.append(" is PI or PU");

				return false;
			}
		}

		obj = da.getEditValue(row, AUTO_ORDER);

		if (isEqual(obj, "N")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(AUTO_ORDER);
				_error.append(" is N");

				return false;
			}
		} else if (isEqual(obj, "Y")) {
			_values.clear();
			_values.add("S");
			_values.add("I");

			if (!isEqual(_values)) {
				_error.append(_column);
				_error.append(" must be S or I when ");
				_error.append(AUTO_ORDER);
				_error.append(" is Y");

				return false;
			}
		}

		obj = da.getEditValue(row, REQUIREMENT_ID);

		if (isEqual(obj, "Y")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(REQUIREMENT_ID);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
