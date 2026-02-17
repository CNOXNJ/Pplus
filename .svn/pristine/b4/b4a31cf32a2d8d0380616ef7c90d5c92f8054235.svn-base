package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class ConditionsHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public ConditionsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	public void handle(Element tag, Object userData)
		throws ParseException
	{
		FieldSpec field = (FieldSpec)userData;

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("cond",
				getHandler(tag.getTagName(), "cond",
						   new ConditionHandler(getParserFactory())));
		map.put("table.cond",
				getHandler(tag.getTagName(), "table.cond",
						   new TableCondHandler(getParserFactory())));
		map.put("policy.cond",
				getHandler(tag.getTagName(), "policy.cond",
						   new PolicyCondHandler(getParserFactory())));
		map.put("custom.cond",
				getHandler(tag.getTagName(), "custom.cond",
						   new CustomCondHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, field);
		visitor.visit();
	}
}
