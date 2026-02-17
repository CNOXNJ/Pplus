package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.DataSpec;

/**
 */
public class EventDisablingConditionHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public EventDisablingConditionHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		DataSpec data = (DataSpec)userData;

		HashMap map = new HashMap();
		map.put("event.policy.cond",
				getHandler(tag.getTagName(), "event.policy.cond",
						   new EventPolicyConditionsHandler(getParserFactory())));
		map.put("event.client.cond",
				getHandler(tag.getTagName(), "event.client.cond",
						   new EventPolicyConditionsHandler(getParserFactory())));
		map.put("event.table.cond",
				getHandler(tag.getTagName(), "event.table.cond",
						   new EventTableConditionsHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, data);
		visitor.visit();

	}
}


