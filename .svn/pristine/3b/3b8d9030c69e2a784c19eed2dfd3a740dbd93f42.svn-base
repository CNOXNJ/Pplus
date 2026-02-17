package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.FieldSpec;

/**
 */
public class JBODetailsHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public JBODetailsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	{
		FieldSpec field = (FieldSpec)userData;

		String value = getOptionalValue(tag, "alignment");
		field.setAlignment(value);

		value = getOptionalValue(tag, "capitalization");
		field.setCapitalization(value);

		value = getOptionalValue(tag, "filler");
		field.setFiller(value);
	}
}
