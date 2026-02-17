package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 */
public class RevisionHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public RevisionHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException {

		UseCaseSpec useCase = (UseCaseSpec)userData;

        // process Revision Author Attribute
        if (useCase.getAuthor() == null)
            useCase.setAuthor(getOptionalValue(tag,"author"));

    }
}
