package com.csc.fsg.life.xg.servlet.mapper;

import java.io.*;
import java.sql.Timestamp;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.webapp.xg.common.*;
import com.csc.fsg.life.webapp.xg.lib.action.*;
import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.servlet.*;

public class SaveMapServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 1L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws ServletException, IOException,
			Exception {
	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) throws ServletException, IOException,
			Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {
			// Check if the session is valild or not.
			SessionData sd = XGActionServlet.getSessionData(req);
			UserData userData = sd.getUserData();
			String uname = userData.getUsername();
			String response = "";
			
			if (userData.hasUpdateAuth()) {
				Object clientReq = getObjectFromClient(req, false);
				if (clientReq instanceof XGMap) {
					XGMap map = (XGMap) clientReq;
					if(map.getUnlockMap() != null && !"".equals(map.getUnlockMap())){
						MapLocker mapLocK = MapLocker.getInstance();
						mapLocK.releaseLock(userData.getEnvironment() + map.getUnlockMap());
					}
					map.setLastChangeUser(uname);
					response = saveMap(map, userData.getEnvironment());
				} else {
					// map xml save
					ArrayList mapXML = (ArrayList) clientReq;
					String mapLabel = (String) mapXML.get(0);
					String mapXMLStr = (String) mapXML.get(1);
					response = saveMapXML(mapLabel, userData.getEnvironment(), mapXMLStr);
				}
			} else {
				response = "ERROR! " + uname + " is not authorized to save maps";
			}
			sendObjectToClient(res, response, false);
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}

	private String saveMapXML(String mapLabel, String envKey, String mapXMLStr) {
		String response = "This map has been successfully saved";

		try {
			long st = System.currentTimeMillis();

			String location = EnvironmentInitializer.getInstance(envKey).getMapsLocation();

			File mapFile = new File(location, mapLabel + ".xml");
			BufferedWriter fileWriter = new BufferedWriter(new FileWriter(
					mapFile));
			fileWriter.write(mapXMLStr, 0, mapXMLStr.length());
			fileWriter.close();
			log.info("Time taken to save " + (System.currentTimeMillis() - st)
					+ " msec");
		} catch (Throwable e) {
			log.error(e);
			return "ERROR! A system problem prevented this map from being saved. \n"
					+ e.getMessage();
		}
		return response;
	}

	private String saveMap(XGMap map, String envKey) {
		String response = "This map has been successfully saved";

		MapHelper helper = new MapHelper(envKey);
		try {
			long st = System.currentTimeMillis();

			String location = EnvironmentInitializer.getInstance(envKey).getMapsLocation();

			map.setLastChangeTime(new Timestamp(System.currentTimeMillis()));
			helper.saveMapOnly(map);
			map.saveAsXML(location);
			log.info("Time taken to save " + (System.currentTimeMillis() - st)
					+ " msec");
		} catch (Throwable e) {
			log.error(e);
			return "ERROR! A system problem prevented this map from being saved. \n"
					+ e.getMessage();
		}
		return response;
	}
}
