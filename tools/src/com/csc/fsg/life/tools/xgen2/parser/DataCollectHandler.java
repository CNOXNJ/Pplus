package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 */
public class DataCollectHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public DataCollectHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	public void handle(Element tag, Object userData)
		throws ParseException {

		UseCaseSpec useCase = (UseCaseSpec)userData;

        // process Data Collect Applicable Attribute
        String applicable = getOptionalValue(tag,"applicable");
        if (applicable != null
        &&  applicable.equalsIgnoreCase("Y")) {
            useCase.setDCApplicable(true);
        }
        else {
            useCase.setDCApplicable(false);
        }

        // process Data Collect Updatable Attribute
        String updatable = getOptionalValue(tag,"updateable");
        if (updatable != null
        &&  updatable.equalsIgnoreCase("Y")) {
            useCase.setDCUpdatable(true);
        }
        else {
            useCase.setDCUpdatable(false);
        }

        // process Data Collect Reversal Updateable Attribute
        String reversalUpdateable = getOptionalValue(tag,"reversal.updateable");
        if (reversalUpdateable != null
        &&  reversalUpdateable.equalsIgnoreCase("Y")) {
            useCase.setDCReversalUpdateable(true);
        }
        else {
            useCase.setDCReversalUpdateable(false);
        }

	}
}
