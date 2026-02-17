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
 * Class CscInteger
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscInteger extends BaseObject {

    private String _translatedValue;
	/**
	 * Method toInt
	 * 
	 * @param s
	 * @return
	 * @throws DataException
	 */

	static int toInt(String s) throws DataException {

		int i;

		try {
			i = Integer.parseInt(s.trim());
		} catch (NumberFormatException e) {
			throw new DataException("\"" + s + "\" is not a valid integer");
		}

		return i;
	}

	private boolean _bounded;

	private int _value;

	private int _initialValue;

	private ArrayList<Object> _ranges;

	private NumberFormat _dbformat;

	//removed static keyword :SPR #WMA-PH1-1516
	private NumberFormat _format;

	/**
	 * Constructor CscInteger
	 * 
	 * @param value
	 * @param dbformat
	 * @throws DataException
	 */

	public CscInteger(String value, NumberFormat dbformat, NumberFormat format)
	        throws DataException {
		this(toInt(value), dbformat, format);
	}

	/**
	 * Constructor CscInteger
	 * 
	 * @param value
	 * @param dbformat
	 */

	public CscInteger(int value, NumberFormat dbformat, NumberFormat format) {

		_value = value;
		_initialValue = value;
		_dbformat = dbformat;
		_format = format;
	}

	/**
	 * Constructor CscInteger
	 * 
	 * @param value
	 * @param dbformat
	 * @param ranges
	 * @throws DataException
	 */

	public CscInteger(String value, NumberFormat dbformat, NumberFormat format,
	        ArrayList<Object> ranges) throws DataException {
		this(toInt(value), dbformat, format, ranges);
	}

	/**
	 * Constructor CscInteger
	 * 
	 * @param value
	 * @param dbformat
	 * @param ranges
	 * @throws DataException
	 */

	public CscInteger(int value, NumberFormat dbformat, NumberFormat format,
	        ArrayList<Object> ranges)  {

		_value = value;
		_initialValue = value;
		_ranges = ranges;
		_dbformat = dbformat;
		_format = format;

		if (!isValueValid(_value)) {
			// V1 SPR 45 - better error message
			String msg = "Valid values are ";
			for (int i = 0; i < _ranges.size(); i++) {
				IntegerRange r = (IntegerRange) _ranges.get(i);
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
		return setValue(Integer.parseInt(value));
	}

	/**
	 * Method setValue
	 * 
	 * @param value
	 * @return
	 */

	public boolean setValue(int value) {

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

	public int getInitialValue() {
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

	public int getValue() {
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

		int i = (initial) ? _initialValue : _value;

		return _dbformat.format(i);
	}

	/**
	 * Method isValueValid
	 * 
	 * @param value
	 * @return
	 */

	public boolean isValueValid(int value) {

		for (int i = 0; i < _ranges.size(); i++) {
			IntegerRange r = (IntegerRange) _ranges.get(i);

			if (isValueValid(value, r._min, r._max)) {
				return true;
			}
		}

		return false;
	}

	private boolean isValueValid(int value, int min, int max) {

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
        setInitialValue(Integer.parseInt(value));
    }
    
    public void setInitialValue(int value) {
        _initialValue = value;
    }

	// ENH961
	public boolean equals(Object obj) {
		if ( !(obj instanceof CscInteger) )
			return false;
		return ((CscInteger)obj).getValue() == getValue();
	}
}
