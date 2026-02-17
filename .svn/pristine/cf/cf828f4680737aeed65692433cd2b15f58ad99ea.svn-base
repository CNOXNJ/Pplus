package com.csc.fsg.life.webapp.xg.lib.action;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.csc.fsg.life.dao.exceptions.BusinessObjectException;
import com.csc.fsg.life.webapp.lib.action.Action;
import com.csc.fsg.life.webapp.lib.action.ActionForward;
import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.exceptions.XGLoginException;
import com.csc.fsg.life.webapp.xg.lib.exceptions.XGRedirectToMessageException;
import com.csc.fsg.life.xg.common.UserData;

public abstract class XGBaseAction extends Action {

	public final static String VIEW_SUCCESSFUL_MSG = "Request Processed Successfully";
	public final static String VIEW_NO_RESULTS_MSG = "No Results Found For Given Criteria";
	private static final String me = "XGBaseAction";

	// Session Helper Functions
	public static SessionData getSessionData(HttpServletRequest req)
			throws XGLoginException {
		return XGActionServlet.getSessionData(req);
	}

	// general failure
	public void fail(Exception e) throws ServletException {
		throw new ServletException(e);
	}

	/**
	 * Method to get the retry target on error.
	 **/
	public abstract String getRetryTarget();

	/**
	 * Don't use this one, use doAction() instead.
	 **/
	public ActionForward process(HttpServletRequest req,
			HttpServletResponse resp) throws ServletException,
			IOException {
		Thread.dumpStack();
		throw new XGRedirectToMessageException("Code problem",
				"XGAction.process() should not be called!");
	}

	/**
	 * ActionServlet calls this method in your Action to process a request.
	 * WARNING: All instance variables are shared by all sessions.
	 * 
	 * @return An ActionForward instance describing the page to load, or null to
	 *         load a default success page.
	 * @exception IOException
	 * @exception ServletException
	 */
	public abstract ActionForward doAction(HttpServletRequest req,
			HttpServletResponse resp) throws ServletException,
			BusinessObjectException, SQLException, IOException;

	public String getAlertMessage() {
		return null; // Use default framework message
	}

	public void handlePageErrors(HttpServletRequest req, String alertMessage,
			String pageErrorHTML) {
		// do nothing
	}

	/**
	 * Returns true to have the view helper setup for it.
	 **/
	public boolean getValuesFromRequest() {
		return true;
	}

	public String getSuccessMessage() {
		return "&msg=" + VIEW_SUCCESSFUL_MSG;
	}

	public UserData getUserData(HttpServletRequest req) throws XGLoginException {
		SessionData sd = getSessionData(req);
		return sd.getUserData();
	}
}
