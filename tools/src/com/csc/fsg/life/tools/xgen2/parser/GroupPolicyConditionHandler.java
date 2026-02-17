package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.*;
import com.csc.fsg.life.common.util.ObjectFieldRef;

public class GroupPolicyConditionHandler
	extends AbstractGroupConditionHandler
{

	public GroupPolicyConditionHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	/**
	 * @see AbstractGroupConditionHandler#getValuesAttr()
	 */
	public String getValuesAttr() {
		return "policy.field.value";
	}

	/**
	 * @see AbstractGroupConditionHandler#getConditionSpec(GroupSpec, ValueSet, int, Element)
	 */
	public AbstractConditionSpec getConditionSpec(
		AbstractGroupSpec group,
		ValueSet values,
		int action,
		Element tag)
		throws ParseException
	{

		String policyField 				= getRequiredValue(tag, "policy.field");
		ObjectFieldRef objectFieldRef	= new PolicyFieldMap().getPolicyFieldRef(policyField);

		return new GroupObjectConditionSpec(values, action,
											objectFieldRef);
	}

}

