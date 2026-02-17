/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.util;

/**
 * This class represents name - value pairs.
 * 
 * @version pre-alpha
 * @author Peter Santoro
 */

public final class NVPair {

	public String _name;

	public String _value;

	private boolean _selected;

	/**
	 * Constructor NVPair
	 * 
	 * @param name
	 * @param value
	 */

	public NVPair(String name, String value) {
		this(name, value, false);
	}

	/**
	 * Constructor NVPair
	 * 
	 * @param name
	 * @param value
	 * @param selected
	 */

	public NVPair(String name, String value, boolean selected) {

		_name = name;
		_value = value;
		_selected = selected;
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {
		return _name;
	}

	/**
	 * Method getName
	 * 
	 * @return
	 */

	public String getName() {
		return _name;
	}

	/**
	 * Method setName
	 * 
	 * @param s
	 */

	public void setName(String s) {
		_name = s;
	}

	/**
	 * Method getValue
	 * 
	 * @return
	 */

	public String getValue() {
		return _value;
	}

	/**
	 * Method setValue
	 * 
	 * @param s
	 */

	public void setValue(String s) {
		_value = s;
	}

	/**
	 * Method isSelected
	 * 
	 * @return
	 */

	public boolean isSelected() {
		return _selected;
	}

	/**
	 * Method toHTML
	 * 
	 * @return
	 */

	public String toHTML() {

		StringBuffer sb = new StringBuffer(80);

		sb.append("<OPTION");

		if (_selected) {
			sb.append(" SELECTED");
		}

		sb.append(" VALUE=\"");
		sb.append(_value);
		sb.append("\">");
		sb.append(_name);
		sb.append("</OPTION>");

		return sb.toString();
	}

}
