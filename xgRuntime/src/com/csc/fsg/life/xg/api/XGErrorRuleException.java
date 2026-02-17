package com.csc.fsg.life.xg.api;

import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * This exception indicates that the error rule of the map failed.
 */
public class XGErrorRuleException extends XGException {

	private static final long serialVersionUID = 3959350480901341706L;

	/**
	 * Constructor for XGException.
	 */
	public XGErrorRuleException() {
	}

	/**
	 * The Constructor.
	 * 
	 * @param msg the message
	 */
	public XGErrorRuleException(String msg) {
		super(msg);
	}
}
