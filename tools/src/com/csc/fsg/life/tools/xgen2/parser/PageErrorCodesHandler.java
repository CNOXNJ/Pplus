package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

/**
 */
public class PageErrorCodesHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public PageErrorCodesHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
        // Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("code",
				getHandler(tag.getTagName(), "code", new PageErrorTagHandler(getParserFactory())));
        ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
		visitor.visit();
	}
}
