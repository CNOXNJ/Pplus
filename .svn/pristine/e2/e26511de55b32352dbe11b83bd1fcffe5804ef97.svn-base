/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

/* Modifications: ENH961 */

/**
 * Class CscBoolean
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscBoolean extends BaseObject {

	private boolean _value;

	private boolean _initialValue;

	/**
	 * Constructor CscBoolean
	 * 
	 * @param value
	 */

	public CscBoolean(String value) {

		if (value.equalsIgnoreCase("true") || value.equalsIgnoreCase("y")
		        || value.equalsIgnoreCase("yes") || value.equalsIgnoreCase("1")
		        || value.equalsIgnoreCase("on")) {
			_value = true;
		} else {
			_value = false;
		}

		_initialValue = _value;
	}

	/**
	 * Constructor CscBoolean
	 * 
	 * @param value
	 */

	public CscBoolean(boolean value) {

		_value = value;
		_initialValue = value;
	}

	/**
	 * Method setValue
	 * 
	 * @param b
	 */

	public void setValue(boolean b) {

		if (_value == b) {
			return;
		}

		_value = b;
		_dirty = true;
	}

	/**
	 * Method getValue
	 * 
	 * @return
	 */

	public boolean getValue() {
		return _value;
	}

	/**
	 * Method getInitialValue
	 * 
	 * @return
	 */

	public boolean getInitialValue() {
		return _initialValue;
	}

	/**
	 * Method resetInitialValue
	 */

	public void resetInitialValue() {
		_initialValue = _value;
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {

		if (_value) {
			return "true";
		} else {
			return "false";
		}
	}

	/**
	 * Method toDBString
	 * 
	 * @param initial
	 * @return
	 */

	public String toDBString(boolean initial) {

		boolean b = (initial) ? _initialValue : _value;

		if (b) {
			return "true";
		} else {
			return "false";
		}
	}

	/**
	 * Method toDBString
	 * 
	 * @param initial
	 * @return
	 */

	public String toWizString(boolean initial) {

		boolean b = (initial) ? _initialValue : _value;

		if (b) {
			return "Y";
		} else {
			return "N";
		}
	}

	// ENH961
	public boolean equals(Object obj) {
		if ( !(obj instanceof CscBoolean) )
			return false;
		return ((CscBoolean)obj).getValue() == getValue();
	}
}
