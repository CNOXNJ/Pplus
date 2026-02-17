/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.dbtable;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * A parameter has two parts: a type and a value.
 */
public class Parameter {

	// Possible types.
	private String type;
	public static final String EXPRESSION = "E";
	public static final String CONSTANT = "C";
	public static final String PATH = "P";
	public static final String VARIABLE = "V";
	
	// Parameter value.
	private Object value;

	// For variable parameters:
	private String dataType;

	// Parent expression. The expression this is a parameter for.
	private Expression parent;

	/**
	 * Constructor for a parameter that is a path or a constant.
	 */
	public Parameter(boolean path, String value) {
		this.value = value;
		if (path)
			type = PATH;
		else
			type = CONSTANT;
	}

	/**
	 **/
	public Parameter(String value, String dt) {
		type = VARIABLE;
		this.value = value;
		dataType = dt;
	}

	/**
	 * Constructor for a parameter that is an expression.
	 */
	public Parameter(Expression e) {
		value = e;
		type = EXPRESSION;
	}

	public String getType() {
		return type;
	}

	public String getDataType() {
		return dataType;
	}

	public boolean isPath() {
		return type.equals(PATH);
	}

	public boolean isConstant() {
		return type.equals(CONSTANT);
	}

	public boolean isExpression() {
		return type.equals(EXPRESSION);
	}

	public boolean isVariable() {
		return type.equals(VARIABLE);
	}

	public Object getValue() {
		return value;
	}

	public String getQuotedValue() {
		// Trim and quote value if necessary.
		String val = getValue().toString();
		val = val.trim();
		if (val.startsWith("\"") == false)
			val = "\"" + val + "\"";
		return val;
	}

	/**
	 * Set by the Expression class when a parameter is added.
	 */
	void setParent(Expression parent) {
		this.parent = parent;
	}

	/**
	 * Turns this paramter into XML.
	 */
	public String toXML(String indent) {
		StringBuffer xml = new StringBuffer();

		xml.append(indent);
		xml.append("<param type=\"" + type + "\" ");

		if (type.equals(VARIABLE)) {
			xml.append("datatype=\"" + dataType + "\" ");
		}

		xml.append(">");

		if (isExpression()) {
			xml.append(((Expression) value).toXML(indent));
		} else {
			xml.append(indent);
			xml.append(value.toString());
		}

		xml.append(indent);
		xml.append("</param>");

		return xml.toString();
	}

	public String toDisplayString(String indent) {
		StringBuffer xml = new StringBuffer();
		xml.append(indent);
		StringBuffer sb = new StringBuffer();
		sb.append(" |");
		for (int i = 0; i < 4; i++) {
			sb.append(" ");
		}
		indent = sb.append(indent).toString();
		if (type.equals(VARIABLE)) {
			//log.info("Dont know what to do here");
		}
		if (isExpression()) {
			xml.append(((Expression) value).toDisplayString(indent));
		} else {
			xml.append(value.toString());
			xml.append("\n");
		}
		return xml.toString();
	}
}
