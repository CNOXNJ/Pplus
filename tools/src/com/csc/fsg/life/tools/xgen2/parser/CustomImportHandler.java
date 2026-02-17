package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

public class CustomImportHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public CustomImportHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	{
		UseCaseSpec useCase = (UseCaseSpec) userData;

		String name = getRequiredValue(tag, "name");
		useCase.addCustomImport(name);
	}

}
