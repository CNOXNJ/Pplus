package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.*;

public class CoreTableAllowableValuesHandler
    extends AbstractTagHandler
    implements TagHandler {

    public CoreTableAllowableValuesHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	 * @see TagHandler#handle(Element, Object)
	 */
	public void handle(Element tag, Object userData) throws ParseException
	{
    	FieldSpec field = (FieldSpec)userData;

		TableEventVisitor tv = new TableEventVisitor(tag);
        tv.visit();

        String tableNumber = tv.getTableNumber();
        String tableField = tv.getField();
        String tableEffDate = tv.getEffectiveDate();

        AllowableValuesSpec avs = field.getAllowableValuesSpec();

        TableAccessSpec trCore = new TableAccessSpec(tableNumber,tableField,tableEffDate);
        avs.setCoreTableRef(trCore);

		field.setAllowableValues(avs);
	}
}
