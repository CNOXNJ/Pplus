package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;
import java.util.Iterator;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.AbstractGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.BookmarkFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.Component;
import com.csc.fsg.life.tools.xgen2.model.DataSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;

/**
 */
public class BookmarkHandler
    extends AbstractTagHandler
    implements TagHandler
{

    public BookmarkHandler(ParserHandlerFactory factory)
    {
        super(factory);
    }

    public void handle(Element tag, Object userData)
        throws ParseException
    {
        PresentationGroupSpec group = (PresentationGroupSpec)userData;

        String target = getRequiredValue(tag, "target");

        BookmarkFieldSpec bkspec =
            new BookmarkFieldSpec( getRequiredValue(tag, "label") );

        bkspec.setRowCol( getOptionalValue(tag,"row.col") );
        bkspec.setName( getRequiredValue(tag, "name") );
        bkspec.setHtmlAlign( getOptionalValue(tag,"align") );
        bkspec.setColSpan( getOptionalInt(tag,"colspan",1) );
        bkspec.setFlip( getOptionalBooleanValue(tag, "flip", false) );
        bkspec.setTarget(target);
        //Checking target matches another group

        Component comp = (Component)group.getParent().getRoot();
        DataSpec dc = comp.getDataSpec();
        Iterator groups = dc.getGroups().iterator();

        boolean targetGroup= false;
        while(groups.hasNext()) {
            AbstractGroupSpec gs = (AbstractGroupSpec)groups.next();
            if (target.equals(gs.getName())) {
                targetGroup=true;
                break;
            }
        }
        if (!targetGroup) {
            throw new ParseException("Bookmark target group not found: " + target);
        }

        group.addLayoutField(bkspec);

        HashMap map = new HashMap();
        map.put("mod.comment",
                getHandler(tag.getTagName(), "mod.comment",
                           new ModCommentHandler(getParserFactory())));
        map.put("description",
                getHandler(tag.getTagName(), "description",
                           new DescriptionHandler(getParserFactory())));

        map.put("tech.notes",
                getHandler(tag.getTagName(), "tech.notes",
                           new DescriptionHandler(getParserFactory())));

        ElementChildVisitor visitor = new ElementChildVisitor(tag, map, bkspec);
        visitor.visit();
    }
}
