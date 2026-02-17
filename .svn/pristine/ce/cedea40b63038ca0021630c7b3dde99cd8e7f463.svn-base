package com.csc.fsg.life.xg.exportimport;

import java.io.*;
import java.sql.Timestamp;

import org.w3c.dom.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.*;

/**
 * The Class ImportMaps.
 */
public class ImportMaps {

	/** The Constant ERR_DEFAULT. */
	public static final Integer ERR_DEFAULT = new Integer(1);

	private Import imprt;

	/**
	 * The Constructor.
	 * 
	 * @param imprt
	 *            the imprt
	 */
	public ImportMaps(Import imprt) {

		this.imprt = imprt;
	}

	/**
	 * Copies all Maps to maps folder.
	 * 
	 * @param archiveName
	 *            the archive name
	 * @param extractDir
	 *            the extract dir
	 * 
	 * @throws IOException
	 *             thrown when file operations (copy and move) fail
	 * @throws XGException
	 *             the XG exception
	 */
	public void copyMaps(String extractDir, String archiveName) throws XGException {

		File extrMapsDir = new File(extractDir + Constants.SLASH + "Map");
		if (!extrMapsDir.exists()) {
			imprt.errorOut("Maps directory does not exist.", null);
			return;
		}
		File[] maps = extrMapsDir.listFiles();
		File mapBackupDir = new File(imprt.getEnv().getMapsLocation() + archiveName);
		// if backup folder already exists, create another one by adding 1 to it
		while (mapBackupDir.exists()) {
			mapBackupDir = new File(mapBackupDir.getAbsolutePath() + "1");
		}
		
		for (File mapFile : maps) {

			// check if map exists in maps folder, if so take a back up
			File existingMap = new File(imprt.getEnv().getMapsLocation() + mapFile.getName());
			if (existingMap.exists()) {
				// Move the file to back up folder
				FileUtil.moveTo(existingMap, mapBackupDir);
				imprt.reportOut(existingMap + " is moved to back up dir " + mapBackupDir);
			}
			FileUtil.copyTo(mapFile, imprt.getEnv().getMapsLocation());
			imprt.reportOut(mapFile + " is copied to " + imprt.getEnv().getMapsLocation());
		}
		imprt.reportOut(" ");
	}

	/**
	 * Imports all Maps info to database.
	 * 
	 * @param root
	 *            Root of the Importable Maps XML file
	 * 
	 * @throws XGException
	 *             the XG exception
	 */
	public void importMaps(Element root) throws XGException {

		// Find and import all the maps in the document.
		NodeList nl = root.getElementsByTagName(XGMap.ELM_MAP);
		int len = nl.getLength();
		for (int i = 0; i < len; i++) {
			Element elem = (Element) nl.item(i);
			importMapToDb(elem);
		}
	}

	/**
	 * Imports map info to database.
	 * 
	 * @param mapElem
	 *            Map Element section of the Importable Maps XML file.
	 * 
	 * @throws XGException
	 *             the XG exception
	 */
	private void importMapToDb(Element mapElem) throws XGException {

		String mapName = mapElem.getAttribute(XGMap.ATTR_LABEL);
		try {
			MapsUtil utilInstance = MapsUtil.getInstance(imprt.envKey);
			Document mapsDoc = utilInstance.getMapsDoc();
			NodeList mapNodes = utilInstance.getMapNodes(mapsDoc);
			Element mapNode = null;
			for (int i = 0; i < mapNodes.getLength(); i++) {
				mapNode = (Element) mapNodes.item(i);
				String mapLabel = mapNode.getAttribute(XGMap.ATTR_NAME);
				if (mapLabel.equals(mapName)) {
					break;
				}
				mapNode = null;
			}
			if (mapNode == null) {
				mapNode = mapsDoc.createElement(XGMap.ELM_MAP);
				mapNode.setAttribute(XGMap.ATTR_NAME, mapName);
				mapsDoc.getDocumentElement().appendChild(mapNode);
			}
			mapNode.setAttribute(XGMap.ATTR_VIRTUAL_ROOT, mapElem.getAttribute(XGMap.ATTR_VIRTUAL_ROOT));
			// Set last change user to user who is importing
			mapNode.setAttribute(XGMap.ATTR_LAST_CHANGE_USER, imprt.getUserName());
			String timeStamp = mapElem.getAttribute(XGMap.ATTR_LAST_CHANGE_TIME);
			if (timeStamp != null && timeStamp.trim().length() > 0)
				mapNode.setAttribute(XGMap.ATTR_LAST_CHANGE_TIME, "" + Timestamp.valueOf(timeStamp));
			mapNode.setAttribute(XGMap.ATTR_DESCRIPTION, mapElem.getAttribute(XGMap.ATTR_DESCRIPTION));
			mapNode.setAttribute(XGMap.ATTR_ERROR_RULE,mapElem.getAttribute(XGMap.ATTR_ERROR_RULE));
			
			utilInstance.updateMapsFile(mapsDoc);

			imprt.reportOut("Map " + mapName + " imported.");
		} catch (Exception ex) {
			throw new XGException("Unable to write map " + mapName + " to the database: " + mapElem.toString());
		}
	}
}
