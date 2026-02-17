package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class PPlusFieldHandler
	extends FieldHandler
{
	public PPlusFieldHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

    /**
     * For numeric fields, set the flag indicating whether zero values
     * should be displayed as zero, or left blank.
     */
	@Override
    protected void setZeroDisplayAttribute(Element tag, FieldSpec field, int dataType)
    {
        if (dataType == FieldSpec.DATATYPE_CURRENCY)        
            field.setDisplayZeroes(getOptionalBooleanValue(tag, "displayZeroes", true));
        else
        	field.setDisplayZeroes(getOptionalBooleanValue(tag, "displayZeroes", false));
    }
}
