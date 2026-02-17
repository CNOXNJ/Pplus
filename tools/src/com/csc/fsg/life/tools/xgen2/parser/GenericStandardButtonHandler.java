package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.PageSpec;
import com.csc.fsg.life.tools.xgen2.model.StandardButtonFieldSpec;

/**
 */
public class GenericStandardButtonHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public GenericStandardButtonHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		PageSpec page = (PageSpec)userData;

		// Create the standard button
		String buttonType = tag.getTagName();
		StandardButtonFieldSpec button = new StandardButtonFieldSpec(buttonType);

		button.setAvailable(getOptionalBooleanValue(tag, "available", true));

		String action = getOptionalValue(tag,"action");
		button.setAction(action);

		String onClick = getOptionalValue(tag,"onclick");
		button.setOnClick(onClick);

		// Add the button to the page.
		page.addStandardButton(button);
	}
}
