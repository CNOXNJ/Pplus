package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;
import com.csc.fsg.life.tools.xgen2.model.*;
import com.csc.fsg.life.common.util.TagHelper;

/**
 */
public class DisqualifyingEventProcessingHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public DisqualifyingEventProcessingHandler(ParserHandlerFactory factory)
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
            useCase.setDisqEventProcApplicable(true);
        }
        else {
            useCase.setDisqEventProcApplicable(false);
        }
	}
}
