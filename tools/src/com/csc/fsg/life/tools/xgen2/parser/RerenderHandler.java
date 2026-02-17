package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: T0117 */

/**
 * This class is responsible for parsing of the element <em>rerender</em>.
 */
public class RerenderHandler
	extends AbstractTagHandler
	implements TagHandler
{
	/**
	 * Constructor
	 */
	public RerenderHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	 * Handle an instance of the element <em>rerender</em>
	 */
	public void handle(Element tag, Object userData)
		throws ParseException
	{
		// Collect attribute values.
		CustomConditionSpec customCondSpec = (CustomConditionSpec) userData;
		RerenderSpec rerenderSpec = new RerenderSpec();
		rerenderSpec.setOnRerenderComplete(getOptionalValue(tag, "on.rerender.complete"));

		customCondSpec.setRerender(rerenderSpec);

		// Visit each child element.
		HashMap<String, AbstractTagHandler> map = new HashMap<String, AbstractTagHandler>();
		map.put("rerender.mainform", getHandler(tag.getTagName(), "rerender.mainform", new RerenderMainformHandler(getParserFactory())));
		map.put("rerender.messages", getHandler(tag.getTagName(), "rerender.messages", new RerenderMessagesHandler(getParserFactory())));
		map.put("rerender.element", getHandler(tag.getTagName(), "rerender.element", new RerenderElementHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, rerenderSpec);
		visitor.visit();
	}
}
