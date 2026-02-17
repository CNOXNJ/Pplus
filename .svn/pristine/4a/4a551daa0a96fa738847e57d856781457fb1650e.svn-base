package com.csc.fsg.life.webapp.lib.exceptions;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Thrown when an application wishes to redirect to a page. Typically this is
 * because you are deep inside your logic and wish to unwind the stack and go to
 * an error page.
 **/
public class RedirectException extends AxException {

	private static final long serialVersionUID = -1211476807010559514L;
	private String redirectUrl = null;
	private Throwable savedThrowable = null;
	private boolean isRedirect = false;

	/**
	 * Constructor to build a redirect exception with a specific message and URL
	 * 
	 * @param message The message to incorporate into this exception.
	 * @param URL The URL to redirect to.
	 */
	public RedirectException(String message, String URL) {
		this(message, URL, null);
	}

	/**
	 * Constructor to build a redirect exception with a specific message and URL
	 * 
	 * @param message The message to incorporate into this exception.
	 * @param URL The URL to redirect to.
	 * @param redirect true to use redirection, false to use forwarding.
	 */
	public RedirectException(String message, String URL, boolean redirect) {
		this(message, URL, null);
		isRedirect = redirect;
	}

	/**
	 * Constructor to build a redirect exception with a specific message, URL
	 * and root cause exception.
	 * 
	 * @param message The message to incorporate into this exception.
	 * @param URL The URL to redirect to.
	 * @param inThrowable The exception that originally occured which caused
	 *        this redirect exception to be thrown.
	 */
	public RedirectException(String message, String URL, Throwable inThrowable) {
		super(message);
		redirectUrl = URL;
		savedThrowable = inThrowable;
	}

	/**
	 * Constructor used by subclasses to build themselves with no URL stored in
	 * this class. This can be used to do more complicated URL location in the
	 * "getURL()" method than what is provided in this base class.
	 * 
	 * @param message The message to incorporate into this exception.
	 */
	protected RedirectException(String message) {
		this(message, null, null);
	}

	/**
	 * Constructor to build a RedirectException.
	 */
	public RedirectException(String URL, HttpServletRequest req,
			HttpServletResponse resp, ServletContext application) {
		super("");
		redirectUrl = URL;

		RequestDispatcher dispatcher = application.getRequestDispatcher(URL);

		try {
			dispatcher.forward(req, resp);
		} catch (ServletException sE) {
			sE.printStackTrace();
		} catch (IOException ioE) {
			ioE.printStackTrace();
		}
	}

	/**
	 * Get the URL path to redirect to.
	 * 
	 * @return String which represents the URL path to redirect to.
	 */
	public String getURL() {
		return redirectUrl;
	}

	/**
	 * Return the saved instance of throwable that caused this redirect
	 * exception to be thrown. This may return NULL, it is not considered to
	 * always be an available property.
	 * 
	 * @return Throwable object which is the root cause of this redirect
	 *         exception being thrown.
	 */
	public Throwable getSavedThrowable() {
		return savedThrowable;
	}

	/**
	 * Get rediret flag value.
	 **/
	public boolean getIsRedirect() {
		return isRedirect;
	}

}
