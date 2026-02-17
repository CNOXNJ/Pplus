package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 */
public class TrxHistoryHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public TrxHistoryHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException {

		UseCaseSpec useCase = (UseCaseSpec)userData;

        // capture the Trx History Text
		useCase.setTHDescription(getText(tag));

        // process Trx History Applicable Attribute
        String applicable = getOptionalValue(tag,"applicable");
        if (applicable != null
        &&  applicable.equalsIgnoreCase("Y")) {
            useCase.setTHApplicable(true);
        }
        else {
            useCase.setTHApplicable(false);
        }

        // process Trx History Reversable Attribute
        String reversable = getOptionalValue(tag,"reversable");
        if (reversable != null
        &&  reversable.equalsIgnoreCase("Y")) {
            useCase.setTHReversable(true);
        }
        else {
            useCase.setTHReversable(false);
        }

	}
}
