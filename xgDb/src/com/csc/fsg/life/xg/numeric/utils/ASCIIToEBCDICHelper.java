package com.csc.fsg.life.xg.numeric.utils;

import org.apache.commons.logging.*;

public class ASCIIToEBCDICHelper {
	
	private static final Log log = LogFactory.getLog(ASCIIToEBCDICHelper.class);

	public final static byte[] convertData(String datatype, int length,
			int scale, String data) {

		if (datatype.equals("ALPHANUM") || datatype.equals("NUMERIC")) {
			return numericAndAlphaNumeric(datatype, length, scale, data);
		} else if (datatype.equals("SNUMERIC")) {
			return handleSNumeric(datatype, length, scale, data);
		} else if (datatype.equals("BINARY")) {
			return handleBinary(datatype, length, scale, data);
		} else if (datatype.equals("SPACKED") || datatype.equals("PACKED")) {
			return handleCompData(datatype, length, scale, data);
		} else if (datatype.equals("SBINARY")) {
			// if the data is positive
			if (data != null && data.charAt(0) != '-')
				return handleBinary(datatype, length, scale, data);
			// ELSE UNHANDLED

		}

		return new byte[0];
	}

	/**
	 * Method handleCompData.
	 * 
	 * @param datatype
	 * @param length
	 * @param scale
	 * @param data
	 * @return byte[]
	 */
	private static byte[] handleCompData(String datatype, int length,
			int scale, String data) {

		// 'data' variable will have no decimal at this point
		// 'data' variable will have the proper number of trailing '0' added
		// (to have a valid scale)

		// boolean valid = validateData(datatype,length,scale,data);

		byte[] bb = new byte[length];

		for (int i = 0; i < bb.length; i++) {
			bb[i] = (byte) 0;
		}

		bb[bb.length - 1] = (byte) 12;

		boolean isNegative = false;

		String valueData;

		if ((data != null) && (data.trim().length() > 0)) {
			if (data.charAt(0) == '-' && datatype.equals("SPACKED")) {
				data = data.substring(1, data.length());
				isNegative = true;
			}

			// remove the decimal if the scale if the scale is 0
			valueData = removeDecimal(data, scale);

			int dlength = valueData.length();
			int allowedLength = length * 2 - 1;

			if (dlength > allowedLength) {
				// THIS CONDITION SHOULD NEVER HAPPEN
				// SHOULD WE THROW EXCEPTION ???

				// check the scale length ... needed for delarations like SV9(5)
				if (scale == allowedLength) {
					valueData = valueData.substring(dlength - scale);
				} else
					valueData = valueData.substring(0, allowedLength);
			} else {
				if (dlength < allowedLength) {
					valueData = padZerosInFront(valueData, length * 2 - 1);
					dlength = valueData.length();
				} else {
					if (length % 2 == 0) {
					} else
						valueData = valueData.substring(0, allowedLength);
				}
			}

			if (datatype.equals("SPACKED"))
				valueData = isNegative ? valueData + "D" : valueData + "C";
			else
				valueData = valueData + "F";

			// for (int i = 0; i < length; i++) {
			// char c1 = valueData.charAt(i * 2);
			// char c2 = valueData.charAt(i * 2 + 1);
			//
			// int val = NumberHelper.toInt(c1) * 16 + NumberHelper.toInt(c2);
			//
			// bb[i] = (byte) val;
			// }
			for (int i = length - 1; i >= 0; i--) {
				char c1 = valueData.charAt(i * 2);
				char c2 = valueData.charAt(i * 2 + 1);

				int val = NumberHelper.toInt(c1) * 16 + NumberHelper.toInt(c2);

				bb[i] = (byte) val;
			}
		}
		return bb;

	}

	/**
	 * Method validateData.
	 * 
	 * @param datatype
	 * @param length
	 * @param scale
	 * @param data
	 * @return boolean
	 */
	private static boolean validateData(String datatype, int length, int scale,
			String data) {

		// ONLY FOR COMP-3
		if (datatype.equals("SPACKED") || datatype.equals("PACKED")) {
			if (data == null)
				return true;

			int allowedLength = (2 * length) - 1;
			String absValue = data.charAt(0) == '-' ? data.substring(1, data.length())
					: data;
			absValue = removeDecimal(absValue);

			int dataLength = absValue.length();
			if (dataLength <= allowedLength) {
				return true;
			}
			// FIX THE DATAWHAT TO DO ?
			log.info("INVALID DATA " + data + ", Length should be <= "
					+ allowedLength);
		} else
			return true;

		return false;
	}

	/**
	 * Method handleSBinary.
	 * 
	 * @param datatype
	 * @param length
	 * @param scale
	 * @param data
	 * @return byte[]
	 */
	private static byte[] handleSBinary(String datatype, int length, int scale,
			String data) {

		byte[] bb = new byte[length];

		for (int i = 0; i < bb.length; i++) {
			bb[i] = (byte) 0;
		}

		boolean isNegative = false;
		String valueData = null;

		if ((data != null) && (data.trim().length() > 0)) {

			// START

			if (data.charAt(0) == '-') {
				valueData = data.substring(1, data.length());
				isNegative = true;
			} else
				valueData = data;

			int dlength = valueData.length();
			int allowedLength = length * 2 - 1;

			if (dlength > allowedLength) {
				valueData = valueData.substring(0, allowedLength);
			} else {
				if (dlength < allowedLength) {
					valueData = padZerosInFront(valueData, length * 2 - 1);
					dlength = valueData.length();
				} else {
					if (length % 2 == 0) {
					} else
						valueData = valueData.substring(0, allowedLength);
				}
			}

			// valueData = isNegative ? valueData + "D" : valueData + "C";

			// END

			try {
				Long number = new Long(valueData);

				String hexVal = Long.toString(number.longValue(), 16);
				hexVal = isNegative ? hexVal + "D" : hexVal + "C";

				if (hexVal.length() < bb.length * 2) {
					hexVal = padZerosInFront(hexVal, bb.length * 2);
				}

				for (int i = 0; i < bb.length; i++) {
					char c1 = hexVal.charAt(i * 2);
					char c2 = hexVal.charAt(i * 2 + 1);

					int val = NumberHelper.toInt(c1) * 16
							+ NumberHelper.toInt(c2);

					bb[i] = (byte) val;
				}
			} catch (Exception e) {
				log.error(e);
			}
		}
		return bb;
	}

	private static byte[] handleBinary(String datatype, int length, int scale,
			String data) {

		byte[] bb = new byte[length];

		for (int i = 0; i < bb.length; i++) {
			bb[i] = (byte) 0;
		}

		if ((data != null) && (data.trim().length() > 0)) {
			try {
				Long number = new Long(data);

				String hexVal = Long.toString(number.longValue(), 16);

				if (hexVal.length() < bb.length * 2) {
					hexVal = padZerosInFront(hexVal, bb.length * 2);
				}

				for (int i = 0; i < bb.length; i++) {
					char c1 = hexVal.charAt(i * 2);
					char c2 = hexVal.charAt(i * 2 + 1);

					int val = NumberHelper.toInt(c1) * 16
							+ NumberHelper.toInt(c2);

					bb[i] = (byte) val;
				}
			} catch (Exception e) {
				log.error(e);
			}
		}
		return bb;

	}

	/**
	 * Method handleSNumeric.
	 * 
	 * @return byte[]
	 */
	private static byte[] handleSNumeric(String datatype, int length,
			int scale, String data) {

		if ((data != null) && (data.trim().length() > 0)) {
			byte[] bb = new byte[length];

			int signIndex = data.indexOf("-");
			boolean isNegative = (signIndex != -1);

			for (int i = 0; i < bb.length; i++) {
				if (isNegative && i == (bb.length - 1))
					bb[i] = (byte) 208;

				else if (!isNegative && i == (bb.length - 1))
					bb[i] = (byte) 192;

				else
					bb[i] = (byte) 240;

			}

			if (isNegative)
				data = data.substring(1);

			data = padTrailingZeros(data, scale);
			data = removeDecimal(data);
			data = padZerosInFront(data, length);

			for (int i = 0; i < length; i++) {
				if (i < length - 1) {
					int val = hexToDecimal("F" + data.charAt(i));

					bb[i] = (byte) val;
				} else {
					int val = -1;

					if (isNegative)
						val = hexToDecimal("D" + data.charAt(i));
					else
						val = hexToDecimal("C" + data.charAt(i));

					bb[i] = (byte) val;

				}
			}
			return bb;

		}
		byte[] bb = new byte[length];

		for (int i = 0; i < bb.length - 1; i++) {
			bb[i] = (byte) 240;
		}
		bb[bb.length - 1] = (byte) 192;
		return bb;
	}

	private static byte[] numericAndAlphaNumeric(String datatype, int length,
			int scale, String data) {

		byte[] bb = new byte[length];

		if (datatype.equals("ALPHANUM")) {
			for (int i = 0; i < bb.length; i++) {
				if (FormatHandler.isAscii())
					bb[i] = (byte) 32;
				else
					bb[i] = (byte) 64;
			}
		} else {
			for (int i = 0; i < bb.length; i++) {
				if (FormatHandler.isAscii())
					bb[i] = (byte) 48;
				else
					bb[i] = (byte) 240;
			}
		}
		if (length > 0) {
			if (data == null) {
			} else {
				if (datatype.equals("NUMERIC")) {
					data = padTrailingZeros(data, scale);
					data = removeDecimal(data);
					data = padZerosInFront(data, length);
				}

				int dlength = data.length();

				if (dlength >= length) {
					for (int i = 0; i < length; i++) {
						char c = data.charAt(i);

						if (c == ' ') {
							if (FormatHandler.isAscii())
								bb[i] = (byte) 32;
							else
								bb[i] = (byte) 64;
						} else {
							if (FormatHandler.isAscii()) {
								bb[i] = (byte) c;
							} else {
								int ci = 0;

								for (; ci < 255; ci++) {
									if (EBCDICHelper.ebcdicset[ci] == c) {
										break;
									}
								}

								bb[i] = (byte) ci;
								// System.out.print(" "+toHex(ci));
							}
						}
					}
				} else {
					if (datatype.equals("NUMERIC")) {
						data = padZerosInFront(data, length);
						dlength = data.length();
					}

					int i = 0;

					for (; i < dlength; i++) {
						char c = data.charAt(i);

						if (c == ' ') {
							if (FormatHandler.isAscii())
								bb[i] = (byte) 32;
							else
								bb[i] = (byte) 64;
							// System.out.print(" "+toHex(64));
						} else {
							if (FormatHandler.isAscii()) {
								bb[i] = (byte) c;
							} else {
								int ci = 0;

								for (; ci < 255; ci++) {
									if (EBCDICHelper.ebcdicset[ci] == c) {
										break;
									}
								}

								bb[i] = (byte) ci;
								// System.out.print(" "+toHex(ci));
							}
						}
					}
				}
			}
		}

		return bb;
	}

	public static String padZerosInFront(String input, int length) {
		int inpLength = input.length();

		if (inpLength < length) {
			StringBuffer sb = new StringBuffer();

			int diff = length - inpLength;

			for (int i = 0; i < diff; i++) {
				sb.append('0');
			}

			sb.append(input);

			return new String(sb);
		}

		return input;
	}

	public static String padTrailingZeros(String data, int scale) {
		int decimalIndex = data.indexOf(".");

		if (decimalIndex != -1) {
			int decimalPlaces = (data.substring(decimalIndex + 1)).length();
			if (decimalPlaces > scale) {
				data = data.substring(0, decimalIndex + scale + 1);
				return data;
			}
			scale = scale - decimalPlaces;
		}

		StringBuffer sb = new StringBuffer();

		sb.append(data);

		for (int i = 0; i < scale; i++) {
			sb.append('0');
		}

		return sb.toString();
	}

	public static String removeDecimal(String data) {
		int decimalIndex = data.indexOf(".");

		if (decimalIndex == -1)
			return data;

		StringBuffer sb = new StringBuffer();

		sb.append(data.substring(0, decimalIndex));
		sb.append(data.substring(decimalIndex + 1));

		return new String(sb);
	}

	private static String removeDecimal(String value, int scale) {

		if (scale == 0) {
			// remove the decimal and the digits after the decimal
			if (value.indexOf(".") != -1)
				return value.substring(0, value.indexOf("."));
			return value;
		}

		String retValue = value;
		String valString = padTrailingZeros(value, scale);

		if (valString.indexOf(".") != -1) {
			int decimalIndex = valString.indexOf(".");
			retValue = valString.substring(0, decimalIndex)
					+ valString.substring(decimalIndex + 1);
			return retValue;
		}

		return valString;
	}

	public static void main(String a[]) {
		String input = "525123";
		// String input = "-12349000005";
		int length = 3;
		int scale = 3;

		// by the time this method is called, the decimal is removed and the
		// scale is added
		byte[] output = ASCIIToEBCDICHelper.convertData("SPACKED", length, scale, input);

		final Log log = LogFactory.getLog(ASCIIToEBCDICHelper.class);
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < output.length; i++) {
			sb.append(" " + output[i]);
		}
		log.info(sb);
	}

	public static String toHex(int n) {
		String h = "";
		int r = 0;
		int q = 0;
		int nn = n;
		do {
			r = nn % 16;
			nn = nn / 16;
			switch (r) {
			case 10:
				h = "A" + h;
				break;
			case 11:
				h = "B" + h;
				break;
			case 12:
				h = "C" + h;
				break;
			case 13:
				h = "D" + h;
				break;
			case 14:
				h = "E" + h;
				break;
			case 15:
				h = "F" + h;
				break;
			default:
				h = r + h;
				break;
			}
		} while (nn > 0);
		return h;
	}

	public static int hexToDecimal(String val) {
		String trimVal = val.trim();
		Integer number = new Integer(Integer.parseInt(trimVal, 16));
		return number.intValue();
	}
}
