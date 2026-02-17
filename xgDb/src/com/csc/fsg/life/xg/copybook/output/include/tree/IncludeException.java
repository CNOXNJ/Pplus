package com.csc.fsg.life.xg.copybook.output.include.tree;

import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * IncludeException.java
 * 
 * @author Raghu G. Created on February 28, 2002
 */

public class IncludeException extends XGException {

	private static final long serialVersionUID = 3756475015743363950L;

	public IncludeException() {

		super();
	}

	public IncludeException(Exception e) {

		super("" + e);
	}

	public IncludeException(String s) {

		super(s);
	}
}
