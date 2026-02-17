package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.AbstractGroupSpec;

/**
 */
public class GroupConditionsHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public GroupConditionsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
   {
	   AbstractGroupSpec group = (AbstractGroupSpec)userData;

	   HashMap map = new HashMap();
	   map.put("custom.cond",
			   getHandler(tag.getTagName(), "custom.cond",
						  new CustomCondHandler(getParserFactory())));
	   map.put("group.table.cond",
			   getHandler(tag.getTagName(), "group.table.cond",
						  new GroupTableConditionHandler(getParserFactory())));
	   map.put("group.policy.cond",
			   getHandler(tag.getTagName(), "group.policy.cond",
						  new GroupPolicyConditionHandler(getParserFactory())));
	   ElementChildVisitor visitor = new ElementChildVisitor(tag, map, group);
	   visitor.visit();

   }
}
