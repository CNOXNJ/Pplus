package com.csc.fsg.life.webapp.lib.action;

import java.io.Serializable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Base class for session data object in applicatinos. This is menat as a single
 * session object that all other data should hang off of.
 **/
public class BaseSessionData implements Serializable {

	private static final long serialVersionUID = -5955488408304273404L;
	private static int numInstances = 0;
	private long createTime;
	private long requestTime;

	private int numRequests;
	private boolean loginValid;

	private String username;
	private String password;

	/**
	 * Creates a new session data object.
	 **/
	public BaseSessionData() {

		createTime = System.currentTimeMillis();
		requestTime = createTime; // updated by ActionServlet

		numRequests = 0;
		loginValid = false;

		username = null;
		password = null;
		numInstances++;
	}

	/**
	 * Override this to return a unique string to identify this object in HTTP
	 * session scope.
	 */
	protected String getSessionKey() {
		return "AxSessionData_SessionKey";
	}

	/**
	 * Attach this object to session scope, using the name supplied by
	 * getSessionKey().
	 */
	public void put(HttpServletRequest req) {
		req.getSession().setAttribute(getSessionKey(), this);
	}

	/**
	 * Gets the session data object from the session.
	 **/
	public BaseSessionData get(HttpServletRequest req) {
		return (BaseSessionData) req.getSession().getAttribute(getSessionKey());

	}

	/**
	 * Gets the session data object from the session.
	 **/
	public BaseSessionData get(HttpSession session) {
		return (BaseSessionData) session.getAttribute(getSessionKey());
	}

	/**
	 * Decrements the count of outstanding sessions.
	 **/
	public void finalize() throws Throwable {
		numInstances--;
	}

	/**
	 * Returns the count of outstanding sessions.
	 **/
	public static int getNumInstances() {
		return numInstances;
	}

	/**
	 * Gets the age of this session in miliseconds.
	 **/
	public long getAge() {
		return System.currentTimeMillis() - createTime;
	}

	/**
	 * Gets the age of the request in miliseconds.
	 **/
	public long getRequestAge() {
		return System.currentTimeMillis() - requestTime;
	}

	/**
	 * Returns a string with age data.
	 **/
	public String getRequestAgeFormatted() {

		// csc.fs.PerfMonitor pf =
		// csc.fs.SessionManager.getInstance().getCurrent().getPerfMonitor();
		//
		// long elapsed = (System.currentTimeMillis() - requestTime);
		// long mfTime = pf.getMFTimer();
		// long svrTime = elapsed - mfTime;
		// return "m:" +
		// String.valueOf((mfTime) / 1000.0) + "(" +
		// String.valueOf(pf.getMFCount()) + ")" + " s:" +
		// String.valueOf((svrTime) / 1000.0);
		return "";
	}

	/**
	 * How many requests have there been on this session.
	 **/
	public int getNumRequests() {
		return numRequests;
	}

	/**
	 * Is the session currently logged in.
	 * 
	 * @return the LoginValid property.
	 * @see #setLoginValid
	 **/
	public boolean isLoginValid() {
		return loginValid;
	}

	/**
	 * Returns the Username property.
	 * 
	 * @return the Username property.
	 * @see #setUsername
	 **/
	public String getUsername() {
		return username;
	}

	/**
	 * Returns the Password property.
	 * 
	 * @return the Password property.
	 * @see #setPassword
	 **/
	public String getPassword() {
		return password;
	}

	/**
	 * Sets the RequestTime property.
	 * 
	 * @see #getRequestTime
	 **/
	public void setRequestTime() {
		requestTime = System.currentTimeMillis();
	}

	/**
	 * Sets the Username property.
	 * 
	 * @param in the new value for the Username property.
	 * @see #getUsername
	 **/
	public void setUsername(String in) {
		username = in;
	}

	/**
	 * Sets the LoginValid property.
	 * 
	 * @param valid the new value for the LoginValid property.
	 * @see #isLoginValid
	 **/
	public void setLoginValid(boolean valid) {
		loginValid = valid;
	}

	/**
	 * Sets the Password property.
	 * 
	 * @param in the new value for the Password property.
	 * @see #getPassword
	 **/
	public void setPassword(String in) {
		password = in;
	}

	/**
	 * Ups the number of requests on this session.
	 **/
	public void bumpRequestCount() {
		numRequests++;
	}

	/**
	 * Returns the requestTime.
	 * 
	 * @return long
	 */
	public long getRequestTime() {
		return requestTime;
	}
}
