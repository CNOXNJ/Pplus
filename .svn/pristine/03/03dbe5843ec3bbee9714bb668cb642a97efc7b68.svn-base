package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class PagesHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public PagesHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		PresentationSpec pspec = (PresentationSpec)userData;

		String style = getOptionalValue(tag, "style");
		if ((style != null) && !style.equals(""))
		{
			if (style.equalsIgnoreCase("default"))
				pspec.setStyle( PresentationSpec.STYLE_DEFAULT );
			else if (style.equalsIgnoreCase("wizard1"))
				pspec.setStyle( PresentationSpec.STYLE_WIZARD1 );
			else if(style.equalsIgnoreCase("popup"))
				pspec.setStyle(PresentationSpec.STYLE_POPUP);
			else
				throw new ParseException("Unknown style <" + style + "> on pages element.");
		}

		// Visit the children and gather info ...
		HashMap map = new HashMap();
		map.put("page",	getHandler(tag.getTagName(), "page", new PageHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, pspec);
		visitor.visit();
	}
}