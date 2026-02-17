package com.csc.fsg.life.xg.servlet.mapper;

/**
 * Thrown when a map is missing from the XMLG Work directory.
 */
public class MissingMapException extends Exception {

	private static final long serialVersionUID = -8681134753825328240L;

	/**
	 * Instantiates a new missing map exception.
	 */
	public MissingMapException() {
		super();
	}

	/**
	 * Instantiates a new missing map exception.
	 * 
	 * @param message the message
	 * @param cause the cause
	 */
	public MissingMapException(String message, Throwable cause) {
		super(message, cause);
	}

	/**
	 * Instantiates a new missing map exception.
	 * 
	 * @param message the message
	 */
	public MissingMapException(String message) {
		super(message);
	}

	/**
	 * Instantiates a new missing map exception.
	 * 
	 * @param cause the cause
	 */
	public MissingMapException(Throwable cause) {
		super(cause);
	}
}
