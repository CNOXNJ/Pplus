package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.*;


/**
 */
abstract public class AbstractGroupConditionHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public AbstractGroupConditionHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	   Get the condition spec object.
	**/
	abstract public AbstractConditionSpec
		getConditionSpec(AbstractGroupSpec group,
						 ValueSet  values,
						 int       action,
						 Element   tag)
		throws ParseException;

	/**
	   Get the values that trigger this condition.
	**/
	abstract public String getValuesAttr();

	/**
	   Handle the condition element.
	**/
	public void handle(Element tag, Object userData)
		throws ParseException
	{
		AbstractGroupSpec group = (GroupSpec)userData;

		// Get the values that trigger the condition
		ValueSet values =
			new ValueSet(getOptionalValue(tag, getValuesAttr()));

		// The action of the condition.
		String action = getRequiredValue(tag,"action");
		int actionValue = ConditionSpec.parseAction(action);

		// The new field value if the action is set-value.
		String newValue = getOptionalValue(tag, "target.value");

		// Call the derived class to do the rest of the work.
		AbstractConditionSpec cond =
			getConditionSpec(group, values, actionValue,tag);

		cond.setParent(group);
		group.addCondition(cond);
	}
}
