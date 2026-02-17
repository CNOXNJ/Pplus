package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class AllowableValuesHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public AllowableValuesHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		FieldSpec field = (FieldSpec)userData;
		AllowableValuesSpec avs = field.getAllowableValuesSpec();
		avs.setRef(getOptionalValue(tag, "ref"));

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("code",
				getHandler(tag.getTagName(), "code",
						   new ValueHandler(getParserFactory())));
		map.put("core.table",
				getHandler(tag.getTagName(), "core.table",
						   new CoreTableAllowableValuesHandler(getParserFactory())));
		map.put("display.table",
				getHandler(tag.getTagName(), "display.table",
						   new DisplayTableAllowableValuesHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, field);
		visitor.visit();

		// Ensure that we have a default allowable value if they specified
		// allowable values and a default value.
		// only for Fixed Default Value

		if(field.getDefaultValue() != null && field.getDefaultValue() instanceof FixedDefaultValueSpec)
		{
			FixedDefaultValueSpec dspec = (FixedDefaultValueSpec)field.getDefaultValue();
			String defaultVal = dspec.getValue();
			List<AllowableValueSpec> avsList = avs.getAllowableValues();
			if ((defaultVal != null)       &&
				(defaultVal.length() > 0)  &&
				(avs.getDefault() == null) &&
				(avsList.size() > 0) )
				throw new Error(" For field '" + field.getName() +
							"' the specified default value '" + defaultVal +
							"' doesn't match any of the core values in the " +
							"specified allowable values.");
		}
	}
}

