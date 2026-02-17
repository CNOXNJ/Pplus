package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

/**
 */
public class OTASpecificProcessingHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public OTASpecificProcessingHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	public void handle(Element tag, Object userData)
		throws ParseException {

		HashMap map = new HashMap();
		map.put("navigation",
				getHandler(tag.getTagName(), "navigation",
						   new DescriptionHandler(getParserFactory())));
		map.put("fields.added",
				getHandler(tag.getTagName(), "fields.added",
						   new DescriptionHandler(getParserFactory())));
		map.put("fields.removed",
				getHandler(tag.getTagName(), "fields.removed",
						   new DescriptionHandler(getParserFactory())));
		map.put("table.lookup.fields",
				getHandler(tag.getTagName(), "table.lookup.fields",
						   new DescriptionHandler(getParserFactory())));
		map.put("back.date.reason.processing",
				getHandler(tag.getTagName(), "back.date.reason.processing",
						   new BackDateReasonProcessingHandler(getParserFactory())));
		map.put("disqualifying.event.processing",
				getHandler(tag.getTagName(), "disqualifying.event.processing",
						   new DisqualifyingEventProcessingHandler(getParserFactory())));
		map.put("data.collect",
				getHandler(tag.getTagName(), "data.collect",
						   new DataCollectHandler(getParserFactory())));
		map.put("revolving.error",
				getHandler(tag.getTagName(), "revolving.error",
						   new RevolvingErrorHandler(getParserFactory())));
		map.put("trx.history",
				getHandler(tag.getTagName(), "trx.history",
						   new TrxHistoryHandler(getParserFactory())));
		map.put("reversals",
				getHandler(tag.getTagName(), "reversals",
						   new DescriptionHandler(getParserFactory())));
		map.put("common.controls",
				getHandler(tag.getTagName(), "common.controls",
						   new DescriptionHandler(getParserFactory())));
		map.put("page.errors",
				getHandler(tag.getTagName(), "page.errors",
						   new PageErrorsHandler(getParserFactory())));

		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
		visitor.visit();
	}
}
