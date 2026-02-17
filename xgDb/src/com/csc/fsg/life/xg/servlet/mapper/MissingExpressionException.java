package com.csc.fsg.life.xg.servlet.mapper;

/**
 * Thrown when a required expression(Rule/Function/Translation) is missing.
 */
public class MissingExpressionException extends Exception {

	private static final long serialVersionUID = -6123721222079243602L;

	/**
	 * Instantiates a new missing expression exception.
	 */
	public MissingExpressionException() {
		super();
	}

	/**
	 * Instantiates a new missing expression exception.
	 * 
	 * @param message the message
	 * @param cause the cause
	 */
	public MissingExpressionException(String message, Throwable cause) {
		super(message, cause);
	}

	/**
	 * Instantiates a new missing expression exception.
	 * 
	 * @param msg the msg
	 */
	public MissingExpressionException(String msg) {
		super(msg);
	}

	/**
	 * Instantiates a new missing expression exception.
	 * 
	 * @param cause the cause
	 */
	public MissingExpressionException(Throwable cause) {
		super(cause);
	}
}
