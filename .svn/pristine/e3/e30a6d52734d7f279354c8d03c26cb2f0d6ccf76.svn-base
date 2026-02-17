package com.csc.fsg.life.pw.web.controller;

import java.io.*;
import java.util.*;
import java.util.zip.*;

import javax.servlet.*;
import javax.servlet.http.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.io.InfoException;

/* Modifications: T0091, ENH959, ENH961, WMABASEIXI-2730 */
// ENH959 - use Utils.getStackTrace, send stack trace as HTML
// ENH961 - throw and catch InfoException
// WMABASEIXI-2730 - treat "Session not found..." errors as session expired

public abstract class BaseHttpServlet extends HttpServlet {

	public static final String CUSTOM_ERROR_HEADER = "Custom-Error";

	public static final String SESSION_EXPIRED_ERROR_HEADER = "SessionExpired-Error";

	public static final int SCOPE_REQUEST = 0;

	public static final int SCOPE_SESSION = 1;

	public static final int SCOPE_APPLICATION = 2;

	protected int hits;

	private static ArrayList<String> ipTracker = new ArrayList<String>();

	protected static Log log = null;

	public abstract void handleRequest(BufferedReader br,
	        HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException, Exception;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void destroy() {
		super.destroy();
	}

	public String getServletInfo() {
		return "BaseHttpServlet-WMA-PW";
	}

	public int getHitCount() {
		return hits;
	}

	public void doGet(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

		long start = System.currentTimeMillis();
		HttpSession session = req.getSession(false);

		BufferedReader br = null;

		try {
			hits++;

			if (log.isDebugEnabled())
				dumpInfo(req, session);

			String remoteAddr = req.getRemoteAddr();
			if (!ipTracker.contains(remoteAddr))
				ipTracker.add(remoteAddr);

			if (requestIsUrlEncodedForm(req)) {
				handleRequest(null, req, res);
			} else {
				br = getReader(req, res);
				handleRequest(br, req, res);
			}
		} catch ( InfoException e ) {
			if ( e.getMessage().startsWith("Session not found") ) {
				res.setHeader(SESSION_EXPIRED_ERROR_HEADER, e.getMessage());
				res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
			} else {
				sendInfoError(e, res);
			}
		} catch ( WrapperException e ) {
			Throwable cause = e.getCause();
			if ( cause instanceof InfoException ) {
				if ( e.getMessage().startsWith("Session not found") ) {
					res.setHeader(SESSION_EXPIRED_ERROR_HEADER, e.getMessage());
					res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
				} else {
					sendInfoError(e, res);
				}
			} else {
				sendStackTraceError(cause, res);
			}
		} catch (Throwable e) {
			if ((session == null) && (req.getRequestedSessionId() != null)) {
				// log.error(e.getMessage(), new Throwable(e.getMessage()));
				res.setHeader(SESSION_EXPIRED_ERROR_HEADER, e.getMessage());
				res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e
				        .getMessage());
			} else {
				sendStackTraceError(e, res);
			}
		} finally {
			if (br != null) {
				br.close();
			}

			log.debug((System.currentTimeMillis() - start) + " msec");
		}
	}
	
	private void sendInfoError(Throwable t, HttpServletResponse res) throws IOException {
		String message = t.getMessage();
		if (message == null || message.trim().equals("null"))
			message = "A Runtime exception occurred while processing the request. Please check the logs.";
		message = message.replaceAll("<HTML>", "");
		message = message.replaceAll("</HTML>", "");
		message = message.replaceAll("\\n", "<br>");
		String fullMsg = "<HTML>" + message + "</HTML>";
		res.setHeader(CUSTOM_ERROR_HEADER, fullMsg);
		res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, fullMsg);
	}
		
	private void sendStackTraceError(Throwable t, HttpServletResponse res) throws IOException {
		log.error(t.getMessage(), t);
		String stackTrace = Utils.getStackTrace(t);
		stackTrace = stackTrace.replaceAll("\\r", "");
		stackTrace = stackTrace.replaceAll("\\n", "<br>");
		String message = t.getMessage();
		if (message == null || message.trim().equals("null"))
			message = "A Runtime exception occurred while processing the request.";
		message = message.replaceAll("<HTML>", "");
		message = message.replaceAll("</HTML>", "");
		message = message.replaceAll("\\n", "<br>");
		String fullMsg = "<HTML>" + message + "<br>" + stackTrace + "</HTML>";
		res.setHeader(CUSTOM_ERROR_HEADER, fullMsg);
		res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, fullMsg);
	}

	private void dumpInfo(HttpServletRequest req, HttpSession session)
	         {
		log.debug("Number of hits " + getHitCount());
		dumpRequestHeaders(req);
		dumpRequestParameters(req);
		dumpSession(session);
		dumpClientInfo(req);
		dumpRequestCGIVariables(req);
	}

	protected Object getAttribute(String key, int scope, HttpServletRequest req)
	        throws Exception {

		Object obj = null;
		HttpSession session;

		switch (scope) {

			case SCOPE_REQUEST:
				obj = req.getAttribute(key);
				break;
			case SCOPE_SESSION:
				session = req.getSession(false);
				if (session != null) {
					obj = session.getAttribute(key);
				} else {
					throw new InfoException(
					        "Session not found to get the attribute " + key);
				}

				break;
			case SCOPE_APPLICATION:
				obj = getServletContext().getAttribute(key);
				break;
		}

		return obj;
	}

	protected void setAttribute(String key, Object obj, int scope,
	        HttpServletRequest req) throws Exception {

		HttpSession session;

		switch (scope) {

			case SCOPE_REQUEST:
				req.setAttribute(key, obj);
				break;
			case SCOPE_SESSION:
				session = req.getSession(false);

				if (session != null) {
					session.setAttribute(key, obj);
				} else {
					throw new InfoException(
					        "Session not found to set the attribute " + key);
				}
				break;
			case SCOPE_APPLICATION:
				getServletContext().setAttribute(key, obj);
				break;
		}
	}

	protected void removeAttribute(String key, int scope, HttpServletRequest req)
	        throws Exception {

		HttpSession session;

		switch (scope) {

			case SCOPE_REQUEST:
				req.removeAttribute(key);
				break;
			case SCOPE_SESSION:
				session = req.getSession(false);
				if (session != null) {
					session.removeAttribute(key);
				} else {
					throw new InfoException(
					        "Session not found to remove the attribute " + key);
				}
				break;
			case SCOPE_APPLICATION:
				getServletContext().removeAttribute(key);
				break;
		}
	}

	protected void redirectBrowser(HttpServletResponse res, String url)
	        throws IOException {
		log.debug("redirectBrowser to " + url);
		res.sendRedirect(res.encodeRedirectURL(url));
	}

	protected void includeOutputFromUrl(HttpServletRequest req,
	        HttpServletResponse res, String url) throws IOException,
	        ServletException, Exception {
		RequestDispatcher disp = getServletContext().getRequestDispatcher(url);
		disp.include(req, res);
	}

	protected void redirectServer(HttpServletRequest req,
	        HttpServletResponse res, String url) throws IOException,
	        ServletException, Exception {
		RequestDispatcher disp = getServletContext().getRequestDispatcher(url);
		disp.forward(req, res);
	}

	protected BufferedReader getReader(HttpServletRequest req,
	        HttpServletResponse res) throws IOException {

		BufferedReader br = null;

		// DO NOT READ READER IF ITS A MULTIPART REQUEST
		if (isMultiPartFormData(req))
			return br;

		if (requestIsCompressed(req)) {
			GZIPInputStream gis = new GZIPInputStream(req.getInputStream(),
			        32768);
			InputStreamReader isr = new InputStreamReader(gis);
			br = new BufferedReader(isr, 32768);
		} else {
			br = req.getReader();
		}

		return br;
	}

	protected PrintWriter getPrintWriter(HttpServletRequest req,
	        HttpServletResponse res) throws IOException {

		PrintWriter out = null;

		if (clientSupportsCompression(req)) {
			OutputStream os = res.getOutputStream();
			out = new PrintWriter(new GZIPOutputStream(os), false);
			res.setHeader("Content-Encoding", "x-gzip");
		} else {
			out = res.getWriter();
		}

		return out;
	}

	protected boolean clientSupportsCompression(HttpServletRequest req) {

		boolean fOk = false;
		String encodings = req.getHeader("Accept-Encoding");
		if ((encodings != null) && (encodings.indexOf("gzip") != -1)) {
			fOk = true;
		}
		return fOk;
	}

	protected boolean requestIsCompressed(HttpServletRequest req) {
		boolean fOk = false;
		String encodings = req.getHeader("Content-Encoding");
		if ((encodings != null) && (encodings.indexOf("gzip") != -1)) {
			fOk = true;
		}

		log.debug("request gZipped? " + fOk);
		return fOk;
	}

	protected boolean requestIsUrlEncodedForm(HttpServletRequest req) {
		boolean fOk = false;
		String type = req.getHeader("Content-type");
		if ((type != null)
		        && (type.indexOf("application/x-www-form-urlencoded") != -1)) {
			fOk = true;
		}
		return fOk;
	}

	protected boolean getRequestParam(HttpServletRequest req, String name,
	        boolean defaultValue) {
		boolean f = defaultValue;
		String s = getRequestParam(req, name);
		if (s != null) {
			if (s.equalsIgnoreCase("on")) {
				f = true;
			}
		}
		return f;
	}

	protected int getRequestParam(HttpServletRequest req, String name,
	        int defaultValue) throws NumberFormatException {

		int i = defaultValue;
		String s = getRequestParam(req, name);

		if (s != null) {
			i = Integer.parseInt(s);
		}

		return i;
	}

	protected String getRequestParam(HttpServletRequest req, String name,
	        String defaultValue) {

		String s = getRequestParam(req, name);
		if (s == null) {
			s = defaultValue;
		}
		return s;
	}

	protected String getRequestParam(HttpServletRequest req, String name) {

		String s = req.getParameter(name);
		if ((s != null) && (s.length() == 0)) {
			s = null;
		}
		return s;
	}

	protected String[] getRequestParams(HttpServletRequest req, String name) {

		String[] s = req.getParameterValues(name);
		if ((s != null) && (s.length == 0)) {
			s = null;
		}
		return s;
	}

	protected String getRequiredRequestParam(HttpServletRequest req, String name)
	        throws ServletException {

		String s = getRequestParam(req, name);
		if (s == null) {
			throw new ServletException("required request parameter " + name
			        + " is missing");
		}

		return s;
	}

	protected String getServletParam(String name, String defaultValue) {
		String s = getInitParameter(name);
		if (s == null) {
			s = defaultValue;
		}
		return s;
	}

	protected int getServletParam(String name, int defaultValue) {

		int i = defaultValue;
		String s = getInitParameter(name);
		if (s != null) {
			i = Integer.parseInt(s);
		}
		return i;
	}

	protected boolean getServletParam(String name, boolean defaultValue) {

		boolean f = defaultValue;
		String s = getInitParameter(name);
		if (s != null) {
			if (s.equalsIgnoreCase("true")) {
				f = true;
			} else if (s.equalsIgnoreCase("false")) {
				f = false;
			}
		}

		return f;
	}

	protected String getRequiredServletParam(String name)
	        throws ServletException {

		String s = null;
		if ((s = getServletParam(name, null)) == null) {
			throw new ServletException("required servlet parameter " + name
			        + " is missing");
		}

		return s;
	}

	protected void dumpRequestHeaders(HttpServletRequest req) {
		Enumeration enum1 = req.getHeaderNames();
		log.debug("request headers");
		while (enum1.hasMoreElements()) {
			String name = (String) enum1.nextElement();
			String value = req.getHeader(name);
			log.debug(name + ": " + value);
		}
	}

	protected void dumpRequestParameters(HttpServletRequest req)
	         {

		StringBuffer sb = new StringBuffer(1024);
		Enumeration enum1 = req.getParameterNames();
		while (enum1.hasMoreElements()) {
			String name = (String) enum1.nextElement();
			String values[] = getRequestParams(req, name);
			sb.append(name + "[" + values.length + "]: ");

			for (String value : values) {
				sb.append(value + " ");
			}

			sb.setLength(sb.length() - 1);
			sb.append("\n");
		}

		if (sb.length() != 0) {
			log.debug("request parameters:\n\n" + sb.toString());
		} else {
			log.debug("request parameters: none");
		}
	}

	protected void dumpSession(HttpSession session) {

		if (session != null) {
			StringBuffer sb = new StringBuffer(512);
			Enumeration enum1 = session.getAttributeNames();

			sb.append("\n\nMaxInactiveInterval: "
			        + session.getMaxInactiveInterval() + "\n");
			while (enum1.hasMoreElements()) {
				String name = (String) enum1.nextElement();
				sb.append("attribute: " + name + "\n");
			}

			log.debug("session info: " + sb.toString());
		} else {
			log.debug("session info: " + "null session");
		}
	}

	protected void dumpClientInfo(HttpServletRequest req) {
		StringBuffer sb = new StringBuffer(256);
		sb.append("\n\nRemoteAddr: " + req.getRemoteAddr() + "\n");
		sb.append("RemoteHost: " + req.getRemoteHost() + "\n");
		sb.append("RemoteUser: " + req.getRemoteUser() + "\n");
		log.debug("client info: " + sb.toString());
	}

	protected void dumpRequestCGIVariables(HttpServletRequest req) {

		StringBuffer sb = new StringBuffer(1024);
		String[][] vars = { { "AUTH_TYPE", req.getAuthType() },
		        { "DOCUMENT_ROOT", getServletContext().getRealPath("/") },
		        { "PATH_INFO", req.getPathInfo() },
		        { "PATH_TRANSLATED", req.getPathTranslated() },
		        { "SCRIPT_NAME", req.getServletPath() } };

		sb.append("\n\n");

		for (String[] var : vars) {
			String name = var[0];
			String value = var[1];

			sb.append(name + ": " + value + "\n");
		}

		log.debug("CGI variables: " + sb.toString());
	}

	protected boolean isMultiPartFormData(HttpServletRequest req) {
		boolean fRC = false;
		String sContentType = req.getContentType();
		if (sContentType != null) {
			fRC = sContentType.toLowerCase().startsWith("multipart/form-data");
		}
		return fRC;
	}
}
