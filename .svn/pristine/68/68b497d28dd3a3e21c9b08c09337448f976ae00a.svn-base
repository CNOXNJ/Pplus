package com.csc.fsg.life.common;

import java.io.File;

import org.apache.xerces.xs.XSModelGroup;

/**
 * Noninstantiable utility class for Constants
 */
public final class Constants {

	// Suppress default constructor for noninstantiability
	private Constants() {
	}
	public static final String HOUR_MINUTE_DIVIDER = ":";

	public static final String ELEMENT = "E";
	public static final String GROUP = "G";
	public static final String OCCURS_ELEMENT = "OE";
	public static final String OCCURS_GROUP = "OG";
	public static final String FILLER_ELEMENT = "FE";
	public static final String FILLER_OCCURS_ELEMENT = "FOE";
	public static final String FILLER_OCCURS_GROUP = "FOG";
	public static final String FILLER_GROUP = "FG";
	
    public final static String TAB = "\t";
    public final static String NEXTLINE = System.getProperty("line.separator");
	public static final String SLASH = File.separator;
	public static final String SINGLE_QUOTE = "'";
	public static final String QUOTES = "\"";
	public static final String SPACE =" ";
	public static final String EMPTY_STRING = "";

//	required for schema builder

	public static final int MAX_INT_VALUE = 2147483647;
	public static final int MIN_INT_VALUE = -2147483648;

	//datatype labels
	public static final String BYTE = "byte";
	public static final String SHORT = "short";
	public static final String INT = "int";
	public static final String LONG = "long";
	public static final String FLOAT = "float";
	public static final String DOUBLE = "double";
	public static final String BOOLEAN = "boolean";
	public static final String CHAR = "char";
	public static final String BYTE_OBJ = "Byte";
	public static final String SHORT_OBJ = "Short";
	public static final String INTEGER_OBJ = "Integer";
	public static final String LONG_OBJ = "Long";
	public static final String FLOAT_OBJ = "Float";
	public static final String DOUBLE_OBJ = "Double";
	public static final String BOOLEAN_OBJ = "Boolean";
	public static final String CHARACTER_OBJ = "Character";
	public static final String OBJECT = "Object";
	public static final String STRING = "String";
	public static final String NUMBER = "Number";
	public static final String DATE = "Date";
	public static final String XGOBJECT = "XGNumber";
	public static final String XGNUMBER = "XGNumber";
	public static final String XGSTRING = "XGString";
	public static final String XGBOOLEAN = "XGBoolean";
	
	// output date formats for convert date.
	public static final int JULIAN        = 11;
	public static final int YYYYMMDD      = 12;
	public static final int YYYYMMDDSLASH = 13;
	public static final int YYYYMMDDDASH  = 14;
	public static final int MMDDYYYY      = 15;
	public static final int MMDDYYYYSLASH = 16;
	public static final int MMDDYYYYDASH  = 17;
	public static final int DDMMYYYY      = 18;
	public static final int DDMMYYYYSLASH = 19;
	public static final int DDMMYYYYDASH  = 20;
	public static final int YYMMDD        = 21;
	public static final int YYMMDDSLASH   = 22;
	public static final int YYMMDDDASH    = 23;
	public static final int MMDDYY        = 24;
	public static final int MMDDYYSLASH   = 25;
	public static final int MMDDYYDASH    = 26;
	public static final int DDMMYY        = 27;
	public static final int DDMMYYSLASH   = 28;
	public static final int DDMMYYDASH    = 29;	

	public final static String VALUE_NODE = "VALUE_NODE";
	public final static String ATTRIBUTE_NODE = "ATTRIBUTE_NODE";
	public final static String COMMENT_NODE = "COMMENT_NODE";
	
	public final static String ATTRIBUTE_NODE_TYPE="AttributeTypeNode";
	public final static String ELEMENT_NODE_TYPE="ElementTypeNode";
	

	public final static int ATTR_TYPE_NODE = 1;
	public final static int BASE_TYPE_NODE = -1;
	public final static int ELEMENT_TYPE_NODE=2;
	public final static int ROOT_TYPE_NODE=3;
	public final static int CHOICE_COMPOSITOR_NODE=4;
	public final static int GROUP_COMPOSITOR_NODE=5;
	
	
	public final static int DEFAULT_CHOICE_CONSTRAINT_NODE_ID = -3 ;
	public final static int CHOICE_CONSTRAINT_NODE_ID_NOT_FOUND = -4 ;
	
	public static final String TREE_PATH_DELIMTER = "/";
	public static final String REMAPPER_SYSTEM = "@REMAPPER@";

	/**
	 * This constant value signifies a sequence operator.
	 */

	public static final short COMPOSITOR_SEQUENCE = XSModelGroup.COMPOSITOR_SEQUENCE;
	/**
	 * This constant value signifies a choice operator.
	 */
	public static final short COMPOSITOR_CHOICE = XSModelGroup.COMPOSITOR_CHOICE;
	/**
	 * This content model represents a simplified version of the SGML
	 * &amp;-Connector and is limited to the top-level of any content model.
	 * No element in the content model may appear more than once. Please
	 * refer to the definition element-all.
	 */
	public static final short COMPOSITOR_ALL = XSModelGroup.COMPOSITOR_ALL;

	/**
	 * 	MIN_OCCURS and MAX_OCCURS in Node are initalized to 
	 *  MIN_OCCURS_DEFAULT and MAX_OCCURS_DEFAULT resp.
	 */

	public static final short MIN_OCCURS_DEFAULT = -1;
	public static final short MAX_OCCURS_DEFAULT = MIN_OCCURS_DEFAULT;

	/**
	 * Constant to define an unbounded max_occurs. 
	 */
	public static final short MAX_OCCURS_UNBOUNDED = -2;

	public static final String[] EDITABLE_DATA_TYPES =

	{ "anySimpleType",
		 "anyURI",
		  "base64Binary",
		   "boolean", 
		   "byte",
		    "date",
		     "dateTime",
		      "gDay", 
		      "decimal", 
		      "double",
		       "duration",
		        "ENTITY",
		         "ENTITIES", 
		         "float",
		          "hexBinary",
		           "ID", 
		           "IDREF",
		            "IDREFS", 
		            "int", 
		            "integer", 
		            "long", 
		            "Name", 
		            "negativeInteger",
		             "gMonth",
		              "gMonthDay", 
		              "NCName",
		               "NMTOKEN",
		                "NMTOKENS",
		                 "language", 
		                 "nonNegativeInteger",
		                  "nonPositiveInteger", 
		                  "normalizedString",
		                   "NOTATION",
		                    "positiveInteger", 
		                    "QName", 
		                    "short", 
		                    "string", 
		                    "time", 
		                    "token",
		                     "unsignedByte",
		                      "unsignedInt", 
		                      "unsignedLong",
		                       "unsignedShort", 
		                       "gYear", "gYearMonth" };

	public static final int DEFAULT_TEXT_AREA_ROWS = 5;
	public static final int DEFAULT_TEXT_AREA_WIDTH = 20;
	
	public static final char SEARCH_BY_VALUE = 'V';
	public static final char SEARCH_BY_NODE_NAME = 'N';
	public static final char SEARCH_BY_DISPLAY_NAME = 'D';
	
	public static final String RULE_LIST_EXTN = ".rls";
	public static final String RULE_EXTN = ".rl";
	public static final String ERROR_RULE_EXTN = ".erl";
	public static final String SERVICE_RULE_EXTN = ".srl";
	public static final String FUNC_LIST_EXTN = ".fns";
	public static final String FUNC_EXTN = ".fn";
	public static final String MAP_LIST_EXTN = ".maps";
	public static final String MAP_EXTN = ".map";
	public static final String TRANSF_LIST_EXTN = ".trfs";
	public static final String TRANSF_EXTN = ".trf";
	public static final String TRANSL_LIST_EXTN = ".trls";
	public static final String TRANSL_EXTN = ".trl";
	public static final String VARS_LIST_EXTN = ".vars";

	public static final String LIST_FILENAME = "list";
	public static final String COPYBOOK = "COPYBOOK";
	public static final String SCHEMA = "XML";
	
	public static final String TRANSFORMATION = "TRANSFORMATION";
	public static final String TRANSLATION = "TRANSLATION";
	public static final String RULE = "RULE";
	public static final String FUNCTION = "FUNCTION";

	public static final String SOURCE_TREE_ROOT = "Source"+ TREE_PATH_DELIMTER;
	public static final String TARGET_TREE_ROOT = "Destination"+ TREE_PATH_DELIMTER;

	public static final String SCHEMA_EXTN = ".xsd";
	public static final String COPYBOOK_EXTN = ".CPY";
	public static final String SCHEMA_TYPE = "xsd";
	public static final String COPYBOOK_TYPE = "CPY";
	public static final String COPYBOOK_META_EXTN = ".xml";
}