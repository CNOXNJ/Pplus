package com.csc.fsg.life.xg.numeric.utils;
import java.util.*;
public class FormatHandler
{
	private static Map<String, BaseHandler> rules = new HashMap<String, BaseHandler>();
	private static ThreadLocal<Boolean> ascii = new ThreadLocal<Boolean>();
    
	static {
		FormatHandler.initalizeRules();
	}
	private static void initalizeRules()
	{
		rules.put("ALPHANUM", new AlphaNumericHandler());
		rules.put("NUMERIC", new NumericHandler());
		rules.put("SNUMERIC", new SignedNumericHandler());
		rules.put("BINARY", new Binary_SignedBinaryHandler());
		rules.put("SBINARY", new Binary_SignedBinaryHandler());
		rules.put("PACKED", new PackedHandler());
		rules.put("SPACKED", new SignedPackedHandler());
	}

	public static String handle(String dataType, final byte[] inBytes, int start, int len) throws Exception
	{
		// System.out.println("dataType1:"+dataType);
		BaseHandler bHandler = rules.get(dataType);
		if (bHandler == null)
			throw new Exception("No Rules defined for\t" + dataType);

		if ((start + len) > (inBytes.length))
			{
			throw new NumericHandlerException("offset:" + start + "+ length:" + len + "=" + (start + len) + "is greater that inpbytes length:" + inBytes.length + " by " + ((start + len) - (inBytes.length)));
		}

		return bHandler.handle(inBytes, start, len);
	}

	public static String handle(String dataType, final byte[] inBytes, int start, int len, int scale) throws Exception
	{
		// System.out.println("dataType2:"+dataType);
		BaseHandler bHandler = rules.get(dataType);
		if (bHandler == null)
			throw new Exception("No Rules defined for\t" + dataType);

		if ((start + len) > (inBytes.length))
			{
			throw new NumericHandlerException("offset:" + start + "+ length:" + len + "=" + (start + len) + "is greater that inpbytes length:" + inBytes.length + " by " + ((start + len) - (inBytes.length)));
		}

		return bHandler.handle(inBytes, start, len, scale);
	}

	/**
	 * Returns the ascii.
	 * @return boolean
	 */
	public static boolean isAscii() {
		boolean bAscii = ascii.get().booleanValue();
		return bAscii;
	}

	/**
	 * Sets the ascii.
	 * @param ascii The ascii to set
	 */
	public static void setAscii(boolean bAscii) {
        ascii.set(new Boolean(bAscii));
	}
}
