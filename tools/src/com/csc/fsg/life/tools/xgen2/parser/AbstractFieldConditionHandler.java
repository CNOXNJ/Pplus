package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.tools.xgen2.model.AbstractConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.ConditionSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.ValueSet;

/**
 */
abstract public class AbstractFieldConditionHandler
    extends AbstractTagHandler
    implements TagHandler
{

    public AbstractFieldConditionHandler(ParserHandlerFactory factory)
    {
        super(factory);
    }

    /**
       Get the condition spec object.
    **/
    abstract public AbstractConditionSpec
        getConditionSpec(FieldSpec field,
                         ValueSet  values,
                         int       action,
                         String    newValue,
                         Element   tag)
        throws ParseException;

    /**
       Get the values that trigger this condition.
    **/
    abstract public String getValuesAttr();


    /**
       Handle the condition element.
    **/
    public void handle(Element tag, Object userData)
        throws ParseException
    {
        FieldSpec field = (FieldSpec)userData;

        // Get the values that trigger the condition
        ValueSet values =
            new ValueSet(getOptionalValue(tag, getValuesAttr()));

        // The action of the condition.
        String action = getRequiredValue(tag,"action");
        int actionValue = ConditionSpec.parseAction(action);

        // The new field value if the action is set-value.
        String newValue = getOptionalValue(tag, "target.value");
        if (newValue == null)
            newValue = "";

        boolean recurse = getOptionalBooleanValue(tag,"recurse",true);

        // Call the derived class to do the rest of the work.
        AbstractConditionSpec cond =
            getConditionSpec(field, values, actionValue, newValue, tag);

        cond.setRecurse(recurse);
        cond.setParent(field);
        field.addCondition(cond);

        // Check for mod.comments on the condition.
        // Iterate over the children ...
        NodeList children = tag.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node nextNode = children.item(i);

            // If it isn't an element tag then continue.
            if (!(nextNode instanceof Element))
                continue;

            Element nextChild = (Element) nextNode;
            String childName = nextChild.getNodeName();
            if (childName.equals("mod.comment")) {
                TagHandler handler =
                    getHandler(tag.getTagName(), "mod.comment",
                               new ModCommentHandler(getParserFactory()));

                handler.handle(nextChild, cond);
            }
        }
    }
}
