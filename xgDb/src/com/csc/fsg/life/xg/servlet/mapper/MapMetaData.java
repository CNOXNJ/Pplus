package com.csc.fsg.life.xg.servlet.mapper;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.logging.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

/**
 * This class encapsulates the meta-information about all maps.
 */
public class MapMetaData {

	private static final Log log = LogFactory.getLog(MapMetaData.class);
	private static final String META_FILE = "MapMetaData.xml";
	private static MapMetaData mapMetaData = null;
	// List of MapData objects
	private Map<String, MapData> maps = new HashMap<String, MapData>();

	/**
	 * Gets the MapMetaData object singleton.
	 */
	public static MapMetaData getInstance() throws SAXException, IOException,
			ParserConfigurationException {

		// TODO: - make this synchronized?
		if (mapMetaData == null) {
			mapMetaData = new MapMetaData();
		}
		return mapMetaData;
	}

	/**
	 * Private b/c it is a singleton.
	 */
	private MapMetaData() throws SAXException, IOException,
			ParserConfigurationException {

		// TODO - Need to find out where this class being used, how to get env
		// info here.
		EnvironmentInitializer env = EnvironmentInitializer.getMapperEnv();
		String location = env.getMapsLocation();

		// If the file exists, open and parse the meta-data file.
		File mapFile = new File(location, META_FILE);
		if (mapFile.exists()) {
			parseMetaData(mapFile);
		}

		// Else, it didn't exist so build it and save it.
		else {
			buildMetaData(location);
		}
	}

	/**
	 * Gets the set of all known maps.
	 */
	public Set<String> getMapNames() {

		return maps.keySet();
	}

	/**
	 * Adds a new map - just adds to the meta-data.
	 */
	synchronized public void addNewMap(String mapName) throws IOException {

		MapData d = new MapData();
		d.setMapName(mapName);

		maps.put(mapName, d);
		save();
	}

	/**
	 * Removes a map - just removes the meta-data entry.
	 */
	synchronized public void removeMap(String mapName) throws IOException {

		maps.remove(mapName);
		save();
	}

	/**
	 * Finds all maps that use the specified system/datasource.
	 *
	 * @return A list of MapData objects.
	 */
	public List<MapData> findMaps(String system, String dataSource,
			String dsType) {

		List<MapData> matchingMaps = new ArrayList<MapData>();
		for (MapData data : maps.values()) {
			// Look at maps sources and targets and see if the requested data
			// source if found.
			if (data.containsDataSource(system, dataSource, dsType) != null) {
				matchingMaps.add(data);
			}
		}
		return matchingMaps;
	}

	private void parseMetaData(File mapFile) throws SAXException, IOException,
			ParserConfigurationException {

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document mapDoc = builder.parse(mapFile);

		parseMetaData(mapDoc);
	}

	private void parseMetaData(Document mapDoc) {

		Element root = mapDoc.getDocumentElement();

		// All children are map elements.
		NodeList childTags = root.getChildNodes();
		for (int i = 0; i < childTags.getLength(); i++) {
			if (!(childTags.item(i) instanceof Element)) {
				continue;
			}
			Element childNode = (Element) childTags.item(i);
			MapData d = MapData.parse(childNode);
			maps.put(d.getMapName(), d);
		}

		// Dump contents for debugging.
		if(log.isDebugEnabled()) {
			log.debug("Parsed meta-data.");
			log.debug(toXml());
		}
	}

	private void buildMetaData(String location) throws SAXException,
			IOException, ParserConfigurationException {

		// Open map directory.
		File dir = new File(location);
		if (!dir.exists() || !dir.isDirectory()) {
			throw new RuntimeException("Invalid map directory: " + location);
		}

		String[] fileList = dir.list(new XmlFilter());
		if (fileList != null) {
			// Build an entry for each map.
			for (String mapName : fileList) {
				mapName = mapName.substring(0, mapName.indexOf("."));

				MapData d = new MapData();
				d.setMapName(mapName);
				maps.put(mapName, d);

				// Get map data source info.
				XGMap map = XGMap.parse(location, mapName);

				List<DataSource> srcDataSources = map.getSrcDataSources();
				List<DataSource> metaSources = d.getSources();
				Iterator<DataSource> srcIterator = srcDataSources.iterator();
				while (srcIterator.hasNext()) {
					DataSource dataSource = srcIterator.next();
					metaSources.add(dataSource);
				}
				List<DataSource> trgDataSources = map.getTrgDataSources();
				List<DataSource> metaTargets = d.getTargets();
				Iterator<DataSource> trgIterator = trgDataSources.iterator();
				while (trgIterator.hasNext()) {
					DataSource dataSource = trgIterator.next();
					metaTargets.add(dataSource);
				}
			}
		}

		// Dump contents for debugging.
		if(log.isDebugEnabled()) {
			log.debug("Built meta-data.");
			log.debug(toXml());
		}

		// Save file to file system.
		save();
	}

	private void save() throws IOException {

		// TODO - Need to find out where this class being used, how to get env
		// info here.
		EnvironmentInitializer env = EnvironmentInitializer.getMapperEnv();
		String location = env.getMapsLocation();
		File mapFile = new File(location, META_FILE);

		String xml = toXml();

		BufferedWriter writer = new BufferedWriter(new FileWriter(mapFile));
		writer.write(xml, 0, xml.length());
		writer.close();

		log.info("Save map meta-data to: " + mapFile);
	}

	private String toXml() {

		StringBuffer buf = new StringBuffer();
		buf.append("<maps>\n");

		for (MapData d : maps.values()) {
			buf.append(d.toXml());
			buf.append("\n");
		}

		buf.append("</maps>\n");
		return buf.toString();
	}

	/**
	 * Simple filter class to filter out any non-XML files.
	 */
	public static class XmlFilter implements FilenameFilter {

		public boolean accept(File dir, String name) {

			File f = new File(dir, name);
			if (f.isDirectory()) {
				return false;
			}

			String nameLC = name.toLowerCase();
			if (nameLC.endsWith(".xml")) {
				return true;
			}

			return false;
		}
	}

	public static void main(String argv[]) throws Exception {

		ClassLoader loader = MapMetaData.class.getClassLoader();
		EnvironmentInitializer.init(loader);

		MapMetaData mapMetaData = getInstance();

		// List maps = mapMetaData.findMaps(null,
		// "C:\\XMLGateway\\schemafiles\\TXLife2.8.92.xsd", DataSource.XML_DOC);
		List<MapData> maps = mapMetaData.findMaps("VTG1.17", "CIUAFNA1", DataSource.COPYBOOK);
		for (MapData d : maps) {
			log.info("Found map: " + d.getMapName());
		}
		System.exit(0);
	}
}
