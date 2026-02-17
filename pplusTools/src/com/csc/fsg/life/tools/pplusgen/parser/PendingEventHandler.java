package com.csc.fsg.life.tools.pplusgen.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.pplusgen.model.PPlusUseCaseSpec;
import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;
import com.csc.fsg.life.tools.xgen2.parser.TagHandler;


/**
 */
public class PendingEventHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public PendingEventHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException 
    {	
		PPlusUseCaseSpec useCase = (PPlusUseCaseSpec)userData;

        // process Pending Event Applicable Attribute
        useCase.setPendingEventApplicable(getBooleanValue(tag,"applicable", true));
        // process Pending Event Updateable Attribute
        useCase.setPendingEventUpdateable(getBooleanValue(tag,"updateable", false));
        // process Pending Event Return Navigation Attribute
        useCase.setPendingEventReturnNavigation(getBooleanValue(tag,"return.navigation", false));
    }
}
