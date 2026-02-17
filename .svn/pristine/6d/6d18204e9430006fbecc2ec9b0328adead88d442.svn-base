package com.csc.fsg.life.tools.pplusgen.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.pplusgen.model.PPlusPageSpec;
import com.csc.fsg.life.tools.xgen2.model.PageSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationSpec;
import com.csc.fsg.life.tools.xgen2.parser.PageHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;

/**
 */
public class PPlusPageHandler
	extends PageHandler
{
	public PPlusPageHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	protected PageSpec createPageSpec(Element tag, PresentationSpec pspec)
	{
		PPlusPageSpec page = new PPlusPageSpec( getRequiredValue(tag, "title") );

		// handle pplus specific attributes.
		page.setDelete    ( getOptionalBooleanValue(tag, "delete",    false) );
		page.setTopOfPage ( getOptionalBooleanValue(tag, "topOfPage", false) );
		page.setPageType  ( getOptionalValue(tag,"pageType") );
		
		return page;
	}
}
