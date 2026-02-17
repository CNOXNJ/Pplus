/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.dbtable;

import java.io.*;
import java.sql.Timestamp;
import java.util.*;

import javax.xml.parsers.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;

/**
 * @author smunigun, CT07492
 * 
 * This class abstracts the Map table (XGMAP)
 */
public class XGMap extends BaseTableObject {

	private static final long serialVersionUID = -5791963273757968388L;
	private transient Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	
	// XML attrubutes
	public static final String ATTR_ERROR_RULE = "errorRule";
	public static final String ATTR_LAST_CHANGE_TIME = "lastChangeTime";
	public static final String ATTR_LAST_CHANGE_USER = "lastChangeUser";
	public static final String ATTR_VIRTUAL_ROOT = "virtualRoot";
	
	// XML Elements
	public static final String ELM_MAP = "map";

	public static final String PROCESS_MAP = "P";
	public static final String IGNORE_MAP = "I";
	public static final String ERROR_MAP = "E";

	public static final String RW_LOCK = "W";
	public static final String RO_LOCK = "R";
	public static final String RO_GLOBAL_LOCK = "G";
	public static final String RW_NEW = "N";

	private Integer id;
	private String label;
	private String virtualRoot;
	private String lastChangeUser;
	private Timestamp lastChangeTime;
	private List<DataSource> srcDataSources; // ArrayList of SrcDataSource Objects
	private List<DataSource> trgDataSources; // ArrayList of TrgDataSource Objects

	private String description;
	private String lockStatus;
	private String lockUser;
	private String unlockMap;

	// Map of String (Target Node Path) -> MapElement object.
	private Map<String, MapElement> mapElems;
	// List of broken MapElement objects.
	private Set<MapElement> invalidMapElems;

	public Set<MapElement> getInvalidMapElems() {
		return invalidMapElems;
	}

	private transient XGTreeModel srcTree;
	private transient XGTreeModel tgtTree;
	private Map<String,Integer> tgtOccursMap = new HashMap<String, Integer>();

	private Rule errorRule;

	/**
	 * This constructor creates an empty object assuming that it will be
	 * inserted into the database.
	 */
	public XGMap() {

		super();
		this.mapElems = new HashMap<String, MapElement>();
		this.invalidMapElems = new TreeSet<MapElement>();
		this.lockStatus = XGMap.RO_LOCK; //DEFAULT
	}

	public void addMapElement(MapElement me) {

		mapElems.put(me.getTargetPath(), me);
	}

	public void addInvalidMapElement(MapElement me) {

		invalidMapElems.add(me);
	}
	
	public void removeMapElement(String targetElement) throws XGException {

		targetElement = MapElement.parseTreePath(targetElement);
		MapElement element = mapElems.get(targetElement);
		if (element != null) {
			mapElems.remove(targetElement);
		} else
			throw new XGException("No such Element");
	}

	public MapElement getMapElement(String targetElement) {

		targetElement = MapElement.parseTreePath(targetElement);
		if (mapElems.get(targetElement) != null)
			return mapElems.get(targetElement);
		return null;
	}

	/**
	 * Returns the description.
	 * 
	 * @return String
	 */
	public String getDescription() {

		return description;
	}

	/**
	 * Returns the id.
	 * 
	 * @return Integer
	 */
	public Integer getId() {

		return id;
	}

	/**
	 * Returns the lastChangeUser.
	 * 
	 * @return String
	 */
	public String getLastChangeUser() {

		return lastChangeUser;
	}

	/**
	 * Returns the mapElems.
	 * 
	 * @return Hashtable
	 */
	public Map<String, MapElement> getMapElems() {

		return mapElems;
	}

	/**
	 * Returns the label.
	 * 
	 * @return String
	 */
	public String getLabel() {

		return label;
	}

	/**
	 * Returns the srcDataSources.
	 * 
	 * @return DataSource
	 */
	public List<DataSource> getSrcDataSources() {

		return srcDataSources;
	}

	/**
	 * Returns the srcTree.
	 * 
	 * @return XGTreeModel
	 */
	public XGTreeModel getSrcTree() {

		return srcTree;
	}

	/**
	 * Returns the tgtTree.
	 * 
	 * @return XGTreeModel
	 */
	public XGTreeModel getTgtTree() {

		return tgtTree;
	}

	/**
	 * Returns the virtualRoot.
	 * 
	 * @return String
	 */
	public String getVirtualRoot() {

		return virtualRoot;
	}

	public String getLockStatus() {

		return lockStatus;
	}

	public String getLockUser() {

		return lockUser;
	}

	/**
	 * Sets the description.
	 * 
	 * @param description The description to set
	 */
	public void setDescription(String description) {

		this.description = description;
	}

	/**
	 * Sets the id.
	 * 
	 * @param id The id to set
	 */
	public void setId(Integer id) {

		this.id = id;
	}

	/**
	 * Sets the lastChangeUser.
	 * 
	 * @param lastChangeUser The lastChangeUser to set
	 */
	public void setLastChangeUser(String lastChangeUser) {

		this.lastChangeUser = lastChangeUser;
	}

	/**
	 * Sets the mapElems.
	 * 
	 * @param mapElems The mapElems to set
	 */
	public void setMapElems(HashMap<String, MapElement> mapElems) {

		this.mapElems = mapElems;
	}

	/**
	 * Sets the label.
	 * 
	 * @param label The label to set
	 */
	public void setLabel(String mapName) {

		this.label = mapName;
	}

	/**
	 * Sets the srcDataSources.
	 * 
	 * @param srcDataSources The srcDataSources to set
	 */
	public void setSrcDataSources(List<DataSource> source) {

		this.srcDataSources = source;
	}

	/**
	 * Sets the srcTree.
	 * 
	 * @param srcTree The srcTree to set
	 */
	public void setSrcTree(XGTreeModel srcTree) {

		this.srcTree = srcTree;
	}

	/**
	 * Sets the tgtTree.
	 * 
	 * @param tgtTree The tgtTree to set
	 */
	public void setTgtTree(XGTreeModel tgtTree) {

		this.tgtTree = tgtTree;
	}

	/**
	 * Sets the virtualRoot.
	 * 
	 * @param virtualRoot The virtualRoot to set
	 */
	public void setVirtualRoot(String virtualRoot) {

		this.virtualRoot = virtualRoot;
	}

	public void setLockStatus(String val) {

		this.lockStatus = val;
	}

	public void setLockUser(String val) {

		this.lockUser = val;
	}

	/**
	 * Method setNew() sets the state to new, instructing the back end to insert
	 * the object when saved Use for 'SaveAs'
	 */
	public void setNew() {

		super.setNew();
		setChildrenNew();
	}

	/**
	 * Method setUpdated() will alert the back end to treat perform a 'delete'
	 * and an 'insert' when saved Use for all Map 'updates'
	 */
	public void setUpdated() {

		super.setUpdated();
		setChildrenNew();
	}

	/**
	 * Method setChildreNew() recursively sets the state of all children
	 * BaseTableObjects to 'CREATED_IN_MEMORY'
	 */
	private void setChildrenNew() {

		if (this.mapElems != null) {
			MapElement mapElem = null;
			List<MapElementSourcePath> paths = null;
			Iterator<MapElement> iter = mapElems.values().iterator();
			while (iter.hasNext()) {
				mapElem = iter.next();
				mapElem.setNew();
				if (mapElem.getRule() != null) {
					mapElem.getRule().setNew();
				}
				if (mapElem.getFunction() != null) {
					mapElem.getFunction().setNew();
				}
				paths = mapElem.getSrcElements();
				if (paths != null) {
					for (int i = 0; i < paths.size(); i++) {
						paths.get(i).setNew();
					}
				}
			}
		}
	}

	/**
	 * Returns a String representation of the object
	 * 
	 * @return String
	 */
	public String toString() {

		StringBuffer sb = new StringBuffer("\n\tmap: ");
		// sb.append(" id=" +id);
		sb.append(" label=" + label);
		// sb.append(" virtualRoot=" +virtualRoot);
		// sb.append(" status=" +status);
		// sb.append(" description=" +description);
		// sb.append("\n\t\t target=" );
		//
		// if (trgDataSources != null) {
		// for (int i = 0; i < trgDataSources.size(); i++) {
		// sb.append(trgDataSources.get(i).toString());
		// }
		// }
		//
		// sb.append("\n\t\t sources=" );
		// if (srcDataSources != null) {
		// for (int i = 0; i < srcDataSources.size(); i++) {
		// sb.append(srcDataSources.get(i).toString());
		// }
		// }
		sb.append("\n\tMapElements");
		if (mapElems != null) {
			Iterator<MapElement> iter = mapElems.values().iterator();
			while (iter.hasNext()) {
				sb.append("\n\t" + iter.next().toString());
			}
		}
		sb.append("\n");
		return sb.toString();
	}

	public List<DataSource> getTrgDataSources() {

		return trgDataSources;
	}

	public void setTrgDataSources(List<DataSource> trgDataSources) {

		this.trgDataSources = trgDataSources;
	}

	public Rule getErrorRule() {

		return errorRule;
	}

	public void setErrorRule(Rule errorRule) {

		if (errorRule == null) {
			this.errorRule = new Rule(true);
		} else {
			this.errorRule = errorRule;
		}

	}

	public void saveAsXML(String location) {

		log.info("Saving map: " + getLabel() + " as XML.");

		BufferedWriter fileWriter = null;
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document mapDOM = builder.newDocument();
			Element root = mapDOM.createElement(ELM_MAP);
			root.setAttribute(ATTR_LABEL, label);
			root.setAttribute(ATTR_VIRTUAL_ROOT, virtualRoot);
			root.setAttribute(ATTR_LAST_CHANGE_USER, lastChangeUser);
			root.setAttribute(ATTR_LAST_CHANGE_TIME, lastChangeTime.toString());
			root.setAttribute(ATTR_DESCRIPTION, description);
			mapDOM.appendChild(root);

			// Only write error rule if there is one.
			if (errorRule != null) {
				if (!errorRule.isDefault()) {
					Element errorRuleElement = errorRule.toXMLElement(mapDOM);
					root.appendChild(errorRuleElement);
				}
			}

			Iterator<DataSource> srcIterator = srcDataSources.iterator();
			while (srcIterator.hasNext()) {
				DataSource dataSource = srcIterator.next();
				Element srcElement = dataSource.toXMLElement(mapDOM,false);
				srcElement.setAttribute("isSource", "Y");
				root.appendChild(srcElement);
			}
			Iterator<DataSource> trgIterator = trgDataSources.iterator();
			while (trgIterator.hasNext()) {
				DataSource dataSource = trgIterator.next();
				Element srcElement = dataSource.toXMLElement(mapDOM,false);
				srcElement.setAttribute("isSource", "N");
				root.appendChild(srcElement);
			}

			List<MapElement> mapElemList = new ArrayList<MapElement>(mapElems.values());
			Collections.sort(mapElemList, new MapElementComparator());
			for (Iterator<MapElement> mapElemIterator = mapElemList.iterator(); mapElemIterator.hasNext();) {
				MapElement tempMapElem = mapElemIterator.next();
				Element tempElement = tempMapElem.toXMLElement(mapDOM);
				root.appendChild(tempElement);
			}

			// Write DOM to XML in string buffer
			XmlWriter writer = new XmlWriter(mapDOM);
			StringBuffer contentsSB = new StringBuffer();
			writer.printDOM(mapDOM, contentsSB);
			String contents = contentsSB.toString();

			// Save XML to file system.
			File mapFile = new File(location, label + ".xml");
			fileWriter = new BufferedWriter(new FileWriter(mapFile));
			fileWriter.write(contents, 0, contents.length());
			//fileWriter.close();
		} catch (Exception e) {
			log.error("", e);
		} finally {
			if (fileWriter != null) {
				try {
					fileWriter.close();
				} catch (IOException e) {
					log.error("", e);
				}
			}
		}
	}

	public static class MapElementComparator implements Comparator<MapElement>, Serializable{

		private static final long serialVersionUID = -3610075802886419472L;

		public int compare(MapElement o1, MapElement o2) {

			MapElement m1 = o1;
			MapElement m2 = o2;
			String t1 = m1.getTargetPath();
			String t2 = m2.getTargetPath();
			return t1.compareTo(t2);
		}
	}

	public static XGMap parse(String location, String label)
			throws SAXException, IOException, ParserConfigurationException {

		// Check for existence of the file.
		File mapFile = new File(location, label + ".xml");
		if (mapFile.exists() == false)
			return null;

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document mapDOM = builder.parse(mapFile);

		return parse(mapDOM);
	}

	public static XGMap parse(Document mapDOM) {

		XGMap map = new XGMap();

		Element root = mapDOM.getDocumentElement();
		map.setLabel(root.getAttribute(ATTR_LABEL));
		map.setVirtualRoot(root.getAttribute(ATTR_VIRTUAL_ROOT));
		map.setLastChangeUser(root.getAttribute(ATTR_LAST_CHANGE_USER));
		map.setDescription(root.getAttribute(ATTR_DESCRIPTION));
		String lct = root.getAttribute(ATTR_LAST_CHANGE_TIME);
		if (lct != null && lct.trim().length() > 0)
			map.setLastChangeTime(Timestamp.valueOf(lct));

		Rule ruleObj = null;

		NodeList childTags = root.getChildNodes();

		for (int i = 0; i < childTags.getLength(); i++) {
			if (!(childTags.item(i) instanceof Element))
				continue;
			Element childNode = (Element) childTags.item(i);
			if (childNode.getTagName().equals("rule"))
				ruleObj = (Rule) RuleFunction.buildFromXMLElement(childNode);
		}

		map.setErrorRule(ruleObj);

		NodeList dataSrcNodes = root.getElementsByTagName(DataSource.ELM_DATASOURCE);
		ArrayList<DataSource> srcDataSources = new ArrayList<DataSource>();
		ArrayList<DataSource> trgDataSources = new ArrayList<DataSource>();
		for (int i = 0; i < dataSrcNodes.getLength(); i++) {
			Element tempElem = (Element) dataSrcNodes.item(i);
			DataSource dataSource = DataSource.buildFromXMLElement(tempElem);
			if (tempElem.getAttribute("isSource").equals("Y"))
				srcDataSources.add(dataSource);
			else
				trgDataSources.add(dataSource);
		}
		map.setSrcDataSources(srcDataSources);
		map.setTrgDataSources(trgDataSources);

		NodeList mapElemNodes = root.getElementsByTagName(MapElement.ELM_MAP_ELEMENT);
		HashMap<String, MapElement> mapElems = new HashMap<String, MapElement>();
		for (int i = 0; i < mapElemNodes.getLength(); i++) {
			MapElement tempMapElem = MapElement.buildFromXMLElement(mapElemNodes.item(i));
			mapElems.put(tempMapElem.getTargetPath(), tempMapElem);
		}
		map.setMapElems(mapElems);

		map.createOccursHash();
		return map;
	}

	private void createOccursHash() {
		Set<String> keySet = mapElems.keySet();
		for (String tgtPath : keySet) {
			updateOccursHash(tgtPath,tgtOccursMap);
			MapElement mapElement = mapElems.get(tgtPath);
			List<MapElementSourcePath> srcElements = mapElement.getSrcElements();
			for (MapElementSourcePath elementSourcePath : srcElements) {
				if( elementSourcePath.getType() == MapElementSourcePath.PATH )
					updateOccursHash(elementSourcePath.getSourcePath(),tgtOccursMap);
			}
		}
//		Set<String> keys = tgtOccursMap.keySet();
//		for (String key : keys) {
//			System.out.println(key + " = " + tgtOccursMap.get(key));
//		}
	}

	public Map<String, Integer> getOccursMap() {
		return tgtOccursMap;
	}

	public static void updateOccursHash(String pPath, Map<String, Integer> pOccursMap) {
		
		int delimterIndex = pPath.lastIndexOf(Constants.TREE_PATH_DELIMTER);
		if( delimterIndex == -1) return;

		int openIndex = pPath.lastIndexOf("(");
		if( openIndex == -1 ) return;
		int closeIndex = pPath.lastIndexOf(")");
		String sOccrVal =  pPath.substring(openIndex+1, closeIndex);		
//		int iOccrVal = Integer.parseInt(sOccrVal);
		
		String key = pPath.substring(0,openIndex);		
		Integer value = Integer.valueOf(sOccrVal);
		
		if( value.intValue() > 0 ){
			Integer currValue = pOccursMap.get(key);
			if( currValue == null || currValue.intValue() < value.intValue() )
				pOccursMap.put(key, value);
		}

		openIndex = key.lastIndexOf("(");
		if( openIndex == -1 ) return;

		String parentPath = key.substring(0, openIndex);
		updateOccursHash(parentPath,pOccursMap);
	}

	/**
	 * @return the lastChangeTime
	 */
	public Timestamp getLastChangeTime() {

		return lastChangeTime;
	}

	/**
	 * @param lastChangeTime the lastChangeTime to set
	 */
	public void setLastChangeTime(Timestamp lastChangeTime) {

		this.lastChangeTime = lastChangeTime;
	}
	
	/**
	 * @return the unlockMap
	 */
	public String getUnlockMap() {
		return unlockMap;
	}

	/**
	 * @param unlockMap the unlockMap to set
	 */
	public void setUnlockMap(String unlockMap) {
		this.unlockMap = unlockMap;
	}
	
	/**
	 * Reads object. Method gets called automatically by JVM when the object
	 * gets deserialized.
	 * 
	 * @param in the in
	 * 
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	private void readObject(java.io.ObjectInputStream in) throws IOException,
			ClassNotFoundException {

		in.defaultReadObject();
		log = LogFactory.getLog(LogConstants.COMMON_LOG);
	}
}
