/**
 This class is the central point where all Logouts happen.
 **/
package com.csc.fsg.life.webapp.xg.common;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.csc.fsg.life.webapp.lib.action.ActionForward;
import com.csc.fsg.life.webapp.xg.lib.action.XGAction;

public class LogoutAction extends XGAction {

	/**
	 * Method to get the retry target on error. For login, go back to the login
	 * page on an error.
	 */
	public String getRetryTarget() {
		return "/login.jsp";
	}

	public ActionForward doAction(HttpServletRequest req,
			HttpServletResponse resp) {

		// get session data
		SessionData sd = (SessionData) new SessionData().get(req);
		if (sd != null) {
			// clear user data
			sd.setUserData(null);
			sd.setLoginValid(false);
		}
		return new ActionForward("/jsp/login.jsp?logout=yes");
	}
}
