package com.csc.fsg.life.pw.common.rules.TT04T;

import java.util.Date;
import java.util.GregorianCalendar;

import com.csc.fsg.life.pw.common.rules.DateRule;
import com.csc.fsg.life.pw.common.rules.IDataAccess;

/* Modifications: ENH804 */
public class TAMRA_PREM_DATE extends DateRule{

	
	private static final String EFFECTIVE_DATE = "EFFECTIVE_DATE";

	/**
	 * Constructor NEW_BUS_TERM_DT
	 * 
	 * @param table
	 * @param column
	 */

	public TAMRA_PREM_DATE(String table, String column) {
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

		Object obj = da.getEditValue(row, EFFECTIVE_DATE);

		String s = obj.toString();


		Date date = parseDate(s);
		GregorianCalendar cal = DateRule.createCalendar(date);

		if (_value.before(cal)) {
			_error.append(_column);
			_error.append(" cannot be less than the ");
			_error.append(EFFECTIVE_DATE);
			return false;
		}


		return true;
	}
	

}
