/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.text.*;
import java.util.*;

import com.csc.fsg.life.common.util.*;

/* Modifications: ENH961 */

/**
 * Class CscDate
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscDate extends GregorianCalendar implements ICscCloneable,
        IError {

	public static String ALL_SPACES = "        ";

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
	 * Method format
	 * 
	 * @param date
	 * @return
	 */

	public static String format(CscDate date) {
		return _format1.format(date.getTime());
	}

	/**
	 * Method currentDate
	 * 
	 * @return
	 */

	public static String currentDate() {

		GregorianCalendar date = new GregorianCalendar();

		return _format2.format(date.getTime());
	}

	private boolean _dirty;

	private boolean _allNines;

	private boolean _blank;

	private boolean _useYYYY_MM_DD;

	private String _initialValue;

	private String _error;

	/**
	 * Constructor CscDate
	 */

	public CscDate() {

		super();
		setLenient(false);
	}

	/**
	 * Constructor CscDate
	 * 
	 * @param year
	 * @param month
	 * @param date
	 */

	public CscDate(int year, int month, int date) {

		super(year, month, date);
		setLenient(false);
	}

	/**
	 * Constructor CscDate
	 * 
	 * @param value
	 * @throws DataException
	 */

	public CscDate(String value) throws DataException {

		super();
		setLenient(false);
		_initialValue = value;

		if (value.equals(ALL_NINES)) {
			_allNines = true;
		} else if ((value.length() == 0) || value.equals(ALL_SPACES)
		        || value.equals(SPACE)) {
			_blank = true;
		} else {
			setTime(parseDate(value));
		}
	}

	/**
	 * Method setUseYYYY_MM_DD
	 * 
	 * @param b
	 */

	public void setUseYYYY_MM_DD(boolean b) {
		_useYYYY_MM_DD = b;
	}

	/**
	 * Method getUseYYYY_MM_DD
	 * 
	 * @return
	 */

	public boolean getUseYYYY_MM_DD() {
		return _useYYYY_MM_DD;
	}

	/**
	 * Method hasError
	 * 
	 * @return
	 */

	public boolean hasError() {
		return _error != null;
	}

	/**
	 * Method setError
	 * 
	 * @param s
	 */

	public void setError(String s) {
		_error = s;
	}

	/**
	 * Method clearError
	 */

	public void clearError() {
		_error = null;
	}

	/**
	 * Method getErrorMessage
	 * 
	 * @return
	 */

	public String getErrorMessage() {
		return _error;
	}

	/**
	 * Method setValue
	 * 
	 * @param value
	 * @return
	 */

	public boolean setValue(String value) {

		CscDate date;

		try {
			date = new CscDate(value);
		} catch (Exception e) {
			return false;
		}

		return setValue(date);
	}

	/**
	 * Method setValue
	 * 
	 * @param value
	 * @return
	 */

	public boolean setValue(CscDate value) {

		if (toDBString(false).equals(value.toDBString(false))) {
			return false;
		}

		_blank = false;
		_allNines = false;

		if (value.isAllNines()) {
			_allNines = true;
		} else if (value.isBlank()) {
			_blank = true;
		} else if (!valuesAreValid(value.get(Calendar.MONTH), value
		        .get(Calendar.DATE), value.get(Calendar.YEAR))) {
			_dirty = false;
			return false;
		} else {
			set(value.get(Calendar.YEAR), value.get(Calendar.MONTH), value
			        .get(Calendar.DATE));
		}

		_dirty = true;

		return true;
	}

	/**
	 * Method isBlank
	 * 
	 * @return
	 */

	public boolean isBlank() {
		return _blank;
	}

	/**
	 * Method isAllNines
	 * 
	 * @return
	 */

	public boolean isAllNines() {
		return _allNines;
	}

	/**
	 * Method isDirty
	 * 
	 * @return
	 */

	public boolean isDirty() {
		return _dirty;
	}

	/**
	 * Method setDirty
	 * 
	 * @param b
	 */

	public void setDirty(boolean b) {
		_dirty = b;
	}

	/**
	 * Method getValue
	 * 
	 * @return
	 */

	public CscDate getValue() {
		return this;
	}

	/**
	 * Method getInitialValue
	 * 
	 * @return
	 */

	public String getInitialValue() {
		return _initialValue;
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {

		if (isAllNines()) {
			return ALL_NINES;
		}

		if (isBlank()) {
			return ALL_SPACES;
		}

		return _format1.format(getTime());
	}

	public String toDBString(boolean initial) {

		if (initial) {

			return _initialValue;
		}

		if (_useYYYY_MM_DD) {
			return _format4.format(getTime());
		}

		if (isAllNines()) {
			return ALL_NINES;
		}

		if (isBlank()) {
			return ALL_SPACES;
		}

		return _format3.format(getTime());
	}

	// HCC PW See note in SpecialHandling.

	/**
	 * Method toDBString
	 * 
	 * @param initial
	 * @param tableName
	 * @return
	 */

	public String toDBString(boolean initial, String tableName) {

		String dateString = toDBString(initial);

		if ((dateString.indexOf('-') == -1)) {
			StringBuffer sb = new StringBuffer(dateString);

			sb.insert(4, '-');
			sb.insert(7, '-');
			dateString = sb.toString();
		}
		return dateString;
	}

	/**
	 * Method resetInitialValue
	 */

	public void resetInitialValue() {
		_initialValue = toDBString(false);
	}

	private boolean valuesAreValid(int month, int date, int year) {

		if ((month < getMinimum(MONTH)) || (month > getMaximum(MONTH))) {
			return false;
		}

		if ((year < (1899 + getMinimum(YEAR))) || (year > getMaximum(YEAR))) {
			return false;
		}

		if ((date < getMinimum(DATE)) || (date > getMaximum(DATE))) {
			return false;
		}

		return true;
	}

	private Date parseDate(String value) throws DataException {

		try {
			if (value.indexOf("/") != -1) {
				return _format2.parse(value);
			} else if (value.indexOf("-") == 2) {
				return _format1.parse(value);
			} else if (value.indexOf("-") == 4) {
				return _format4.parse(value);
			} else {
				return _format3.parse(value);
			}
		} catch (ParseException e) {
			throw new DataException("\"" + value + "\" is not a valid date");
		}
	}

	// ENH961
	public boolean equals(Object obj) {
		if ( !(obj instanceof CscDate) )
			return false;
		return obj.toString().equals(toString());
	}
}
