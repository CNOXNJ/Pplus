package com.csc.fsg.life.webapp.xg.lib.action;

import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.webapp.lib.action.Action;
import com.csc.fsg.life.webapp.lib.action.ActionForward;
import com.csc.fsg.life.webapp.lib.action.ActionServlet;
import com.csc.fsg.life.webapp.lib.action.BaseSessionData;
import com.csc.fsg.life.webapp.lib.exceptions.LoginException;
import com.csc.fsg.life.webapp.lib.exceptions.RedirectException;
import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.exceptions.XGLoginException;
import com.csc.fsg.life.webapp.xg.lib.exceptions.XGRedirectToMessageException;
import com.csc.fsg.life.webapp.xg.lib.exceptions.XGRetryException;
import com.csc.fsg.life.xg.common.UserData;

public class XGActionServlet extends ActionServlet {

	private static final long serialVersionUID = -1020280951266507680L;
	private static final Log log = LogFactory.getLog(XGActionServlet.class);

	protected static final String me = "XGActionServlet";

	protected ResourceBundle authBundle = null;

	public BaseSessionData getNewSessionData() {
		return new com.csc.fsg.life.webapp.xg.common.SessionData();
	}

	public void init(ServletConfig config) throws ServletException {
		// Let base class do its thing.
		super.init(config);
		log.info("XGActionServlet.init()");
	}

	public ActionForward serviceAction(HttpServletRequest req, HttpServletResponse resp, Action baseAction)
			throws ServletException {
		
		ActionForward fwd = null;
		String idmsg = getSessionData(req).getUserId();

		fwd = serviceBaseAction(req, resp, (XGBaseAction) baseAction);

		// Null return indicates success
		if (fwd == null)
			throw (new XGRedirectToMessageException(msg("successTitle"), msg("successMessage") + idmsg));

		return fwd;
	}

	private ActionForward serviceBaseAction(HttpServletRequest req, HttpServletResponse resp, XGBaseAction action)
			throws RedirectException, LoginException {

		try {
			ActionForward f = action.doAction(req, resp);
			log.info("Action success! ");
			return f;
		} catch (RedirectException re) {
			// Redirects are rethrown to let them be handled by a standard display
			// page. Otherwise, build HTML for redisplay of the original page
			throw re;
		} catch (LoginException le) {
			// LoginExceptions are rethrown so that ActionServlet will redirect to
			// the login page.
			throw le;
		} catch (Exception e) {
			// Handle all other exceptions here
			log.error("Trx failed" + e.getClass().getName(), e);

			// Let each action override failure message
			String alertMessage = action.getAlertMessage();

			if (alertMessage == null || alertMessage.length() < 1) {
				alertMessage = msg("failedTrxAlert");
			} else if (alertMessage.equals("NoAlert")) {
				alertMessage = null;
			}

			// Let each action handle the alert message if necessary
			//action.handlePageErrors(req, alertMessage, view.getPageErrorHTML());

			String target = action.getRetryTarget();
			log.info("Retry target is " + target);
			throw new XGRetryException(target, e);
		}
	}

	private String errorFrame(String contents) {
		if (contents == null)
			return "";

		if (contents.length() > 0)
			// return "<TEXTAREA NAME=\"Errors\" ROWS=\"4\" COLS=\"75\"
			// STYLE=\"Color : red\">" + contents + "</TEXTAREA>";
			return msg("failedTrxErrBox", contents);
		return contents;
	}

	protected void fixup(ActionForward fwd) {
		// JSPs are now in /jsp (were in context root).
		// Fixup as needed.
		if (fwd != null) {
			String path = fwd.getPath();
			if (path.startsWith("/") && path.endsWith(".jsp") && (path.indexOf("/jsp/") == -1)) {
				fwd.setPath("/jsp" + path);
			}

			// Display redirect - truncate path to 200 for better readability.
			String path1 = path;
			if (path1.length() > 200)
				path1 = path1.substring(0, 200);
			String printPath = fwd.getPath();
			if (printPath.length() > 200)
				printPath = printPath.substring(0, 200);
			log.info("Fixed " + path1 + " to " + printPath);
		}
		return;
	}

	protected String getActionPrefix() {
		return "com.csc.fsg.life.webapp.xg.";
	}

	// override
	protected String getApplicationName() {
		return "XG";
	}

	protected String getLoginURL() {
		return "/jsp/login.jsp";
	}

	protected String getSessionExpiredURL() {
		return getLoginURL() + "?expired=yes";
	}

	// Example name: "com.csc.fsg.life.webapp.lib.action.Message"
	protected String getBundleName() {
		return "com.csc.fsg.life.webapp.xg.lib.action.XGMessage";
	}

	static public SessionData getSessionData(HttpServletRequest req) throws XGLoginException {
		SessionData sd = (SessionData) new SessionData().get(req);

		if (sd == null) {
			/*
			 * UN-COMMENT THIS SECTION FOR TEMPORAY WORK-AROUND
			 * TO RUN MAPPER AS AN APPLICATION
			 */
			// UserData ud = new UserData("superusr","WMA", UserData.INQUIRY);
			// sd = new SessionData();
			// sd.setUserData(ud);
			// return sd;
			// COMMENT NEXT LINE TO RUN AS APPLICATION
			throw new XGLoginException("Session Doesn't Exist");
		}
		return sd;
	}
}
