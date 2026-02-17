package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;
import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class BackDateReasonProcessingHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public BackDateReasonProcessingHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}
	
	public void handle(Element tag, Object userData)
		throws ParseException {
		
		UseCaseSpec useCase = (UseCaseSpec)userData;

        // process Applicable Attribute
        String applicable = getOptionalValue(tag,"applicable");
        if (applicable != null 
        &&  applicable.equalsIgnoreCase("Y")) {
            useCase.setBackDateReasonApplicable(true);
        }
        else { 
            useCase.setBackDateReasonApplicable(false);
        }
	}
}
