package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class StandardButtonHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public StandardButtonHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		PageSpec page = (PageSpec)userData;

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("cancel", getHandler(tag.getTagName(), "cancel",
									 new GenericStandardButtonHandler(getParserFactory())));
		map.put("submit", getHandler(tag.getTagName(), "submit",
									 new GenericStandardButtonHandler(getParserFactory())));
		map.put("next", getHandler(tag.getTagName(), "next",
								   new GenericStandardButtonHandler(getParserFactory())));
		map.put("previous", getHandler(tag.getTagName(), "previous",
									   new GenericStandardButtonHandler(getParserFactory())));
		map.put("finish", getHandler(tag.getTagName(), "finish",
									 new GenericStandardButtonHandler(getParserFactory())));
		map.put("delete", getHandler(tag.getTagName(), "delete",
				 new GenericStandardButtonHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, page);
		visitor.visit();
	}
}
