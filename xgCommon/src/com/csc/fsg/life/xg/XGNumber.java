package com.csc.fsg.life.xg;

/**
 * XGNumber is a wrapper for numeric data types including primitives. It
 * provides getType() and as...() methods which return the numeric in the
 * specific data type.
 */
public class XGNumber extends XGObject {

	private static final long serialVersionUID = 2316027765648198283L;

	/**
	 * This constructor accepts an object of Interface Number and a data type as
	 * an integer conforming the values defined in XGDataTypes.java
	 * 
	 * @param Number
	 * @param int
	 */
	public XGNumber(Number obj, int type) {
		super(obj, type);
	}

	/**
	 * This constructor accepts a primitive byte
	 * 
	 * @param byte
	 */
	public XGNumber(byte obj) {
		super(obj);
	}

	/**
	 * This constructor accepts a primitive short
	 * 
	 * @param short
	 */
	public XGNumber(short obj) {
		super(obj);
	}

	/**
	 * This constructor accepts a primitive int
	 * 
	 * @param int
	 */
	public XGNumber(int obj) {
		super(obj);
	}

	/**
	 * This constructor accepts a primitive long
	 * 
	 * @param long
	 */
	public XGNumber(long obj) {
		super(obj);
	}

	/**
	 * This constructor accepts a primitive double
	 * 
	 * @param double
	 */
	public XGNumber(double obj) {
		super(obj);
	}
}
