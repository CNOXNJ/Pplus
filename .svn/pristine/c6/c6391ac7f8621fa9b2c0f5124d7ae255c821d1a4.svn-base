/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.schema.validators.datatype;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;
import org.apache.xerces.util.XMLChar;

public final class DataTypeValidator {

	private transient static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	static SimpleDateFormat ccyy_mm_dd_format_date = null;
	static SimpleDateFormat time_format = null;
	private static ArrayList<IDElement> idList = new ArrayList<IDElement>();

	public static void addID(int nodeID, String value) {
		IDElement idElem = new IDElement(nodeID, value);
		idList.add(idElem);
	}

	static {
		ccyy_mm_dd_format_date = new SimpleDateFormat("yyyy-MM-dd");
		ccyy_mm_dd_format_date.setLenient(false);
		// 13:20:00-05:00.
		time_format = new SimpleDateFormat("HH:mm:ssz");
		time_format.setLenient(true);
	}

	public static boolean checkValue(final ValueMutableTreeNode vNode,
			String value) throws XGException {
		return checkValue(vNode.getTNode().getNodeID(), vNode.getTNode().getDataType(), value);
	}

	public static boolean checkValue(int nodeID, String datatype, String value)
			throws XGException {
		boolean valid = false;
		if (log.isDebugEnabled()) {
			log.debug(" Validating DataType:" + datatype);
			log.debug(" value:" + value);
		}
		if (datatype.equals("string")) {
			valid = true;
		} else if (datatype.equals("boolean")) {
			// {true, false, 1, 0}
			valid = validateBoolean(value);
		} else if (datatype.equals("int")) {
			valid = validateInt(value);
		} else if (datatype.equals("integer")) {
			valid = validateInteger(value);
		} else if (datatype.equals("byte")) {
			valid = validateByte(value);
		} else if (datatype.equals("short")) {
			valid = validateShort(value);
		} else if (datatype.equals("date")) {
			valid = validateDate(value);
		} else if (datatype.equals("time")) {
			valid = validateTime(value);
		} else if (datatype.equals("nonNegativeInteger")) {
			valid = validateNonNegativeInteger(value);
		} else if (datatype.equals("double") || datatype.equals("decimal")) {
			valid = validateDouble(value);
		} else if (datatype.equals("ID")) {
			valid = validateID(nodeID, value);
		} else if (datatype.equals("IDREF")) {
			valid = validateIDREF(nodeID, value);
		} else if (datatype.equals("gMonthDay")) {
			valid = true;
		} else if (datatype.equalsIgnoreCase("gYear")) {
			valid = true;
		} else {
			throw new XGException("Unhandled DataType" + datatype);
		}
		return valid;
	}

	private static boolean validateID(int nodeID, String value)
			throws XGException {
		if (!XMLChar.isValidNCName(value)) {
			throw new XGException(
					"Invalid Value for ID (Alpha Numeric Strings conforming to the ([5]    Name    ::=    (Letter | '_' | ':') (NameChar)* ) are valid! ");
		}
		if (idListContains(nodeID, value)) {
			throw new XGException("Duplicate ID");
		}
		return true;
	}

	private static boolean validateIDREF(int nodeID, String value)
			throws XGException {
		if (!XMLChar.isValidNCName(value)) {
			throw new XGException("Invalid Value for IDREF");
		}
		// uncomment to check the binding to an id.
		// the binding cannot be enforced till the end.
		// if (!idListContainsIDREF(value))
		// {
		// throw new Exception("No ID/IDREF binding found for value" + value);
		// }
		return true;
	}

	private static boolean validateTime(String value) throws XGException {
		boolean valid;
		// hh:mm:ssZ
		// For example, to indicate 1:20 pm for Eastern Standard Time
		// which is 5 hours behind Coordinated Universal Time (UTC),
		// one would write: 13:20:00-05:00.
		try {
			if (value.length() > 8) {
				char[] charArray = value.toCharArray();
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < charArray.length; i++) {
					if (i != 11) {
						sb.append(charArray[i]);
					}
				}
				value = sb.toString();
			}
			time_format.parse(value);
			valid = true;
		} catch (ParseException e) {
			valid = false;
			// log.error("", e);
			// throw new Exception(value + " is an invalid time. Allowed time
			// format is hh:mm:ssZ only. (Eg.: 13:20:00-05:00) ");
			throw new XGException(
					"Time format must be Coordinated Universal Time (Eg.:13:20:00-05:00)");
		}
		valid = true;
		return valid;
	}

	private static boolean validateDate(String value) throws XGException {
		boolean valid;
		// CCYY-MM-DD 0001 to 9999
		// For example, to indicate May the 31st, 1999, one would write:
		// 1999-05-31
		try {
			ccyy_mm_dd_format_date.parse(value);
			valid = true;
		} catch (ParseException e) {
			valid = false;
			// log.error("", e);
			// throw new Exception(value + " is an invalid date. Allowed Date
			// Format is yyyy-MM-dd only.");
			throw new XGException("Invalid date. Date format must be yyyy-mm-dd");
		}
		return valid;
	}

	private static boolean validateInteger(String value) {
		boolean valid = false;
		try {
			Long.parseLong(value);
			valid = true;
		} catch (NumberFormatException e) {
			valid = false;
			log.error("", e);
		}
		return valid;
	}

	private static boolean validateByte(String value) {
		boolean valid = false;
		try {
			//long byteValue = Byte.parseByte(value);
			Byte.parseByte(value);
			valid = true;
		} catch (NumberFormatException e) {
			valid = false;
			log.error("", e);
		}
		return valid;
	}

	private static boolean validateShort(String value) {
		boolean valid = false;
		try {
			//long shortValue = Short.parseShort(value);
			Short.parseShort(value);
			valid = true;
		} catch (NumberFormatException e) {
			valid = false;
			log.error("", e);
		}
		return valid;
	}

	private static boolean validateNonNegativeInteger(String value)
			 {
		boolean valid = false;
		try {
			long longValue = Long.parseLong(value);
			if (longValue > 0) {
				valid = true;
			}
		} catch (NumberFormatException e) {
			log.error("", e);
		}
		return valid;
	}

	private static boolean validateInt(String value) {
		boolean valid = false;
		try {
			int intValue = Integer.parseInt(value);
			if (intValue <= Constants.MAX_INT_VALUE
					| intValue >= Constants.MIN_INT_VALUE) {
				valid = true;
			}
		} catch (NumberFormatException e) {
			valid = false;
			log.error("", e);
		}
		return valid;
	}

	private static boolean validateDouble(String value) {
		boolean valid = false;
		try {
			Double.parseDouble(value);
			valid = true;
		} catch (NumberFormatException e) {
			valid = false;
			log.error("", e);
		}
		return valid;
	}

	private static boolean validateBoolean(String value) {
		boolean valid;
		if (value.equals("true") || value.equals("false") || value.equals("1")
				|| value.equals("0")) {
			valid = true;
		} else {
			valid = false;
		}
		return valid;
	}

	public static void parseDate(String s, int[] parsedDate) throws XGException {
		// parsedDate[0] = CCYY
		// parsedDate[1] = MM
		// parsedDate[2] = DD
		parsedDate[0] = Integer.parseInt(s.substring(0, 4));
		if (s.charAt(4) != '-') {
			throw new XGException("Invalid Date format: missing - after year");
		}
		parsedDate[1] = Integer.parseInt(s.substring(5, 7));
		if (s.charAt(7) != '-') {
			throw new XGException("Invalid Date format: missing - after year");
		}
		try {
			parsedDate[2] = Integer.parseInt(s.substring(8, 10));
		} catch (NumberFormatException e) {
			throw new XGException(e);
		}
	}

	private static boolean idListContains(int nodeId, String value) {
		IDElement idElem = new IDElement(nodeId, value);
		return idList.contains(idElem);
	}

	private static boolean idListContainsIDREF(String value) {
		int count = idList.size();
		for (int i = 0; i < count; i++) {
			IDElement idElem = idList.get(i);
			if (value.equals(idElem.getIdValue())) {
				return true;
			}
		}
		return false;
	}
}
