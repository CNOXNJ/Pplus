package com.csc.fsg.life.webapp.lib.action;

/**
 * This class defines a page forward request. All Actions return this object
 * from their process method, indicating which page should be shown next.
 * 
 * @see ActionServlet
 * @see Action
 */
public class ActionForward {

	private String path;
	private boolean redirect;

	/**
	 * Construct an ActionForward with the specified path and redirect option.
	 * 
	 * @param path The URI
	 * @param redirect If true, then redirect to the page, else forward
	 */
	public ActionForward(String path, boolean redirect) {
		this.path = path;
		this.redirect = redirect;
	}

	/**
	 * Construct an ActionForward with the specified path and redirect set to
	 * false.
	 * 
	 * @param path The URI
	 */
	public ActionForward(String path) {
		this(path, false);
	}

	/**
	 * Returns the contained path.
	 * 
	 * @return The contained path.
	 */
	public String toString() {
		return path;
	}

	/**
	 * Returns the contained path.
	 * 
	 * @return The contained path.
	 */
	public String getPath() {
		return path;
	}

	/**
	 * Sets the target URI.
	 * 
	 * @param path The target URI.
	 */
	public void setPath(String path) {
		this.path = path;
	}

	/**
	 * Only used by package class ActionServlet.
	 **/
	void setRedirect(boolean val) {
		redirect = val;
	}

	/**
	 * Returns the redirect option.
	 * 
	 * @return The redirect option.
	 */
	public boolean isRedirect() {
		return redirect;
	}
}
