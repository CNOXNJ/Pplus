package com.csc.fsg.life.xg.numeric.utils;

/**
 * This class perform the mapping between EBCDIC characters to ASCII and
 * suppress unprintable characters.
 * 
 * @author Ragu G.
 * 
 */

public class AlphaNumericHandler extends BaseHandler {

	/**
	 * @see BaseHandler#handle(byte[], int, int)
	 */
	protected String handle(final byte[] inpbytes, int start, int len)
			throws NumericHandlerException {

		if (FormatHandler.isAscii()) {
			String retStr = new String(inpbytes, start, len);
			return retStr;
		}

		try {
			StringBuffer sb = new StringBuffer();

			for (int j = start; j < start + len; j++) {

				int index = inpbytes[j];
				if (index < 0)
					index += 256;

				if (index >= 256) {
					sb.append(" ");
				} else {
					sb.append(EBCDICHelper.ebcdicset[index]);
				}
			}

			return sb.toString();

		} catch (Exception e) {
			throw new NumericHandlerException(e);
		}
	}

	/**
	 * @see BaseHandler#handle(byte[], int, int, int)
	 */
	protected String handle(final byte[] inpBytes, int start, int len, int scale)
			throws NumericHandlerException {

		return handle(inpBytes, start, len);
	}

	/**
	 * @see BaseHandler#handle(String, int)
	 */
	public String handle(String s, int scale) throws NumericHandlerException {

		return s;
	}

	/**
	 * @see BaseHandler#handle(String)
	 */
	public String handle(String s) throws NumericHandlerException {

		return s;
	}

	/**
	 * @return String
	 * @param
	 */

	public static String suppressNonPrintableChars(String s)
			throws NumericHandlerException {

		if (s == null) {
			return "";
		}
		s = s.trim();
		byte[] inpbytes = s.getBytes();
		int start = 0;
		int len = inpbytes.length;
		StringBuffer sb = null;

		try {
			sb = new StringBuffer();

			for (int j = start; j < start + len; j++) {
				int index = inpbytes[j];
				if (index < 0)
					index += 256;

				if (index >= 256) {
					sb.append(" ");
				} else {
					sb.append(EBCDICHelper.ebcdicset[index]);
				}
			}
			return sb.toString();
		} catch (Exception e) {
			throw new NumericHandlerException(e);
		}
	}
}
