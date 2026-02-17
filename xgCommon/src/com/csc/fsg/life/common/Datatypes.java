package com.csc.fsg.life.common;

import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * @author CT07492
 *
 * This class defines data types which are shared across tree nodes and functions
 * It also provides translations to of these data types to english labels for the GUI
 */
public class Datatypes {

	public static final int BYTE = 0;
	public static final int SHORT = 1;
	public static final int INT = 2;
	public static final int LONG = 3;
	public static final int FLOAT = 4;
	public static final int DOUBLE = 5;
	public static final int BOOLEAN = 6;
	public static final int CHAR = 7;
	public static final int BYTE_OBJ = 10;
	public static final int SHORT_OBJ = 11;
	public static final int INTEGER_OBJ = 12;
	public static final int LONG_OBJ = 13;
	public static final int FLOAT_OBJ = 14;
	public static final int DOUBLE_OBJ = 15;
	public static final int BOOLEAN_OBJ = 16;
	public static final int CHARACTER_OBJ = 17;
	public static final int OBJECT = 20;
	public static final int STRING = 21;
	public static final int NUMBER = 22;
	public static final int DATE = 23;
	public static final int XGOBJECT = 30;
	public static final int XGNUMBER = 31;
	public static final int XGSTRING = 32;
	public static final int XGBOOLEAN = 34;
	
	private static final int[] NUMERIC_DATATYPES = new int[12];
	static {
		NUMERIC_DATATYPES[0] = BYTE;
		NUMERIC_DATATYPES[1] = SHORT;
		NUMERIC_DATATYPES[2] = INT;
		NUMERIC_DATATYPES[3] = LONG;
		NUMERIC_DATATYPES[4] = FLOAT;
		NUMERIC_DATATYPES[5] = DOUBLE;
		NUMERIC_DATATYPES[6] = BYTE_OBJ;
		NUMERIC_DATATYPES[7] = SHORT_OBJ;
		NUMERIC_DATATYPES[8] = INTEGER_OBJ;
		NUMERIC_DATATYPES[9] = LONG_OBJ;
		NUMERIC_DATATYPES[10] = FLOAT_OBJ;
		NUMERIC_DATATYPES[11] = DOUBLE_OBJ;
	}

	/**
	 * getLabel() returns an english translation of the passed data type
	 */
	public static final String getLabel(int datatype) {
		String s = "";
		switch (datatype) {
			case BYTE :
				s = Constants.BYTE;
				break;
			case SHORT :
				s = Constants.SHORT;
				break;
			case INT :
				s = Constants.INT;
				break;
			case FLOAT :
				s = Constants.FLOAT;
				break;
			case DOUBLE :
				s = Constants.DOUBLE;
				break;
			case BOOLEAN :
				s = Constants.BOOLEAN;
				break;
			case CHAR :
				s = Constants.CHAR;
				break;
			case BYTE_OBJ :
				s = Constants.BYTE_OBJ;
				break;
			case SHORT_OBJ :
				s = Constants.SHORT_OBJ;
				break;
			case INTEGER_OBJ :
				s = Constants.INTEGER_OBJ;
				break;
			case LONG_OBJ :
				s = Constants.LONG_OBJ;
				break;
			case FLOAT_OBJ :
				s = Constants.FLOAT_OBJ;
				break;
			case DOUBLE_OBJ :
				s = Constants.DOUBLE_OBJ;
				break;
			case BOOLEAN_OBJ :
				s = Constants.BOOLEAN_OBJ;
				break;
			case CHARACTER_OBJ :
				s = Constants.CHARACTER_OBJ;
				break;
			case OBJECT :
				s = Constants.OBJECT;
				break;
			case STRING :
				s = Constants.STRING;
				break;
			case DATE :
				s = Constants.DATE;
				break;
			case XGOBJECT :
				s = Constants.XGOBJECT;
				break;
			case XGNUMBER :
				s = Constants.XGNUMBER;
				break;
			case XGSTRING :
				s = Constants.XGSTRING;
				break;
			case XGBOOLEAN :
				s = Constants.XGBOOLEAN;
				break;
			default :
				s = "undefined";
				break;
		}
		return s;
	}
	
	public static final String getDefaultValue(int datatype) throws XGException {
		String s = null;
	//	System.out.println("Data type "+datatype);
		switch (datatype) {
			case BYTE :
			case SHORT :
			case INT :
			case FLOAT :
			case DOUBLE :
			case BYTE_OBJ :
			case SHORT_OBJ :
			case INTEGER_OBJ :
			case LONG_OBJ :
			case FLOAT_OBJ :
			case DOUBLE_OBJ :
			case XGNUMBER :
			case NUMBER:
				s = "0.0";
				break;
				
			case BOOLEAN :
			case BOOLEAN_OBJ :
			case XGBOOLEAN :
				s = "false";
				break;
				
			case CHAR :
			case CHARACTER_OBJ :
				s = "''";
				break;
					
			case OBJECT :
			case XGOBJECT :
			case STRING :
			case XGSTRING :
				s ="\"\"";
				break;
			default :
				// s = "UNDEFINED";
				throw new XGException("UNDEFINED");
		}
		return s;
	}
	
	/**
	 * getType() derives the int data type value for the passed label.
	 * dataScale need not be supplied except for numeric copybook elements.
	 * @param String label
	 * @param int dataScale
	 * @return int type
	 */
	public static final int getType(String label, int dataScale) {
		int type = -1;
		if (label.endsWith(Constants.BYTE)) {
			type = BYTE;
		} else if (label.endsWith(Constants.SHORT)) {
			type = SHORT;
		} else if (label.endsWith(Constants.INT)) {
			type = INT;
		} else if (label.endsWith(Constants.FLOAT)) {
			type = FLOAT;
		} else if (label.endsWith(Constants.DOUBLE)
				|| label.equalsIgnoreCase("decimal")) {
			type = DOUBLE;
		} else if (label.endsWith(Constants.BOOLEAN)) {
			type = BOOLEAN;
		} else if (label.endsWith(Constants.CHAR)) {
			type = CHAR;
		} else if (label.endsWith(Constants.BYTE_OBJ)) {
			type = BYTE_OBJ;
		} else if (label.endsWith(Constants.SHORT_OBJ)) {
			type = SHORT_OBJ;
		} else if (label.endsWith(Constants.INTEGER_OBJ)) {
			type = INTEGER_OBJ;
		} else if (label.endsWith(Constants.LONG_OBJ)) {
			type = LONG_OBJ;
		} else if (label.endsWith(Constants.CHARACTER_OBJ)) {
			type = CHARACTER_OBJ;
		}else if (label.endsWith(Constants.FLOAT_OBJ)) {
			type = FLOAT_OBJ;
		} else if (label.endsWith(Constants.DOUBLE_OBJ)) {
			type = DOUBLE_OBJ;
		} else if (label.endsWith(Constants.BOOLEAN_OBJ)) {
			type = BOOLEAN_OBJ;
		} else if (label.endsWith(Constants.OBJECT)) {
			type = OBJECT;
		} else if (label.endsWith(Constants.STRING)
				|| label.equalsIgnoreCase("ALPHANUM")) {
			type = STRING;
		} else if (label.endsWith(Constants.DATE)) {
			type = DATE;
		} else if (Constants.XGNUMBER.equals( label )) {
			type = XGNUMBER;
		} else if (Constants.XGSTRING.equals( label )) {
			type = XGSTRING;
		} else if (Constants.XGBOOLEAN.equals( label )) {
			type = XGBOOLEAN;
		} else if (
			(label.indexOf("NUMERIC") != -1)
				|| (label.indexOf("BINARY") != -1)
				|| (label.indexOf("PACKED") != -1)
				|| (label.indexOf("COMP") != -1)) {
			if (dataScale > 0) {
				type = FLOAT;
			} else {
				type = INT;
			}
		}
		return type;
	}

	public static boolean isPrimitive(int datatype) {
		return (datatype < 10);		
	}

}
