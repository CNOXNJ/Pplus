package com.csc.fsg.life.webapp.lib.action;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.Enumeration;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * The base class for all Ax handlers (actions).
 * <p>
 * The ActionServlet calls an Action.init() when the Action is first
 * instantiated, and calls Action.process(..) for each request received. There
 * is only ONE instance of each subclass (e.g. FooAction) maintained by
 * ActionServlet - be sure to make these stateless!
 * 
 * @see ActionServlet
 * @see ActionForward
 */
public abstract class Action {

	protected static final Log logger = LogFactory.getLog(LogConstants.SERVER_LOG);

	/** Reference to the controller servlet. **/
	protected ActionServlet controller;
	private ServletConfig servletConfig;

	/**
	 * Override this if your Action needs custom init behavior (most won't).
	 * WARNING: All instance variables are shared by all sessions.
	 * 
	 * @param controller The ActionServlet calling us
	 * @param logger The application logger.
	 * @exception IOException
	 */
	public void init(ActionServlet controller, ServletConfig config)
			throws IOException {
		logger.info("init");
		this.controller = controller;
		servletConfig = config;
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
	public abstract ActionForward process(HttpServletRequest req,
			HttpServletResponse resp) throws ServletException, IOException,
			SQLException;

	/**
	 * Return a unique string identifying this Action. This is currently not
	 * used.
	 * 
	 * @return The ID string
	 */
	public String getId() {
		return ActionServlet.getClassName(this);
	}

	/**
	 * Show the parameters passed as HTML
	 * 
	 * @param request The request
	 * @param out The page output stream
	 */
	protected void showParams(HttpServletRequest request, PrintWriter out) {
		// Show all parameters passed
		out.println("<p>Request parameters...");
		Enumeration e = request.getParameterNames();
		while (e.hasMoreElements()) {
			String name = (String) e.nextElement();
			String[] values = request.getParameterValues(name);
			out.println("<br>" + TagHelper.normalize(name) + " = &lt"
					+ TagHelper.normalize(cat(values)) + "&gt");
		}
	}

	/**
	 * Show the parameters on system log
	 * 
	 * @param request The request
	 */
	protected void dumpParams(HttpServletRequest request) {
		// Show all parameters passed
		logger.info("<Request parameters>");
		Enumeration e = request.getParameterNames();
		while (e.hasMoreElements()) {
			String name = (String) e.nextElement();
			String[] values = request.getParameterValues(name);
			logger.info("ReqParam " + name + " = <" + cat(values) + ">");
		}
		logger.info("</Request parameters>");
	}

	/**
	 * Concatenate an array of Strings into a single, comma-separated String.
	 * 
	 * @param values The string array input
	 * @return The comma-separated concatenation
	 */
	protected String cat(String[] values) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < values.length; i++) {
			if (i > 0)
				sb.append(",");
			sb.append(values[i]);
		}
		return sb.toString();
	}

	private void logBeforeControllerSet(String s) {
		logger.info("SpecialLog: Controller not set yet.  Message: " + s);
	}

	/**
	 * Generate a localized zero-parameter message (convenience function).
	 * 
	 * @see ActionServlet#msg
	 * @param key The resource key
	 * @return The message
	 */
	public String msg(String key) {
		Object[] vals = {};
		return msg(key, vals);
	}

	/**
	 * Generate a localized one-parameter message (convenience function)
	 * 
	 * @see ActionServlet#msg
	 * @param key The resource key
	 * @param val1 The message's parameter
	 * @return The message
	 */
	public String msg(String key, Object val1) {
		Object[] vals = { val1 };
		return msg(key, vals);
	}

	/**
	 * Generate a localized two-parameter message (convenience function)
	 * 
	 * @param key The resource key
	 * @param val1 The message's 1st parameter
	 * @param val2 The message's 2nd parameter
	 * @return The message
	 */
	public String msg(String key, Object val1, Object val2) {
		Object[] vals = { val1, val2 };
		return msg(key, vals);
	}

	/**
	 * Generate a localized N-parameter message. Sample resource entry for a 2
	 * param message: TestMessageTwoParams = Test Message. Param1 is {0}, Param2
	 * is {1}
	 * 
	 * @param key The resource key
	 * @param vals An array of parameters to plug into the message
	 * @return The message
	 */
	public String msg(String key, Object[] vals) {
		if (controller != null)
			return controller.msg(key, vals);
		else {
			logBeforeControllerSet(key);
			return "<Message lookup problem.  See log for details>";
		}
	}

	/**
	 * Gets the server prefix for all urls. ex. http://localhost:8080
	 */
	public String getServerPrefix(HttpServletRequest req) {
		return req.getScheme() + "://" + req.getServerName() + ":"
				+ req.getServerPort();
	}

	/**
	 * Gets the absolute URL built by prepending the server prefix (ie.
	 * http://localhost:8080) to the given target.
	 */
	public String getAbsoluteURL(HttpServletRequest req, String target) {
		return getServerPrefix(req) + target;
	}
}
