/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.utils;

import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * This class is to check the length of a string to determine 1. if it is
 * greater than max length, then it is not a valid. 2. if the string is less
 * than the maxlength specify, then add spaces to make
 * 
 * @author slailui
 */
public class LengthChecker {

	/**
	 * The Constructor.
	 */
	public LengthChecker() {

	}

	/**
	 * Appends spaces to the string to the maximum length if length of the
	 * string is less than the maxLength.
	 * 
	 * @param aString the a string
	 * @param maxLength the max length
	 * @return the string
	 * @throws XGException the XG Exception
	 */
	public String paddingSpace(String aString, int maxLength) throws XGException {

		return paddingSpace(aString, maxLength, ' ');

	}

	/**
	 * Appends 'pad' char to the the string to the maximum length if length of
	 * the string is less than the maxLength.
	 * 
	 * @param aString the a string
	 * @param maxLength the max length
	 * @param pad the pad character
	 * @return the string
	 * @throws XGException the XG Exception
	 */
	public String paddingSpace(String aString, int maxLength, char pad) throws XGException
	        {

		StringBuffer sBuffer = new StringBuffer();

		// This section check to see if indiviual parameters in this method is
		// null or have spaces passed in
		if (aString == null) {
			throw new XGException("No string entered.");
		}
		int sLength = aString.length();

		if (maxLength <= 0) {
			throw new XGException("Maximum Length not provided or invalid maximum length specify."
			        + maxLength);
		}

		sBuffer.append(aString);

		// if length of string is less than maximum length specify, then start
		// to append character(char pad)
		// at the end of the string
		if (sLength < maxLength) {
			for (int i = sLength + 1; i <= maxLength; i++) {
				sBuffer.append(pad);
			}
		} else if (sLength > maxLength) {
			throw new XGException("Length of string is greater than maximum length.  Invalid string.");
		}
		return sBuffer.toString();
	}
}
