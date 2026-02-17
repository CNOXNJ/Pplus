package com.csc.fsg.life.webapp.lib.exceptions;

import javax.servlet.ServletException;

/**
 * Base exception class for all framework (and framework application)
 * exceptions.
 **/
public class AxException extends ServletException {

	private static final long serialVersionUID = -3288847854190923069L;

	/**
	 * Constructor to build a AxException with a specific message.
	 * 
	 * @param message The message to incorporate into this exception.
	 */
	public AxException(String message) {
		super(message);
	}

	/**
	 * Constructor to build a AxException from an Exception.
	 * 
	 * @param ex The exception.
	 */
	public AxException(Exception ex) {
		super(ex);
	}
}
