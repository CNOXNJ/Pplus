/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import java.util.*;

/* Modifications: T0091 */

/**
 * Class BooleanChangeSupport
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class BooleanChangeSupport {

	Object _src;

	Vector<IBooleanChangeListener> _listeners;

	IBooleanChangeListener _lisenter;

	/**
	 * Constructor BooleanChangeSupport
	 */

	public BooleanChangeSupport() {
		this(null, false);
	}

	/**
	 * Constructor BooleanChangeSupport
	 * 
	 * @param multipleListeners
	 */

	public BooleanChangeSupport(boolean multipleListeners) {
		this(null, multipleListeners);
	}

	/**
	 * Constructor BooleanChangeSupport
	 * 
	 * @param src
	 * @param multipleListeners
	 */

	public BooleanChangeSupport(Object src, boolean multipleListeners) {

		_src = src;

		if (multipleListeners) {
			_listeners = new Vector<IBooleanChangeListener>(89);
		}
	}

	/**
	 * Method addBooleanChangeListener
	 * 
	 * @param l
	 * @throws TooManyListenersException
	 */

	public synchronized void addBooleanChangeListener(IBooleanChangeListener l)
	        throws TooManyListenersException {

		if (_listeners != null) {
			if (!_listeners.contains(l)) {
				_listeners.add(l);
			}
		} else {
			if (_lisenter != null) {
				throw new TooManyListenersException("only one listener allowed");
			}

			_lisenter = l;
		}
	}

	/**
	 * Method removeBooleanChangeListener
	 * 
	 * @param l
	 * @throws IllegalArgumentException
	 */

	public synchronized void removeBooleanChangeListener(
	        IBooleanChangeListener l) throws IllegalArgumentException {

		if (_listeners != null) {
			if (!_listeners.remove(l)) {
				throw new IllegalArgumentException("invalid listener");
			}
		} else {
			if (_lisenter != l) {
				throw new IllegalArgumentException("invalid listener");
			}

			_lisenter = null;
		}
	}

	/**
	 * Method fireBooleanChange
	 * 
	 * @param src
	 * @param id
	 * @param value
	 */

	public synchronized void fireBooleanChange(Object src, int id, boolean value) {

		if (_listeners != null) {
			notifyListeners(src, id, value);
		} else {
			if (_lisenter != null) {
				_lisenter.booleanPropertyChange(new BooleanChangeEvent(src, id,
				        value));
			}
		}

	}

	/**
	 * Method fireBooleanChange
	 * 
	 * @param id
	 * @param value
	 */

	public synchronized void fireBooleanChange(int id, boolean value) {

		if (_listeners != null) {
			notifyListeners(_src, id, value);
		} else {
			if (_lisenter != null) {
				_lisenter.booleanPropertyChange(new BooleanChangeEvent(_src,
				        id, value));
			}
		}
	}

	private void notifyListeners(Object src, int id, boolean value) {

		int size = _listeners.size();
		BooleanChangeEvent evt = new BooleanChangeEvent(src, id, value);

		for (int i = 0; i < size; i++) {
			IBooleanChangeListener l = _listeners
			        .get(i);

			l.booleanPropertyChange(evt);
		}
	}
}
