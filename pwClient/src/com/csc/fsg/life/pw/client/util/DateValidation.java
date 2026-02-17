/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import java.util.*;

/**
 * Class DateValidation
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class DateValidation {

	private Calendar calendar;

	int months[];

	int days[];

	/**
	 * Constructor DateValidation
	 */

	public DateValidation() {

		calendar = new GregorianCalendar();
		calendar.setTime(new Date(System.currentTimeMillis()));
		months = new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12 };
		days = new int[] { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
	}

	/**
	 * Method isGreater
	 * 
	 * @param date
	 * @param date1
	 * @return
	 */

	public boolean isGreater(GregorianCalendar date, GregorianCalendar date1) {
		return (date.getTime()).after((date1.getTime()));
	}

	/**
	 * Method isEqual
	 * 
	 * @param date
	 * @param date1
	 * @return
	 */

	public boolean isEqual(GregorianCalendar date, GregorianCalendar date1) {
		return (date.getTime()).equals((date1.getTime()));
	}

	/**
	 * Method getYear
	 * 
	 * @return
	 */

	public int getYear() {
		return calendar.get(Calendar.YEAR);
	}

	/**
	 * Method getMonth
	 * 
	 * @return
	 */

	public int getMonth() {
		return calendar.get(Calendar.MONTH) + 1;
	}

	/**
	 * Method getDay
	 * 
	 * @return
	 */

	public int getDay() {
		return calendar.get(Calendar.DATE);
	}

	/**
	 * Method getDays
	 * 
	 * @param month
	 * @return
	 */

	public int getDays(int month) {

		if ((month > 0) && (month < 13)) {
			return days[month - 1];
		}
		return 0;
	}
}
