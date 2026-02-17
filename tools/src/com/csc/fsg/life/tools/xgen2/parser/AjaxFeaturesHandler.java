package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;

import org.w3c.dom.*;

/* Modifications: ENH907 */

/**
 * This class is responsible for parsing of the element <em>ajax.features</em>.
 */
public class AjaxFeaturesHandler
	extends AbstractTagHandler
	implements TagHandler
{
	/**
	 * Constructor
	 */
	public AjaxFeaturesHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	 * Handle an instance of the element <em>ajax.features</em>
	 */
	public void handle(Element tag, Object userData)
		throws ParseException
	{
		// Visit the children and gather info ...
		HashMap<String, AbstractTagHandler> map = new HashMap<String, AbstractTagHandler>();
		map.put("poll", getHandler(tag.getTagName(), "poll", 
						new PollHandler(getParserFactory())));
		map.put("js.function", getHandler(tag.getTagName(), "js.function", 
						new JsFunctionHandler(getParserFactory())));

		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
		visitor.visit();
	}
}