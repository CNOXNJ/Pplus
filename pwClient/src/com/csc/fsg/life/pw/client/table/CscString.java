/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.pw.common.util.StringInterface;

/* Modifications: ENH961 */

/**
 * Class CscString
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscString extends BaseObject implements StringInterface {

	private String _value;

	private String _translatedValue;

	private String _initialValue;

//	private short _maxChars;

	public CscString(String value, short maxChars, boolean isWildCardColumn)
	         {
		_initialValue = value;
	//	_maxChars = maxChars;

		if (value.length() == 0)
			value = " ";

		_value = value;
	}

	public void setValue(String s) {

		if (_value.equals(s)) {
			return;
		}

		_value = s;
		_dirty = true;
	}

	public boolean isBlank() {
		return (_value.length() == 0);
	}

	String getTranslatedValue() {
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

		if (_translatedValue != null)
			return _translatedValue;

		return _value;
	}

	public String toDBString(boolean initial) throws AssertionException {

		if (initial)
			return _initialValue;

		return _value; // WMA TT SPR# 536 - Allow mixed case
	}

	// ENH961
	public boolean equals(Object obj) {
		if ( !(obj instanceof CscString) )
			return false;
		return ((CscString)obj).getValue().trim().equals(getValue().trim());
	}
}
