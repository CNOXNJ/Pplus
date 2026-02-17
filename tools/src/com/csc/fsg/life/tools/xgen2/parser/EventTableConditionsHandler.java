package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.DataSpec;
import com.csc.fsg.life.tools.xgen2.model.EventCond;
import com.csc.fsg.life.tools.xgen2.model.TableEventCondBase;
import com.csc.fsg.life.tools.xgen2.model.TableRef;

/**
 */
public class EventTableConditionsHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public EventTableConditionsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
            DataSpec data = (DataSpec)userData;
            EventCond tableCondition = null;


            TableEventVisitor tv = new TableEventVisitor(tag);
            tv.visit();
            //iterate throgh tag and get attributes

            String value = getRequiredValue(tag, "table.field.value");
            String typeString = getRequiredValue(tag, "type");
            String message = getRequiredValue(tag, "message");

            String tableNumber = tv.getTableNumber();
            String field = tv.getField();
            String effectiveDate = tv.getEffectiveDate();


            if(typeString.equalsIgnoreCase("fatal"))
                tableCondition = new TableEventCondBase(new TableRef(tableNumber,field,effectiveDate),value,EventCond.FATAL,message);
            else
                tableCondition = new TableEventCondBase(new TableRef(tableNumber,field,effectiveDate),value,EventCond.WARNING,message);

            data.addCondition(tableCondition);
	}
}


