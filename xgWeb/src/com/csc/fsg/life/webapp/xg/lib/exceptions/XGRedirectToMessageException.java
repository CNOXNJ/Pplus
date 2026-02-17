package com.csc.fsg.life.webapp.xg.lib.exceptions;

import com.csc.fsg.life.webapp.lib.exceptions.*;

/**
 * Subclass of RedirectToMessageException which is intended to go to a "Message
 * Page" in the XG application.
 */
public class XGRedirectToMessageException extends RedirectToMessageException {

	private static final long serialVersionUID = 1387526494347302742L;

	/**
	 * Construct a redirect to message exception with the spceified title &
	 * message.
	 * 
	 * @param messageToDisplay The message that should be displayed to the user.
	 * @param titleToDisplay A title for the message page. (May not be used by
	 *            the message page)
	 */
	public XGRedirectToMessageException(String titleToDisplay,
			String messageToDisplay) {
		super(titleToDisplay, messageToDisplay);
	}

	/**
	 * Gets the URL for the XG Message Page.
	 * 
	 * @return String which represents the URL to go to.
	 */
	public String getURL() {
		String page = "/message.jsp";
		return "/jsp/" + page + "?title=" + getTitle() + "&message="
				+ getMessage();
	}
}
