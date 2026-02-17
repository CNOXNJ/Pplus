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
 * Class INS_CLASS_CODE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class INS_CLASS_CODE extends StringRule {

	private static final String DEATH_BEN_AMT_IND = "DEATH_BEN_AMT_IND";

	/**
	 * Constructor INS_CLASS_CODE
	 * 
	 * @param table
	 * @param column
	 */

	public INS_CLASS_CODE(String table, String column) {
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

		Object obj = da.getEditValue(row, DEATH_BEN_AMT_IND);

		if (isEqual(obj, "9")) {
			if (!isEqual("E")) {
				_error.append(_column);
				_error.append(" must be E when ");
				_error.append(DEATH_BEN_AMT_IND);
				_error.append(" is 9");

				return false;
			}
		} else {
			_values.add("7");
			_values.add("8");

			if (isEqual(obj, _values)) {
				_values.clear();
				_values.add("D");
				_values.add("T");

				if (!isEqual(_values)) {
					_error.append(_column);
					_error.append(" must be D or T when ");
					_error.append(DEATH_BEN_AMT_IND);
					_error.append(" is 7 or 8");

					return false;
				}
			}
		}

		return true;
	}
}
