package com.csc.fsg.life.tools.xgen2.parser;

import com.csc.fsg.life.tools.xgen2.common.GenException;

public class ParseException extends GenException
{
	private Exception rootCause;

	public ParseException(String s)
	{
		super(s);
	}

	public ParseException(Exception e)
	{
		super(e.getMessage());
	}

	public Exception getRootCause()
	{
		return rootCause;
	}
}


