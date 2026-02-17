package com.csc.fsg.life.xg.servlet.mapper;

import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.serverutils.MapsUtil;

public class MapHelper {

	private String envKey;

	public MapHelper(String envKey) {

		super();
		this.envKey = envKey;
	}

	/**
	 * getMapNames() gets a list of distinct Map names and put them in a HashMap
	 * for faster searching.
	 * 
	 * @return HashMap
	 */
	public Map<String, String> getMapNames() throws Exception {

		List<String> mapLabels = MapsUtil.getInstance(envKey).getMapLabels();
		Map<String, String> distinctMapNames = new HashMap<String, String>();

		for (String mapLabel : mapLabels) {
			distinctMapNames.put(mapLabel, "");
		}
		return distinctMapNames;
	}

	public boolean saveMapOnly(XGMap map) throws Exception {

		// checkDuplicate
		String mapToUpdate = map.getLabel();
		MapsUtil utilInstance = MapsUtil.getInstance(envKey);
		Document mapsDoc = utilInstance.getMapsDoc();
		NodeList mapNodes = utilInstance.getMapNodes(mapsDoc);
		Element existingMapNode = null;
		for (int i = 0, len = mapNodes.getLength(); i < len; i++) {
			existingMapNode = (Element) mapNodes.item(i);
			String mapLabel = existingMapNode.getAttribute("name");
			if (mapLabel.equals(mapToUpdate)) {
				// found existing
				break;
			}
			existingMapNode = null;
		}
		Element mapElem = null;
		if (existingMapNode != null) {
			mapElem = existingMapNode;
		} else {
			Element mapRoot = mapsDoc.getDocumentElement();
			mapElem = mapsDoc.createElement("map");
			mapRoot.appendChild(mapElem);
			mapElem.setAttribute("name", map.getLabel());
		}
		mapElem.setAttribute("lastChangeUser", map.getLastChangeUser());
		mapElem.setAttribute("lastChangeTime", "" + map.getLastChangeTime());
		String mapDescription = map.getDescription();
		mapElem.setAttribute("description", mapDescription != null ? mapDescription : "");
		if (map.getErrorRule() != null && !map.getErrorRule().getName().equals("NO RULE"))
			mapElem.setAttribute("errorRule", map.getErrorRule().getHandlerClassName());

		MapsUtil.getInstance(envKey).updateMapsFile(mapsDoc);
		return true;
	}
}
