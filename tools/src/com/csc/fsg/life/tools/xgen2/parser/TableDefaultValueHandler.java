package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.DefaultValueSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.TableDefaultValueSpec;

public class TableDefaultValueHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public TableDefaultValueHandler(ParserHandlerFactory factory)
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
        String effectiveDate = tv.getEffectiveDate();

		DefaultValueSpec dspec = new TableDefaultValueSpec(tableNumber,tableField,effectiveDate);
		field.setDefaultValue(dspec)	;


	}

}

