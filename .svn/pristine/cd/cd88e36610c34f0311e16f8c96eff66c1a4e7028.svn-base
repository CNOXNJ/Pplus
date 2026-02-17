/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T021X;

/**
 * @author Tushar Gadhave
 * @07/31/2001 Generated using class CreateEdits.java
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class MAX_OFFER_PCT_15
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MAX_OFFER_PCT_15 extends DoubleRule {

	private String table;

	private String column;

	/**
	 * Constructor MAX_OFFER_PCT_15
	 * 
	 * @param table
	 * @param column
	 */

	public MAX_OFFER_PCT_15(String table, String column) {

		super(table, column);
		this.table = table;
		this.column = column;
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
		CHECK_EDITS chkCol = new CHECK_EDITS(table, column);

		return chkCol.check(row, da, _column);
	}
}
