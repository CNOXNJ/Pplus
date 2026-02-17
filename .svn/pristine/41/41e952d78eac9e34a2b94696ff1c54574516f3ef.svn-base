package com.csc.fsg.life.xg.servlet.mapper;

import java.io.*;
import java.util.*;

import javax.servlet.http.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.*;
import com.csc.fsg.life.xg.servlet.*;
import com.csc.fsg.life.xg.utils.*;

public class DragNDropBase extends XGBaseHttpServlet {

	private static final long serialVersionUID = -6960894998650649408L;

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) {
	}

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws IOException {

		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			String envKey = sessionData.getUserData().getEnvironment();

			String toDo = req.getParameter("TODO");
			String treeType = req.getParameter("TREETYPE");
			String system = req.getParameter("SYSTEMNAME");

			TreeModels treeModels = new TreeModels(treeType, envKey);

			if (toDo.equals("GETROOTS")) {
				String fileName = req.getParameter("FILENAME");
				if (fileName != null) {
					List<String> list = treeModels.getRootList(fileName, system);
					StringBuffer sb = Converter.list2StrBuffer(list, Constants.TAB);
					res.getWriter().println(sb.toString());
				} else {
					res.getWriter().println("File Name Not Found");
				}
			} else if (toDo.equals("GETLIST")) {
				List list = treeModels.getNames(system);
				StringBuffer sb = Converter.list2StrBuffer(list, Constants.TAB);
				res.getWriter().println(sb.toString());
			}
		} catch (Exception e) {
			sendErrorToClient(res, e);
		}
	}
}
