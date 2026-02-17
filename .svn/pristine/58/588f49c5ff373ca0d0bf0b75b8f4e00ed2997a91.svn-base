package com.csc.fsg.life.tools.pplusgen.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.pplusgen.model.*;
import com.csc.fsg.life.tools.xgen2.model.*;
import com.csc.fsg.life.tools.xgen2.parser.*;

public class PreservePageStateHandler
	extends AbstractTagHandler
	implements TagHandler
{
	public PreservePageStateHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	{
		PPlusUseCaseSpec useCase = (PPlusUseCaseSpec) userData;
		PreservePageStateSpec spec = new PreservePageStateSpec();
		spec.setPage(getRequiredValue(tag, "page"));
		useCase.addPreservePageStateSpec(spec);
	}
}
