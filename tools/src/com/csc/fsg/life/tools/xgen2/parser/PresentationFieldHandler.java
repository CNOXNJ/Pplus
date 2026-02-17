package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.RadioButtonGroupFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.TextFieldSpec;

/**
 */
public class PresentationFieldHandler
	extends AbstractTagHandler
	implements TagHandler
{
	PresentationGroupSpec m_group;

	public PresentationFieldHandler(ParserHandlerFactory factory,
									PresentationGroupSpec group)
	{
		super(factory);
		m_group = group;
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		//PresentationGroupSpec group = (PresentationGroupSpec)userData;

		String name = getRequiredValue(tag, "name");
		FieldSpec field = m_group.getField(name);
		if (field==null)
			throw new ParseException("pfield reference " + name + " not found.");

		// field is a copy (supposedly), so just override attribute
		field.setColSpan( getOptionalInt(tag,"colspan",1) );

		// Set the hidden status of the field.
		String hideVal = getOptionalValue(tag, "hide");
		if (hideVal == null) hideVal = "N";
		if (hideVal.equalsIgnoreCase("Y"))
			field.setHiddenStatus(FieldSpec.HIDDEN);
		else if (hideVal.equalsIgnoreCase("conditional"))
			field.setHiddenStatus(FieldSpec.CONDITIONALLY_HIDDEN);
		else
			field.setHiddenStatus(FieldSpec.NOT_HIDDEN);

		field.setHtmlAlign( getOptionalValue(tag,"align") );
		field.setRowCol( getOptionalValue(tag,"row.col") );
		field.setWidth( getOptionalValue(tag, "width") );
		field.setFlip( getOptionalBooleanValue(tag, "flip", false) );
		field.setDynamicLabel( getOptionalBooleanValue(tag, "dynamic.label", false) );
		String visPic = getOptionalValue(tag, "visible.picsize");
		if ((visPic != null) && ( ! visPic.equals("") ))
		{
			if (field instanceof TextFieldSpec)
			{
				visPic = visPic.trim();
				try
				{
					((TextFieldSpec)field).
						setVisiblePicSize( Integer.parseInt(visPic) );
				}
				catch(NumberFormatException nfe)
				{
					throw new ParseException("Attribute visible.picsize must be numeric.  Found value '" + visPic + "' on field '" + field.getName() + "'.");
				}
			}
			else
			{
				throw new ParseException("Attribute visible.picsize is only applicable on text control types, specified on field '" + field.getName() + "'.");
			}
		}

		// Get the vertical boolean attribute
		boolean vertical = getBooleanValue(tag, "vertical", false);
		String fieldSpanStr = getOptionalValue(tag, "radios.in.cell");
		boolean fieldSpan = false;
		if ((fieldSpanStr != null) && ( ! fieldSpanStr.equals("") ))
		{
			if (fieldSpanStr.equals("1"))
				fieldSpan = true;
		}
		if (vertical || fieldSpan)
		{
			// If this is not a radio button throw an exception.
			if (field.getControlType() != FieldSpec.CONTROLTYPE_RADIO)
			{
				String attr = "vertical";
				if (fieldSpan)
					attr = "radios.in.cell";

				throw new ParseException("Attribute " + attr +
										 " is only applicable on radio buttons, " +
										 "but is specified on field '" + field.getName() + "' " +
										 "which is a " +
										 FieldSpec.getControlTypeString(field.getControlType()) +
										 " field." );
			}

			if (vertical)
				((RadioButtonGroupFieldSpec)field).setVertical();

			((RadioButtonGroupFieldSpec)field).setFieldSpan(fieldSpan);
		}
        
        String total = getOptionalValue(tag, "total");
        if (total != null && total.trim().length() > 0)
            field.setTotal(total);
        
        // Visit all child elements
        Map<String, AbstractTagHandler> map = new HashMap<String, AbstractTagHandler>();
        map.put("suggestion.box",
                 getHandler(tag.getTagName(), "suggestion.box",
                 new SuggestionBoxHandler(getParserFactory())));
        ElementChildVisitor visitor = new ElementChildVisitor(tag, map, field);
        visitor.visit();
	}
}
