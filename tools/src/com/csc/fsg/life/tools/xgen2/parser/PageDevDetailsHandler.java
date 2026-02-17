package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.PageSpec;

/* Modifications: ENH907 */

/**
 */
public class PageDevDetailsHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public PageDevDetailsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		PageSpec page = (PageSpec)userData;

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("iframes",
				getHandler(tag.getTagName(), "iframes",
						   new IFrameHandler(getParserFactory())));

		map.put("ajax.features",
				getHandler(tag.getTagName(), "ajax.features",
						   new AjaxFeaturesHandler(getParserFactory())));

		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
		visitor.visit();
	}

}
