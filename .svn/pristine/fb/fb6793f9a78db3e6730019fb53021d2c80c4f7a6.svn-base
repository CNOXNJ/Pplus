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
 * Class REDPDUPMINFACE_AMT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class REDPDUPMINFACE_AMT extends DoubleRule {

	private static final String REDAIDUPAVAIL_IND = "REDAIDUPAVAIL_IND";

	/**
	 * Constructor REDPDUPMINFACE_AMT
	 * 
	 * @param table
	 * @param column
	 */

	public REDPDUPMINFACE_AMT(String table, String column) {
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

		Object obj = da.getEditValue(row, REDAIDUPAVAIL_IND);

		if (isEqual(obj, "N")) {
			if (!isEqual(0.0)) {
				_error.append(_column);
				_error.append(" must be 0 when ");
				_error.append(REDAIDUPAVAIL_IND);
				_error.append(" is N");

				return false;
			}
		}

		return true;
	}
}
