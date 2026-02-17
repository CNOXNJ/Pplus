package com.csc.fsg.life.xg.serverutils;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.servlet.mapper.MissingMapException;

public final class MapsUtil {
    private String envKey = null;
    private static Map<String, MapsUtil> utilsHash = new Hashtable<String, MapsUtil>();

    private MapsUtil(String envKey) {
        this.envKey = envKey;
    }

    public static MapsUtil getInstance(String envKey) {
    	MapsUtil mapsUtil = utilsHash.get(envKey);
        if (mapsUtil == null) {
            mapsUtil = new MapsUtil(envKey);
            utilsHash.put(envKey, mapsUtil);
        }
        return mapsUtil;
    }
    
	public Document getMapsDoc() throws ParserConfigurationException, SAXException, IOException{
		String mapsDir = EnvironmentInitializer.getInstance(envKey).getMapsLocation();
		File mapsListFile = new File(mapsDir, "list.maps");
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document mapsListDoc = builder.parse(mapsListFile);
		return mapsListDoc;
	}

	public NodeList getMapNodes() throws ParserConfigurationException, SAXException, IOException{
		Document mapsListDoc = getMapsDoc();
		return getMapNodes(mapsListDoc);
	}

	public NodeList getMapNodes(Document mapsDoc) {
		Element mapRoot = mapsDoc.getDocumentElement();
		return mapRoot.getElementsByTagName("map");
	}
	
	public List<String> getMapLabels() throws ParserConfigurationException, SAXException, IOException {
		Document mapsDoc = getMapsDoc();
		NodeList mapNodes = getMapNodes(mapsDoc);
		Element mapNode = null;
		List<String> mapNames = new ArrayList<String>();
		for (int i = 0, length = mapNodes.getLength(); i < length; i++) {
			mapNode = (Element) mapNodes.item(i);
			String mapLabel = mapNode.getAttribute("name");
			mapNames.add(mapLabel);
		}
		return mapNames;
	}
	
	public synchronized void updateMapsFile(Document mapsDoc) throws IOException{
		XmlWriter writer = new XmlWriter(mapsDoc);
		String mapsDir = EnvironmentInitializer.getInstance(envKey).getMapsLocation();
		File mapsListFile = new File(mapsDir, "list.maps");
		String mapsFile = writer.outputString();
		FileUtil.writeFile(mapsListFile, mapsFile, false);		
	}
	
	public XGMap getMap(String mapName) throws MissingMapException,
			SAXException, IOException, ParserConfigurationException {

		String location = EnvironmentInitializer.getInstance(envKey).getMapsLocation();

		// Get the map from the xml file.
		XGMap map = XGMap.parse(location, mapName);
		if (map == null) {
			throw new MissingMapException(mapName + " is missing from "
					+ location);
		}
		return map;
	}
}
