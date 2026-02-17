package com.csc.fsg.life.tools.xgen2.parser;

import java.util.Iterator;
import java.util.List;

import org.w3c.dom.Element;

import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xgen2.model.AbstractConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.AllowableValueSpec;
import com.csc.fsg.life.tools.xgen2.model.AllowableValuesSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.ObjectConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.RadioButtonGroupFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.ValueSet;

/**
 */
public class PolicyCondHandler
	extends AbstractFieldConditionHandler
	implements TagHandler
{

	public PolicyCondHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public String getValuesAttr() { return "policy.field.value"; }


	public AbstractConditionSpec getConditionSpec(FieldSpec field,
												  ValueSet  values,
												  int       action,
												  String    newValue,
												  Element   tag)
		throws ParseException
	{

		String policyField 				= getRequiredValue(tag, "policy.field");
		ObjectFieldRef objectFieldRef	= new PolicyFieldMap().getPolicyFieldRef(policyField);
		String allowableValue 			= null;
		ValueSet allowableCondValues 	= null;

		String allowableCond = getOptionalValue(tag,"allowable.values");

		if(field instanceof RadioButtonGroupFieldSpec)
		{
			if(!(allowableCond.equals("")))
			{
				allowableCondValues =
							new ValueSet(allowableCond);
		    	RadioButtonGroupFieldSpec fs = (RadioButtonGroupFieldSpec)field;
		    	AllowableValuesSpec avsObj = fs.getAllowableValuesSpec();
		    	List<AllowableValueSpec> avs = avsObj.getAllowableValues();

				// Iterate over condition values ...
		    	int count = 0;
		    	Iterator it = allowableCondValues.getValues().iterator();
		    	int matchValue = 0;
		    	while (it.hasNext())
		    	{
					String condValue = (String) it.next();
					// Iterate over allowable values ...
					for(Iterator<AllowableValueSpec> itt = avs.iterator(); itt.hasNext(); count++)
					{
						AllowableValueSpec av =
							itt.next();
						String value = av.getCore();
						//checking whether condition value is from core value
						if(value.equals(condValue))
						{
							matchValue++;
						}
					}

				}
				if(matchValue == 0)
		   		{
					throw new ParseException("Condition value of RadioButton " +
									 fs.getName() +
									 " should be from core value");
		   		}
		    }

		}
		return new ObjectConditionSpec(values, action, newValue,
									   objectFieldRef,
									   allowableCondValues);
	}
}


