package com.csc.fsg.life.xg.numeric.utils;

/**
 * This class handles Signed Pack data type. * This class extends from
 * BaseHandler and provide actual implemenation * of all abstract handle
 * methods.
 * 
 * @author Raghu G. *
 * @versions %1% *
 * @create *
 */

public class SignedPackedHandler extends BaseHandler {

	/**
	 * @return String
	 * @param byte[], int, int
	 */

	protected String handle(final byte[] inpbytes, int start, int len)
			throws NumericHandlerException {

		try {
			StringBuffer sb = new StringBuffer();
			for (int j = start; j < start + len; j++) {
				int index = inpbytes[j];
				sb.append(NumberHelper.getHex(inpbytes[j]));
			}
			/*
			 * if ( index == 64 ) { sb.append("00"); } else {
			 * sb.append(NumberHelper.getHex(inpbytes[j])); } }
			 * 
			 */char sign = sb.charAt(sb.length() - 1);

			if (sign != 'C' && sign != 'D' && sign != 'c' && sign != 'd') {
				StringBuffer zeroNumber = new StringBuffer();

				for (int i = 0; i < sb.length() - 1; i++) {
					zeroNumber.append('0');
				}

				return zeroNumber.toString();
			} else {
				sb.deleteCharAt(sb.length() - 1);

				if (sign == 'D' || sign == 'd') {
					sb.insert(0, '-');
				}

				return sb.toString();
			}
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
