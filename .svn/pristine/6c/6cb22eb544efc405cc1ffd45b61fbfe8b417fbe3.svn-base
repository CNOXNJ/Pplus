package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.ErrorSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;

/**
 */
public class ErrorTagHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public ErrorTagHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		FieldSpec field = (FieldSpec)userData;

		ErrorSpec err = new ErrorSpec();
		err.setDescription( getText(tag) );
		err.setCode( getRequiredValue(tag, "id") );
		err.setType( getOptionalValue(tag, "type") );

		field.addErrorCode(err);
	}
}
