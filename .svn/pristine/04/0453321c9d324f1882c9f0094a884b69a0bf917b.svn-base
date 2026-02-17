package com.csc.fsg.life.tools.xgen2.parser;

import java.util.*;
import org.w3c.dom.*;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class LabelHandler
    extends AbstractTagHandler
    implements TagHandler
{
    public LabelHandler(ParserHandlerFactory factory)
    {
        super(factory);
    }

    public void handle(Element tag, Object userData)
        throws ParseException
    {
        PresentationGroupSpec group = (PresentationGroupSpec)userData;

        String text = getText(tag);
        LabelFieldSpec lspec = new LabelFieldSpec( text );
        
        // since labels don't have names, build one
        lspec.setName(AbstractCodeSpec.nameToId(text));
        
        lspec.setRowCol( getOptionalValue(tag,"row.col"));
        lspec.setHtmlAlign( getOptionalValue(tag,"align") );
        lspec.setColSpan( getOptionalInt(tag,"colspan",1) );
        lspec.setFlip( getOptionalBooleanValue(tag, "flip", false) );
        lspec.setHeaderInd( getOptionalBooleanValue(tag, "header", false) );
        lspec.setDynamic( getOptionalBooleanValue(tag, "dynamic", false) );
        group.addLayoutField(lspec);

        HashMap map = new HashMap();
        map.put("mod.comment",
                getHandler(tag.getTagName(), "mod.comment",
                           new ModCommentHandler(getParserFactory())));

        ElementChildVisitor visitor = new ElementChildVisitor(tag, map, lspec);
        visitor.visit();
    }
}
