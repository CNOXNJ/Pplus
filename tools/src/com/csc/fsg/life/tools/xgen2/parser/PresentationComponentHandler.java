package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.AbstractGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.Component;
import com.csc.fsg.life.tools.xgen2.model.ComponentGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;

/**
 */
public class PresentationComponentHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public PresentationComponentHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	public void handle(Element tag, Object userData)
		throws ParseException
	{
		// Inside of PresentationGroupSpec
		AbstractCodeSpec parent = (AbstractCodeSpec)userData;

		// Get the required name attribute and find the
		// group component it references.
		String name   = getRequiredValue(tag, "name");
		AbstractGroupSpec refGroup =
			((Component)parent.getRoot()).getGroup(name);

		if (refGroup == null)
			throw new ParseException("Referenced group not found: " + name);

		// Throw error, pcomponent must refer to a component.
		ComponentGroupSpec compRefGroup = null;
		Component comp = null;
		if ( ! (refGroup instanceof ComponentGroupSpec) )
		{
			// Check to see if it was a merged component.
			Component root = (Component)parent.getRoot();
			comp = root.getMergedComponent(name);
			if (comp == null)
				throw new ParseException("pcomponent must refer to a " +
										 "component.ref, but refers to: " +
										 refGroup.getName());
		}


		// Get the presentation group from the Component.
		if (comp == null)
		{
			compRefGroup = (ComponentGroupSpec)refGroup;
			comp = compRefGroup.getComponent();
		}
		PresentationGroupSpec group = comp.getPgroup();
		if (compRefGroup != null)
			group.setCompGroup(compRefGroup);
		group.setName(name);

		// Get the optional merge attribute.
		String merge = getOptionalValue(tag, "layout");
		if ((merge != null) && (!merge.equals("")))
		{
			if (merge.equalsIgnoreCase("merge"))
				group.setMerge(true);
		}

		// Add the presentation group to the parent pgroup.
		parent.addChild(group);
	}
}
