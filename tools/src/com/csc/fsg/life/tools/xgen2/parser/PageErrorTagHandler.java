package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.ErrorSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 */
public class PageErrorTagHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public PageErrorTagHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		UseCaseSpec useCase = (UseCaseSpec)userData;

		ErrorSpec errorSpec = new ErrorSpec();
		errorSpec.setDescription( getText(tag) );
		errorSpec.setCode( getRequiredValue(tag, "id") );
		errorSpec.setType( getOptionalValue(tag, "type") );

		useCase.addPageErrorCode(errorSpec);
	}
}
