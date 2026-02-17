package com.csc.fsg.life.xg;

/**
 * XGString is a wrapper for String and char data types. It provides getType()
 * and as...() methods which return the data in the specific data type.
 */
public class XGString extends XGObject {

	private static final long serialVersionUID = 3037004654970364614L;

	/**
	 * This constructor accepts a String object
	 */
	public XGString(String obj) {
		super(obj);
	}

	/**
	 * This constructor accepts a primitive char
	 * 
	 * @param char
	 */
	public XGString(char obj) {
		super(obj);
	}

	/**
	 * This constructor accepts a Character object
	 * 
	 * @param Character
	 */
	public XGString(Character obj) {
		super(obj);
	}

	/**
	 * toString() returns a string representation of the object
	 */
	public String toString() {
		return (String) objValue;
	}
}
