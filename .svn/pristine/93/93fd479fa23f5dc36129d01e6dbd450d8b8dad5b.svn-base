package com.csc.fsg.life.xg.manage;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.serverutils.MapsUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.servlet.mapper.MapLocker;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;

public class MapManager {

	private UserData userData;
	private String envKey;

	public MapManager(UserData userData) {

		this.userData = userData;
		this.envKey = userData.getEnvironment();
	}

	/**
	 * Gets the maps info.
	 * 
	 * @param envKey the env key
	 * 
	 * @return the maps info
	 * 
	 * @throws Exception the exception
	 */
	public List<Object> getMapsInfo() throws Exception {

		MapLocker mapLocker = MapLocker.getInstance();

		String[] columns = { "Delete", "Map", "Locked by", "Last Changed by", "Time Modified", "Comments" };
		Set<ManagerRow> rows = new TreeSet<ManagerRow>();

		NodeList allMaps = MapsUtil.getInstance(envKey).getMapNodes();

		for (int i = 0; i < allMaps.getLength(); i++) {
			Element mapNode = (Element) allMaps.item(i);
			int index = 0;
			ManagerRow mr = new ManagerRow(columns);
			mr.setValue(Boolean.FALSE, index++);
			String mapLabel = mapNode.getAttribute("name");
			mr.setValue(mapLabel, index++);
			String lock = mapLocker.getLock(envKey + mapLabel);
			if (lock == null || lock.trim().length() == 0) {
				lock = "";
			}
			mr.setValue(lock, index++);
			mr.setValue(mapNode.getAttribute("lastChangeUser"), index++);
			
			final DateFormat dateFormat = new SimpleDateFormat("   MM-dd-yy        hh:mm:ss a");
			String lastChangeTimeString = mapNode.getAttribute("lastChangeTime");
			Timestamp lastChangeTime = Timestamp.valueOf(lastChangeTimeString);
			mr.setValue(dateFormat.format(lastChangeTime), index++);
			
			mr.setValue(mapNode.getAttribute("description"), index++);
			rows.add(mr);
		}
		List<Object> outlist = new ArrayList<Object>();
		outlist.add(columns);
		outlist.add(new Vector<ManagerRow>(rows));
		return outlist;
	}

	/**
	 * Unlock maps.
	 * 
	 * @param mapNames the map names
	 * 
	 * @return the array list
	 */
	public List<String> unlockMaps(List<String> mapNames) {

		MapLocker mapLocker = MapLocker.getInstance();
		for (int i = 0; i < mapNames.size(); i++) {
			String mapName = mapNames.get(i);
			mapLocker.releaseLock(envKey + mapName);
		}
		List<String> outlist = new ArrayList<String>();
		outlist.add("Successfully unlocked the maps.");
		return outlist;
	}

	/**
	 * Update map info.
	 * 
	 * @param inList the in list
	 * 
	 * @return the list< string>
	 * 
	 * @throws Exception the exception
	 */
	public List<String> updateMapInfo(List<String> inList) throws Exception {

		String mapToUpdate = inList.get(0);
		MapsUtil utilInstance = MapsUtil.getInstance(envKey);
		Document mapsDoc = utilInstance.getMapsDoc();
		NodeList mapNodes = utilInstance.getMapNodes(mapsDoc);
		List<String> outlist = new ArrayList<String>();

		for (int i = 0; i < mapNodes.getLength(); i++) {

			Element mapNode = (Element) mapNodes.item(i);
			String mapLabel = mapNode.getAttribute("name");
			
			if(mapLabel.equals(mapToUpdate)){				
				
				// update the list.maps file
				mapNode.setAttribute("description",inList.get(1));
				utilInstance.updateMapsFile(mapsDoc);
				
				// update the actual map.xml
				XGMap map = utilInstance.getMap(mapLabel);
				map.setLastChangeUser(userData.getUsername());
				map.setLastChangeTime(new Timestamp(System.currentTimeMillis()));
				map.setDescription(inList.get(1));
				String location = EnvironmentInitializer.getInstance(envKey).getMapsLocation();
				map.saveAsXML(location);
				
				outlist.add(mapToUpdate + " map info has been updated successfully.");
				break;
			}
		}
		if( outlist.isEmpty() )
			outlist.add(mapToUpdate + " map is not updated due to a error.");
		return outlist;
	}
}
