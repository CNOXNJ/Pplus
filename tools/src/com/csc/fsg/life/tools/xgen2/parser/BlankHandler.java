package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class BlankHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public BlankHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		PresentationGroupSpec group = (PresentationGroupSpec)userData;

		BlankFieldSpec bspec = new BlankFieldSpec();
		bspec.setRowCol( getOptionalValue(tag,"row.col"));
		bspec.setColSpan( getOptionalInt(tag,"colspan",1) );
		group.addLayoutField(bspec);

	}
}
