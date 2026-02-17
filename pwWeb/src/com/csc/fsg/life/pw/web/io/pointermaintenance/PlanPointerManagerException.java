/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io.pointermaintenance;

/**
 * WIPAssistent class throws this exception
 */

public class PlanPointerManagerException extends
        com.csc.fsg.life.pw.web.io.PWIOException {

	/**
	 * Constructor PlanPointerManagerException
	 */

	public PlanPointerManagerException() {
		super();
	}

	/**
	 * Constructor PlanPointerManagerException
	 * 
	 * @param msg
	 */

	public PlanPointerManagerException(String msg) {
		super(msg);
	}
}
