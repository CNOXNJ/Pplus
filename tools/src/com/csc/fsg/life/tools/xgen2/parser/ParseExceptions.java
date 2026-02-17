package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;

public class ParseExceptions extends ParseException
{
	private Vector<Exception> exceptionList = new Vector<Exception>();

	public ParseExceptions()
	{
		super("MultiException");
	}

	public void add(Exception e)
	{
		exceptionList.addElement(e);
	}

	public List<Exception> getExceptions()
	{
		return exceptionList;
	}

}
