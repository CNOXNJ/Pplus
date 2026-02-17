package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.*;

public class GroupTableConditionHandler
	extends AbstractGroupConditionHandler
{

	public GroupTableConditionHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	/**
	 * @see AbstractGroupConditionHandler#getValuesAttr()
	 */
	public String getValuesAttr() {
		return "table.field.value";
	}

	/**
	 * @see AbstractGroupConditionHandler#getConditionSpec(GroupSpec, ValueSet, int, Element)
	 */
	public AbstractConditionSpec getConditionSpec(
		AbstractGroupSpec group,
		ValueSet values,
		int action,
		Element tag)
		throws ParseException {

		TableEventVisitor tv = new TableEventVisitor(tag);
        tv.visit();

        String tableNum = tv.getTableNumber();
        String tableField = tv.getField();
        String effectiveDate = tv.getEffectiveDate();

        return new GroupTableConditionSpec(values, action,
										 tableNum, tableField,effectiveDate);
	}

}

