package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xgen2.model.DefaultValueSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.ObjectDefaultValueSpec;


public class PolicyDefaultValueHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public PolicyDefaultValueHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	/**
	 * @see TagHandler#handle(Element, Object)
	 */
	public void handle(Element tag, Object userData) throws ParseException
	{
		FieldSpec field = (FieldSpec)userData;

		String policyField = getRequiredValue(tag, "policy.field");
		ObjectFieldRef objectFieldRef	= new PolicyFieldMap().getPolicyFieldRef(policyField);

		DefaultValueSpec dspec = new ObjectDefaultValueSpec(objectFieldRef);
		field.setDefaultValue(dspec);

	}

}

