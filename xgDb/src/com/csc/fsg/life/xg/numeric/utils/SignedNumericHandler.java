package com.csc.fsg.life.xg.numeric.utils;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 
 * @author Raghu G. *
 * @versions %1% *
 * @create * * This class handles Signed Numberic data type. * This class
 *         extends from BaseHandler and provide actual implemenation * of all
 *         abstract handle methods. * * * *
 */

public class SignedNumericHandler extends BaseHandler {

	private static final Log log = LogFactory.getLog(SignedNumericHandler.class);
	/**
	 * @return String
	 * @param byte[], int, int
	 */
	protected String handle(final byte[] inpbytes, int start, int len)
			throws NumericHandlerException {

		try {
			StringBuffer sb = new StringBuffer();
			for (int j = start; j < start + len - 1; j++) {
				int index = inpbytes[j];

				if (FormatHandler.isAscii()) {
					if (index == 32) {
						sb.append("00");
					} else {
						if (index < 0)
							index += 256;
						sb.append(index);
					}
				} else {
					if (index == 64) {
						sb.append("00");
					} else {
						if (index < 0)
							index += 256;
						sb.append(EBCDICHelper.ebcdicset[index]);
					}
				}

				// sb.append(EBCDICHelper.ebcdicset[Integer.parseInt(NumberHelper.getHex(inpbytes[j]),
				// 16)]);
			}

			// log.debug("inpbytes[start + len - 1]:"+inpbytes[start + len - 1] );
			// String lastbyte = NumberHelper.getHex(inpbytes[start + len - 1]);
			// log.debug("lastbyte:" + lastbyte );
			// sb.append(lastbyte.charAt(1));

			String lasttwodigits = NumberHelper.getHex(inpbytes[start + len - 1]);

			char sign = lasttwodigits.charAt(0);

			char value = lasttwodigits.charAt(1);

			sb.append(value);

			if (sign == 'D' || sign == 'd') {
				sb.insert(0, '-');
			}

			log.debug( sb.toString() );

			return sb.toString();

		} catch (Exception e) {
			throw new NumericHandlerException(e);
		}
	}

	/**
	 * @return String
	 * @param byte[], int, int, int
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
			throw new NumericHandlerException(e);
		}
	}
}
