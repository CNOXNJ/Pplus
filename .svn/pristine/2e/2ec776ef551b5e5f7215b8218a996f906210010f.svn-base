package com.csc.fsg.life.xg.numeric.utils;

/**
 * This class extends BaseHandler class * Actual implementation of all abstract
 * handle methods from * the base class. * * *
 * 
 * @author Raghu G. *
 * @versions %1% *
 * @create * *
 */

public class NumericHandler extends BaseHandler {

	/**
	 * @see BaseHandler#handle(byte[], int, int, int)
	 */
	protected String handle(final byte[] inpbytes, int start, int len, int scale)
			throws NumericHandlerException {

		try {
			StringBuffer sb = new StringBuffer();
			if (!FormatHandler.isAscii()) {

				for (int j = start; j < start + len; j++) {
					int index = inpbytes[j];

					if (index == 64) {
						sb.append("00");
					} else {
						if (index < 0)
							index += 256;
						sb.append(EBCDICHelper.ebcdicset[index]);
					}

					// sb.append(EBCDICHelper.ebcdicset[Integer.parseInt(NumberHelper.getHex(inpbytes[j]),
					// 16)]);
				}
			} else {
				sb.append(new String(inpbytes, start, len));

			}

			if ((sb.length() - scale) > 0) {

				sb.insert(sb.length() - scale, '.');
			}
			return sb.toString();

		} catch (Exception e) {
			throw new NumericHandlerException(e);
		}
	}

	/**
	 * @see BaseHandler#handle(byte[], int, int, int)
	 */
	protected String handle(final byte[] inpbytes, int start, int len)
			throws NumericHandlerException {

		if (FormatHandler.isAscii())
			return new String(inpbytes, start, len);

		try {
			StringBuffer sb = new StringBuffer();

			for (int j = start; j < start + len; j++) {
				sb.append(EBCDICHelper.ebcdicset[Integer.parseInt(NumberHelper.getHex(inpbytes[j]), 16)]);
			}

			return sb.toString();

		} catch (Exception e) {
			throw new NumericHandlerException(e);
		}
	}

	/**
	 * @see BaseHandler#handle(String, int)
	 */
	public String handle(String s, int scale) throws NumericHandlerException {

		try {
			StringBuffer sb = new StringBuffer();
			sb.append(s);
			sb.insert(sb.length() - scale, '.');
			return sb.toString();
		} catch (Exception e) {
			throw new NumericHandlerException(e);
		}
	}

	/**
	 * @see BaseHandler#handle(String)
	 */
	public String handle(String s) throws NumericHandlerException {

		return s;
	}
}
