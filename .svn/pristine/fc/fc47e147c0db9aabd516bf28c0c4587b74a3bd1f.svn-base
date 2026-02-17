package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 */
public class RevolvingErrorHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public RevolvingErrorHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException {

		UseCaseSpec useCase = (UseCaseSpec)userData;

        // process Revolving Error Applicable Attribute
        String applicable = getOptionalValue(tag,"applicable");
        if (applicable != null
        &&  applicable.equalsIgnoreCase("Y")) {
            useCase.setREApplicable(true);
        }
        else {
            useCase.setREApplicable(false);
        }

        // process Revolving Error Updatable Attribute
        String updatable = getOptionalValue(tag,"updateable");
        if (updatable != null
        &&  updatable.equalsIgnoreCase("Y")) {
            useCase.setREUpdatable(true);
        }
        else {
            useCase.setREUpdatable(false);
        }

        // process Revolving Error Reversal Updateable Attribute
        String reversalUpdateable = getOptionalValue(tag,"reversal.updateable");
        if (reversalUpdateable != null
        &&  reversalUpdateable.equalsIgnoreCase("Y")) {
            useCase.setREReversalUpdateable(true);
        }
        else {
            useCase.setREReversalUpdateable(false);
        }

	}
}
