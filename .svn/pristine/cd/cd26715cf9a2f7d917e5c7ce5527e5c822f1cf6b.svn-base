package com.csc.fsg.life.xg.servlet.mapper;

import java.io.*;
import java.util.*;

import javax.servlet.http.*;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.serverutils.DataSourceUtil;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;

public class SelectionPanelServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 7554855772780191060L;

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws Exception {
	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) throws Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			String envKey = sessionData.getUserData().getEnvironment();
			List list = (List) getObjectFromClient(req, false);
			if (list != null) {
				String purpose = (String) list.get(0);
				if (purpose.endsWith("ALLMAPNAMES")) {
					Map<String, String> allMapNames = getAllMapNames(envKey);
					sendObjectToClient(res, allMapNames, false);
				} else {
					Map<String, List<DataSource>> dataSources = getDataSources(envKey);
					sendObjectToClient(res, dataSources, false);
				}
			}
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}

	/**
	 * getMapNames() gets a list of distinct Map names and put them in a HashMap
	 * for faster searching.
	 * 
	 * @param envKey
	 * @return HashMap
	 */
	private Map<String, String> getAllMapNames(String envKey) throws Exception {

		MapHelper helper = new MapHelper(envKey);
		return helper.getMapNames();
	}

	/**
	 * getDataSourcesByType returns a HashMap of lists,which contain the
	 * available DataSources for each source type (IE. JBO, Copybook, Schema)
	 * 
	 * @return HashMap
	 */
	private Map<String, List<DataSource>> getDataSources(String envKey) throws Exception {

		DataSourceUtil helper = DataSourceUtil.getInstance(envKey);
		return helper.getDataSourcesByType();
	}
}
