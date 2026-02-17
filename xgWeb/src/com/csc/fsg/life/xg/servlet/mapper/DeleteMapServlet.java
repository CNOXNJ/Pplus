package com.csc.fsg.life.xg.servlet.mapper;

import java.io.*;
import java.util.*;

import javax.servlet.http.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.*;
import com.csc.fsg.life.xg.servlet.*;

public class DeleteMapServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 3221755879265571378L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws Exception {

	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) throws Exception {

	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {
			// Check if the session is valild or not.
			SessionData sd = XGActionServlet.getSessionData(req);

			List list = (List) getObjectFromClient(req, false);
			List<String> mapNames = (List<String>) list.get(0);

			if (mapNames == null || mapNames.isEmpty()) {
				res.getWriter().println("Map Names have not been sent.");
			}

			String envKey = sd.getUserData().getEnvironment();
			List<Vector<String>> toSend = deleteMaps(mapNames, envKey);
			sendObjectToClient(res, toSend, false);
		} catch (Throwable ex) {
			sendErrorToClient(res, ex);
		}
	}

	private List<Vector<String>> deleteMaps(List<String> mapNames, String envKey) {

		List<Vector<String>> result = new ArrayList<Vector<String>>();
		try {
			// get unlocked maps, ignore locked maps
			List<String> unlockedMaps = new ArrayList<String>();
			MapLocker mapLocker = MapLocker.getInstance();
			for (int i = 0; i < mapNames.size(); i++) {
				String mapName = mapNames.get(i);
				String lock_user = mapLocker.getLock(envKey + mapName);
				if (lock_user == null) {
					unlockedMaps.add(mapName);
				} else {
					Vector<String> row = new Vector<String>();
					row.add(mapName + " is locked, could NOT be deleted.");
					result.add(row);
				}
			}

			deleteUnlockedMaps(envKey, result, unlockedMaps);
		} catch (Exception ex) {
			log.error("Map deletion failed", ex);
			Vector<String> row = new Vector<String>();
			row.add("Map deletion failed: " + ex.getMessage());
			result.add(row);
		}
		return result;
	}

	/**
	 * @param envKey
	 * @param resultBuffer
	 * @param unlockedMaps
	 * @throws Exception
	 * @throws XGException
	 */
	private void deleteUnlockedMaps(String envKey, List<Vector<String>> resultBuffer,
			List<String> unlockedMaps) throws Exception, XGException {

		MapsUtil utilInstance = MapsUtil.getInstance(envKey);
		Document mapsDoc = utilInstance.getMapsDoc();
		NodeList mapNodes = utilInstance.getMapNodes(mapsDoc);
		List<Element> mapNodesToDelete = new ArrayList<Element>();
		for (int i = 0; i < mapNodes.getLength(); i++) {
			Element mapNode = (Element) mapNodes.item(i);
			String mapLabel = mapNode.getAttribute("name");
			if (unlockedMaps.contains(mapLabel)) {
				if(log.isDebugEnabled()) {
					log.debug("Deleting map :" + mapLabel);
				}
				mapNodesToDelete.add(mapNode);
			}
		}
		Element mapRoot = mapsDoc.getDocumentElement();
		for (Element element : mapNodesToDelete) {
			mapRoot.removeChild(element);
		}
		utilInstance.updateMapsFile(mapsDoc);

		String mapsDir = EnvironmentInitializer.getInstance(envKey).getMapsLocation();
		// move the delete map to backup folder
		String mapBkpLocation = mapsDir + "/backup/";
		File bkpFolder = new File(mapBkpLocation);
		if (!bkpFolder.exists()) {
			bkpFolder.mkdirs();
		}

		for (int i = 0; i < unlockedMaps.size(); i++) {

			String mapName = unlockedMaps.get(i);
			Vector<String> row = new Vector<String>();
			row.add(mapName + " deleted successfully.");
			resultBuffer.add(row);

			// delete map from xmlg work location.
			File mapFile = new File(mapsDir, mapName + ".xml");
			if (mapFile.exists()) {
				// move the delete map to backup folder
				FileUtil.copy(mapFile, mapBkpLocation + mapName + ".xml");
				mapFile.delete();
			}
		}
	}
}
