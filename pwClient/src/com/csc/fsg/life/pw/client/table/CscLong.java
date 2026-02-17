/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.util.*;
import java.text.*;
import com.csc.fsg.life.common.util.*;

/* Modifications: T0091, ENH961 */

/**
 * Class CscLong
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscLong extends BaseObject {

	private static NumberFormat _format;
    private String _translatedValue;

	static {
		_format = NumberFormat.getNumberInstance();
		_format.setParseIntegerOnly(true);
		_format.setGroupingUsed(true);
	}

	/**
	 * Method format
	 * 
	 * @param s
	 * @return
	 */

	public static String format(String s) {
		return _format.format(Long.parseLong(s));
	}

	/**
	 * Method format
	 * 
	 * @param l
	 * @return
	 */

	public static String format(long l) {
		return _format.format(l);
	}

	/**
	 * Method toLong
	 * 
	 * @param s
	 * @return
	 * @throws DataException
	 */

	static long toLong(String s) throws DataException {

		long l;

		try {
			l = Long.parseLong(s.trim());
		} catch (NumberFormatException e) {
			throw new DataException("\"" + s + "\" is not a valid integer");
		}

		return l;
	}

	private boolean _bounded;

	private long _value;

	private long _initialValue;

	private ArrayList<Object> _ranges;

	private NumberFormat _dbformat;

	/**
	 * Constructor CscLong
	 * 
	 * @param value
	 * @param dbformat
	 * @throws DataException
	 */

	public CscLong(String value, NumberFormat dbformat) throws DataException {
		this(toLong(value), dbformat);
	}

	/**
	 * Constructor CscLong
	 * 
	 * @param value
	 * @param dbformat
	 */

	public CscLong(long value, NumberFormat dbformat) {

		_value = value;
		_initialValue = value;
		_dbformat = dbformat;
	}

	/**
	 * Constructor CscLong
	 * 
	 * @param value
	 * @param dbformat
	 * @param ranges
	 * @throws DataException
	 */

	public CscLong(String value, NumberFormat dbformat, ArrayList<Object> ranges)
	        throws DataException {
		this(toLong(value), dbformat, ranges);
	}

	/**
	 * Constructor CscLong
	 * 
	 * @param value
	 * @param dbformat
	 * @param ranges
	 * @throws DataException
	 */

	public CscLong(long value, NumberFormat dbformat, ArrayList<Object> ranges)
	        {

		_value = value;
		_initialValue = value;
		_ranges = ranges;
		_dbformat = dbformat;

		if (!isValueValid(_value)) {
			// V1 SPR 45 - better error message
			String msg = "Valid values are ";
			for (int i = 0; i < _ranges.size(); i++) {
				LongRange r = (LongRange) _ranges.get(i);
				if ( i > 0 )
					msg += ", ";
				msg += r._min + "-" + r._max;
			}			
			setError(msg);
		}

		_bounded = true;
	}

	/**
	 * Method setValue
	 * 
	 * @param value
	 * @return
	 */

	public boolean setValue(String value) {
		return setValue(Long.parseLong(value));
	}

	/**
	 * Method setValue
	 * 
	 * @param value
	 * @return
	 */

	public boolean setValue(long value) {

		boolean b = false;

		if (_value == value) {
			return false;
		}

		if (_bounded) {
			if (isValueValid(value)) {
				_value = value;
				b = true;
			}
		} else {
			_value = value;
			b = true;
		}

		if (b) {
			_dirty = true;
		}

		return b;
	}

	/**
	 * Method getInitialValue
	 * 
	 * @return
	 */

	public long getInitialValue() {
		return _initialValue;
	}

	/**
	 * Method resetInitialValue
	 */

	public void resetInitialValue() {
		_initialValue = _value;
	}

	/**
	 * Method getValue
	 * 
	 * @return
	 */

	public long getValue() {
		return _value;
	}

	/**
	 * Method isBounded
	 * 
	 * @return
	 */

	public boolean isBounded() {
		return _bounded;
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {
	    if (_translatedValue != null)
			return _translatedValue;
		return _format.format(_value);
	}

	/**
	 * Method toDBString
	 * 
	 * @param initial
	 * @return
	 */

	public String toDBString(boolean initial) {

		long l = (initial) ? _initialValue : _value;

		return _dbformat.format(l);
	}

	/**
	 * Method isValueValid
	 * 
	 * @param value
	 * @return
	 */

	public boolean isValueValid(long value) {

		for (int i = 0; i < _ranges.size(); i++) {
			LongRange r = (LongRange) _ranges.get(i);

			if (isValueValid(value, r._min, r._max)) {
				return true;
			}
		}

		return false;
	}

	private boolean isValueValid(long value, long min, long max) {

		if ((value >= min) && (value <= max)) {
			return true;
		}

		return false;
	}
	
	
	String getTranslatedValue() {
		return _translatedValue;
	}

	void setTranslatedValue(String s) {
		_translatedValue = s;
	}
	
    public void setInitialValue(String value) {
        setInitialValue(Long.parseLong(value));
    }
    
    public void setInitialValue(long value) {
        _initialValue = value;
    }

	// ENH961
	public boolean equals(Object obj) {
		if ( !(obj instanceof CscLong) )
			return false;
		return ((CscLong)obj).getValue() == getValue();
	}
}
