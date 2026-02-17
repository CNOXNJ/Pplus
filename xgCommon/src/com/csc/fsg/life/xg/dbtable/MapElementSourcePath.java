/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.dbtable;

import org.w3c.dom.*;

/**
 * This class abstracts the Map Element Source Path table (XGMAPELP)
 * 
 * @author CT07492
 */
public class MapElementSourcePath extends MapNode {

	private static final long serialVersionUID = 1548177020830756156L;
	public static final String ELM_SRC_ELEMENT = "srcElement";
	public static final String ATTR_SOURCE_PATH = "sourcePath";
	public static final String CONSTANT_VALUE = "K";
	public static final String PATH = "P";
	public static final String GROUP = "G";

	private String sourcePath; // may contain constant value
	private String type; // values 'K' constant, 'P' path
	private MapElement parentMapElement;
	
	/**
	 * This constructor creates an empty object assuming that it will be
	 * inserted into the database.
	 */
	public MapElementSourcePath() {
		super();
		setRule(null); // set default rule
	}

	/**
	 * Returns the sourcePath.
	 * 
	 * @return String
	 */
	public String getSourcePath() {
		return sourcePath;
	}

	/**
	 * Returns the type.
	 * 
	 * @return String
	 */
	public String getType() {
		return type;
	}

	/**
	 * Returns true if the value stored in the sourcePath is a literal value (as
	 * opposed to a path)
	 * 
	 * @return boolean
	 */
	public boolean isConstant() {
		return (type.equals(CONSTANT_VALUE));
	}

	/**
	 * Sets the sourcePath.
	 * 
	 * @param sourcePath The sourcePath to set
	 */
	public void setSourcePath(String sourcePath) {
		this.sourcePath = MapElement.parseTreePath(sourcePath);
	}

	/**
	 * Sets the type.
	 * 
	 * @param type The type to set
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * Returns a String representation of the object
	 * 
	 * @return String
	 */
	public String toString() {
		StringBuffer sb = new StringBuffer("\n\t\t\t\tmapElementSourcePath: ");
		sb.append(MapElement.parseTreePath(sourcePath));
		sb.append(" type=" + type);
		return sb.toString();
	}

	public Element toXMLElement(Document mapDOM) {
		Element mapElement = mapDOM.createElement(ELM_SRC_ELEMENT);
		mapElement.setAttribute(ATTR_SOURCE_PATH, sourcePath);
		mapElement.setAttribute(ATTR_TYPE, type);

		if (rule != null) {
			if (!rule.isDefault()) {
				Element ruleElement = rule.toXMLElement(mapDOM);
				mapElement.appendChild(ruleElement);
			}
		}
		if (function != null) {
			if (!function.isDefault()) {
				Element funcElement = function.toXMLElement(mapDOM);
				mapElement.appendChild(funcElement);
			}
		}

		return mapElement;
	}

	public static MapElementSourcePath buildFromXMLElement(Element tempSrcElem) {
		MapElementSourcePath mapSrcElementObj = new MapElementSourcePath();
		mapSrcElementObj.setSourcePath(tempSrcElem.getAttribute(ATTR_SOURCE_PATH));
		mapSrcElementObj.setType(tempSrcElem.getAttribute(ATTR_TYPE));

		Rule ruleObj = null;
		Function funcObj = null;
		NodeList childTags = tempSrcElem.getChildNodes();

		for (int i = 0; i < childTags.getLength(); i++) {
			if (!(childTags.item(i) instanceof Element))
				continue;

			Element childNode = (Element) childTags.item(i);
			if (childNode.getTagName().equals(RuleFunction.ELM_RULE))
				ruleObj = (Rule) RuleFunction.buildFromXMLElement(childNode);
			if (childNode.getTagName().equals(RuleFunction.ELM_FUNCTION))
				funcObj = (Function) RuleFunction.buildFromXMLElement(childNode);
		}

		mapSrcElementObj.setRule(ruleObj);
		mapSrcElementObj.setFunction(funcObj);

		return mapSrcElementObj;
	}

	public void setParentMapElement(MapElement parentMapElement) {
		this.parentMapElement = parentMapElement;
	}

	public MapElement getParentMapElement() {
		return parentMapElement;
	}
}
