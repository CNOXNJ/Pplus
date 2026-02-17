/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.dbtable;

import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.utils.*;
import com.csc.fsg.life.common.*;

/**
 * @author smunigun, cerickse
 * 
 * This class abstracts the Map Element table (MAPEL)
 */
public class MapElement extends MapNode implements Comparable<MapElement>{

	private static final long serialVersionUID = -7213342873210585961L;
	public static final String ELM_MAP_ELEMENT = "mapElement";
	public static final String ATTR_TARGET_PATH = "targetPath";
	private static final String ATTR_OCCURS_SPECIFIC = "occursSpecific";
	private static final String ATTR_PRIMARY_PATH = "primaryPath";

	public static final String OCCUR_SPECIFIC = "Y";
	public static final String NOT_OCCUR_SPECIFIC = "N";
	public static final String GROUP_MAPPING = "G";

	private String targetPath;
	private List<MapElementSourcePath> srcElements;	//list of MapElementSourcePaths

	private String primaryPath;
	private boolean occursSpecific;

	private int hasInvalidSrcPaths = VALID_PATH;
	
	/**
	 * This constructor creates an empty object assuming that it will be inserted into the database.
	 */
	private MapElement() {
		super();
		srcElements = new ArrayList<MapElementSourcePath>();
		setRule(null);	//set default rule
	}

	/**
	 * This constructor creates an new MapElement object assuming that it will be inserted into the database.
	 */
	public MapElement(String targetElement) {
		super();
		setTargetPath(targetElement);
		srcElements = new ArrayList<MapElementSourcePath>();
		setRule(null);	//set default rule		
	}

	/**
	 * Returns the srcElement.
	 * @return String
	 */
	public List<MapElementSourcePath> getSrcElements() {
		return srcElements;
	}

	/**
	 * Returns the targetPath.
	 * @return String
	 */
	public String getTargetPath() {
		return targetPath;
	}

	/**
	 * Sets the srcElement.
	 * @param srcElement The srcElement to set
	 */
	public void setSrcElements(List<MapElementSourcePath> srcElements) {
		this.srcElements = srcElements;
		if (srcElements != null && !srcElements.isEmpty()) {
			for (MapElementSourcePath srcElement : srcElements) {
				srcElement.setParentMapElement(this);
			}
		}
	}

	/**
	 * Sets the targetPath.
	 * @param targetPath The targetPath to set
	 */
	public void setTargetPath(String targetElement) {
		this.targetPath = MapElement.parseTreePath(targetElement);
	}

	public static String parseTreePath(String path) {
		return parseTreePath(path,true);
	}
	public static String parseTreePath(String path,boolean removeDummyRoot) {
		if (path.indexOf(Constants.TREE_PATH_DELIMTER) != -1) {	//already slash delimited
			return path;
		}
		if (path.indexOf("[") == -1) {	//not a treePath.toString(), may be a constant
			return path;
		}
		StringBuffer sb = new StringBuffer();
		String newPath = path.substring(path.lastIndexOf("[")+1, path.indexOf("]"));
		StringTokenizer token = new StringTokenizer(newPath, ",");
		int numTokens = token.countTokens();
		int count = 0;
		String element = null;
		while (token.hasMoreTokens()) {
			element = token.nextToken().trim();
			count++;

			sb.append(element);
			if (count < numTokens) {	//append "/" to each token except the last one
				sb.append("/");
			}
		}
		
		String actualPath = sb.toString();
		if( removeDummyRoot ){
			actualPath = Converter.removeString(actualPath,Constants.SOURCE_TREE_ROOT);
			actualPath = Converter.removeString(actualPath,Constants.TARGET_TREE_ROOT);		
		}
		return actualPath;
	}

	/**
	 * Returns a String representation of the object
	 * @return String
	 */
	public String toString() {
		StringBuffer sb = new StringBuffer("\n\t\t\tMapElement: ");
//		sb.append(" mapId=" +mapId);
		sb.append(parseTreePath(targetPath));
//		sb.append("\n\t\t\trule=" +rule);
//		sb.append("\n\t\t\tfunction=" +function);
		if (srcElements != null) {
			for (int i = 0; i < srcElements.size(); i++) {
				sb.append(srcElements.get(i).toString());
			}
		}
		return sb.toString();
	}

	public void addMapElementSrcPath(MapElementSourcePath srcElement) {
		srcElements.add(srcElement);
		srcElement.setParentMapElement(this);
	}
	
	public MapElementSourcePath getMapElementSrcPath(String path)
	{
		path = parseTreePath(path);
		for (int i=0;i<srcElements.size();i++){
			MapElementSourcePath mesp = srcElements.get(i);
			if (mesp.getSourcePath().equals(path))
				return mesp;
		}
		return null;
	}

	/**
	 * Returns the occursSpecific.
	 * @return boolean
	 */
	public boolean isOccursSpecific() {
		return occursSpecific;
	}

	/**
	 * Returns the primaryPath.
	 * @return String
	 */
	public String getPrimaryPath() {
		return primaryPath;
	}

	/**
	 * Sets the occursSpecific.
	 * @param occursSpecific The occursSpecific to set
	 */
	public void setOccursSpecific(boolean occursSpecific) {
		this.occursSpecific = occursSpecific;
	}

	/**
	 * Sets the primaryPath.
	 * @param primaryPath The primaryPath to set
	 */
	public void setPrimaryPath(String primaryPath) {
		this.primaryPath = primaryPath;
	}

	public Element toXMLElement(Document mapDOM)
	{
		Element mapElement = mapDOM.createElement(ELM_MAP_ELEMENT);
		mapElement.setAttribute(ATTR_TARGET_PATH, targetPath);

		if ((primaryPath != null) && (primaryPath.trim().length() > 0))
			mapElement.setAttribute(ATTR_PRIMARY_PATH, primaryPath);
		
		mapElement.setAttribute(ATTR_OCCURS_SPECIFIC, (occursSpecific? OCCUR_SPECIFIC: NOT_OCCUR_SPECIFIC));
		
		if( rule != null )
		{
			if (!rule.isDefault())
			{
				Element ruleElement = rule.toXMLElement(mapDOM);
				mapElement.appendChild( ruleElement );
			}
		}
		if( function != null )
		{
			if (!function.isDefault())
			{
				Element funcElement = function.toXMLElement(mapDOM);
				mapElement.appendChild( funcElement );
			}
		}
		
		Iterator<MapElementSourcePath> srcElemIterator = srcElements.iterator();
		while (srcElemIterator.hasNext())
		{
			MapElementSourcePath tempMapElem = srcElemIterator.next();
			Element tempElement = tempMapElem.toXMLElement(mapDOM);
			mapElement.appendChild(tempElement);
		}	
		
		return mapElement;
	}

	public static MapElement buildFromXMLElement(Node node)
	{
		Element mapElement = (Element)node;
		MapElement mapElementObj = new MapElement();
		mapElementObj.setTargetPath(mapElement.getAttribute(ATTR_TARGET_PATH));
		mapElementObj.setPrimaryPath(mapElement.getAttribute(ATTR_PRIMARY_PATH));
		mapElementObj.setOccursSpecific(mapElement.getAttribute(ATTR_OCCURS_SPECIFIC).equals(OCCUR_SPECIFIC));
		
		Rule ruleObj = null;
		Function funcObj = null;
		
		NodeList childTags = mapElement.getChildNodes();
		
		for (int i = 0; i < childTags.getLength(); i++)
		{
			if(!(childTags.item(i) instanceof Element ) ) continue;
			Element childNode = (Element)childTags.item(i);
			if( childNode.getTagName().equals(RuleFunction.ELM_RULE))
				ruleObj = (Rule)RuleFunction.buildFromXMLElement(childNode);
			if( childNode.getTagName().equals(RuleFunction.ELM_FUNCTION))
				funcObj = (Function)RuleFunction.buildFromXMLElement(childNode);
		}
		
		mapElementObj.setRule( ruleObj );
		mapElementObj.setFunction( funcObj );
		
		List<MapElementSourcePath> sourceObjects = new ArrayList<MapElementSourcePath>();
		NodeList srcNodes = mapElement.getElementsByTagName(MapElementSourcePath.ELM_SRC_ELEMENT);
		for(int i = 0;i<srcNodes.getLength();i++)
		{
			Element tempSrcElem = (Element) srcNodes.item(i);
			MapElementSourcePath sourceObj = MapElementSourcePath.buildFromXMLElement(tempSrcElem);
			sourceObjects.add(sourceObj);
		}	
		mapElementObj.setSrcElements(sourceObjects);
		return mapElementObj;
	}

	public void setSrcPathsIndicator(int hasInvalidSrcPaths) {
		this.hasInvalidSrcPaths = hasInvalidSrcPaths;
	}
	public int getSrcPathsIndicator() {
		return this.hasInvalidSrcPaths;
	}
	public static String fixupPath(String p, boolean removeOcc)
	{
		String path = p;
		if (removeOcc)
			path = XGTreeModel.deleteOccuranceNumber(p);
		
		if (path.startsWith(Constants.SOURCE_TREE_ROOT))
			return path.substring(Constants.SOURCE_TREE_ROOT.length());

		if (path.startsWith(Constants.TARGET_TREE_ROOT))
			return path.substring(Constants.TARGET_TREE_ROOT.length());

		return path;
	}

	public int compareTo(MapElement mapEl) {
		if( mapEl == null ) return 1;
		return getTargetPath().compareTo(mapEl.getTargetPath());
	}
}
