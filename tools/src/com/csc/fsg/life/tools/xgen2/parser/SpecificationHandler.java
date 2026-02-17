package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

/**
 */
public class SpecificationHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public SpecificationHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException {

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("business.overview",
				getHandler(tag.getTagName(), "business.overview",
						   new DescriptionHandler(getParserFactory())));
		map.put("ota.specific.processing",
				getHandler(tag.getTagName(), "ota.specific.processing",
						   new OTASpecificProcessingHandler(getParserFactory())));
		map.put("related.documents",
				getHandler(tag.getTagName(), "related.documents",
						   new DescriptionHandler(getParserFactory())));
		map.put("special.considerations",
				getHandler(tag.getTagName(), "special.considerations",
						   new SpecialConsiderationsHandler(getParserFactory())));
		map.put("business.requirements",
				getHandler(tag.getTagName(), "business.requirements",
						   new DescriptionHandler(getParserFactory())));

		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
		visitor.visit();
	}
}
