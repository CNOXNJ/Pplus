package com.csc.fsg.life.xg.numeric.utils;

public class DecimalNumberHandler extends BaseHandler {

	protected String handle(final byte[] inpbytes, int start, int len)
			throws NumericHandlerException {

		throw new NumericHandlerException("DecimalNumber must have a scale");
	}

	protected String handle(final byte[] inpbytes, int start, int len, int scale)
			throws NumericHandlerException {

		try {
			StringBuffer sb = new StringBuffer();

			for (int j = start; j < start + len; j++) {
				int index = inpbytes[j];
				if (index < 0)
					index += 256;
				if (FormatHandler.isAscii())
					sb.append(index);
				else
					sb.append(EBCDICHelper.ebcdicset[index]);

				// sb.append(EBCDICHelper.ebcdicset[Integer.parseInt(NumberHelper.getHex(inpbytes[j]),
				// 16)]);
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
	 * @see BaseHandler#handle(String, int)
	 */
	public String handle(String s) throws NumericHandlerException {

		throw new NumericHandlerException("DecimalNumber must have a scale");

	}

	/**
	 * @see BaseHandler#handle(String)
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
}
