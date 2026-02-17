package com.csc.fsg.life.tools.pplusgen.parser;

import java.util.HashMap;
import java.util.Map;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.DescriptionHandler;
import com.csc.fsg.life.tools.xgen2.parser.ElementChildVisitor;
import com.csc.fsg.life.tools.xgen2.parser.PageErrorsHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;
import com.csc.fsg.life.tools.xgen2.parser.TagHandler;


/**
 */
public class PPlusSpecificProcessingHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public PPlusSpecificProcessingHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	public void handle(Element tag, Object userData)
		throws ParseException {
		
		Map<String,AbstractTagHandler> map = new HashMap<String,AbstractTagHandler>();
		map.put("navigation",
				getHandler(tag.getTagName(), "navigation",
						   new DescriptionHandler(getParserFactory())));
		
		map.put("pending.events",
				getHandler(tag.getTagName(), "pending.events",
						   new PendingEventHandler(getParserFactory())));
		map.put("error.events",
				getHandler(tag.getTagName(), "error.events",
						   new ErrorEventHandler(getParserFactory())));
		//Needs to modify
		map.put("history",
				getHandler(tag.getTagName(), "history",
						   new PPlusTrxHistoryHandler(getParserFactory())));
		
		/*map.put("common.controls",
				getHandler(tag.getTagName(), "common.controls",
						   new DescriptionHandler(getParserFactory())));*/
		map.put("page.errors",
				getHandler(tag.getTagName(), "page.errors",
						   new PageErrorsHandler(getParserFactory())));

		map.put("preserve.page.state",
						getHandler(tag.getTagName(), "preserve.page.state",
								   new PreservePageStateHandler(getParserFactory())));

		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
		visitor.visit();
	}
}
