package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.*;

public class DevDetailsComponentHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public DevDetailsComponentHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	 * @see TagHandler#handle(Element, Object)
	 */
	public void handle(Element tag, Object userData) throws ParseException {



		Component comp = (Component)userData;

		String customCodeClass = getOptionalValue(tag, "customCodeClass");
		String applyCustomCodeTo = getOptionalValue(tag, "applyCustomCodeTo");
		String componentInterface = getOptionalValue(tag, "componentInterFace");
		String existingJbo = getOptionalValue(tag, "existingJbo");

		comp.setCustomCodeClass(customCodeClass);
		comp.setApplyCustomCodeTo(applyCustomCodeTo);
		comp.setComponentInterFace(componentInterface);
		comp.setExistingJbo(existingJbo);

		if((customCodeClass != null && customCodeClass.length()>0))
			if(applyCustomCodeTo == null || applyCustomCodeTo.equals(""))
				throw new ParseException("Please specify where to apply Custom code: Attribute applyCustomCodeTo");

		String product = getOptionalValue(tag, "productcode");
		comp.setProductCode(product);

	}

}

