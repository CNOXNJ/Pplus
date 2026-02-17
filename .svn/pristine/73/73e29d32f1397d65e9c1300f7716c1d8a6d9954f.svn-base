package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH907 */

/**
 * This class is responsible for parsing of the element <em>js.function</em>.
 */
public class JsFunctionHandler
	extends AbstractTagHandler
	implements TagHandler
{
	/**
	 * Constructor
	 */
	public JsFunctionHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	 * Handle an instance of the element <em>js.function</em>
	 */
	public void handle(Element tag, Object userData)
		throws ParseException
	{
		// Collect attribute values.
		PageSpec pageSpec = (PageSpec) userData;
		JsFunctionSpec jsFunction = new JsFunctionSpec(getRequiredValue(tag, "name"));
		jsFunction.setAction(getRequiredValue(tag, "action"));
		jsFunction.setOnComplete(getOptionalValue(tag, "oncomplete"));

		pageSpec.getAjaxFeatures().addJsFunction(jsFunction);

		// Visit each child element.
		HashMap<String, AbstractTagHandler> map = new HashMap<String, AbstractTagHandler>();
		map.put("rerender.mainform", getHandler(tag.getTagName(), "rerender.mainform", new RerenderMainformHandler(getParserFactory())));
		map.put("rerender.messages", getHandler(tag.getTagName(), "rerender.messages", new RerenderMessagesHandler(getParserFactory())));
		map.put("rerender.element", getHandler(tag.getTagName(), "rerender.element", new RerenderElementHandler(getParserFactory())));

		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, jsFunction);
		visitor.visit();
	}
}