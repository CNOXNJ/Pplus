package com.csc.fsg.life.webapp.xg.lib.exceptions;

import com.csc.fsg.life.webapp.lib.exceptions.RedirectException;

/**
 * Subclass of RedirectToMessageException which is intended to go to a "Under
 * Construction Page" in the PP application.
 */
public class UnderConstructionException extends RedirectException {

	private static final long serialVersionUID = 7013816322346699035L;

	/**
	 * Construct a redirect to message exception with the spceified title &
	 * message.
	 * 
	 * @param messageToDisplay The message that should be displayed to the user.
	 * @param titleToDisplay A title for the message page. (May not be used by
	 *            the message page)
	 */
	public UnderConstructionException() {
		super("Under Construction", "/jsp/mainframe.jsp?message=noaction");
	}
}
