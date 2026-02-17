/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.dbtable;

import java.io.*;
import java.util.*;

import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.logging.*;
import org.w3c.dom.*;
import org.xml.sax.InputSource;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.utils.XMLUtils;

/**
 * @author smunigun, CT07492
 * 
 * This class abstracts the RuleFunction table (XGRULE)
 */
public class RuleFunction extends BaseTableObject {

	private static final long serialVersionUID = 2774134410953501738L;
	public static final String ELM_FUNCTION = "function";
	public static final String ELM_RULE = "rule";
	
	// Type
	public static final String RULE = "R";
	public static final String FUNCTION = "F";

	// Rule Levels
	public static final String MAP_RULE = "M";
	public static final String FILE_RULE = "F";
	public static final String MAP_ELEM_RULE = "L";
	public static final String DEFAULT_RULE = "D";
	public static final String CUSTOM_RULE = "C";
	public static final String ERROR_RULE = "E";
	public static final String SERVICE_RULE = "W";

	// Complex Indicator
	public static final String SIMPLE = "S";
	public static final String COMPLEX = "C";

	protected String name;
	protected String handlerClassName;
	protected String type; // values 'R' (Rule), 'F' (Function)
	protected String ruleLevel = ""; // values 'F' (File) 'M' (Map)
	protected boolean isComplex;
	protected String description;

	// XML of expression.
	protected String expression;
	protected Set<String> usedPaths;
	protected Set<String> invalidPaths;
	private Map<String, RuleFunction> innerFunctions = new HashMap<String, RuleFunction>();
	
	
	public Map<String, RuleFunction> getInnerFunctions() {
		return innerFunctions;
	}
	public Set<String> getInvalidPaths() {
		// add inner function(s) invalid paths
		addInvalidPathsFromInnerFuncs(this);
		return invalidPaths;
	}
	private void addInvalidPathsFromInnerFuncs(RuleFunction ruleFunction) {
			for (RuleFunction inner : ruleFunction.getInnerFunctions().values()) {
			if (invalidPaths == null)
				invalidPaths = new HashSet<String>();
			if (inner.getInvalidPaths() != null)
				invalidPaths.addAll(inner.getInvalidPaths());
			addInvalidPathsFromInnerFuncs(inner);
			}
	}
	public Set<String> getUsedPaths() {
		return usedPaths;
	}
	public void addInvalidPath(String path){
		if( invalidPaths == null )
			invalidPaths = new HashSet<String>();
		invalidPaths.add(path);
	}
	

	/**
	 * This constructor creates an empty object assuming that it will be
	 * inserted into the database.
	 */
	public RuleFunction() {

		super();
	}

	/**
	 * This constructor creates the default Rule instance
	 */
	public RuleFunction(boolean createFromDB) {

		super(true);
	}

	/**
	 * This constructor creates an fully populated object from the database
	 * table model. If changes are made, the status must be manually updated.
	 */
	public RuleFunction(Integer id, String name, String classPath,
			String expression, String type, String ruleLevel, boolean isComplex) {

		super(true);
		setName(name);
		setHandlerClassName(classPath);
		setExpression(expression);
		setType(type);
		setRuleLevel(ruleLevel);
		setIsComplex(isComplex);
	}

	/**
	 * Returns the handlerClassName.
	 * 
	 * @return String
	 */
	public String getHandlerClassName() {

		return handlerClassName;
	}

	/**
	 * Returns the expression used to build the dynamic class
	 * 
	 * @return String
	 */
	public String getExpression() {

		return expression;
	}

	/**
	 * Returns the isComplex.
	 * 
	 * @return boolean
	 */
	public boolean isComplex() {

		return isComplex;
	}

	/**
	 * Returns true if the ruleLevel is DEFAULT_RULE.
	 * 
	 * @return boolean
	 */
	public boolean isDefault() {

		return (ruleLevel.equals(Rule.DEFAULT_RULE));
	}

	/**
	 * Returns the name.
	 * 
	 * @return String
	 */
	public String getName() {

		return name;
	}

	/**
	 * Returns the ruleLevel.
	 * 
	 * @return String
	 */
	public String getRuleLevel() {

		return ruleLevel;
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
	 * Sets the handlerClassName.
	 * 
	 * @param handlerClassName The handlerClassName to set
	 */
	public void setHandlerClassName(String classPath) {

		this.handlerClassName = classPath;
	}

	/**
	 * Sets the expression used to build the dynamic Java class
	 * 
	 * @param expression The expression to set
	 */
	public void setExpression(String expression) {

		this.expression = expression;
	}

	/**
	 * Sets the isComplex.
	 * 
	 * @param isComplex The isComplex to set
	 */
	public void setIsComplex(boolean isComplex) {

		this.isComplex = isComplex;
	}

	/**
	 * Sets the name.
	 * 
	 * @param name The name to set
	 */
	public void setName(String name) {

		this.name = name;
	}

	/**
	 * Sets the ruleLevel.
	 * 
	 * @param ruleLevel The ruleLevel to set
	 */
	public void setRuleLevel(String ruleType) {

		this.ruleLevel = ruleType;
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

		StringBuffer sb = new StringBuffer("\n\t\t\t\trulefunction: ");
		sb.append(" identifier=" + handlerClassName);
		sb.append(" label=" + name);
		sb.append(" type=" + type);
		sb.append(" ruleType=" + ruleLevel);
		sb.append(" isComplex=" + isComplex);
		sb.append(" classPath=" + handlerClassName);
		sb.append(" expression=" + expression);
		return sb.toString();
	}

	public Element toXMLElement(Document mapDOM) {
		return toXMLElement(mapDOM, false);
	}
	public Element toXMLElement(Document mapDOM, boolean includeExpression) {
		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
		Element ruleElement = mapDOM.createElement(type.equals(RULE) ? ELM_RULE
				: ELM_FUNCTION);
		ruleElement.setAttribute(ATTR_LABEL, name);
		ruleElement.setAttribute(ATTR_TYPE, type);
		ruleElement.setAttribute(ATTR_RULE_LEVEL, ruleLevel);
		ruleElement.setAttribute(ATTR_IS_COMPLEX, (isComplex ? "Y" : "N"));
		ruleElement.setAttribute(ATTR_HANDLER_CLASS, handlerClassName);

		if (includeExpression) {
			try {

				if (expression != null) {
					if (!name.equals("NO RULE") ) {
						StringReader reader = new StringReader(expression);
						InputSource is = new InputSource(reader);
						XMLUtils xmlUtils = XMLUtils.getInstance();
						Document doc = xmlUtils.getDocumentBuilder().parse(is);
						Element expressionAsElement = doc.getDocumentElement();
						Element clonedNode = (Element) mapDOM.importNode(expressionAsElement, true);
						ruleElement.appendChild(clonedNode);
					}
				}
			} catch (Exception e) {
				log.error("", e);
			}
		}
		return ruleElement;
	}

	public static RuleFunction buildFromXMLElement(Element ruleElement) {
		return buildFromXMLElement(ruleElement,false);
	}
	public static RuleFunction buildFromXMLElement(Element ruleElement, boolean includeExpression) {
		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
		boolean isRule = ruleElement.getAttribute(ATTR_TYPE).equals("R");
		RuleFunction ruleFunctionObj = null;
		if (isRule)
			ruleFunctionObj = new Rule();
		else
			ruleFunctionObj = new Function();

		ruleFunctionObj.setName(ruleElement.getAttribute(ATTR_LABEL));
		ruleFunctionObj.setType(ruleElement.getAttribute(ATTR_TYPE));
		ruleFunctionObj.setRuleLevel(ruleElement.getAttribute(ATTR_RULE_LEVEL));
		ruleFunctionObj.setIsComplex(ruleElement.getAttribute(ATTR_IS_COMPLEX).equals("Y"));
		ruleFunctionObj.setHandlerClassName(ruleElement.getAttribute(ATTR_HANDLER_CLASS));

		if( includeExpression ){
			NodeList atualExpressionNodes = ruleElement.getElementsByTagName(ELM_EXPRESSION);
			if (atualExpressionNodes.getLength() != 0) {
				Element actualExpressElem = (Element) atualExpressionNodes.item(0);
				StringWriter sw = new StringWriter();
				try {
					DOMSource source = new DOMSource(actualExpressElem);
	
					StreamResult result = new StreamResult(sw);
					
					XMLUtils xmlUtils = XMLUtils.getInstance();
					xmlUtils.getTransformer().setOutputProperty("indent", "yes");
					xmlUtils.getTransformer().transform(source, result);
				} catch (Exception e) {
					log.error("", e);
				}
				ruleFunctionObj.setExpression(sw.toString());
			}
		}

		return ruleFunctionObj;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {

		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {

		this.description = description;
	}
	public void setUsedPaths(HashSet<String> usedPaths) {
		this.usedPaths = usedPaths;
	}
	public void addInnerComplexFunction(RuleFunction innerRuleFunction) {
		innerFunctions.put(innerRuleFunction.getName(),innerRuleFunction);
	}
}
