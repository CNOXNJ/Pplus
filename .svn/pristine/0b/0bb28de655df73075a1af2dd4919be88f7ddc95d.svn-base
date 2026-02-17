package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.DataSpec;
import com.csc.fsg.life.tools.xgen2.model.EventCond;
import com.csc.fsg.life.tools.xgen2.model.ObjectEventCondBase;
import com.csc.fsg.life.common.util.ObjectFieldRef;

/**
 */
public class EventPolicyConditionsHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public EventPolicyConditionsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		DataSpec data = (DataSpec)userData;
		EventCond condition = null;

		// Is this a policy or a client?
		boolean isPolicy = tag.getTagName().equals("event.policy.cond");

		String fieldName;
		if (isPolicy)
			fieldName = getRequiredValue(tag, "policy.field");
		else
			fieldName = getRequiredValue(tag, "client.field");

 		ObjectFieldRef ref;
		if (isPolicy)
			ref = new PolicyFieldMap().getPolicyFieldRef(fieldName);
		else
			ref = new ClientFieldMap().getClientFieldRef(fieldName);

		String value;
		if (isPolicy)
			value = getRequiredValue(tag, "policy.field.value");
		else
			value = getRequiredValue(tag, "client.field.value");

		String typeString = getRequiredValue(tag, "type");
		String message = getRequiredValue(tag, "message");


		if(typeString.equalsIgnoreCase("fatal"))
			condition = new ObjectEventCondBase(ref,value,EventCond.FATAL,message);
		else
			condition = new ObjectEventCondBase(ref,value,EventCond.WARNING,message);

		data.addCondition(condition);

	}
}


