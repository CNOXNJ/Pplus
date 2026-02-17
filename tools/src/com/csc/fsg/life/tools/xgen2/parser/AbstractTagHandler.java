package com.csc.fsg.life.tools.xgen2.parser;

import java.io.*;
import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
abstract public class AbstractTagHandler
	extends TagHelper
	implements TagHandler
{
	private ParserHandlerFactory m_factory;

	public AbstractTagHandler()
	{
	}

	public AbstractTagHandler(ParserHandlerFactory factory)

	{
		m_factory = factory;
	}

	public void setParserFactory(ParserHandlerFactory factory)

	{
		m_factory = factory;
	}

	public ParserHandlerFactory getParserFactory()
	{
		return m_factory;
	}

	public AbstractTagHandler getHandler(String tagName,
										 String childTagName,
										 AbstractTagHandler baseHandler)
	{
		if (m_factory != null)
		{
			// Try to get a project specific handler.
			AbstractTagHandler handler =
				m_factory.getHandler(tagName, childTagName);
			if (handler != null)
				return handler;
		}

		// Fall back to the default.
		return baseHandler;
	}

}
