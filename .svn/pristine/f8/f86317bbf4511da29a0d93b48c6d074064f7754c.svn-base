package com.csc.fsg.life.tools.xgen2.parser;

import java.util.Iterator;
import java.util.List;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.AbstractConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.AllowableValueSpec;
import com.csc.fsg.life.tools.xgen2.model.AllowableValuesSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.RadioButtonGroupFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.TableConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.ValueSet;


/**
 */
public class TableCondHandler
	extends AbstractFieldConditionHandler
	implements TagHandler
{

	public TableCondHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public String getValuesAttr() { return "table.field.value"; }

	public AbstractConditionSpec getConditionSpec(FieldSpec field,
												  ValueSet  values,
												  int       action,
												  String    newValue,
												  Element   tag)
		throws ParseException
	{

		TableEventVisitor tv = new TableEventVisitor(tag);
        tv.visit();

        String tableNum = tv.getTableNumber();
        String tableField = tv.getField();
        String effectiveDate = tv.getEffectiveDate();
        ValueSet allowableCondValues = null;

		String allowableCond = getOptionalValue(tag,"allowable.values");

		// if field is a radio button group then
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
        return new TableConditionSpec(values, action, newValue,
										 tableNum, tableField,effectiveDate,allowableCondValues);
	}
}
