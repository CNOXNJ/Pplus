package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.AbstractGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.Component;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.GroupSpec;
import com.csc.fsg.life.tools.xgen2.model.PageSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.TableGroupSpec;

/**
 */
public class PresentationGroupHandler
	extends AbstractTagHandler
	implements TagHandler
{

	private PageSpec m_pageSpec = null;

	public PresentationGroupHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public PresentationGroupHandler(ParserHandlerFactory factory, PageSpec pageSpec)
	{
		m_pageSpec = pageSpec;
	}

	//TODO: move to common class
	protected static String makePretty(String s)
	{
		if (s==null)
			return s;

		// For every underscore found, replace w/ blank and change
		// next char to upper case
		boolean upper = true;
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == '_') {
				upper = true;
				//System.out.println("true");
				sb.append(" ");
			}
			else {
				String sc = s.substring(i, i + 1);
				if (upper)
					sb.append(sc.toUpperCase());
				else
					sb.append(sc);
				upper = false;
			}
		}
		return sb.toString();
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		// The PageSpec, OTAPresentationGroup, or Component
		// is passed in.
		AbstractCodeSpec parent = (AbstractCodeSpec)userData;

		// If we have a specified page spec then use it as the parent.
		// This is a small hack to get component previews working.
		if (m_pageSpec != null)
			parent = m_pageSpec;

		// Get the required name attribute and find the
		// group it references.
		String name   = getOptionalValue(tag, "name");
		if ((name != null) && (name.equals("")))
			name = null;

		AbstractGroupSpec arefGroup = null;
		if (name != null)
		{
			arefGroup = ((Component)parent.getRoot()).getGroup(name);

			if (arefGroup == null)
				throw new ParseException("Referenced group not found: " + name);
			if ( ! (arefGroup instanceof GroupSpec) )
				throw new ParseException("Referenced group " + name +
										 " is a component, use a pcomponent " +
										 "tag to reference components.");
		}

		GroupSpec refGroup = (GroupSpec)arefGroup;

		// Based on the layout, create the appropriate
		// presentation group.
		String layout = getRequiredValue(tag, "layout");
		PresentationGroupSpec group = null;
		boolean isTab = false;
		if (layout.equals("table"))
		{
			group = createTableGroupSpec(name);
		}
		else
		{
			group = new PresentationGroupSpec(name, layout);
		}

		if (refGroup != null)
		{
			group.setDataGroup(refGroup);
			group.setNumRows( refGroup.getNumRows() );
		}

		if (parent instanceof Component)
		{
			Component comp = (Component) parent;
			comp.setPgroup(group);
		}
		else
		{
			parent.addChild(group);
		}

		// Collect the other attributes.
		String border  = getOptionalValue(tag,"border");
		if(border != null)
		group.setBorderWidth(border);

		String heading = getOptionalValue(tag, "heading");
		if (heading != null)
		{
			if (heading.equalsIgnoreCase("Y.Dynamic"))
				group.setHeading("D");
			else
				group.setHeading(heading);
		}

		String width  = getOptionalValue(tag,"width");
		group.setWidth(width);

		String height = getOptionalValue(tag,"height");
		// CAC: TODO: If height and not a table throw error.
		group.setHeight(height);

		String align  = getOptionalValue(tag,"align");
        if (align == null || align.trim().length() == 0)
            align = "center";
        group.setAlign(align);
        
        String valign  = getOptionalValue(tag,"valign");
		if ((valign != null) && (valign.trim().length() > 0))
			group.setValign(valign);

		String label;
		if (isTab)
			label = getRequiredValue(tag,"label");
		else
			label = getOptionalValue(tag,"label");
		if (label==null || label.equals(""))
			label = makePretty(name);
		group.setLabel(label);

        String link = getOptionalValue(tag,"link");
        if (link != null && link.trim().length() > 0)
            group.setLink(link);

        String onEnter = getOptionalValue(tag, "onenter");
        if(onEnter!=null && onEnter.trim().length()>0)
        	group.setOnEnter(onEnter);

        String rendered = getOptionalValue(tag, "rendered");
        if(rendered!=null && rendered.trim().length()>0)
        	group.setRendered(rendered);

        String onClick = getOptionalValue(tag, "onclick");
        if(onClick!=null && onClick.trim().length()>0)
        	group.setOnClick(onClick);

		group.setVerticalSpaceBefore(getOptionalInt(tag, "vspace.before", 0));
		group.setVerticalSpaceAfter(getOptionalInt(tag, "vspace.after", 0));

		boolean pageable = getBooleanValue(tag, "table.pageable", false);
		group.setTablePageable(pageable);

		group.setTableRows(getOptionalInt(tag, "table.rows", 10));


		PresentationGroupSpec tmpgroup =
			new PresentationGroupSpec(name, layout);

		// Get all fields in the referenced group and clone them here
		if (refGroup != null)
		{
			Iterator fieldIter = refGroup.getFields().iterator();
			while (fieldIter.hasNext())
			{
				FieldSpec field = (FieldSpec) fieldIter.next();
				tmpgroup.addField(field);
			}
		}

		group.setFlip( getOptionalBooleanValue(tag, "flip", false) );
		group.setCollapsible( getOptionalBooleanValue(tag, "collapsible", false) );
		group.setModalDialog( getOptionalBooleanValue(tag, "modal.dialog", false) );

		// Parse children field refs; these override settings in our
		// cloned children
		Map<String, AbstractTagHandler> map = new HashMap<String, AbstractTagHandler>();
		map.put("dev.details.pgroup",
				getHandler(tag.getTagName(), "dev.details.pgroup",
						   new DevDetailsPgroupHandler(getParserFactory())));
		map.put("pfield",
				getHandler(tag.getTagName(), "pfield",
						   new PresentationFieldHandler(getParserFactory(), tmpgroup)));
		NextFieldHandler nextHandler =
			new NextFieldHandler(getParserFactory(), tmpgroup, refGroup);
		map.put("next.field",
				getHandler(tag.getTagName(), "next.field", nextHandler ));
		map.put("blank",
				getHandler(tag.getTagName(), "blank",
						   new BlankHandler(getParserFactory())));
		map.put("label",
				getHandler(tag.getTagName(), "label",
						   new LabelHandler(getParserFactory())));
        map.put("pgroup",
				getHandler(tag.getTagName(), "pgroup",
						   new PresentationGroupHandler(getParserFactory())));
		map.put("button",
				getHandler(tag.getTagName(), "button",
						   new ButtonHandler(getParserFactory())));
		map.put("bookmark",
				getHandler(tag.getTagName(), "bookmark",
						   new BookmarkHandler(getParserFactory())));
		map.put("inhibit.confirm",
				getHandler(tag.getTagName(), "inhibit.confirm",
						   new InhibitConfirmHandler(getParserFactory())));
		map.put("pcomponent",
				getHandler(tag.getTagName(), "pcomponent",
						   new PresentationComponentHandler(getParserFactory())));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, group);
		visitor.visit();

		// Now pull in any fields not called in by next.field
		Iterator fieldIter = tmpgroup.getFields().iterator();
		int numToSkip = nextHandler.getNumFieldsUsed();
		while (fieldIter.hasNext())
		{
			FieldSpec field = (FieldSpec) fieldIter.next();
			if (numToSkip-- <= 0)
				group.addField(field);

			field.setDataGroupParent(refGroup);
		}
	}


	protected TableGroupSpec createTableGroupSpec(String name)
	{
		return new TableGroupSpec(name);
	}

}
