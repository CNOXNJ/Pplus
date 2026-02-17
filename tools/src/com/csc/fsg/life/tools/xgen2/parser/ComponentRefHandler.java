package com.csc.fsg.life.tools.xgen2.parser;

import java.io.*;
import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.common.XGenProperties;
import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class ComponentRefHandler
	extends AbstractTagHandler
	implements TagHandler
{
	private XGenProperties m_props;

	public ComponentRefHandler(ParserHandlerFactory factory, XGenProperties props)
	{
		super(factory);
		m_props = props;
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		DataSpec data = (DataSpec)userData;

		// Get the attributes
		String name = getRequiredValue(tag, "name");
		String componentName = getRequiredValue(tag, "ref");
		int  count = getOptionalInt(tag, "occurrence", 1);

		// Parse the component.
		//System.out.println("parsing component '" + name + "' ...");
		ComponentParser parser = new ComponentParser(getParserFactory(), m_props);
		Component comp = parser.parse(componentName);


		// If the component is to be merged then flatten it and add
		// it.  Also, save the component in the merged components on
		// the root component.
		AbstractGroupSpec compGroup;
		if (comp.isMerged())
		{
			// Create a new group with the flattened component data.
			GroupSpec group = new GroupSpec(name, count);
			compGroup = group;

			HashMap map = new HashMap();
			map.put("dev.details.c",
					getHandler(tag.getTagName(), "dev.details.c",
							   new GroupDevDetailsHandler(getParserFactory())));
			map.put("group.conditions",
					getHandler(tag.getTagName(), "group.conditions",
							   new GroupConditionsHandler(getParserFactory())));
			ElementChildVisitor visitor = new ElementChildVisitor(tag, map, compGroup);
			visitor.visit();

			List flattenedFields =
				comp.flatten(name, group.getScopeMergedFields(), group);

			for(Iterator itt = flattenedFields.iterator(); itt.hasNext();)
				group.addField((FieldSpec)itt.next(), false);

			data.addChild(group, false);

			// Add the component to the list of flattened components.
			Component root = (Component)data.getRoot();

			root.addMergedComponent(name, comp);
		}
		else
		{
			// Create the group.
			compGroup =	new ComponentGroupSpec(name, count, comp,
											   componentName);
			data.addChild(compGroup);

			HashMap map = new HashMap();
			map.put("dev.details.c",
					getHandler(tag.getTagName(), "dev.details.c",
							   new GroupDevDetailsHandler(getParserFactory())));
			map.put("group.conditions",
					getHandler(tag.getTagName(), "group.conditions",
							   new GroupConditionsHandler(getParserFactory())));
			ElementChildVisitor visitor = new ElementChildVisitor(tag, map, compGroup);
			visitor.visit();
		}
	}
}
