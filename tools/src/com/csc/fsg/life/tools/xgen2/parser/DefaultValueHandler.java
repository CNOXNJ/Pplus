package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;
import java.util.*;

/**
 */
public class DefaultValueHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public DefaultValueHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		FieldSpec field = (FieldSpec)userData;

		// The default value has one of three children:
		//    fixed.default.value, table.default.value, or
		//    policy.default.value

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("fixed.default.value",
				getHandler(tag.getTagName(), "fixed.default.value",
						   new FixedDefaultValueHandler(getParserFactory())));
		map.put("policy.default.value",
				getHandler(tag.getTagName(), "policy.default.value",
						   new PolicyDefaultValueHandler(getParserFactory())));
		map.put("table.default.value",
				getHandler(tag.getTagName(), "table.default.value",
						   new TableDefaultValueHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, field);
		visitor.visit();
	}

}

