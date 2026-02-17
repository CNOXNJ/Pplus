/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules;

/**
 * @author Peter Santoro
 */

import java.util.*;
import java.text.*;

/* Modifications: ENH915, ENH629 */
// ENH915, ENH629 - handle 12-31-9999

/**
 * Class DateRule
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public abstract class DateRule extends BaseRule {

	private static SimpleDateFormat _format1;

	private static SimpleDateFormat _format2;

	private static SimpleDateFormat _format3;

	private static SimpleDateFormat _format4;

	private static String ALL_NINES = "99999999";

	private static String SPACE = " ";

	static {
		_format1 = new SimpleDateFormat("MM-dd-yyyy");
		_format2 = new SimpleDateFormat("MM/dd/yyyy");
		_format3 = new SimpleDateFormat("yyyyMMdd");
		_format4 = new SimpleDateFormat("yyyy-MM-dd");

		_format1.setLenient(false);
		_format2.setLenient(false);
		_format3.setLenient(false);
		_format4.setLenient(false);
	}

	/**
	 * Method createCalendar
	 * 
	 * @param date
	 * @return
	 */

	public static GregorianCalendar createCalendar(Date date) {

		GregorianCalendar cal = new GregorianCalendar();

		cal.setTime(date);
		cal.setLenient(false);

		return cal;
	}

	/**
	 * Method toDateString
	 * 
	 * @param cal
	 * @return
	 */

	public static String toDateString(GregorianCalendar cal) {
		return _format1.format(cal.getTime());
	}

	/**
	 * Method isAllNines
	 * 
	 * @param value
	 * @return
	 */

	public static boolean isMaxDate(String value) {

		if (value.equals(ALL_NINES)) {
			return true;
		}
		
		try {
			Date dtMax = _format1.parse("12-31-9999");
			Date dt = parseDate(value);
			if ( dt.equals(dtMax) )
				return true;
		} catch (ParseException pe) {
		}
		
		return false;
	}

	public static boolean isPopulated(String s) {
		return (s != null) && !isAllSpaces(s) && !isMaxDate(s);
	}
	
	public boolean isPopulated() {
		return !_blank && !_maxDate;
	}
	
	/**
	 * Method isAllSpaces
	 * 
	 * @param value
	 * @return
	 */

	public static boolean isAllSpaces(String value) {

		if ( value.trim().length() == 0 ) {
			return true;
		}

		return false;
	}

	/**
	 * Method parseDate
	 * 
	 * @param value
	 * @return
	 * @throws ParseException
	 */

	public static Date parseDate(String value) throws ParseException {

		if (value.indexOf("/") != -1) {
			return _format2.parse(value);
		} else if (value.indexOf("-") == 2) {
			return _format1.parse(value);
		} else if (value.indexOf("-") == 4) {
			return _format4.parse(value);
		} else {
			return _format3.parse(value);
		}
	}

	protected boolean _maxDate;

	protected GregorianCalendar _value;

	/**
	 * Constructor DateRule
	 * 
	 * @param table
	 * @param column
	 */

	public DateRule(String table, String column) {
		super(table, column);
	}

	/**
	 * Method setValue
	 * 
	 * @param s
	 * @throws Exception
	 */

	public void setValue(String s) throws Exception {

		if (isMaxDate(s)) {
			_maxDate = true;
		} else if (isAllSpaces(s)) {
			_blank = true;
		} else {
			_maxDate = false;
			Date date = parseDate(s);

			_value = createCalendar(date);
		}
	}

	/**
	 * Method isMaxDate
	 * 
	 * @return
	 */

	protected boolean isMaxDate() {
		return _maxDate;
	}
}
