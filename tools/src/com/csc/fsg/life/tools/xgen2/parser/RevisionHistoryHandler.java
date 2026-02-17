package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

/**
 */
public class RevisionHistoryHandler
    extends AbstractTagHandler
    implements TagHandler
{

    public RevisionHistoryHandler(ParserHandlerFactory factory)
    {
        super(factory);
    }

    public RevisionHistoryHandler()
    {
    }

    public void handle(Element tag, Object userData)
        throws ParseException {

        HashMap map = new HashMap();
        map.put("modification",
                getHandler(tag.getTagName(), "modification",
                                new ModificationHandler(getParserFactory())));
        map.put("revision",
                getHandler(tag.getTagName(), "revision",
                                new RevisionHandler(getParserFactory())));
        map.put("mod.comment",
                getHandler(tag.getTagName(), "mod.comment",
                                new ModCommentHandler(getParserFactory())));

        ElementChildVisitor visitor = new ElementChildVisitor(tag, map, userData);
        visitor.visit();
    }
}
