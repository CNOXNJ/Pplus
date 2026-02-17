/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

public class DebugException extends Exception {

	private static final long serialVersionUID = 4547151195185659240L;
	private Object source;
	public static final int DEBUG_PREQUERY_RESPONSE = 3;
	public static final int DEBUG_ACTUAL_REQUEST = 4;
	public static final int DEBUG_ACTUAL_RESPONSE = 5;

	public DebugException(Object oldObject) {
		this.source = oldObject;
	}

	public Object getSource() {
		return source;
	}
}
