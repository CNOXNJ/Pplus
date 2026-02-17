package com.csc.fsg.life.xg.numeric.utils;

/**
 * This is an abstract class. All detail implementation are being done on
 * AlphaNumericHandler class.
 * 
 * @author Raghu G.
 * @version %G%
 * 
 */
public abstract class BaseHandler {

	protected abstract String handle(final byte[] bArray, int start, int len)
			throws NumericHandlerException;

	protected abstract String handle(final byte[] bArray, int start, int len,
			int scale) throws NumericHandlerException;
}
