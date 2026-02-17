/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T021X;

/**
 * @author Tushar Gadhave
 * @07/20/2001 Generated using class CreateFund.java
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class NUMBER_OF_OCCURS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class NUMBER_OF_OCCURS extends IntegerRule {

//	private String table;
//
//	private String column;

	/**
	 * Constructor NUMBER_OF_OCCURS
	 * 
	 * @param table
	 * @param column
	 */

	public NUMBER_OF_OCCURS(String table, String column) {

		super(table, column);
//		this.table = table;
//		this.column = column;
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
		int cnt = 0;

		for (int i = 1; i < 51; i++) {

			String strColId = "" + i;

			if (strColId.length() == 1) {
				strColId = "0" + strColId;
			}

			Object obj = da.getEditValue(row, "OFFER_AGE_DUR_" + strColId);

			if (!isBlank(obj)) {

				int OffAge = IntegerRule.parseInt(obj.toString());

				if (!eval(OffAge <= 0)) {
					++cnt;
				}
			}
		}

		if (_value != cnt) {
			_error.append(_column);
			_error
			        .append(" does not equal number of Schedule Offerings entered");
			return false;
		}

		return true;
	}
}
