package com.csc.fsg.life.webapp.csvimport.engine;

import java.io.*;
import java.text.*;
import java.util.*;

/**
 * This class is extended by each Entity Key in the CSV Import facility.
 */
abstract public class CsvEntityKey
	implements Serializable
{
	private static final long serialVersionUID = 4948576123476134091L;

	/**
	 * A helper method used in the process of comparison of two instances of
	 * this object.
	 * 
	 * @return A flag indicating whether two strings are equal, using the
	 *         following rules:<br>
	 *         <ol>
	 *         <li>If both strings are in fact the same object, or both are
	 *         null, the value of <code>true</code> is returned</li>
	 *         <li>Otherwise, if any of the strings is null, the value of
	 *         <code>false</code> is returned</li>
	 *         <li>Otherwise the two strings are compared, with leading and
	 *         trailing white space, and case differences ignored</li>
	 *         </ol>
	 */
	protected boolean isEqual(String s1, String s2)
	{
		if (s1 == s2)
			return true;

		if (s1 == null || s2 == null)
			return false;

		String string1 = s1.trim();
		String string2 = s2.trim();
		return string1.equalsIgnoreCase(string2);
	}

	/**
	 * A helper method used in the process of comparison of two instances of
	 * this object.
	 * 
	 * @return A flag indicating whether two dates are equal, using the
	 *         following rules:<br>
	 *         <ol>
	 *         <li>If both dates are in fact the same object, or both are null,
	 *         the value of <code>true</code> is returned</li>
	 *         <li>Otherwise, if any of the dates is null, the value of
	 *         <code>false</code> is returned</li>
	 *         <li>Otherwise the two dates are compared, ignoring differences in
	 *         time</li>
	 *         </ol>
	 */
	protected boolean isEqual(Date d1, Date d2)
	{
		if (d1 == d2)
			return true;

		if (d1 == null || d2 == null)
			return false;

		DateFormat format = new SimpleDateFormat("yyyyMMdd");
		String string1 = format.format(d1);
		String string2 = format.format(d2);
		return string1.equals(string2);
	}
}
