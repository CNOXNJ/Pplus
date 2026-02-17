package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH907 */

public class RerenderMainformHandler
	extends AbstractTagHandler
	implements TagHandler
{
	/**
	 * Constructor.
	 */
	public RerenderMainformHandler(ParserHandlerFactory factory)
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
		rerenderHolder.addRerenderMainform();
	}
}
