package com.csc.fsg.life.xg.numeric.utils;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * This class extends from the BaseHandler class and perform actual
 * implementation of all abstract handle methods from the BaseHandler class.
 * 
 * This class handles Packed fields.
 * 
 * @author Raghu G.
 * @version %G%
 */

public class PackedHandler extends BaseHandler {
	
	private static final Log log = LogFactory.getLog(PackedHandler.class);
	/**
	 * @return String
	 */
	protected String handle(final byte[] inpbytes, int start, int len)
			throws NumericHandlerException {

		try {
			StringBuffer sb = new StringBuffer();

			for (int j = start; j < start + len; j++) {
				int index = inpbytes[j];
				sb.append(NumberHelper.getHex(inpbytes[j]));
				/*
				 * if ( index == 64 ) { sb.append("00"); } else {
				 * sb.append(NumberHelper.getHex(inpbytes[j])); }
				 */
			}

			char lastChar = sb.charAt(sb.length() - 1);

			if (lastChar != 'F' && lastChar != 'f' && lastChar != 'C' && lastChar != 'c') {
				StringBuffer zeroNumber = new StringBuffer();

				for (int i = 0; i < sb.length() - 1; i++) {
					zeroNumber.append('0');
				}

				return zeroNumber.toString();
			}
			sb.deleteCharAt(sb.length() - 1);
			/*
			 * BigInteger bi = new BigInteger(sb.toString());
			 * 
			 * sb.setLength(0);
			 * 
			 * if (len <= 4) { sb.append(bi.intValue()); } else {
			 * sb.append(bi.longValue()); }
			 */
			return sb.toString();

		} catch (Exception e) {
			throw new NumericHandlerException(e);
		}
	}

	/**
	 * @return String
	 * 
	 */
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
			log.debug("PackedHandler " + "start:" + start + " len:" + len);
			throw new NumericHandlerException(e);
		}
	}
}
