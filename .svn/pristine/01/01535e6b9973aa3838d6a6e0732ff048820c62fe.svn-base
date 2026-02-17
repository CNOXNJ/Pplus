package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.PresentationSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 */
public class PresentationHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public PresentationHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		UseCaseSpec usecase = (UseCaseSpec)userData;

		PresentationSpec presentation = new PresentationSpec();
		usecase.setPresentationSpec(presentation);

		HashMap map = new HashMap();
		map.put("pages",
				getHandler(tag.getTagName(), "pages",
						   new PagesHandler(getParserFactory())));
        
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, presentation);
		visitor.visit();
	}
}
