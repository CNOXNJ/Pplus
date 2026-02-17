package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

/**
 */
public class PageErrorsHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public PageErrorsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
          // Visit the children and gather info ...
          HashMap map = new HashMap();
		  map.put("description",
				  getHandler(tag.getTagName(), "description",
							 new DescriptionHandler(getParserFactory())));
          map.put("error.codes",
				  getHandler(tag.getTagName(), "error.codes",
							 new PageErrorCodesHandler(getParserFactory())));
          ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
          visitor.visit();
	}
}
