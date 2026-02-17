package com.csc.fsg.life.xg.servlet;

import java.io.*;
import java.util.*;
import java.util.zip.*;

import javax.servlet.*;
import javax.servlet.http.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.serverutils.FileUtil;

public abstract class XGBaseHttpServlet extends HttpServlet {

	private static final long serialVersionUID = 322056244064813708L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	public static final String CUSTOM_ERROR_HEADER = "Custom-Error";
	public static final int SCOPE_REQUEST = 0;
	public static final int SCOPE_SESSION = 1;
	public static final int SCOPE_APPLICATION = 2;

	protected int hits;
	protected String name;

	public abstract void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws ServletException, IOException,
			Exception;

	public abstract void processTSVRequest(BufferedReader br,
			HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException, Exception;

	public void init(ServletConfig config) throws ServletException {

		super.init(config);

		try {
			int i = getClass().getName().lastIndexOf('.');

			name = getClass().getName().substring(i + 1);

			WebApplicationContext wac = WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext());
			EnvironmentFactory.setAppContext(wac);
			EnvironmentFactory.setApplicationConfig((ApplicationConfig) wac.getBean("xmlgConfig"));

			String serverDet = getServletConfig().getServletContext().getServerInfo().trim().substring(0, 8).toUpperCase();
			String serverDocRoot = null;

			if (serverDet != null && serverDet.equals("WEBLOGIC")) {
				java.net.URL serverDocRooturl = getServletConfig().getServletContext().getResource("/");
				serverDocRoot = new File(serverDocRooturl.getPath()).getAbsolutePath()
						+ File.separator;
			} else {
				serverDocRoot = getServletContext().getRealPath("/");
			}
			EnvironmentInitializer.setServerDocRoot(serverDocRoot);
			EnvironmentInitializer.setServerName(serverDet);
			EnvironmentInitializer.init(null);

		} catch (Exception e) {
			log.error(e);
		}
	}

	public void destroy() {
		super.destroy();
	}

	public String getServletInfo() {
		return name;
	}

	public int getHitCount() {
		return hits;
	}

	public void doGet(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		long start = System.currentTimeMillis();
		HttpSession session = req.getSession(false);
		BufferedReader br = null;

		try {
			hits++;

			if (requestIsUrlEncodedForm(req)) {
				processFormRequest(req, res);
			} else {
				br = getReader(req, res);
				processTSVRequest(br, req, res);
			}
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		} finally {
			try {
				FileUtil.safeClose(br);
			} catch (IOException e) {
				log.error("Unable to close the stream", e);
			}
		}
	}

	protected Object getAttribute(String key, int scope, HttpServletRequest req) {
		// throws AssertionException {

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
			}
			break;
		case SCOPE_APPLICATION:
			obj = getServletContext().getAttribute(key);
			break;
		}

		return obj;
	}

	protected void setAttribute(String key, Object obj, int scope,
			HttpServletRequest req) {
		// throws AssertionException {

		HttpSession session;

		switch (scope) {

		case SCOPE_REQUEST:
			req.setAttribute(key, obj);
			break;
		case SCOPE_SESSION:
			session = req.getSession(false);

			if (session != null) {
				session.setAttribute(key, obj);
			}
			break;
		case SCOPE_APPLICATION:
			getServletContext().setAttribute(key, obj);
			break;
		}
	}

	protected void removeAttribute(String key, int scope, HttpServletRequest req) {

		HttpSession session;

		switch (scope) {

		case SCOPE_REQUEST:
			req.removeAttribute(key);
			break;
		case SCOPE_APPLICATION:
			session = req.getSession(false);
			if (session != null) {
				session.removeAttribute(key);
			}
			break;
		case SCOPE_SESSION:
			getServletContext().removeAttribute(key);
			break;
		}
	}

	protected void redirectBrowser(HttpServletResponse res, String url)
			throws IOException {

		res.sendRedirect(res.encodeRedirectURL(url));
	}

	protected void includeOutputFromUrl(HttpServletRequest req,
			HttpServletResponse res, String url) throws IOException,
			ServletException {

		RequestDispatcher disp = getServletContext().getRequestDispatcher(url);
		disp.include(req, res);
	}

	protected void redirectServer(HttpServletRequest req,
			HttpServletResponse res, String url) throws IOException,
			ServletException {

		RequestDispatcher disp = getServletContext().getRequestDispatcher(url);

		disp.forward(req, res);
	}

	protected BufferedReader getReader(HttpServletRequest req,
			HttpServletResponse res) throws IOException {

		BufferedReader br = null;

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

		Enumeration enumeration = req.getHeaderNames();
		while (enumeration.hasMoreElements()) {
			String name = (String) enumeration.nextElement();
			String value = req.getHeader(name);
		}
	}

	protected void dumpRequestParameters(HttpServletRequest req)
			throws IOException {

		StringBuffer sb = new StringBuffer(1024);

		Enumeration enumeration = req.getParameterNames();

		while (enumeration.hasMoreElements()) {
			String name = (String) enumeration.nextElement();
			String[] values = getRequestParams(req, name);

			sb.append(name + "[" + values.length + "]: ");

			for (int i = 0; i < values.length; i++) {
				sb.append(values[i] + " ");
			}

			sb.setLength(sb.length() - 1);
			sb.append("\n");
		}

	}

	protected void dumpSession(HttpSession session) {

		if (session != null) {
			StringBuffer sb = new StringBuffer(512);
			Enumeration enumeration = session.getAttributeNames();

			sb.append("\n\nMaxInactiveInterval: "
					+ session.getMaxInactiveInterval() + "\n");

			while (enumeration.hasMoreElements()) {
				String name = (String) enumeration.nextElement();

				sb.append("attribute: " + name + "\n");
			}

		}

	}

	/**
	 * Method dumpClientInfo
	 * @param req
	 */

	protected void dumpClientInfo(HttpServletRequest req) {

		StringBuffer sb = new StringBuffer(256);

		sb.append("\n\nRemoteAddr: " + req.getRemoteAddr() + "\n");
		sb.append("RemoteHost: " + req.getRemoteHost() + "\n");
		sb.append("RemoteUser: " + req.getRemoteUser() + "\n");
	}

	/**
	 * Method dumpRequestCGIVariables
	 * @param req
	 */

	protected void dumpRequestCGIVariables(HttpServletRequest req) {

		StringBuffer sb = new StringBuffer(1024);
		String[][] vars = { { "AUTH_TYPE", req.getAuthType() },
				{ "DOCUMENT_ROOT", getServletContext().getRealPath("/") },
				{ "PATH_INFO", req.getPathInfo() },
				{ "PATH_TRANSLATED", req.getPathTranslated() },
				{ "SCRIPT_NAME", req.getServletPath() } };

		sb.append("\n\n");

		for (int i = 0; i < vars.length; i++) {
			String name = vars[i][0];
			String value = vars[i][1];

			sb.append(name + ": " + value + "\n");
		}

	}

	public static Object getObjectFromClient(HttpServletRequest req,
			boolean gzip) throws Exception {
			
		ObjectInputStream in = null;
		Object obj;
		try {
			BufferedInputStream bis = new BufferedInputStream(
					req.getInputStream(), 72000);
			if (gzip) {
				in = new ObjectInputStream(new GZIPInputStream(bis));
			} else {
				in = new ObjectInputStream(bis);
			}
			obj = in.readObject();
		} finally {
			FileUtil.safeClose(in);
		}
		return obj;
	}

	private static byte[] convertObjectToByteArray(Object obj)
			throws IOException {
			
		ByteArrayOutputStream b = new ByteArrayOutputStream();
		ObjectOutputStream out = new ObjectOutputStream(b);
		out.writeObject(obj);
		return b.toByteArray();
	}

	public static void sendObjectToClient(HttpServletResponse res, Object obj,
			boolean gzip) throws IOException {
			
		// Converting the object to a byte array and passing just the array,
		// then converting the array
		// to the object works fine.

		byte[] b = convertObjectToByteArray(obj);

		ObjectOutputStream out = null;
		BufferedOutputStream bStream = new BufferedOutputStream(
				res.getOutputStream(), 72000);

		if (gzip) {
			out = new ObjectOutputStream(
					new GZIPOutputStream(bStream, b.length));
		} else {
			out = new ObjectOutputStream(bStream);
		}

		out.writeObject(b);
		out.reset();
		out.flush();
		FileUtil.safeClose(out);
	}

	protected final void sendErrorToClient(HttpServletResponse res, Throwable th) {
			
		log.error("",th);
		res.setHeader(CUSTOM_ERROR_HEADER, th.getMessage());
		try {
			res.sendError(500, th.getMessage());
		} catch (IOException e) {
			log.error("Unable to send the error to client", e);
		}
	}
}
