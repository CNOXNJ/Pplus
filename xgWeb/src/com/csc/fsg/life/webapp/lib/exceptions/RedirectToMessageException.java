package com.csc.fsg.life.webapp.lib.exceptions;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Specialized version of the RedirectException which is intended to go to a
 * "Message Page" in the application.
 * 
 * @author Alan Wood
 * @version 1.0
 */
public abstract class RedirectToMessageException extends RedirectException {

	private static final long serialVersionUID = 529875457902807604L;
	private String title = null;

	/**
	 * Construct a redirect to message exception with the spceified title &
	 * message.
	 * 
	 * @since 1.0
	 * @param messageToDisplay The message that should be displayed to the user.
	 * @param titleToDisplay A title for the message page. (May not be used by
	 *        the message page)
	 */
	public RedirectToMessageException(String titleToDisplay,
			String messageToDisplay) {
		super(messageToDisplay);
		title = titleToDisplay;
	}

	/**
	 * Added for pplus merge
	 **/
	public RedirectToMessageException(String redURL, HttpServletRequest req,
			HttpServletResponse resp, ServletContext app) {
		super(redURL, req, resp, app);
	}

	/**
	 * Getter for the title property.
	 * 
	 * @since 1.0
	 * @return String which represents the title.
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Getter for the URL property. This is abstract which means that an
	 * application is required to make their own version of the
	 * "RedirectToMessageException" which overrides this method to redirect to
	 * the proper URL for the application.
	 * 
	 * @since 1.0
	 * @return String which represents the URL to redirect to.
	 */
	public abstract String getURL();
}
