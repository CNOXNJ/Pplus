package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH907 */

public class PollHandler
	extends AbstractTagHandler
	implements TagHandler
{
	/**
	 * Constructor.
	 */
	public PollHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	 * Build attributes and child elements for the element &lt;poll&gt;.
	 */
	public void handle(Element tag, Object userData)
		throws ParseException
	{
		// Collect attribute values.
		PageSpec page = (PageSpec) userData;
		PollSpec poll = new PollSpec(getRequiredValue(tag, "name"));
		poll.setInterval(getOptionalInt(tag, "interval", 1000));
		poll.setAction(getOptionalValue(tag, "action"));
		poll.setEnabled(getOptionalValue(tag, "enabled"));
		poll.setOncomplete(getOptionalValue(tag, "oncomplete"));

		page.getAjaxFeatures().addPoll(poll);

		// Visit each child element.
		HashMap<String, AbstractTagHandler> map = new HashMap<String, AbstractTagHandler>();
		map.put("rerender.mainform", getHandler(tag.getTagName(), "rerender.mainform", new RerenderMainformHandler(getParserFactory())));
		map.put("rerender.messages", getHandler(tag.getTagName(), "rerender.messages", new RerenderMessagesHandler(getParserFactory())));
		map.put("rerender.element", getHandler(tag.getTagName(), "rerender.element", new RerenderElementHandler(getParserFactory())));

		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, poll);
		visitor.visit();
	}
}
