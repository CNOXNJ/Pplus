package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.DataSpec;
import com.csc.fsg.life.tools.xgen2.model.GroupSpec;

/**
 */
public class GroupHandler
    extends AbstractTagHandler
    implements TagHandler
{

    public GroupHandler(ParserHandlerFactory factory)
    {
        super(factory);
    }

    public void handle(Element tag, Object userData)
        throws ParseException
    {
        DataSpec data = (DataSpec)userData;

        String name = getRequiredValue(tag, "name");
        int  count = getOptionalInt(tag,"occurrence",1);

        GroupSpec group = new GroupSpec(name, count);
        group.setIsStillCollection(getOptionalBooleanValue(tag,"isStillCollection",true));

        data.addChild(group);

        HashMap map = new HashMap();
        map.put("field",
                getHandler(tag.getTagName(), "field",
                           new FieldHandler(getParserFactory())));
        map.put("dev.details.g",
                getHandler(tag.getTagName(), "dev.details.g",
                           new GroupDevDetailsHandler(getParserFactory())));
        map.put("group.conditions",
                getHandler(tag.getTagName(), "group.conditions",
                           new GroupConditionsHandler(getParserFactory())));
        map.put("mod.comment",
                getHandler(tag.getTagName(), "mod.comment",
                           new ModCommentHandler(getParserFactory())));

        ElementChildVisitor visitor = new ElementChildVisitor(tag, map, group);
        visitor.visit();
    }
}
