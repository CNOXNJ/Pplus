package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;


/**
 */
public class CustomIncludeHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public CustomIncludeHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	{
		UseCaseSpec useCase = (UseCaseSpec)userData;

		String name = getRequiredValue(tag, "name");
		String type = getRequiredValue(tag, "type");

		if (type.equalsIgnoreCase("jsp"))
			useCase.addJspInclude(name);
		else
			useCase.addJavascriptInclude(name);
	}

}
