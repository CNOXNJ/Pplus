package com.csc.fsg.life.webapp.xg.lib.exceptions;

import com.csc.fsg.life.webapp.lib.exceptions.*;

/**
 * Redisplay the submitting page, with errors attached.
 */
public class XGRetryException extends RedirectException {

	private static final long serialVersionUID = -2562477623039526943L;

	/**
	 * Construct a redirect to message exception with the spceified title
	 * exception. This constructor is usually intended to display things like
	 * mainframe edits to the user.
	 * 
	 * @since 1.0
	 * @param mme The exception object that contains the message you wish to
	 *            display to the user.
	 * @param titleToDisplay A title for the message page. (May not be used by
	 *            the message page)
	 */
	public XGRetryException(String target, Exception rootException) {
		super("Transaction Failed", target, rootException);
	}

	/**
	 * Override of getMessage to work with either the "string" version, or the
	 * MultipleMessageException version.
	 * 
	 * @since 1.0
	 * @return String which represents the message.
	 */
	public String getMessage() {
		return "No message here!";
	}
}
