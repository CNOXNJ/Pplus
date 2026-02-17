package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;

public class ModificationHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public ModificationHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		AbstractCodeSpec abstractCodeSpec = (AbstractCodeSpec)userData;
    }
}
