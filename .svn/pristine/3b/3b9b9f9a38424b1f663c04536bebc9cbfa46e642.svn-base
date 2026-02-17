/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import com.csc.fsg.life.pw.common.AssertionException;

/**
 * Class BaseObject
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public abstract class BaseObject implements Cloneable, ICscCloneable, IError {

	protected boolean _dirty;

	protected String _error;

	/**
	 * Constructor BaseObject
	 */

	public BaseObject() {
		super();
	}

	/**
	 * Method toDBString
	 * 
	 * @param initial
	 * @return
	 * @throws AssertionException
	 */

	public abstract String toDBString(boolean initial)
	        throws AssertionException;

	/**
	 * Method resetInitialValue
	 * 
	 * @throws AssertionException
	 */

	public abstract void resetInitialValue() throws AssertionException;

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
	 * Method isHighValues
	 * 
	 * @return
	 */

	// public boolean isHighValues() {
	// return false;
	// }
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
	 * Method clone
	 * 
	 * @return
	 * @throws CloneNotSupportedException
	 */

	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
}
