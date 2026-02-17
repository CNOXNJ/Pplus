package com.csc.fsg.life.pw.web.controller;

import java.io.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.utils.*;

/* Modifications: ENH959 */
// ENH959 - use Utils.getStackTrace

/**
 * @version 1.0
 * @author R.Scranton
 */
public class LogServlet extends HttpServlet {

	ServletConfig servletConfig;

	public void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		doPost(req, resp);
	}

	/**
	 * TODO: Move to another servlet
	 */
	protected boolean processCmd(HttpServletRequest req,
			HttpServletResponse resp) throws IOException, ServletException {
		String cmd = req.getParameter("cmd");

		if (cmd == null) {
			return false;
		}

		else if (cmd.equalsIgnoreCase("sql")) {
			sql("/jsp/perf_mon.jsp", req, resp);
			return true;
		}

		else if (cmd.equalsIgnoreCase("conn")) {
			String details = null;
			try{
				details = DBConnMgr.getInstance().getConnDetails().toString();
			}catch (Exception e) {
				details = Utils.getStackTrace(e);
			}
			resp.setContentType("text/html");
			PrintWriter out = resp.getWriter();
			out.println("<html>");
			out.println("<head>");
			out.println("</head>");
			out.println("<body>");
			out.println("<pre>");
			out.println("<h2><C>WMA-Product Wizard-Connections Log</C></h2>");
			out	.println("<h2>" + new Date(System.currentTimeMillis())+ "</h2>");
			out.println(details);
			out.println("</pre>");
			out.println("</body>");
			out.println("</html>");
			return true;
		}else if (cmd.equalsIgnoreCase("clear")) {
			String details = "Cleared the cache";
			try{
				DBConnMgr.getInstance().clearConnMap();
			}catch (Exception e) {
				details = Utils.getStackTrace(e);
			}
			resp.setContentType("text/html");
			PrintWriter out = resp.getWriter();
			out.println("<html>");
			out.println("<head>");
			out.println("</head>");
			out.println("<body>");
			out.println("<pre>");
			out.println("<h2><C>WMA-Product Wizard-Connections Log</C></h2>");
			out	.println("<h2>" + new Date(System.currentTimeMillis())+ "</h2>");
			out.println(details);
			out.println("</pre>");
			out.println("</body>");
			out.println("</html>");
			return true;
		}

		else
			return false;
	}

	/**
	 * DEPRECATED. SqlPW is no longer used to set the logging level
	 */
	protected boolean processTrace(HttpServletRequest req,
			HttpServletResponse resp) throws IOException, ServletException {
		/*
		 * String trace = req.getParameter("trace");
		 * 
		 * if (trace == null) { return false; } else { int traceNow =
		 * SqlPW.setTrace(trace); reply(req, resp, "Trace level is now " +
		 * traceNow); return true; }
		 */
		reply(req, resp,
				"DEPRECATED.  SqlPW is no longer used to set the logging level.");
		return true;
	}

	public void reply(HttpServletRequest req, HttpServletResponse resp,
			String msg) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		try {

			out.println("<html>");
			out.println("<head>");
			out.println("</head>");
			out.println("<body>");
			out.println(msg);
			out.println("</pre>");
			out.println("</body>");
			out.println("</html>");
		} catch (Exception e) {
			throw new ServletException(e);
		}

	}

	public void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		boolean reqFound = processCmd(req, resp);

		if (!reqFound)
			reqFound = processTrace(req, resp);

		if (!reqFound) {

			String path = req.getParameter("path");
			if (path == null)
				throw new ServletException(
						"Please specify a path, e.g. .../test/Log?path=/tmp/log.txt");

			resp.setContentType("text/html");
			PrintWriter out = resp.getWriter();

			try {

				out.println("<html>");
				out.println("<head>");
				out.println("</head>");
				out.println("<body>");
				out.println("<pre>");
				dumpFile(path, req.getParameter("skip"), req
						.getParameter("last"), out);
				out.println("</pre>");
				out.println("</body>");
				out.println("</html>");
			} catch (FileNotFoundException fe) {
				out.println("File not found: "
						+ new File(path).getAbsolutePath());
			} catch (Exception e) {
				throw new ServletException(e);
			}
		}

	}

	protected void dumpFile(String path, String skip, String last,
			PrintWriter out) throws Exception {
		int nskip = 0;
		if (skip != null) {
			nskip = Integer.parseInt(skip);
		} else if (last != null) {
			int nlast = Integer.parseInt(last);
			nskip = calcSkip(path, nlast);
		}

		BufferedReader in = null;
		try {
			in = new BufferedReader(new FileReader(path));
			String s;
			int linenum = 0;
			while ((s = in.readLine()) != null) {
				if (linenum++ > nskip)
					out.println(s.replace('<', '[').replace('>', ']'));
			}
			out.println("LogServlet: lines " + (nskip + 1) + "-" + linenum);
		} finally {
			try {
				in.close();
			} catch (Exception e) { //IGNORE
			}
		}
	}

	protected int calcSkip(String path, int nlast) throws Exception {

		BufferedReader in = null;
		try {
			in = new BufferedReader(new FileReader(path));
			int linenum = 0;
			while (in.readLine() != null) {
				linenum++;
			}
			return Math.max(0, linenum - nlast);
		} finally {
			try {
				in.close();
			} catch (Exception e) {
			}
		}
	}

	/**
	 * Redirect or forward to a new page.
	 * 
	 * @param fwd
	 *            Defines the page location and whether to redirect or forward
	 * @see ActionForward
	 */
	protected void sql(String path, HttpServletRequest req,
			HttpServletResponse resp) throws IOException, ServletException {
		String mode = req.getParameter("mode");
		if (mode != null && mode.equals("reset"))
			SqlPWMonitor.inst().reset();
		forward(path, req, resp);
	}

	/**
	 * Redirect or forward to a new page.
	 * 
	 * @param fwd
	 *            Defines the page location and whether to redirect or forward
	 * @see ActionForward
	 */
	protected void forward(String path, HttpServletRequest req,
			HttpServletResponse resp) throws IOException, ServletException {
		if (path != null) {
			RequestDispatcher dispatcher = servletConfig.getServletContext()
					.getRequestDispatcher(path);
			if (dispatcher != null)
				dispatcher.forward(req, resp);
		}
	}

	/**
	 * Called by container during servlet initialization.
	 */
	public void init(ServletConfig config) throws ServletException {
		//super(config);
		servletConfig = config;
	}
}

