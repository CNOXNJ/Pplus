package com.csc.fsg.life.webapp.xg.common;

import com.csc.fsg.life.webapp.lib.action.BaseSessionData;
import com.csc.fsg.life.xg.common.UserData;

/**
 * The Class SessionData. This CANNOT be made into a singleton. One of these
 * needs to exist for EACH logged in user! Creation of one of these per user is
 * handled by the XGBaseAction class.
 */
public class SessionData extends BaseSessionData {

	public static final String SESSION_KEY = "XGSessionData_SessionKey";
	private UserData userData = null;

	/**
	 * Instantiates a new session data.
	 */
	public SessionData() {
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.webapp.lib.action.BaseSessionData#getSessionKey()
	 */
	protected String getSessionKey() {
		return SESSION_KEY;
	}

	/**
	 * Gets the user data.
	 * 
	 * @return the user data
	 */
	public UserData getUserData() {
		return userData;
	}

	/**
	 * Gets the user id.
	 * 
	 * @return the user id
	 */
	public String getUserId() {
		if (userData != null)
			return userData.getUsername();
		return null;
	}

	/**
	 * Sets the user data.
	 * 
	 * @param data the new user data
	 */
	public void setUserData(UserData data) {
		userData = data;
	}
}
