/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/**
 * The Class Converter.
 */
public class Converter {

	/**
	 * The Constructor.
	 */
	private Converter() {
	}

	/**
	 * Converts a StringBuffer to Vector.
	 * 
	 * @param sb the StringBuffer
	 * @param delim the delimiter
	 * @return the vector
	 */
	public static Vector<String> strBuffer2Vector(StringBuffer sb, String delim) {
		if (sb != null) {
			Vector<String> v = new Vector<String>();
			Tokenizer tokenizer = new Tokenizer(sb.toString(), delim);
			while (tokenizer.hasMoreTokens()) {
				v.addElement(tokenizer.nextToken());
			}
			return v;
		}
		return null;
	}

	/**
	 * Converts a StringBuffer to list.
	 * 
	 * @param sb the StringBuffer
	 * @param delim the delimiter
	 * @return the array list
	 */
	public static List<String> strBuffer2List(StringBuffer sb,
			String delim) {
		if (sb != null) {
			List<String> al = new ArrayList<String>();
			Tokenizer tokenizer = new Tokenizer(sb.toString(), delim);
			while (tokenizer.hasMoreTokens()) {
				al.add(tokenizer.nextToken().trim());
			}
			return al;
		}
		return null;

	}

	/**
	 * Converts a list to StringBuffer.
	 * 
	 * @param list the list
	 * @param delim the delim
	 * @return the string buffer
	 */
	public static StringBuffer list2StrBuffer(List<?> list, String delim) {
		if (list != null && list.size() > 0) {
			StringBuffer sb = new StringBuffer();
			int listSize = list.size();
			for (int i = 0; i < (listSize - 1); i++) {
				sb.append(list.get(i)).append(delim);
			}
			sb.append(list.get(listSize - 1));
			return sb;
		}
		return new StringBuffer();
	}

	/**
	 * Converts a list to StringBuffer with trim.
	 * 
	 * @param list the list
	 * @param delim the delim
	 * @return the string buffer
	 */
	public static StringBuffer list2StrBufferWithTrim(List<?> list, String delim) {
		if (list != null && list.size() > 0) {
			StringBuffer sb = new StringBuffer();
			int listSize = list.size();
			for (int i = 0; i < (listSize - 1); i++) {
				sb.append((list.get(i).toString()).trim()).append(delim);
			}
			sb.append((list.get(listSize - 1).toString()).trim());
			return sb;
		}
		return new StringBuffer();
	}

	/**
	 * Converts a String to an Array.
	 * 
	 * @param str the delimited String
	 * @param delim the delimiter
	 * @return the string[]
	 */
	public static String[] string2Array(String str, String delim) {

		String[] retValue = null;
		if (str != null) {
			Vector<String> v = new Vector<String>();
			Tokenizer tokenizer = new Tokenizer(str, delim);
			while (tokenizer.hasMoreTokens()) {
				v.addElement(tokenizer.nextToken());
			}

			retValue = new String[v.size()];
			retValue = v.toArray(retValue);
		}

		return retValue;
	}

	/**
	 * Converts an Object array to a String array.
	 * 
	 * @param obj the object array
	 * @return the string[]
	 */
	public static String[] convertToStringArray(Object[] obj) {
		String[] values = new String[obj.length];
		for (int i = 0; i < obj.length; i++) {
			values[i] = (String) obj[i];
		}
		return values;
	}

	/**
	 * Returns true if the passed object is a primitive.
	 * 
	 * @param obj the object
	 * @return boolean
	 */
	public static boolean isPrimitive(Object obj) {
		Class<?> c = obj.getClass();
		if (c.isPrimitive()) {
			return true;
		}
		return false;
	}

	/**
	 * This method is the base method which is overridden for specific data
	 * types. It merely returns the passed object.
	 * 
	 * @param obj the obj
	 * @return Object
	 */
	public static Object wrapPrimitive(Object obj) {
		return null;
	}

	/**
	 * Returns the passed primitive wrapped in its corresponding object.
	 * 
	 * @param obj the primitive boolean
	 * @return Boolean
	 */
	public static Boolean wrapPrimitive(boolean obj) {
		return Boolean.valueOf(obj);
	}

	/**
	 * Returns the passed primitive wrapped in its corresponding object.
	 * 
	 * @param obj the primitive byte
	 * @return Byte
	 */
	public static Byte wrapPrimitive(byte obj) {
		return Byte.valueOf(obj);
	}

	/**
	 * Returns the passed primitive wrapped in its corresponding object.
	 * 
	 * @param obj the primitive short
	 * @return Short
	 */
	public static Short wrapPrimitive(short obj) {
		return Short.valueOf(obj);
	}

	/**
	 * Returns the passed primitive wrapped in its corresponding object.
	 * 
	 * @param obj the primitive int
	 * @return Integer
	 */
	public static Integer wrapPrimitive(int obj) {
		return Integer.valueOf(obj);
	}

	/**
	 * Returns the passed primitive wrapped in its corresponding object.
	 * 
	 * @param obj the primitive long
	 * @return Long
	 */
	public static Long wrapPrimitive(long obj) {
		return Long.valueOf(obj);
	}

	/**
	 * Returns the passed primitive wrapped in its corresponding object.
	 * 
	 * @param obj the primitive float
	 * @return Float
	 */
	public static Float wrapPrimitive(float obj) {
		return new Float(obj);
	}

	/**
	 * Returns the passed primitive wrapped in its corresponding object.
	 * 
	 * @param obj the primitive double
	 * @return Double
	 */
	public static Double wrapPrimitive(double obj) {
		return new Double(obj);
	}

	/**
	 * Returns the passed primitive wrapped in its corresponding object.
	 * 
	 * @param obj the primitive char array
	 * @return String
	 */
	public static String wrapPrimitive(char[] obj) {
		return new String(obj);
	}

	/**
	 * Removes the matching string from the input string.
	 * 
	 * @param input the input
	 * @param match the match
	 * @return the string
	 */
	public static String removeString(String input, String match) {
		String str = input;
		if (str == null || str.trim().length() == 0) {
			return str;
		}
		if ((str.trim()).startsWith(match)) {
			str = str.substring(str.indexOf(match) + match.length());
		}
		return str;
	}
}
