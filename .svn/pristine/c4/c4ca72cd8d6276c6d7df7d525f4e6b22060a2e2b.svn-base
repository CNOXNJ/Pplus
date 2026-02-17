/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Vector;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: T0091 */

/**
 * Class DaysInDateRange
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class DaysInDateRange {

	Calendar endDate = null;

	Calendar startDate = null;

	private static Log _log = PWServerLogManager.getLog(DaysInDateRange.class
	        .getPackage().getName());

	/**
	 * Constructor DaysInDateRange
	 */

	public DaysInDateRange() {
	}

	/**
	 * Constructor DaysInDateRange
	 * 
	 * @param stYear
	 * @param stMon
	 * @param stDay
	 * @param edYear
	 * @param edMon
	 * @param edDay
	 */

	public DaysInDateRange(int stYear, int stMon, int stDay, int edYear,
	        int edMon, int edDay) {

		endDate = Calendar.getInstance();
		endDate.set(edYear, edMon - 1, edDay);

		_log.debug("End Date " + endDate.getTime());

		startDate = Calendar.getInstance();
		startDate.set(stYear, stMon - 1, stDay);

		_log.debug("Start Date " + startDate.getTime());

	}

	/**
	 * Method getDays
	 * 
	 * @return
	 */

	public Vector<String> getDays() {

		Vector<String> days = new Vector<String>();
		SimpleDateFormat frm = new SimpleDateFormat("yyyy-MM-dd");
		String dateString = null;

		while (startDate.before(endDate)) {

			dateString = frm.format(startDate.getTime());
			days.add(dateString);

			startDate.roll(Calendar.DATE, true);

			if (startDate.get(Calendar.DATE) == 1) {
				startDate.roll(Calendar.MONTH, true);
			}

			if ((startDate.get(Calendar.DATE) == 1)
			        && (startDate.get(Calendar.MONTH) == 0)) {
				startDate.roll(Calendar.YEAR, true);
			}

		}

		dateString = frm.format(startDate.getTime());
		days.add(dateString);

		return days;
	}

	/**
	 * Method getExtDay
	 * 
	 * @param extDate
	 * @param ext
	 * @return
	 */

	public String getExtDay(String extDate, String ext) {

		SimpleDateFormat frm = new SimpleDateFormat("yyyy-MM-dd");
		Calendar originalDate = null;

	
		int exday = Integer.parseInt(ext);

		int year = 0, day = 0, month = 0;

		year = Integer.parseInt(extDate.substring(0, 4));
		month = Integer.parseInt(extDate.substring(5, 7));
		day = Integer.parseInt(extDate.substring(8, 10));

		originalDate = Calendar.getInstance();
		originalDate.set(year, month - 1, day);

		for (int i = 0; i < exday; i++) {
			originalDate.roll(Calendar.DATE, true);

			if (originalDate.get(Calendar.DATE) == 1) {
				originalDate.roll(Calendar.MONTH, true);
			}

			if ((originalDate.get(Calendar.DATE) == 1)
			        && (originalDate.get(Calendar.MONTH) == 0)) {

				originalDate.roll(Calendar.YEAR, true);
			}

		}

	

		return (frm.format(originalDate.getTime()));

	}

}
