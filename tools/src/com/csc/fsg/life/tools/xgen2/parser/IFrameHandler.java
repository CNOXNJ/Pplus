package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.IFrameSpec;
import com.csc.fsg.life.tools.xgen2.model.PageSpec;


/**
 */
public class IFrameHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public IFrameHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	{
		PageSpec page = (PageSpec)userData;

		IFrameSpec iframeSpec = new IFrameSpec();

		String name = getRequiredValue(tag, "name");

		iframeSpec.setName(name);

		page.addIframes(iframeSpec);
	}

}
