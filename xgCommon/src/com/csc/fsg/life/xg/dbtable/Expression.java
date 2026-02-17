/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.dbtable;

import java.util.*;
import javax.xml.parsers.*;
import java.io.*;

import org.w3c.dom.*;
import org.xml.sax.*;

import com.csc.fsg.life.common.Constants;

/**
 * A class representing an expression.
 */
public class Expression {

	private String func = "";
	private boolean isTransformation = true;
	private Expression parent = null;
	private List<Parameter> params = new ArrayList<Parameter>();

	/**
	 * Create an anonymous expression.
	 */
	public Expression() {
	}

	/**
	 * Create a new expression.
	 * 
	 * @param function The function name that is this expression.
	 */
	public Expression(String function) {
		this.func = function;
	}

	/**
	 * Set this function to be a translation.
	 */
	public void setTranslation() {
		isTransformation = false;
	}

	public String getFuncType() {
		if (isTransformation) {
			return Constants.TRANSFORMATION;
		}
		return Constants.TRANSLATION;
	}

	private void setFuncType(String type) {
		if (type.equals(Constants.TRANSFORMATION)) {
			isTransformation = true;
		} else {
			isTransformation = false;
		}
	}

	/**
	 * If the function doesn't have a name it is anonymous.
	 */
	public boolean isAnonymous() {
		return func.equals("");
	}

	/**
	 * Determine the precedence of two expressions.
	 */
	public boolean isHigherPrecedence(Expression e) {

		int e1 = getPrecedenceNumber();
		int e2 = e.getPrecedenceNumber();
		if (e1 < e2) {
			return true;
		}
		return false;
	}

	public int getPrecedenceNumber() {
		// Follows Java precedence rules.
		if (isMultiplicative()) {
			return 2;
		}
		if (isAdditive()) {
			return 3;
		}
		if (isRelational()) {
			return 4;
		}
		if (isEquality()) {
			return 5;
		}
		if (isAnd()) {
			return 6;
		}
		if (isOr()) {
			return 7;
		}

		// Default, for regular function.
		return 1;
	}

	/**
	 * Is this a math function? Math functions are for computation (+, -, etc).
	 */
	public boolean isMath() {
		return (isMultiplicative() || isAdditive());
	}

	public boolean isMultiplicative() {
		return (func.equals("/") || func.equals("*"));
	}

	public boolean isAdditive() {
		return (func.equals("+") || func.equals("-"));
	}

	/**
	 * Is this a logic function? Logic functions are for rules
	 * 
	 * <pre>
	 *  (And, Or, &lt;, &gt;, etc).
	 * </pre>
	 */
	public boolean isLogic() {
		return (isAnd() || isOr() || isRelational() || isEquality());
	}

	public boolean isAnd() {
		return func.equals("AND");
	}

	public boolean isOr() {
		return func.equals("OR");
	}

	public boolean isEquality() {
		return (func.equals("==") || func.equals("!="));
	}

	/**
	 * Relational functions are:
	 * 
	 * <pre>
	 *  &lt; &gt; &lt;= &gt;=
	 * </pre>
	 */
	public boolean isRelational() {
		return (func.equals("<") || func.equals(">") || func.equals("<=") || func.equals(">="));
	}

	public String getFuncName() {
		if (func.equals("+")) {
			return "Sum";
		}
		if (func.equals("-")) {
			return "Subtract";
		}
		if (func.equals("/")) {
			return "Divide";
		}
		if (func.equals("*")) {
			return "Multiply";
		}
		if (func.equals("AND")) {
			return "And";
		}
		if (func.equals("OR")) {
			return "Or";
		}
		if (func.equals("<")) {
			return "LessThan";
		}
		if (func.equals(">")) {
			return "GreaterThan";
		}
		if (func.equals("<=")) {
			return "LessThanOrEquals";
		}
		if (func.equals(">=")) {
			return "GreaterThanOrEquals";
		}
		if (func.equals("==")) {
			return "Equals";
		}
		if (func.equals("!=")) {
			return "NotEquals";
		}
		return func;
	}

	/**
	 * Gets the function name of this expression.
	 */
	public String getName() {
		return func;
	}

	public void setName(String function) {
		this.func = function;
	}

	/**
	 * Gets the parameters of that expression.
	 */
	public List<Parameter> getParams() {
		return params;
	}

	/**
	 * Set by the Expression class when a parameter is added.
	 */
	private void setParent(Expression parentExp) {
		this.parent = parentExp;
	}

	public void addParam(Parameter p) {
		params.add(p);
		p.setParent(this);

		// Set the expression parent if the parameter
		// is an expression.
		if (p.isExpression()) {
			Expression e = (Expression) p.getValue();
			e.setParent(this);
		}
	}

	public void removeParams() {
		// Remove parameter references.
		for (Parameter element : params) {
			Parameter p = element;
			p.setParent(null);

			if (p.isExpression()) {
				Expression e = (Expression) p.getValue();
				e.setParent(null);
			}
		}

		// Create a new list.
		params = new ArrayList<Parameter>();
	}

	/**
	 * Removes the last paraemter and returns it.
	 */
	public Parameter removeLastParam() {
		return removeParam(params.size() - 1);
	}

	/**
	 * Removes the specified paremter number and returns it.
	 */
	public Parameter removeParam(int num) {
		Parameter p = params.get(num);
		p.setParent(null);

		if (p.isExpression()) {
			Expression e = (Expression) p.getValue();
			e.setParent(null);
		}
		params.remove(num);
		return p;
	}

	public Expression getParent() {
		return parent;
	}

	/**
	 * Get the root expression.
	 */
	public Expression getRoot() {
		if (parent == null) {
			return this;
		}
		return parent.getRoot();
	}

	/**
	 * Turns this expression into XML.
	 */
	public String toXML() {
		return toXML("");
	}

	public String toXML(String indent) {
		StringBuffer xml = new StringBuffer();

		xml.append(indent);
		xml.append("<expression name=\"" + func + "\" ");
		xml.append("type=\"" + getFuncType() + "\" " + ">");

		String pIndent = indent;
		for (Parameter element : params) {
			Parameter p = element;
			xml.append(p.toXML(pIndent));
		}
		xml.append(indent);
		xml.append("</expression>");

		return xml.toString();
	}
	
	public String toDisplayString(String indent) {
		StringBuffer xml = new StringBuffer();
		xml.append(getFuncName()).append("\n");

		for (Parameter element : params) {
			Parameter p = element;
			xml.append(p.toDisplayString(indent));
		}
		return xml.toString();
	}

	/**
	 * Helper class to provide a in/out int parameter.
	 */
	private static class MutableInt {

		public int val = 0;
	}
	
	/**
	 * Turns this expression into Java Code.
	 */
	private static String INDENT = "     ";

	public String toCode(boolean rule) {
		String resultVar = "result";
		StringBuffer code = new StringBuffer();
		code.append(toCode(resultVar, new MutableInt(), new MutableInt()));
		code.append(Constants.NEXTLINE);
		code.append(Constants.TAB);
		code.append(Constants.TAB);
		code.append(Constants.TAB);
		if (rule) {
			code.append("return BaseTransformation.getBoolean(" + resultVar + ");");
		} else {
			code.append("return " + resultVar + ";");
		}
		code.append(Constants.NEXTLINE);
		return code.toString();
	}

	private String toCode(String resultVar, MutableInt exprNum,
			MutableInt variableNum) {
		StringBuffer code = new StringBuffer();
		int thisExprNum = exprNum.val;
		exprNum.val++;

		// First build any parameters that are expressions.
		int paramNum = 1;
		for (Parameter param: params) {
			String exprVar = "param" + thisExprNum + "_" + paramNum;
			Parameter p = param;
			if (p.isExpression()) {
				Expression expr = (Expression) p.getValue();
				code.append(expr.toCode(exprVar, exprNum, variableNum));
				code.append("\n");
			}
			paramNum++;
		}
		// Now build the parameters for this expression.
		String listVar = "params" + thisExprNum;
		code.append(INDENT + "ArrayList " + listVar + " = new ArrayList();\n");
		paramNum = 1;
		
		for (Parameter param: params) {

			String paramVar = "param" + thisExprNum + "_" + paramNum;
			Parameter p = param;
			String pValue;
			if (p.isExpression()) {
				pValue = paramVar;
			} else if (p.isVariable()) {
				int thisVariableNum = variableNum.val;
				variableNum.val++;

				pValue = "paramList.get(" + thisVariableNum + ")";
			} else {
				// Trim and quote value if necessary.
				String val = p.getQuotedValue();
				pValue = val;

				if (p.isPath()) {
					if (isTransformation) {
						pValue = "context.findNodes(" + val + ")";
					} else {
						// Translation cannot perform list processing so
						// we need to grab the first element of the list
						// returned here.
						code.append(INDENT + "List " + paramVar + " = ");
						code.append("context.findNodes(" + val + ");\n");

						// Write code to grab first element of list.
						pValue = paramVar + ".get(0)";
					}
				}
			}

			code.append(INDENT + listVar + ".add(" + pValue + ");\n");
			paramNum++;
		}
		// Now invoke the expression.
		resultVar = "Object " + resultVar + " = ";

		code.append(INDENT + resultVar + getFuncName());
		if (isTransformation) {
			code.append(".process(context, " + listVar + ");\n");
		} else {
			code.append(".process(" + listVar + ");\n");
		}

		return code.toString();
	}

	/**
	 * Creates an expression from an XML string.
	 */
	public static Expression parse(String exp) throws SAXException,
			IOException, ParserConfigurationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();

		StringReader reader = new StringReader(exp);
		InputSource is = new InputSource(reader);
		Document doc = builder.parse(is);
		return parse(doc);
	}

	public static Expression parse(Document doc) throws SAXException {
		Element root = doc.getDocumentElement();
		Expression e = parseExpression(root);
		return e;
	}

	/**
	 * Parses an expression element into an Expression object.
	 */
	public static Expression parseExpression(Element e) throws SAXException {
		// Get the expression function.
		String func = e.getAttribute("name");
		Expression expr = new Expression(func);

		String functype = e.getAttribute("type");
		expr.setFuncType(functype);

		// Get the expression parameters.
		NodeList children = e.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);

			if (nextChild instanceof Element) {
				Parameter p = parseParameter((Element) nextChild);
				expr.addParam(p);
			}
		}

		return expr;
	}

	/**
	 **/
	private static Parameter parseParameter(Element e) throws SAXException {
		// Get the parameter type.
		String typ = e.getAttribute("type");
		Parameter p = null;
		if (typ.equals(Parameter.EXPRESSION)) {
			// Find the sole element child.
			Element childExprElement = null;
			NodeList children = e.getChildNodes();
			for (int i = 0; i < children.getLength(); i++) {
				Node nextChild = children.item(i);
				if (nextChild instanceof Element) {
					childExprElement = (Element) nextChild;
					break;
				}
			}

			// Error check.
			if (childExprElement == null) {
				throw new SAXException(
						"Expression parameter with no expression element.");
			}

			// Create the child expression.
			Expression childExpr = parseExpression(childExprElement);
			p = new Parameter(childExpr);
		} else if (typ.equals(Parameter.CONSTANT)) {
			String value = getValue(e);
			p = new Parameter(false, value);
		} else if (typ.equals(Parameter.PATH)) {
			String value = getValue(e);
			p = new Parameter(true, value);
		} else if (typ.equals(Parameter.VARIABLE)) {
			String value = getValue(e);
			String datatype = e.getAttribute("datatype");
			p = new Parameter(value, datatype);
		} else {
			throw new SAXException("Invalid parameter type: " + typ);
		}
		return p;
	}

	/**
	 * Gets the text value of an element.
	 */
	private static String getValue(Element e) {
		NodeList children = e.getChildNodes();
		String value = "";
		for (int j = 0; j < children.getLength(); j++) {
			Node child = children.item(j);
			if (child.getNodeType() == Node.TEXT_NODE) {
				value += child.getNodeValue();
			}
		}
		return value.trim();
	}
	
}
