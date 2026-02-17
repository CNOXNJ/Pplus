package com.csc.fsg.life.tools.pplusgen.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.pplusgen.model.PPlusUseCaseSpec;
import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;
import com.csc.fsg.life.tools.xgen2.parser.TagHandler;

/**
 */
public class PPlusTrxHistoryHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public PPlusTrxHistoryHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException 
    {	
        PPlusUseCaseSpec useCase = (PPlusUseCaseSpec)userData;
        
        // process Trx History Reversable Attribute
        useCase.setTrxHistoryReversable(getBooleanValue(tag,"reversable", false));
	}
}
