package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

/**
 */
public class DefaultHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public DefaultHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	{
	}
}
