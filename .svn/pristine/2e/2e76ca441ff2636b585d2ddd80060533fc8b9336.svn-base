package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;
import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.*;


/**
 **/
public class ButtonHandler
    extends AbstractTagHandler
    implements TagHandler
{

    public ButtonHandler(ParserHandlerFactory factory)
    {
        super(factory);
    }

    public void handle(Element tag, Object userData)
        throws ParseException
    {
        PresentationGroupSpec group = (PresentationGroupSpec)userData;

        ButtonFieldSpec btspec =
            new ButtonFieldSpec( getRequiredValue(tag, "label") );
        btspec.setRowCol( getOptionalValue(tag,"row.col"));
        btspec.setName( getRequiredValue(tag, "name") );
        btspec.setHtmlAlign( getOptionalValue(tag,"align") );
        btspec.setColSpan( getOptionalInt(tag,"colspan",1) );
        btspec.setFlip( getOptionalBooleanValue(tag, "flip", false) );
        
        String onclick = getOptionalValue(tag,"onclick");
        if (onclick != null && !onclick.equals(""))
        	btspec.setOnclick( onclick );
        
        String action = getOptionalValue(tag,"action");
        if (action != null && !action.equals(""))
        	btspec.setAction( action );

        btspec.setType( getRequiredValue(tag, "type") );

        // security related
        String area = getOptionalValue(tag, "functional.area");
        if (area != null)
            btspec.setFunctionalArea(area);
        else
            btspec.setFunctionalArea("");
        
        String busEvent = getOptionalValue(tag, "business.event");
        if (busEvent != null)
            btspec.setBusinessEvent(busEvent);
        else
            btspec.setBusinessEvent("");
        
        String busFunction = getOptionalValue(tag, "business.function");
        if (busFunction != null)
            btspec.setBusinessFunction(busFunction);
        else
            btspec.setBusinessFunction("");
        
        String busEventType = getOptionalValue(tag, "business.event.type");
        if (busEventType != null)
            btspec.setBusinessEventType(busEventType);
        else
            btspec.setBusinessEventType("");
        
        // get "description" element
        String buttonDesc = "No Button Description";
        NodeList descElems = tag.getElementsByTagName("description");
        // loop through elements
        if (descElems.getLength() > 0) {
            Node description = descElems.item(0);
            buttonDesc = getText((Element)description);
        }
        btspec.setDescription(buttonDesc);

        group.addLayoutField(btspec);

        HashMap map = new HashMap();
        map.put("description",
                getHandler(tag.getTagName(), "description",
                           new DescriptionHandler(getParserFactory())));
        map.put("custom.cond",
                getHandler(tag.getTagName(), "custom.cond",
                           new CustomCondHandler(getParserFactory())));
        map.put("tech.notes",
                getHandler(tag.getTagName(), "tech.notes",
                           new DefaultHandler(getParserFactory())));
        map.put("mod.comment",
                getHandler(tag.getTagName(), "mod.comment",
                           new ModCommentHandler(getParserFactory())));

        ElementChildVisitor visitor = new ElementChildVisitor(tag, map, btspec);
        visitor.visit();
    }
}
