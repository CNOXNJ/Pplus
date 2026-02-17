package com.csc.fsg.life.tools.pplusgen.parser;

import java.util.HashMap;
import java.util.Map;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.DescriptionHandler;
import com.csc.fsg.life.tools.xgen2.parser.ElementChildVisitor;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;
import com.csc.fsg.life.tools.xgen2.parser.SpecialConsiderationsHandler;
import com.csc.fsg.life.tools.xgen2.parser.SpecificationHandler;

/**
 */
public class PPlusSpecificationHandler
	extends SpecificationHandler
	
{

	public PPlusSpecificationHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}
	
	public void handle(Element tag, Object userData)
		throws ParseException {
		
		// Visit the children and gather info ...
		Map<String,AbstractTagHandler> map = new HashMap<String,AbstractTagHandler>();
		map.put("business.process.overview",
				getHandler(tag.getTagName(), "business.process.overview",
						   new DescriptionHandler(getParserFactory())));
		map.put("pplus.specific.processing",
				getHandler(tag.getTagName(), "pplus.specific.processing",
						   new PPlusSpecificProcessingHandler(getParserFactory())));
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
