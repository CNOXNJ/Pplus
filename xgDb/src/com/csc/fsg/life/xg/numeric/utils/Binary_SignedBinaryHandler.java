package com.csc.fsg.life.xg.numeric.utils;

import java.math.BigInteger;

/**
 * This class is extended from the BaseHandler class. This class handles signed
 * binary digits
 * @author Raghu G.
 * @version%G%
 */

public class Binary_SignedBinaryHandler extends BaseHandler {

	protected String handle(final byte[] inpbytes, int start, int len)
			throws NumericHandlerException {

		try {
			StringBuffer sb = new StringBuffer();

			for (int j = start; j < start + len; j++) {
				sb.append(NumberHelper.getHex(inpbytes[j]));
			}

			BigInteger bi = new BigInteger(sb.toString(), 16);

			sb.setLength(0);

			if (len <= 4) {
				sb.append(bi.intValue());
			} else {
				sb.append(bi.longValue());
			}

			return sb.toString();

		} catch (Exception e) {
			throw new NumericHandlerException(e);
		}
	}

	protected String handle(final byte[] inpbytes, int start, int len, int scale)
			throws NumericHandlerException {

		try {
			StringBuffer sb = new StringBuffer();
			sb.append(this.handle(inpbytes, start, len));
			if ((sb.length() - scale) > 0) {

				sb.insert(sb.length() - scale, '.');
			}
			return sb.toString();

		} catch (Exception e) {
			throw new NumericHandlerException(e);
		}
	}
}
