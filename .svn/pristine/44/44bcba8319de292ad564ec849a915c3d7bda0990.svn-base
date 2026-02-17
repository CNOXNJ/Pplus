package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class FieldsHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public FieldsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		UseCaseSpec useCase = (UseCaseSpec)userData;

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("field",
				getHandler(tag.getTagName(), "field",
						   new FieldHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, useCase);
		visitor.visit();
	}
}
