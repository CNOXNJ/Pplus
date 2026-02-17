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
 * Class CscDouble
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscDouble extends BaseObject {

	/**
	 * Method toDouble
	 * 
	 * @param s
	 * @return
	 * @throws DataException
	 */

	public static double toDouble(String s) throws DataException {

		double d;

		try {
			d = Double.parseDouble(s.trim());
		} catch (NumberFormatException e) {
			throw new DataException("\"" + s + "\" is not a valid number");
		}

		return d;
	}

	private boolean _bounded;

	private double _initialValue;

	private double _value;

	private ArrayList<Object> _ranges;

	private NumberFormat _format;

	private NumberFormat _dbformat;
	
    private String _translatedValue;

	/**
	 * Constructor CscDouble
	 * 
	 * @param value
	 * @param format
	 * @param dbformat
	 * @throws DataException
	 */

	public CscDouble(String value, NumberFormat format, NumberFormat dbformat)
	        throws DataException {
		this(toDouble(value), format, dbformat);
	}

	/**
	 * Constructor CscDouble
	 * 
	 * @param value
	 * @param format
	 * @param dbformat
	 */

	public CscDouble(double value, NumberFormat format, NumberFormat dbformat) {

		_value = value;
		_initialValue = value;
		_format = format;
		_dbformat = dbformat;
	}

	/**
	 * Constructor CscDouble
	 * 
	 * @param value
	 * @param format
	 * @param dbformat
	 * @param ranges
	 * @throws DataException
	 */

	public CscDouble(String value, NumberFormat format, NumberFormat dbformat,
	        ArrayList<Object> ranges) throws DataException {
		this(toDouble(value), format, dbformat, ranges);
	}

	/**
	 * Constructor CscDouble
	 * 
	 * @param value
	 * @param format
	 * @param dbformat
	 * @param ranges
	 * @throws DataException
	 */

	public CscDouble(double value, NumberFormat format, NumberFormat dbformat,
	        ArrayList<Object> ranges) {

		_value = value;
		_initialValue = value;
		_ranges = ranges;
		_format = format;
		_dbformat = dbformat;

		if (!isValueValid(_value)) {
			// V1 SPR 45 - better error message
			String msg = "Valid values are ";
			for (int i = 0; i < _ranges.size(); i++) {
				DoubleRange r = (DoubleRange) _ranges.get(i);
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
		return setValue(Double.parseDouble(value));
	}

	/**
	 * Method setValue
	 * 
	 * @param value
	 * @return
	 */

	public boolean setValue(double value) {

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

	public double getInitialValue() {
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

	public double getValue() {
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

		double d = (initial) ? _initialValue : _value;

		return _dbformat.format(d);
	}

	/**
	 * Method isValueValid
	 * 
	 * @param value
	 * @return
	 */

	public boolean isValueValid(double value) {

		for (int i = 0; i < _ranges.size(); i++) {
			DoubleRange r = (DoubleRange) _ranges.get(i);

			if (isValueValid(value, r._min, r._max)) {
				return true;
			}
		}

		return false;
	}

	private boolean isValueValid(double value, double min, double max) {

		if ((value >= min) && (value <= max)) {
			return true;
		}

		return false;
	}
	
	/**
	 * Method getValue
	 * 
	 * @return
	 */

	public NumberFormat getDBFormat() {
		return _dbformat;
	}
	
	String getTranslatedValue() {
		return _translatedValue;
	}

	void setTranslatedValue(String s) {
		_translatedValue = s;
	}
	
    public void setInitialValue(String value) {
        setInitialValue(Double.parseDouble(value));
    }
    
    public void setInitialValue(double value) {
        _initialValue = value;
    }

	// ENH961
	public boolean equals(Object obj) {
		if ( !(obj instanceof CscDouble) )
			return false;
		return ((CscDouble)obj).getValue() == getValue();
	}
}
