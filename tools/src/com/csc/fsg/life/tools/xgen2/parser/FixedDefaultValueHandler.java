package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.DefaultValueSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.FixedDefaultValueSpec;

/**
 */
public class FixedDefaultValueHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public FixedDefaultValueHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	public void handle(Element tag, Object userData)
		throws ParseException
	{
		FieldSpec field = (FieldSpec)userData;

		String value = getOptionalValue(tag, "value");
		if (value != null)
		{
			value = value.trim();
			if (value.equals("") == false)
			{
				if (field.getControlType() == FieldSpec.CONTROLTYPE_CHECKBOX)
				{
					if (field.getDataType() == FieldSpec.DATATYPE_STRING)
					{
						if(!(value.equalsIgnoreCase("Y") ||
							 value.equalsIgnoreCase("N") ||
							 value.equals("")))
						{
							throw new ParseException("Checkbox " + field.getName() +
													 " default value should be Y, N or Blank");
						}
					}
					else
					{
						if(!(value.equalsIgnoreCase("true") ||
							 value.equalsIgnoreCase("false") ||
							 value.equals("")))
						{
							throw new ParseException("Checkbox " + field.getName() +
													 " default value should be True, False or Blank");
						}
					}
				}

				DefaultValueSpec dspec = new FixedDefaultValueSpec(value);
				field.setDefaultValue(dspec);
			}
		}
	}
}
