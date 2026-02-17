package com.csc.fsg.life.webapp.common;

import java.io.Serializable;

import com.csc.fsg.life.context.*;

/**
 * Base class used for holding any session related information.
 * All application specific session data classes should extend this one.
 */
public abstract class BaseSessionData implements Serializable {

    private UserContext userContext;

	/**
	 * Sets the UserContext property.
	 * @param val the new value for the UserContext property.
	 * @see #getUserContext
	 */
    public void setUserContext(UserContext val) {
        userContext = val;
    }

	/**
	 * Returns the UserContext property.
	 * @return the UserContext property.
	 * @see #setUserContext
	 */
    public UserContext getUserContext() {
        return userContext;
    }

    /**
     * Returns true if a valid user is logged in, false if not.  This version
     * always returns false as the individual applications should override this.
     * @return true if a valid user is logged in, false if not.
     */
    public boolean isLoggedIn() {
        return false;
    }
}