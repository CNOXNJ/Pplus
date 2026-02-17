/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.dbtable;

import java.io.IOException;
import java.io.Serializable;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/**
 * Holds information about a data source path that is used in a map(s).
 */
public class RemapUsedPath implements Serializable, Comparable<RemapUsedPath> {


	private static final long serialVersionUID = -5159029871055110328L;

	/** Path * */
	private String path;

	// Object Types that can be in the m_objects map.
	public static final String TARGET_OBJECT = "T"; // Object = MapElement
	public static final String VROOT_OBJECT = "V"; // Object = XGMap
	public static final String SOURCE_OBJECT = "S"; // Object =
	// MapElementSourcePath
	public static final String ERULE_OBJECT = "E"; // Object = XGMap
	public static final String SRULE_OBJECT = "SR"; // Object =
	// MapElementSourcePath
	public static final String SFUNC_OBJECT = "SF"; // Object =
	// MapElementSourcePath
	public static final String TRULE_OBJECT = "TR"; // Object = MapElement
	public static final String TFUNC_OBJECT = "TF"; // Object = MapElement
	public static final String PRIMARY_OBJECT = "P"; // Object = MapElement

	/**
	 * Map of String (Map Name) -> List (List of pairs - type used and
	 * cooresponding object) *
	 */
	private Map<String, List<List<Object>>> mapsAndUsages = new HashMap<String, List<List<Object>>>();

	public RemapUsedPath(String p) {
		path = p;
	}

	public String getPath() {
		return path;
	}

	/**
	 * Comparse two remappings.
	 */
	public int compareTo(RemapUsedPath o) {
		if (o != null) {
			RemapUsedPath r = o;
			return path.compareTo(r.getPath());
		}

		return -1;
	}
	
	public Set<String> getMapNames(){
		return mapsAndUsages.keySet();
	}

	/**
	 * Add a new use of this path.
	 * 
	 * @param map Map the use of this path was found in.
	 * @param type The type of use (see constants above).
	 * @param o The object that is associated with the use.
	 */
	public void addPathUse(String map, String type, Object o) {
		// Get the path usages
		List<List<Object>> usages = mapsAndUsages.get(map);
		if (usages == null) {
			usages = new ArrayList<List<Object>>();
			mapsAndUsages.put(map, usages);
		}

		// Add the type/object pair.
		List<Object> pair = new ArrayList<Object>();
		pair.add(type);
		pair.add(o);
		usages.add(pair);
	}

	/**
	 **/
	public Element toXml(Document doc) {
		Element usedPathElem = doc.createElement("usedpath");
		usedPathElem.setAttribute("path", path);
		
		Set<Entry<String, List<List<Object>>>> entries = mapsAndUsages.entrySet();
		for (Iterator<Entry<String, List<List<Object>>>> itt = entries.iterator(); itt.hasNext();) {
			Entry<String, List<List<Object>>> nextMap = itt.next();
			Element mapElem = doc.createElement("map");
			mapElem.setAttribute("name", nextMap.getKey());	
			List<List<Object>> usages = nextMap.getValue();
			for (Iterator<List<Object>> uitt = usages.iterator(); uitt.hasNext();) {
				// Note the object of the pair is not serializedon purpose,
				// it is only needed when applying a remapping and that is
				// done in-memory so no need to persist it.
				List<Object> pair = uitt.next();
				String type = pair.get(0).toString();
				Element usageElem = doc.createElement("usage");
				usageElem.setAttribute("tc", type);	
				mapElem.appendChild(usageElem);
			}
			usedPathElem.appendChild(mapElem);
		}
		return usedPathElem;
	}

	/**
	 * Helper method to create the XML document for a list of RemapUsedPath
	 * objects.
	 * @throws ParserConfigurationException 
	 */
	public static final Document toXml(List<RemapUsedPath> remapUsedPathList) throws ParserConfigurationException {
		Collections.sort(remapUsedPathList);
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document xmlDoc = builder.newDocument();
		Element rootElement = xmlDoc.createElement("usedpaths");
		xmlDoc.appendChild(rootElement);
		for (Iterator<RemapUsedPath> itt = remapUsedPathList.iterator(); itt.hasNext();) {
			RemapUsedPath r = itt.next();
			Element nextRemapUsedPath = r.toXml(xmlDoc);
			rootElement.appendChild(nextRemapUsedPath);
		}
		return xmlDoc;
	}

	/**
	 * Creates an remap used path list from an XML string.
	 */
	public static final List<RemapUsedPath> parse(String exp) throws SAXException, IOException,
			ParserConfigurationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();

		StringReader reader = new StringReader(exp);
		InputSource is = new InputSource(reader);
		Document doc = builder.parse(is);
		return parse(doc);
	}

	public static List<RemapUsedPath> parse(Document doc) {
		// The document root is the <remap> element.
		Element root = doc.getDocumentElement();

		// The children are the remapping elmeents.
		List<RemapUsedPath> remappings = new ArrayList<RemapUsedPath>();

		NodeList children = root.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			if (!(nextChild instanceof Element))
				continue;

			Element e = (Element) nextChild;

			// Create a new RemapUsedPath object.
			RemapUsedPath r = new RemapUsedPath(e.getAttribute("path"));
			addMapUsages(r, e);

			// Add this RemapUsedPath object to the list.
			remappings.add(r);
		}

		return remappings;
	}

	/**
	 * Parsing helper method to parse the map usages for a RemapUsedPath object.
	 */
	private static void addMapUsages(RemapUsedPath r, Element e) {
		// For each map child element ...
		NodeList children = e.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			if (!(nextChild instanceof Element))
				continue;

			Element mapE = (Element) nextChild;
			String mapName = mapE.getAttribute("name");

			// For each usage.
			addUsages(r, mapName, mapE);
		}
	}

	/**
	 * Parsing helper method to parse the usages for a RemapUsedPath object.
	 */
	private static void addUsages(RemapUsedPath r, String map, Element mapE) {
		NodeList children = mapE.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			if (!(nextChild instanceof Element))
				continue;

			Element e = (Element) nextChild;

			String type = e.getAttribute("tc");
			r.addPathUse(map, type, null);
		}
	}
}
