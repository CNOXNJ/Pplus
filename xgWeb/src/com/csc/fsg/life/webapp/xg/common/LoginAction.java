/**
 * This class is the central point where all Logins happen.
 */
package com.csc.fsg.life.webapp.xg.common;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.csc.fsg.life.webapp.lib.action.ActionForward;
import com.csc.fsg.life.webapp.lib.exceptions.NoSessionException;
import com.csc.fsg.life.webapp.xg.lib.action.XGAction;
import com.csc.fsg.life.xg.common.UserData;

public class LoginAction extends XGAction {

	/**
	 * Method to get the retry target on error. For login, go back to the login
	 * page on an error.
	 */
	public String getRetryTarget() {

		return "/login.jsp";
	}

	public ActionForward doAction(HttpServletRequest req,
			HttpServletResponse resp)
			throws ServletException, IOException {


		// Load the session with new data from the login page
		String inUser = req.getParameter("username");
		String inPass = req.getParameter("password");

		// support of multiple databases
		String inEnv = req.getParameter("environment");

		if ((inUser == null) || (inPass == null)) {
			logger.info("No username or env, force to login screen");
			if (req.getParameter("exit") != null) {
				// Invalidate on exit so back button forces to login
				req.getSession().invalidate();
			}
			return new ActionForward("/jsp/login.jsp");
		}

		// Get a session object.
		SessionData sd = (SessionData) new SessionData().get(req);
		if (sd == null)
			throw new ServletException(new NoSessionException());

		// Set the login invalid until verified.
		sd.setLoginValid(false);

		AuthenticationData authData = new AuthenticationData(inUser, inPass, inEnv);
		boolean updateAuth = authData.isAuthorizationPass();

		// User verified, set login to valid
		sd.setLoginValid(true);

		String userRole = updateAuth ? UserData.UPDATE: UserData.INQUIRY;
		logger.info("User Authority: " + userRole);
		UserData userData = new UserData(inUser, inEnv, userRole);

		// Populate user data
		sd.setUserData(userData);

		// Request parameter needed by xgMapper.jsp
		req.setAttribute("screenWidth", req.getAttribute("screenWidth"));
		req.setAttribute("screenHeight", req.getAttribute("screenHeight"));

		// Forward to the page - note this is not retrytarget for wizard case.
		return new ActionForward("/xgMapper.jsp");
	}
}
