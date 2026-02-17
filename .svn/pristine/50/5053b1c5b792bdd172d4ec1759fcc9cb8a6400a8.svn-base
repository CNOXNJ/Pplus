/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg;

import java.io.Serializable;
import java.util.Calendar;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.function.transformations.ConvertDate;
import com.csc.fsg.life.xg.utils.*;

/**
 * XGObject is a superclass for specific classes which wrap String, Boolean, and
 * numeric data types. These data type wrapper classes will be used at runtime
 * (mapping engine) to map data from source elements to target elements or
 * functions.
 * 
 * @author CT07492
 */
public class XGObject implements Serializable, Comparable<XGObject> {

	private static final long serialVersionUID = 7111716809012597006L;
	protected Object objValue;
	protected int type;

	/**
	 * This constructor accepts an Object type
	 * 
	 * @param Object obj
	 */
	public XGObject(Object obj) {
		objValue = obj;
		setType(Datatypes.OBJECT);
	}

	/**
	 * This constructor accepts a String object
	 * 
	 * @param String obj
	 */
	public XGObject(String obj) {
		objValue = obj;
		setType(Datatypes.STRING);
	}

	/**
	 * This constructor accepts a primitive char
	 * 
	 * @param char
	 */
	public XGObject(char obj) {
		Character obj1 = Character.valueOf(obj);
		objValue = obj1.toString();
		setType(Datatypes.CHAR);
	}

	/**
	 * This constructor accepts a Character object
	 * 
	 * @param Character
	 */
	public XGObject(Character obj) {
		objValue = obj.toString();
		setType(Datatypes.CHARACTER_OBJ);
	}

	/**
	 * This constructor accepts a Boolean object
	 */
	public XGObject(Boolean obj) {
		objValue = obj;
		setType(Datatypes.BOOLEAN_OBJ);
	}

	/**
	 * This constructor accepts a primitive boolean
	 * 
	 * @param boolean
	 */
	public XGObject(boolean obj) {
		objValue = BooleanConstants.valueOf(obj);
		setType(Datatypes.BOOLEAN);
	}

	/**
	 * This constructor accepts an object of Interface Number
	 * 
	 * @param Number
	 */
	public XGObject(Number obj) {
		objValue = obj;
		String className = ((Class<? extends Number>) obj.getClass()).getName();
		String type = (className.substring(className.lastIndexOf(".") + 1));
		if (type.equals(Constants.BYTE_OBJ)) {
			setType(Datatypes.BYTE_OBJ);
		} else if (type.equals(Constants.SHORT_OBJ)) {
			setType(Datatypes.SHORT_OBJ);
		} else if (type.equals(Constants.INTEGER_OBJ)) {
			setType(Datatypes.INTEGER_OBJ);
		} else if (type.equals(Constants.LONG_OBJ)) {
			setType(Datatypes.LONG_OBJ);
		} else if (type.equals(Constants.FLOAT_OBJ)) {
			setType(Datatypes.FLOAT_OBJ);
		} else if (type.equals(Constants.DOUBLE_OBJ)) {
			setType(Datatypes.DOUBLE_OBJ);
		}
	}

	/**
	 * This constructor accepts an object of Interface Number and a data type as
	 * an integer conforming the values defined in XGDataTypes.java
	 * 
	 * @param Number
	 * @param int
	 */
	public XGObject(Number obj, int type) {
		objValue = obj;
		setType(type);
	}

	/**
	 * This constructor accepts a primitive byte
	 * 
	 * @param byte
	 */
	public XGObject(byte obj) {
		objValue = Converter.wrapPrimitive(obj);
		setType(Datatypes.BYTE);
	}

	/**
	 * This constructor accepts a primitive short
	 * 
	 * @param short
	 */
	public XGObject(short obj) {
		objValue = Converter.wrapPrimitive(obj);
		setType(Datatypes.SHORT);
	}

	/**
	 * This constructor accepts a primitive int
	 * 
	 * @param int
	 */
	public XGObject(int obj) {
		objValue = Converter.wrapPrimitive(obj);
		setType(Datatypes.INT);
	}

	/**
	 * This constructor accepts a primitive long
	 * 
	 * @param long
	 */
	public XGObject(long obj) {
		objValue = Converter.wrapPrimitive(obj);
		setType(Datatypes.LONG);
	}

	/**
	 * This constructor accepts a primitive double
	 * 
	 * @param double
	 */
	public XGObject(double obj) {
		objValue = Converter.wrapPrimitive(obj);
		setType(Datatypes.DOUBLE);
	}

	/**
	 * Method setType() sets the passed data type, which should conform to
	 * Datatypes.java
	 * 
	 * @param type datatype
	 */
	protected void setType(int type) {
		this.type = type;
	}

	/**
	 * getType() returns
	 */
	public int getType() {
		return type;
	}

	/**
	 * Returns the value as a primitive char.
	 * 
	 * @return char
	 */
	public char charValue() {
		return ((String) objValue).charAt(0);
	}

	/**
	 * Returns the value as a Boolean.
	 * 
	 * @return Boolean
	 */
	public Boolean booleanObject() {
		return (Boolean) objValue;
	}

	/**
	 * Returns the value as a primitive boolean.
	 * 
	 * @return boolean
	 */
	public boolean booleanValue() {
		return ((Boolean) objValue).booleanValue();
	}

	/**
	 * Returns the value as a Number.
	 * 
	 * @return Number
	 */
	public Number numberValue() {
		return (Number) objValue;
	}

	/**
	 * Returns the value as a primitive byte.
	 * 
	 * @return byte
	 */
	public byte byteValue() {
		return ((Number) objValue).byteValue();
	}

	/**
	 * Returns the value as a primitive short.
	 * 
	 * @return short
	 */
	public short shortValue() {
		return ((Number) objValue).shortValue();
	}

	/**
	 * Returns the value as a primitive int.
	 * 
	 * @return int
	 */
	public int intValue() {
		return ((Number) objValue).intValue();
	}

	/**
	 * Returns the value as a primitive long.
	 * 
	 * @return long
	 */
	public long longValue() {
		return ((Number) objValue).longValue();
	}

	/**
	 * Returns the value as a primitive float.
	 * 
	 * @return float
	 */
	public float floatValue() {
		return ((Number) objValue).floatValue();
	}

	/**
	 * Returns the value as a primitive double.
	 * 
	 * @return double
	 */
	public double doubleValue() {
		return ((Number) objValue).doubleValue();
	}

	/**
	 * toString() returns a string representation of the object
	 */
	public String toString() {
		return objValue.toString();
	}

	/**
	 * objectValue() the contents of this object
	 */
	public Object objectValue() {
		return objValue;
	}

	/**
	 * This method attempts a conversion of String datatypes to the requested
	 * datatype. An exception will be thrown if the conversion is not possible
	 * given the input data.
	 * 
	 * @param int - target (requested) datatype
	 * @return Object - converted value
	 */
	public Object targetValue(int datatype) throws Exception {
		Object obj = null;
		switch (datatype) {
		case Datatypes.BYTE:
		case Datatypes.BYTE_OBJ:
			obj = (this.type == Datatypes.STRING) ? new Byte(toString())
					: objectValue();
			break;
		case Datatypes.SHORT:
		case Datatypes.SHORT_OBJ:
			obj = (this.type == Datatypes.STRING) ? new Short(toString())
					: objectValue();
			break;
		case Datatypes.LONG:
		case Datatypes.LONG_OBJ:
			obj = (this.type == Datatypes.STRING) ? new Long(toString())
					: objectValue();
			break;
		case Datatypes.INT:
		case Datatypes.INTEGER_OBJ:
			obj = (this.type == Datatypes.STRING) ? new Integer(toString())
					: objectValue();
			break;
		case Datatypes.FLOAT:
		case Datatypes.FLOAT_OBJ:
			obj = (this.type == Datatypes.STRING) ? new Float(toString())
					: objectValue();
			break;
		case Datatypes.DOUBLE:
		case Datatypes.DOUBLE_OBJ:
			obj = (this.type == Datatypes.STRING) ? new Double(toString())
					: objectValue();
			break;
		case Datatypes.BOOLEAN:
		case Datatypes.BOOLEAN_OBJ:
			obj = (this.type == Datatypes.STRING) ? Boolean.valueOf(toString())
					: objectValue();
			break;
		case Datatypes.CHAR:
		case Datatypes.CHARACTER_OBJ:
			obj = (this.type == Datatypes.STRING) ? Character.valueOf(
					toString().charAt(0)) : objectValue();
			break;
		case Datatypes.DATE:
			if (this.type == Datatypes.STRING) {
				Object[] params = new Object[2];
				// params[0] = ConvertDate.YYYYMMDD;
				params[1] = toString();
				String date = ((XGObject) ConvertDate.process(params)).toString();
				int yy = new Integer(date.substring(0, 4)).intValue();
				int mm = new Integer(date.substring(4, 6)).intValue() - 1;
				int dd = new Integer(date.substring(6, 8)).intValue();
				Calendar cal = Calendar.getInstance();
				cal.clear();
				cal.set(yy, mm, dd);
				obj = cal.getTime();
				// Date d = (Date) obj; //debug
				// System.out.println("date=" +d.toString()); //debug
			} else {
				obj = objectValue();
			}
			break;
		case Datatypes.STRING:
			obj = toString();
			break;
		default:
			obj = objectValue();
			break;
		}
		return obj;
	}

	public Class<?> getClass(String stringRep) {

		// return Class object for the primitive data types

		if (stringRep.equals("byte"))
			return Byte.TYPE;
		if (stringRep.equals("short"))
			return Short.TYPE;
		if (stringRep.equals("int"))
			return Integer.TYPE;
		if (stringRep.equals("long"))
			return Long.TYPE;
		if (stringRep.equals("boolean"))
			return Boolean.TYPE;
		if (stringRep.equals("float"))
			return Float.TYPE;
		if (stringRep.equals("double"))
			return Double.TYPE;
		if (stringRep.equals("char"))
			return Character.TYPE;
		return null;
	}

	/**
	 * compareTo()
	 * @param XGObject
	 * @return int
	 */
	public int compareTo(XGObject comparator) {
		return toString().compareTo(comparator.toString());
	}
}
