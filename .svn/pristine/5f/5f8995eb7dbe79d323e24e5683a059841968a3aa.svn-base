package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

/**
 */
public class SpecialConsiderationsHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public SpecialConsiderationsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	public void handle(Element tag, Object userData)
		throws ParseException {

		HashMap map = new HashMap();
		map.put("special.user.considerations",
				getHandler(tag.getTagName(), "special.user.considerations",
						   new DescriptionHandler(getParserFactory())));
		map.put("special.technical.considerations",
				getHandler(tag.getTagName(), "special.technical.considerations",
						   new SpecialTechnicalConsiderationsHandler(getParserFactory())));
		map.put("customer.responsibilities",
				getHandler(tag.getTagName(), "customer.responsibilities",
						   new DescriptionHandler(getParserFactory())));
		map.put("issues",
				getHandler(tag.getTagName(), "issues",
						   new DescriptionHandler(getParserFactory())));

		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
		visitor.visit();
	}
}
