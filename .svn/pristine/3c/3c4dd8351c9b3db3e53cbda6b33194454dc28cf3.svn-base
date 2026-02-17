package com.csc.fsg.life.tools.pplusgen.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.pplusgen.model.PPlusUseCaseSpec;
import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;

/**
 */
public class PPlusUseCaseHandler
	extends AbstractTagHandler
{
	public PPlusUseCaseHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		PPlusUseCaseSpec spec = (PPlusUseCaseSpec)userData;
		
		// handle pplus specific attributes.
		spec.setBannerType   ( getOptionalValue(tag, "bannerType") );
		spec.setSearchType   ( getOptionalValue(tag, "searchType") );
		spec.setResetSearch  ( getOptionalBooleanValue(tag, "resetSearch", false) );
		spec.setIndexDetailPage ( getOptionalBooleanValue(tag, "indexDetailPage", false) );
		spec.setNoOfTabRow   ( getOptionalValue(tag,"noOfTabRow") );
		spec.setMenu   ( getOptionalValue(tag,"menu") );
	}
}
