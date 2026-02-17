package com.csc.fsg.life.xg.servlet.mapper;

import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.xg.dbtable.DataSource;

/**
 * Data class to hold meta-information about a map
 */
public class MapData {

	private String mapName = "";

	/** List of source DataSource objects * */
	private List<DataSource> sources = new ArrayList<DataSource>();

	/** List of taret DataSource objects. * */
	private List<DataSource> targets = new ArrayList<DataSource>();

	public MapData() {
	}

	public String getMapName() {
		return mapName;
	}

	public void setMapName(String mapName) {
		this.mapName = mapName;
	}

	public List<DataSource> getSources() {
		return sources;
	}

	public List<DataSource> getTargets() {
		return targets;
	}

	/**
	 * Checks to see if this Map contains the specified data source. Returns S
	 * if it contains it as a source, retruns T if it contains it on a target,
	 * returns null if it doesn't contain it at all.
	 */
	public String containsDataSource(String system, String dataSource,
			String dsType) {
		
		boolean hasSystem = ((system != null) && (system.trim().length() > 0));
		for (DataSource ds : sources) {
			if ((!hasSystem || system.equalsIgnoreCase(ds.getSystem()))
					&& dsType.equalsIgnoreCase(ds.getType())
					&& dataSource.equalsIgnoreCase(ds.getDataSource())) {
				return "S";
			}
		}

		for (DataSource ds : targets) {
			if ((!hasSystem || system.equalsIgnoreCase(ds.getSystem()))
					&& dsType.equalsIgnoreCase(ds.getType())
					&& dataSource.equalsIgnoreCase(ds.getDataSource())) {
				return "T";
			}
		}

		return null;
	}

	/**
	 * Loads the map meta data from an XML file.
	 */
	public static MapData parse(Element e) {
		MapData data = new MapData();
		data.setMapName(e.getAttribute("name"));

		// Load sources
		NodeList sourcesNL = e.getElementsByTagName("sources");
		List<DataSource> sources = data.getSources();
		if (sourcesNL.getLength() > 0) {
			Element sourcesE = (Element) sourcesNL.item(0);
			NodeList nl = sourcesE.getElementsByTagName("datasource");
			for (int i = 0; i < nl.getLength(); i++) {
				Element dsE = (Element) nl.item(i);
				DataSource ds = DataSource.buildFromXMLElement(dsE);
				sources.add(ds);
			}
		}

		// Load targets.
		NodeList targetsNL = e.getElementsByTagName("targets");
		List<DataSource> targets = data.getTargets();
		if (targetsNL.getLength() > 0) {
			Element targetsE = (Element) targetsNL.item(0);
			NodeList nl = targetsE.getElementsByTagName("datasource");
			for (int i = 0; i < nl.getLength(); i++) {
				Element dsE = (Element) nl.item(i);
				DataSource ds = DataSource.buildFromXMLElement(dsE);
				targets.add(ds);
			}
		}

		return data;
	}

	/**
	 * Saves the map meta data to an string in XML.
	 */
	public String toXml() {
		StringBuffer buf = new StringBuffer();
		buf.append("<map ");

		buf.append("name=\"");
		buf.append(mapName);
		buf.append("\" ");

		buf.append(">\n");

		// Add sources:
		buf.append("  <sources>\n");
		for (DataSource ds : sources) {
			buf.append("    " + ds.toXml() + "\n");
		}
		buf.append("  </sources>\n");

		// Add targets:
		buf.append("  <targets>\n");
		for (DataSource ds : targets) {
			buf.append("    " + ds.toXml() + "\n");
		}
		buf.append("  </targets>\n");

		buf.append("</map>\n");
		return buf.toString();
	}
}
