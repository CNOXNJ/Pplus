/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T113X;

import com.csc.fsg.life.pw.common.rules.*;
import java.util.*;

/* Modifications: ENH915, WMABASEIXI-3757 */
// ENH915 - use isMaxDate

/**
 * Class FAV_NB_TERM_DATE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FAV_NB_TERM_DATE extends DateRule {

	private static final String FAV_EFFECTIVE_DATE = "FAV_EFFECTIVE_DATE";

	/**
	 * Constructor FAV_NB_TERM_DATE
	 * 
	 * @param table
	 * @param column
	 */

	public FAV_NB_TERM_DATE(String table, String column) {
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

		Object obj = da.getEditValue(row, FAV_EFFECTIVE_DATE);

		if (isBlank(obj)) {
			return true;
		}

		String s = obj.toString();

		// WMABASEIXI-3757 -check if this field is blank or max date
		if (!isBlank() && !isMaxDate() && !isMaxDate(s)) {
			Date date = parseDate(s);
			GregorianCalendar cal = DateRule.createCalendar(date);

			if (_value.before(cal)) {

				_error.append(_column);
				_error.append(" cannot precede ");
				_error.append(FAV_EFFECTIVE_DATE);

				return false;
			}
		}
		return true;
	}
}
