package com.csc.fsg.life.xg.servlet.mapper;

import java.io.BufferedReader;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;

public class OpenMapServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 1983296407266337310L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) {
	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {
		
		try {

			// Check if the session is valild or not.
			SessionData sd = XGActionServlet.getSessionData(req);
			List list = (List) getObjectFromClient(req, true);
			String mapName = (String) list.get(0);
			UserData userData = sd.getUserData();
			String uname = userData.getUsername();
			String envKey = userData.getEnvironment();

			if (log.isDebugEnabled()) {
				log.debug("environment:  " + envKey);
			}
			if (mapName != null) {
				if (log.isDebugEnabled()) {
					log.debug("HashCode: " + this.hashCode());
				}
				List sendList = null;

				if (list.size() > 1) {
					sendList = new OpenMapHelper(envKey).sendMapXMLOnly(mapName, uname, false);
				} else {
					synchronized (this) {
						log.debug("Inside the synchronized code");
						sendList = new OpenMapHelper(envKey).openMap(mapName, userData, false);
					}
					log.debug("Outside the synchronized code");
				}
				sendList.add(uname);
				sendObjectToClient(res, sendList, true);
			} else {
				res.getWriter().println("Map Name Not Sent");
				return;
			}
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}
}
