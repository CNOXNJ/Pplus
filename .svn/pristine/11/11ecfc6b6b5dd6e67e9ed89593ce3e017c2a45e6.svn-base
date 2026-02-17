/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.util;

import com.csc.fsg.life.pw.common.AssertionException;
/**
 * Class StringUtility
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class StringUtility implements StringInterface {

	private String _value;

	private String _translatedValue;

	private String _initialValue;

//	private short _maxChars;

	public StringUtility(String value, short maxChars)
	       {
		_initialValue = value;
		//_maxChars = maxChars;
		_value = value;
	}

	public boolean isBlank() {
		return (_value.length() == 0);
	}

	public String getTranslatedValue() {
		return _translatedValue;
	}

	void setTranslatedValue(String s) {
		_translatedValue = s;
	}

	void setInitialValue(String s) {
		_initialValue = s.toUpperCase();
	}

	public String getInitialValue() {
		return _initialValue;
	}

	public void resetInitialValue() throws AssertionException {
		_initialValue = toDBString(false);
	}

	public String getValue() {
		return _value;
	}

	public String toString() {

		if (_translatedValue != null) {
			return _translatedValue;
		}

		return _value;
	}

	public String toDBString(boolean initial) throws AssertionException {

		if (initial)
			return _initialValue;

		return _value.toUpperCase();
	}
}
