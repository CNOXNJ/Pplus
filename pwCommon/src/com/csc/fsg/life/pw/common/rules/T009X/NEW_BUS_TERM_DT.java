/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T009X;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;
import java.util.*;

/* Modifications: ENH915 */
// ENH915 - use isPopulated and isMaxDate

/**
 * Class NEW_BUS_TERM_DT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class NEW_BUS_TERM_DT extends DateRule {

	private static final String FUND_STATUS = "FUND_STATUS";

	private static final String FUND_EFF_DT = "FUND_EFF_DT";

	/**
	 * Constructor NEW_BUS_TERM_DT
	 * 
	 * @param table
	 * @param column
	 */

	public NEW_BUS_TERM_DT(String table, String column) {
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

		Object obj = da.getEditValue(row, FUND_STATUS);

		_values.add("P");
		_values.add("T");

		if (isEqual(obj, _values)) {
			if (!isPopulated()) {
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(FUND_STATUS);
				_error.append(" is P or T");
				return false;
			}
		}

		if (!isPopulated()) {
			return true;
		}

		obj = da.getEditValue(row, FUND_EFF_DT);

		if (isBlank(obj)) {
			return true;
		}

		String s = obj.toString();

		if (!isMaxDate(s)) {
			Date date = parseDate(s);
			GregorianCalendar cal = DateRule.createCalendar(date);

			if (_value.before(cal)) {
				_error.append(_column);
				_error.append(" cannot precede ");
				_error.append(FUND_EFF_DT);
				return false;
			}
		}

		return true;
	}
}
