/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TEC5Z;

/**
 * @author Tushar Gadhave
 * @07/10/2001
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CHECK_REQRMTS_DATA
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CHECK_REQRMTS_DATA extends StringRule {

	/**
	 * Constructor CHECK_REQRMTS_DATA
	 * 
	 * @param table
	 * @param column
	 */

	public CHECK_REQRMTS_DATA(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check
	 * 
	 * @param row
	 * @param da
	 * @param ClassName
	 * @return
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da, String ClassName)
	        throws Exception {

		super.check(row, da);

		for (int i = 1; i <= 40; i++) {

			/*
			 * if(i==colId) continue;
			 */

			String ColumnToCheck = "" + i;
			if (ColumnToCheck.length() == 1) {
				ColumnToCheck = "0" + ColumnToCheck;
			}

			ColumnToCheck = "REQRMTS_DATA_" + ColumnToCheck;
			Object obj = da.getEditValue(row, ColumnToCheck);

			/*
			 * if(i==colId) { if(isBlank()) { isError = true; } }
			 */

			int colId = Integer.parseInt(ClassName
			        .substring(ClassName.length() - 2));

			if (!isBlank()) {
				if (i == (colId - 1)) {
					if (isBlank(obj)) {
						_error
						        .append(" Mnemonics must be entered consecutively");
						return false;
					}
				}
			}

			if (!isBlank(obj)) {
				if ((i != colId) && isEqual(obj.toString())) {
					_error.append(" Duplicate Mnemonics exist ");
					return false;
				}

			}

		}

		return true;
	}
}
