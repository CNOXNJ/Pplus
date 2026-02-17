package com.csc.fsg.life.webapp.lib.action;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.ResourceBundle;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.common.util.Timer;
import com.csc.fsg.life.webapp.lib.exceptions.LoginException;
import com.csc.fsg.life.webapp.lib.exceptions.RedirectException;
import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * A general purpose FrontController Servlet. Must be extended to use - see
 * OTAActionServlet for an example.
 * 
 * <pre>
 * 
 * Features:
 *   1. Similar to the Struts framework - see supporting docs for appserver config, URI pattern, etc.
 *      Action class is dynamically loaded based on URI string.
 *   2. Resource-based, parameterized message support
 *   3. Log support (basic so far)
 *   4. Exception handling
 *   5. Request forwarding support
 * </pre>
 * 
 * @see Action
 * @see ActionForward
 */
public abstract class ActionServlet extends HttpServlet {

	private static final long serialVersionUID = 2929336763877739352L;
	protected Log logger = LogFactory.getLog(LogConstants.SERVER_LOG);
	
	/** Error page for the application. **/
	protected static final ActionForward errorPage = new ActionForward("/common/error.jsp", false);
	
	private Hashtable<String, Action> actionCache = new Hashtable<String, Action>();

	/** request attribute id to store the file upload bean under. **/
	public static String FILE_UPLOAD = "csc.FILE_UPLOAD";

	/** Path to save uploaded files to. **/
	protected String fileSavePath = "C:\\temp\\";

	/**
	 * Override this to specify the URL of the login page. The user is
	 * redirected here when they try to access a page without first loggin in.
	 * 
	 * @return The login URL, e.g. "/jsp/index.jsp"
	 */
	protected abstract String getLoginURL();

	/**
	 * Override this to specify the URL of the timeout page. The user is
	 * redirected here when their session has expired
	 * 
	 * @return The URL, e.g. "/jsp/login.jsp?expired=true"
	 */
	protected abstract String getSessionExpiredURL();

	/**
	 * Override this to instantiate a new SessionData object to be stored in the
	 * HTTP session.
	 * 
	 * @return The new sessionData
	 */
	protected abstract BaseSessionData getNewSessionData();

	/**
	 * Called by container during servlet initialization.
	 */
	public void init(ServletConfig config) throws ServletException {
		// Initialize the servlet.
		super.init(config);
		logger.info("init");
	}

	/**
	 * Override this to do your own validation. Return false to reject the
	 * request.
	 * 
	 * @param req Request
	 * @param resp Response
	 */
	protected boolean validateRequest(HttpServletRequest req,
			HttpServletResponse resp, BaseSessionData bd) throws IOException,
			ServletException {
		return isRequestPathOK(req, resp, bd);
	}

	/**
	 * Validate the requested path. Return false for invalid request.
	 * 
	 * @param req Request
	 * @param resp Response
	 */
	protected boolean isRequestPathOK(HttpServletRequest req,
			HttpServletResponse resp,

			BaseSessionData bd) throws IOException, ServletException

	{
		// Until we get web.xml to do the mapping right, or fix all relative
		// paths,
		// this code checks for those to avoid an ugly exception
		String path = req.getPathInfo();
		if (path.indexOf(".") == -1) {
			return true;
		} else {
			logger.error("Invalid request: " + path);
			return false;
		}
	}

	/**
	 * Remove the last component of a path.
	 */
	protected String stripPath(String path) {
		int ix = path.lastIndexOf("/");
		if (ix == -1)
			return path;
		else
			return path.substring(ix + 1);
	}

	/**
	 * Override this method to customize the call to the action
	 **/
	public ActionForward serviceAction(HttpServletRequest req,
			HttpServletResponse resp, Action action) throws ServletException,
			IOException, SQLException {
		return action.process(req, resp);
	}

	/**
	 * The servlet container calls this method for each request received. There
	 * should be no need to override this.
	 * 
	 * @param req Request
	 * @param resp Response
	 */
	public void service(HttpServletRequest req, HttpServletResponse resp) {

		Timer timer = new Timer();

		try {
			// logg(me + ".service");
			logger.info("");
			logger.info("*** Request ***: " + req.getRequestURI());

			// Get session data.
			BaseSessionData bd = getNewSessionData().get(req);
			if (bd == null) {
				logger.info("New session (count "
						+ BaseSessionData.getNumInstances() + ")");
				bd = getNewSessionData();
				bd.put(req);
			} else {
				bd.setRequestTime();
				bd.bumpRequestCount();
				// logger.setId(bd.getUsername());
				logger.info("# session requests " + bd.getNumRequests()
						+ ", age " + bd.getAge() / 1000.0);
			}

			// Based on the type of action, direct to the correct serving
			// method.
			if (req.getRequestURI().indexOf("fileaction") > -1)
				serviceFileAction(req, resp, bd);
			else
				serviceStandardAction(req, resp, bd);
		} catch (LoginException lE) {
			try {
				forward(new ActionForward(getSessionExpiredURL()), req, resp);
			} catch (Throwable t) {
				logger.error("LoginException: " + t.getMessage());
			}
		} catch (RedirectException re) {
			try {
				forward(new ActionForward(re.getURL(), re.getIsRedirect()), req, resp);
			} catch (Throwable t) {
				logger.error("ServletException: " + t.getMessage());
			}
		} catch (Throwable t) {
			logger.error("", t);
			try {
				handleException(req, resp, t);
				// Alternate: Pass exception to error page
				// req.setAttribute("exception",se);
				// forward( errorPage, req, resp );
			} catch (Exception e) {
				logger.error("Exception while trying to handle Exception: ", e);
			}
		}
		logger.info("Request (sec) : " + (timer.timeTaken() / 1000));
	}

	/**
	 * Called for a file upload.
	 **/
	protected void serviceFileAction(HttpServletRequest req,
			HttpServletResponse resp, BaseSessionData bd) throws IOException,
			ServletException, SQLException {

		// Upload the file to the file system.
		FileUpload upload = new FileUpload();
		logger.info("Setting save path to: " + fileSavePath);
		upload.setSavePath(fileSavePath);
		upload.doUpload(req);

		// Set the marshalled, paramters on the request.
		req.setAttribute(FILE_UPLOAD, upload);

		// Get the requested action.
		Action action = getAction(req, resp);
		if (action == null) {
			logger.error("Handler not found: " + action);
			throw new ServletException("Handler not found: " + action);
		}

		logger.info("Service: calling " + action);
		ActionForward fwd = serviceAction(req, resp, action);

		// Force redirect parameter to be true b/c we must do a
		// redirect for a file action.
		if (fwd != null)
			fwd.setRedirect(true);

		req.getSession(true).setAttribute("lastAction", action.getId());
		forward(fwd, req, resp);
	}

	/**
	 * Services a starndard action.
	 **/
	protected void serviceStandardAction(HttpServletRequest req,
			HttpServletResponse resp, BaseSessionData bd) throws IOException,
			ServletException, SQLException {
		
		Action action = null;
		if (validateRequest(req, resp, bd)) {

			action = getAction(req, resp);
			if (action == null) {
				logger.error("Handler not found: " + action);
				throw new ServletException("Handler not found: " + action);
			}

			logger.info("Service: calling " + action);
			ActionForward fwd = serviceAction(req, resp, action);

			req.getSession(true).setAttribute("lastAction", action.getId());
			forward(fwd, req, resp);
		}
	}

	/**
	 * Get the application name for display on errors.
	 **/
	abstract protected String getApplicationName();

	/**
	 * Uncaught exceptions are displayed using this page.
	 */
	protected void quickPage(HttpServletRequest req, HttpServletResponse resp)
			throws IOException {

		// dumpParams(req,logger);
		// FIXME - A hack. Won't work with array params or with special
		// character.
		// Should be able to just forward to the page???
		// Can add optional alert & param dump for debugging; white page for
		// production
		StringBuffer sb = new StringBuffer();
		Enumeration e = req.getParameterNames();
		String pre = "?";
		while (e.hasMoreElements()) {
			String name = (String) e.nextElement();
			String[] values = req.getParameterValues(name);
			sb.append(pre + name + "=" + values[0]);
			pre = "&";
		}
		PrintWriter out = startHTML(resp);
		String target = "/ota/action" + req.getPathInfo() + sb.toString();
		if (target.indexOf("?") == -1)
			target += "?QP=ok";
		else
			target += "&QP=ok";
		// out.write("Loading...\n");// + target);
		out.write("<script>\nfunction fwd()\n{");
		// out.write("  alert(\"Hi there\"); \n");
		out.write("  location.href = \"" + TagHelper.normalize(target)
				+ "\"}\n");
		out.write("</script>\n");
		out.write("<body onload=\"fwd()\">");
		finishHTML(out);
	}

	/**
	 * Uncaught exceptions are displayed using this page.
	 */
	protected void handleException(HttpServletRequest req,
			HttpServletResponse resp, Throwable t) throws IOException {

		PrintWriter out = startHTML(resp);
		out.write("<CENTER><H2>" + getApplicationName() + " </H2></CENTER>"); // Removed
		// "Problem" on request of demo crew

		if (t instanceof ServletException) {
			// out.write("<H2>Root Cause... </H2>");
			out.write("<PRE>");
			Throwable cause = ((ServletException) t).getRootCause();
			if (cause != null) {
				out.write(cause.getMessage());
				//cause.printStackTrace(out);
			} else {
				out.write("(No root cause)");
			}
			out.write("</PRE>");
		}

		else {
			out.write("<H3>" + t.getClass().getName() + "</H3>");
			if (t.getMessage() != null)
				out.write(t.getMessage());
			out.write("<PRE>");
			//t.printStackTrace(out);
			out.write(t.getMessage());
			out.write("</PRE>");
		}
		finishHTML(out);
	}

	/**
	 * Start a HTML response to the servlet resonponse stream.
	 **/
	protected PrintWriter startHTML(HttpServletResponse resp)
			throws IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.write("<html>");
		return out;
	}

	/**
	 * Finish a HTML response to the servlet resonponse stream.
	 **/
	protected void finishHTML(Writer w) throws IOException {
		w.write("</html>");
	}

	/**
	 * Called to fixup that forward action if required. This class does nothing
	 * here, override if your application needs to implement some fixup
	 * behavior.
	 **/
	protected void fixup(ActionForward fwd) {
		return;
	}

	/**
	 * Build an ActionForward for this Trx (Added for P+)
	 */
	public ActionForward forwardRequest(String forwardTrx,
			HttpServletRequest req, HttpServletResponse resp)
			throws javax.servlet.ServletException, java.io.IOException,
			java.sql.SQLException {
		Action action = null;
		action = loadAction(forwardTrx);
		if (action == null) {
			logger.error("Handler not found: " + action);
			throw new ServletException("Handler not found: " + action);
		}
		logger.info("Service: calling " + action + ".process(...)...");
		ActionForward fwd = action.process(req, resp);
		req.getSession(true).setAttribute("lastAction", action.getId());

		return fwd;

	}

	/**
	 * Redirect or forward to a new page.
	 * 
	 * @param fwd Defines the page location and whether to redirect or forward
	 * @see ActionForward
	 */
	protected void forward(ActionForward fwd, HttpServletRequest req,
			HttpServletResponse resp) throws IOException, ServletException {

		if (fwd != null) {
			fixup(fwd);
			String path = fwd.getPath();
			if (fwd.isRedirect()) {
				logger.info("Redirecting to " + fwd);
				resp.sendRedirect(resp.encodeRedirectURL(path));
			} else {
				logger.info("Forward target: " + path);
				RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(path);
				if (dispatcher == null) {
					logger.info("Forward: null dispatcher");
					resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Path not found: "
							+ path);
					return;
				}
				dispatcher.forward(req, resp);
				logger.info("Forward dispatch complete");
			}
		}
	}

	/**
	 * Gets the Action for the given request, based on the request URI.
	 * 
	 * @param req Request
	 * @param resp Response
	 */
	private Action getAction(HttpServletRequest request,
			HttpServletResponse response) throws ServletException {

		try {
			String actionName = null;
			String pathRequest = request.getPathInfo();
			if (pathRequest != null && pathRequest.length() > 1) {
				actionName = pathRequest.substring(1);
				logger.info("GetAction: " + actionName);
				Action action = loadAction(actionName);
				return action;
			}
		} catch (ServletException se) {
			throw se;
		} catch (Throwable e) {
			throw new ServletException(e);
		}
		return null;
	}

	/**
	 * Override this to specify the suffix to be appended to the action when
	 * computing the Action class name.
	 * 
	 * @return The action suffix, e.g. "Action"
	 */
	protected String getActionSuffix() {
		return "Action";
	}

	/**
	 * Override this to specify the prefix to be prepended to the action when
	 * computing the Action class name. This is normally the common portion of
	 * the package name for all actions.
	 * 
	 * @return The action prefix, e.g. "com.csc.fsg.life.webapp.";
	 */
	protected abstract String getActionPrefix();

	/**
	 * Loads the Action indicated, call its init() method, and save a reference
	 * to it in the cache for future requests to the same Action.
	 * 
	 * @param name The action "name"
	 * @return The loaded Action
	 */
	protected Action loadAction(String name) throws ServletException {

		name = name.replace('/', '.');
		Action action = null;

		// Build target classname based on prefix, URI, and suffix
		String className = getActionPrefix() + name + getActionSuffix();

		// Have we already loaded this?
		// TODO: Debug option to not use cache (always load)
		action = (Action) actionCache.get(name);

		if (action == null) {
			try {
				logger.info("Loading class " + className);
				action = (Action) Class.forName(className).newInstance();
				if (action == null)
					logger.info("Failed loading class!");
				else {
					logger.info("Calling init");
					// action.init( this, new StdoutLogger(Config.debug,
					// Config.debugMsgLen) );
					action.init(this, getServletConfig());
					actionCache.put(name, action);
				}
			} catch (Exception e) {
				throw new ServletException(e);
			}
		} else
			logger.info("Class already loaded: " + className);

		return action;
	}

	/**
	 * Return the class name for a given object
	 * 
	 * @param o The object
	 * @return The class name, e.g. "ActionServlet"
	 */
	protected final static String getClassName(Object o) {

		String name = null;
		if (o != null) {
			String fullName = o.getClass().getName();
			int index = fullName.lastIndexOf(".");
			if (index < 0)
				name = fullName;
			else
				name = fullName.substring(index + 1);
		}
		return name;
	}

	/**
	 * Return the package name for a given object
	 * 
	 * @param o The object
	 * @return The package name, e.g. "java.lang"
	 */
	protected final static String getPackageName(Object o) {

		String name = null;
		if (o != null) {
			String fullName = o.getClass().getName();
			int index = fullName.lastIndexOf(".");
			if (index < 0)
				name = fullName;
			else
				name = fullName.substring(0, index + 1);
		}
		return name;
	}

	// Parameterized message support

	/**
	 * A message with no parameters
	 * 
	 * @see Action#msg
	 */
	public String msg(String key) {

		Object[] vals = {};
		return msg(key, vals);
	}

	/**
	 * A message with 1 parameter
	 * 
	 * @see Action#msg
	 */
	public String msg(String key, Object val1) {

		Object[] vals = { val1 };
		return msg(key, vals);
	}

	/**
	 * A message with 2 parameters
	 * 
	 * @see Action#msg
	 */
	public String msg(String key, Object val1, Object val2) {

		Object[] vals = { val1, val2 };
		return msg(key, vals);
	}

	/**
	 * A message with N parameters
	 * 
	 * @see Action#msg
	 */
	public String msg(String key, Object[] vals) {
		return MessageFormat.format(getResourceString(key), vals);
	}

	/**
	 * Fetch the specified message from resource
	 * 
	 * @param key The resource items unique key
	 */
	protected String getResourceString(String key) {
		
		ResourceBundle bundle = getBundle();
		if (bundle == null)
			return "Resource bundle problem, unable to lookup message for key: "
					+ key;
		else
			return bundle.getString(key);
	}

	/**
	 * Initialize the bundle resource. We could have multiple ActionServlet
	 * instances, one per locale. So we'll avoid static initialization.
	 * 
	 * @param locale The locale to initialize for
	 */
	private ResourceBundle getBundle() {
		// For now, treat missing resource as a non-fatal error.
		try {
			ResourceBundle bundle = ResourceBundle.getBundle(getBundleName());
			return bundle;
		} catch (Exception e) {
			logger.error("Unable to load " + getBundleName()
					+ ".properties");
		}
		return null;
	}

	/**
	 * Implement this in your ActionServlet, returning your own bundle name.
	 * Example name: "com.csc.fsg.life.webapp.lib.action.Message"
	 */
	protected abstract String getBundleName();

	/**
	 * Show the parameters on system log
	 * 
	 * @param request The request
	 */
	protected static void dumpParams(HttpServletRequest request, Log logger) {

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
	protected static String cat(String[] values) {

		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < values.length; i++) {
			if (i > 0)
				sb.append(",");
			sb.append(values[i]);
		}
		return sb.toString();
	}
}
