package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class InhibitConfirmHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public InhibitConfirmHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		PresentationGroupSpec group = (PresentationGroupSpec)userData;
		PageSpec pspec = null;
		AbstractCodeSpec abspec = getRoot(group.getParent());
		if(abspec instanceof PageSpec)
		{
			pspec = (PageSpec)abspec;
		}

		if(pspec != null)
		{
			if(!pspec.getInhibitConfirm())
				throw new ParseException("Page Attribute Inhibit Confirm should be Y");
		}

			InhibitConfirmSpec ihcfpec = new InhibitConfirmSpec();
			ihcfpec.setRowCol( getOptionalValue(tag,"row.col"));
            ihcfpec.setName("inhibitConfirm");
            ihcfpec.setLabel("Inhibit Confirm");
			group.addLayoutField(ihcfpec);
	}

	public AbstractCodeSpec getRoot(AbstractCodeSpec pspec)
	{
		AbstractCodeSpec aspec = pspec.getParent();
		if(aspec instanceof PresentationGroupSpec)
		{
			return getRoot(aspec);
		}
		else
		{
			return aspec;
		}
	}
}
