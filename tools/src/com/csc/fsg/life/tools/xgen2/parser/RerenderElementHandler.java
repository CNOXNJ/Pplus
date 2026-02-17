package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH907 */

public class RerenderElementHandler
	extends AbstractTagHandler
	implements TagHandler
{
	/**
	 * Constructor.
	 */
	public RerenderElementHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	 * Build attributes and child elements for the element &lt;poll&gt;.
	 */
	public void handle(Element tag, Object userData)
		throws ParseException
	{
		RerenderElementHolderSpec rerenderHolder = (RerenderElementHolderSpec) userData;
		RerenderElementSpec rerender = new RerenderElementSpec(getRequiredValue(tag, "name"));
		rerenderHolder.addRerenderElement(rerender);
	}
}
