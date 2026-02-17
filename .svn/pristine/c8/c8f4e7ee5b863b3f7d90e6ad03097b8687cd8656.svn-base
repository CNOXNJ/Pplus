
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common;

/**
 * This <EM>final</EM> exception class indicates that an assertion failure occurred.<P>
 * @see Throwable#getMessage
 * @see Throwable#printStackTrace
 * @see Object#getClass
 * @see Class#getName
 *
 * @version pre-alpha
 * @author Peter Santoro
 */

public final class AssertionException
	extends Exception {

	// Class variables

	private static final String ASSERT_LABEL = "Assertion failed: ";

	/**
	 * The default constructor.
	 */

	public AssertionException() {
		super();
	}

	/**
	 * This constructor allows an exception handler to retrieve the exception message
	 * via the <EM>getMessage</EM> method.<P>
	 * @see Throwable#getMessage
	 * @param msg
	 */

	public AssertionException(String msg) {
		super(ASSERT_LABEL + msg);
	}
}
