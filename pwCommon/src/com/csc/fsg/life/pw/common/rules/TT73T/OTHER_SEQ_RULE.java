/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT73T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class OTHER_SEQ_RULE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class OTHER_SEQ_RULE extends StringRule {

	private static final String POL_ASSEMBLY_RULE = "POL_ASSEMBLY_RULE";

	/**
	 * Constructor OTHER_SEQ_RULE
	 * 
	 * @param table
	 * @param column
	 */

	public OTHER_SEQ_RULE(String table, String column) {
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

		Object obj = da.getEditValue(row, POL_ASSEMBLY_RULE);

		if (isEqual(obj, "B")) {
			_values.add("C");
			_values.add("D");

			if (!isEqual(_values)) {
				_error.append(_column);
				_error.append(" must be C or D when ");
				_error.append(POL_ASSEMBLY_RULE);
				_error.append(" is B");

				return false;
			}
		}

		return true;
	}
}
