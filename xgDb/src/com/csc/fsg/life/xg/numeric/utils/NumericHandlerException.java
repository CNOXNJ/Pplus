package com.csc.fsg.life.xg.numeric.utils;

import com.csc.fsg.life.exceptions.BaseException;

/*******************************************************************************
 * This class extends the BaseException class and BaseException class * extends
 * the Exception class * *
 * 
 * @author Raghu G. *
 * @versions %1% *
 * @create * *
 ******************************************************************************/
public class NumericHandlerException extends BaseException {

	private static final long serialVersionUID = 899694077897078809L;

	public NumericHandlerException() {

		super();
	}

	/**
	 * @param takes in an Exception object.
	 */
	public NumericHandlerException(Exception e) {

		super("" + e);
	}

	/**
	 * @param takes in a String object.
	 */
	public NumericHandlerException(String s) {

		super(s);
	}
}
