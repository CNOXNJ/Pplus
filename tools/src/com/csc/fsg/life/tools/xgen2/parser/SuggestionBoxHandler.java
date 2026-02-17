package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

public class SuggestionBoxHandler
	extends AbstractTagHandler
	implements TagHandler
{
	private static final String INVALID_TYPE_MESSAGE = "The element suggestion.box must be associated with a field, whose datatype and controltype both have value of \"text\".";

	public SuggestionBoxHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		if (userData instanceof TextFieldSpec)
		{
			TextFieldSpec field = (TextFieldSpec) userData;
			if (field.getDataType() != FieldSpec.DATATYPE_STRING)
				throw new ParseException(INVALID_TYPE_MESSAGE);

			SuggestionBoxSpec suggestion = new SuggestionBoxSpec();
			suggestion.setListOfSuggestions(getRequiredValue(tag, "list.of.suggestions"));
			suggestion.setFetchValue(getRequiredValue(tag, "fetch.value"));

			String reRender = getOptionalValue(tag, "rerender");
			if (reRender != null && reRender.trim().length() > 0)
				suggestion.setReRender(reRender);

			suggestion.setFirst(new Integer(getOptionalInt(tag, "first", 0)));
			suggestion.setMinChars(new Integer(getOptionalInt(tag, "minChars", 1)));
			suggestion.setRequestDelay(new Integer(getOptionalInt(tag, "requestDelay", 0)));

			int width = getOptionalInt(tag, "width", 0);
			if (width > 0)
				suggestion.setWidth(new Integer(width));

			int height = getOptionalInt(tag, "height", 0);
			if (height > 0)
				suggestion.setHeight(new Integer(height));

			field.setSuggestionBox(suggestion);
		}
		else
		{
			throw new ParseException(INVALID_TYPE_MESSAGE);
		}
	}
}
