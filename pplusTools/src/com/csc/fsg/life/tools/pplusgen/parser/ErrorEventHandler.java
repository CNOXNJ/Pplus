package com.csc.fsg.life.tools.pplusgen.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.pplusgen.model.PPlusUseCaseSpec;
import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;
import com.csc.fsg.life.tools.xgen2.parser.TagHandler;

/**
 */
public class ErrorEventHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public ErrorEventHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}
	
	public void handle(Element tag, Object userData)
		throws ParseException 
    {
        PPlusUseCaseSpec useCase = (PPlusUseCaseSpec)userData;

        // process Error Event Applicable Attribute
         useCase.setErrorEventApplicable(getBooleanValue(tag,"applicable", true));
        // process Error Event Return Navigation Attribute
         useCase.setErrorEventReturnNavigation(getBooleanValue(tag,"return.navigation", false));
 	}
}
