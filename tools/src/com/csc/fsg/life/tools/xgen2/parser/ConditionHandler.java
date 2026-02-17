package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.*;


/**
 */
public class ConditionHandler
	extends AbstractFieldConditionHandler
	implements TagHandler
{

	public ConditionHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	public String getValuesAttr() { return "value"; }


	public AbstractConditionSpec getConditionSpec(FieldSpec field,
												  ValueSet  values,
												  int       action,
												  String    newValue,
												  Element   tag)
		throws ParseException
	{
		//
		field.setPageCondition(true);

		// Check to make sure a checkbox value is "Y", "N", or blank.
		boolean checkcond = false;
		if(field instanceof CheckboxFieldSpec)
		{
		    Iterator it = values.getValues().iterator();
		    String value = "";
		    while (it.hasNext())
		    {
			    value = (String) it.next();
			    if(value.equalsIgnoreCase("Y") ||
				   value.equalsIgnoreCase("N") ||
				   value.equals(""))
			    {
					checkcond = true;
			    }
		    }
		    if(!checkcond)
		    {
				CheckboxFieldSpec cbfspec = (CheckboxFieldSpec)field;
				throw new ParseException("Condition value of Checkbox " +
										 cbfspec.getName() +
										 " should be Y,N or blank");
		    }
		}

		String fieldsStr = getRequiredValue(tag,"field");
		List<Object> fields = new ArrayList<Object>();

		// May not have all fields for ref now, so postpone getting the
		// field until gen time -- just pass a list of field names now.
		StringTokenizer st = new StringTokenizer(fieldsStr, ",");
		while (st.hasMoreTokens()) {
			String fieldName = st.nextToken();
			fields.add(fieldName);
		}

		return new ConditionSpec(values, action, newValue, fields);
	}
}
