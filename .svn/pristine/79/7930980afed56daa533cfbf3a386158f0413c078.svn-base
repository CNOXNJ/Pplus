package com.csc.fsg.life.xg.servlet.mapper;

import java.io.*;
import java.util.*;

import javax.servlet.http.*;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;

public class MapAuthenticationServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = -119474231909480010L;

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) {
	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {

			SessionData sd = XGActionServlet.getSessionData(req);
			String uname = sd.getUserData().getUsername();
			// multienvironment
			String envKey = sd.getUserData().getEnvironment();

			List<String> list = (List<String>) getObjectFromClient(req, false);
			if (list != null) {
				String purpose = list.get(0);
				if (purpose.endsWith("MAP-UNLOCK")) {

					String mapName = list.get(1);
					MapLocker mapLocker = MapLocker.getInstance();
					mapLocker.releaseLock(envKey + mapName);
					sendObjectToClient(res, Integer.valueOf(1), false);

				} else if (purpose.endsWith("MAP-LOCK-CHECK")) {

					String mapName = list.get(1);
					MapLocker mapLocker = MapLocker.getInstance();
					String lock_user = mapLocker.getLock(envKey + mapName);

					if (lock_user != null) {
						if (lock_user.equalsIgnoreCase(uname)) {
							lock_user = null;
						}
					}
					sendObjectToClient(res, lock_user, false);
				}
			}
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}
}
