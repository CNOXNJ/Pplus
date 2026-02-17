/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.dbtable;

import java.io.*;

import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.logging.*;
import org.w3c.dom.*;
import org.xml.sax.InputSource;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * This class abstracts the function table (XGFUNC) which holds primitive
 * transformation and translation functions
 */
public class Primitive extends BaseTableObject {

	private static final long serialVersionUID = -7225901406117376905L;
	public static final String TRANSFORM_FUNCTION = "X";
	public static final String TRANSLATE_FUNCTION = "L";

	// XML Elements
	public static final String ELM_TRANSFORMATION = "transformation";
	public static final String ELM_TRANSLATION = "translation";

	private Integer id;
	private String label;
	private String type; // values 'X' (Transformation), 'L' (Translation)
	private boolean isComplex;
	private String handlerClassPath;
	private String expressionClass;
	private Object handlerClass;
	private String description;

	private TranslationModel translationModel;

	/**
	 * This constructor creates an empty object assuming that it will be
	 * inserted into the database.
	 */
	public Primitive() {
		super();
	}

	/**
	 * This constructor creates an fully populated object from the database
	 * table model for Transformation functions. If changes are made, the status
	 * must be manually updated.
	 */
	public Primitive(Integer id, String label, String type, String complexInd, String handlerClass, String expressionClass,
			String description) {
		super(true);
		setId(id);
		setLabel(label);
		setType(type);
		setIsComplex(complexInd.equals("C"));
		setHandlerClassPath(handlerClass);
		setExpressionClass(expressionClass);
		setDescription(description);
		this.description = description;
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
	 * Returns the handlerClass.
	 * 
	 * @return Class
	 */
	public Object getHandlerClass() {
		return handlerClass;
	}

	/**
	 * Returns the handlerClassName.
	 * 
	 * @return String
	 */
	public String getHandlerClassPath() {
		return handlerClassPath;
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
	 * Returns the isComplex.
	 * 
	 * @return boolean
	 */
	public boolean isComplex() {
		return isComplex;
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
	 * Returns the type.
	 * 
	 * @return String
	 */
	public String getType() {
		return type;
	}

	/**
	 * Sets the description.
	 * 
	 * @param description
	 *            The description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * Sets the handlerClass.
	 * 
	 * @param handlerClass
	 *            The handlerClass to set
	 */
	public void setHandlerClass(Object handlerClass) {
		this.handlerClass = handlerClass;
	}

	/**
	 * Sets the handlerClassName.
	 * 
	 * @param handlerClassName
	 *            The handlerClassName to set
	 */
	public void setHandlerClassPath(String handlerClassPath) {
		this.handlerClassPath = handlerClassPath;
	}

	/**
	 * Sets the id.
	 * 
	 * @param id
	 *            The id to set
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * Sets the isComplex.
	 * 
	 * @param isComplex
	 *            The isComplex to set
	 */
	public void setIsComplex(boolean isComplex) {
		this.isComplex = isComplex;
	}

	/**
	 * Sets the label.
	 * 
	 * @param label
	 *            The label to set
	 */
	public void setLabel(String label) {
		this.label = label;
	}

	/**
	 * Sets the type.
	 * 
	 * @param type
	 *            The type to set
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
		StringBuffer sb = new StringBuffer("primitive: ");
		sb.append(" function id=" + id);
		sb.append(" label=" + label);
		sb.append(" type=" + type);
		sb.append(" isComplex=" + isComplex);
		sb.append(" expressionClass=" + expressionClass);
		sb.append(" description=" + description);
		return sb.toString();
	}

	public String getExpressionClass() {
		return expressionClass;
	}

	public void setExpressionClass(String expressionClass) {
		this.expressionClass = expressionClass;
	}

	public Element toXMLElement(Document mapDOM, boolean includeExpression) {
		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
		boolean isTransformation = type.equals(TRANSFORM_FUNCTION);
		if (!isTransformation && includeExpression && (translationModel != null))
			return translationModel.toXMLElement(mapDOM);

		Element funcElement = mapDOM.createElement(isTransformation ? ELM_TRANSFORMATION : ELM_TRANSLATION);
		funcElement.setAttribute(ATTR_LABEL, label);
		funcElement.setAttribute(ATTR_TYPE, type);
		funcElement.setAttribute(ATTR_DESCRIPTION, description);
		funcElement.setAttribute(ATTR_IS_COMPLEX, (isComplex ? "Y" : "N"));
		funcElement.setAttribute(ATTR_HANDLER_CLASS, handlerClassPath);

		if (includeExpression) {
			try {
				DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
				DocumentBuilder builder = factory.newDocumentBuilder();

				if (isComplex && (expressionClass != null)) {
					StringReader reader = new StringReader(expressionClass);
					InputSource is = new InputSource(reader);
					Document doc = builder.parse(is);
					Element expressionAsElement = doc.getDocumentElement();
					Element clonedNode = (Element) mapDOM.importNode(expressionAsElement, true);
					funcElement.appendChild(clonedNode);
				}
			} catch (Exception e) {
				log.error("", e);
			}
		}
		return funcElement;
	}

	public static Primitive buildFromXMLElement(Element ruleElement, boolean includeExpression) {
		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
		Primitive funcObj = new Primitive();
		funcObj.setLabel(ruleElement.getAttribute(ATTR_LABEL));
		funcObj.setType(ruleElement.getAttribute(ATTR_TYPE));
		funcObj.setDescription(ruleElement.getAttribute(ATTR_DESCRIPTION));
		funcObj.setIsComplex(ruleElement.getAttribute(ATTR_IS_COMPLEX).equals("Y"));
		funcObj.setHandlerClassPath(ruleElement.getAttribute(ATTR_HANDLER_CLASS));

		if (funcObj.getType().equals(Primitive.TRANSLATE_FUNCTION) && includeExpression) {
			TranslationModel model = TranslationModel.buildFromXMLElement(ruleElement);
			funcObj.setTranslationModel(model);
		} else if (includeExpression) {
			NodeList atualExpressionNodes = ruleElement.getElementsByTagName(ELM_EXPRESSION);
			if (atualExpressionNodes.getLength() != 0) {
				Element actualExpressElem = (Element) atualExpressionNodes.item(0);
				StringWriter sw = new StringWriter();
				try {
					TransformerFactory tFactory = TransformerFactory.newInstance();
					Transformer transformer = tFactory.newTransformer();

					DOMSource source = new DOMSource(actualExpressElem);

					StreamResult result = new StreamResult(sw);
					transformer.setOutputProperty("indent", "yes");
					transformer.transform(source, result);
				} catch (Exception e) {
					log.error("", e);
				}
				funcObj.setExpressionClass(sw.toString());
			}
		}
		return funcObj;
	}
	
	public RuleFunction createRuleFunction(){
		RuleFunction ruleFunctionObj = new Function();

		ruleFunctionObj.setName(label);
		ruleFunctionObj.setType(type);
		ruleFunctionObj.setIsComplex(isComplex);
		ruleFunctionObj.setHandlerClassName(handlerClassPath);
		ruleFunctionObj.setExpression(expressionClass);

		return ruleFunctionObj;
	}

	public static Primitive createPrimitive(RuleFunction rf){
		Primitive funcObj = new Primitive();
		funcObj.setLabel(rf.getName());
		funcObj.setType(rf.getType());
		funcObj.setDescription(rf.getDescription());
		funcObj.setIsComplex(rf.isComplex());
		funcObj.setHandlerClassPath(rf.getHandlerClassName());
		funcObj.setExpressionClass(rf.getExpression());
		return funcObj;
	}

	public TranslationModel getTranslationModel() {
		return translationModel;
	}

	public void setTranslationModel(TranslationModel translationModel) {
		this.translationModel = translationModel;
	}

}
