package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.FieldSpec;

/**
 */
public class ErrorCodesHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public ErrorCodesHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		FieldSpec field = (FieldSpec)userData;

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("code",
				getHandler(tag.getTagName(), "code",
						   new ErrorTagHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, field);
		visitor.visit();
	}
}
