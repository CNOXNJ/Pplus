package com.csc.fsg.life.xg.servlet.mapper;

import java.io.*;
import java.util.*;

import javax.servlet.http.*;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;

public class TreeModelServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 2525851545340501430L;

	public void processTSVRequest(
			BufferedReader br, 
			HttpServletRequest req,
			HttpServletResponse res) 
			throws Exception {
	}

	public void processFormRequest(
			HttpServletRequest req,
			HttpServletResponse res) 
			throws Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {

			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			Object obj = getObjectFromClient(req, false);

			if (obj != null) {
				List list = (List) obj;

				Object source = list.get(0);
				String treeType = (String) list.get(1);

				String envKey = sessionData.getUserData().getEnvironment();
				TreeModels treeModels = new TreeModels(treeType, envKey);
				Object dtm = treeModels.getModel(source);
				sendObjectToClient(res, dtm, false);
			} else {
				sendObjectToClient(res, "No Parameters", false);
			}
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}
}
