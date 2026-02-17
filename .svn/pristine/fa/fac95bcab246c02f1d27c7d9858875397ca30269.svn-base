package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: T0117 */

/**
 */
public class CustomCondHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public CustomCondHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	   Handle a custom condition.
	**/
	public void handle(Element tag, Object userData)
		throws ParseException
	{
		ConditionHolder holder = (ConditionHolder)userData;

		String act = getRequiredValue(tag, "action");
		int action = AbstractConditionSpec.parseAction(act);

		CustomConditionSpec cond = new CustomConditionSpec(action);

		String func = getRequiredValue(tag, "function");
		cond.setFunction(func);

		String t = getRequiredValue(tag, "type");
		cond.setType(t);

        cond.setOnload(getOptionalBooleanValue(tag, "onload", true));

		String sbo = getOptionalValue(tag, "submit.based.on.expression");
		cond.setSubmitBasedOnExpression(sbo);
		
		holder.addCondition(cond);

		// Visit the children and gather info.
		HashMap<String, AbstractTagHandler> map = new HashMap<String, AbstractTagHandler>();
        
        map.put("rerender", getHandler(tag.getTagName(), "rerender", new RerenderHandler(getParserFactory())));
        
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, cond);
		visitor.visit();
	}

}


