package com.csc.fsg.life.xg.communication;

/**
 * Represents error conditions of the XGApplet while communicating(establishing
 * a connection with the server, sending and recieving objects from the server)
 * with the server.
 */
public class XgHttpCommException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 71248898112360686L;

	/**
	 * Instantiates a new xg http comm exception.
	 */
	public XgHttpCommException() {

		super();
	}

	/**
	 * Instantiates a new xg http comm exception.
	 * 
	 * @param message the message
	 * @param cause the cause
	 */
	public XgHttpCommException(String message, Throwable cause) {

		super(message, cause);
	}

	/**
	 * Instantiates a new xg http comm exception.
	 * 
	 * @param message the message
	 */
	public XgHttpCommException(String message) {

		super(message);
	}

	/**
	 * Instantiates a new xg http comm exception.
	 * 
	 * @param cause the cause
	 */
	public XgHttpCommException(Throwable cause) {

		super(cause);
	}
}
