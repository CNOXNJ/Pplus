package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;


/**
   A simple visitor class to help one navigate the
   data section of a component.
**/
abstract public class DataVisitor
{
	private Component m_root;


	/**
	 **/
	public DataVisitor(Component comp)
	{
		m_root = comp;
	}

	/**
	 **/
	public DataVisitor(AbstractCodeSpec obj)
	{
		m_root = (Component)obj.getRoot();
	}

	/**
	   Visit every group and field in the data section.
	**/
	public void visit()
	{
		Iterator groupIter = m_root.getDataSpec().getGroups().iterator();
		while (groupIter.hasNext())
		{
			AbstractGroupSpec group = (AbstractGroupSpec) groupIter.next();
			if (visit(group) == false)
				break;
		}

		// Now visit all of the mereged components
		visit(m_root);
	}

	public boolean visitFlattenedField(FieldSpec field)
	{
		return true;
	}

	/**
	   Override this if you care about checking flattened groups.
	**/
	public boolean visitFlattenedGroup(String groupName, Collection fields)
	{
		// Visit all of the flattened fields here.
		for(Iterator itt = fields.iterator(); itt.hasNext();)
		{
			FieldSpec field = (FieldSpec)itt.next();
			if (visitFlattenedField(field) == false)
				return false;
		}

		return true;
	}

	public boolean visit(Component comp)
	{
		// Visit the groups/fields in this component.
		Map<String, List> flattenedGroups = comp.getFlattenedGroups();
		Set entries = flattenedGroups.entrySet();
		for(Iterator itt = entries.iterator(); itt.hasNext();)
		{
			Map.Entry nextEntry = (Map.Entry)itt.next();
			if (visitFlattenedGroup((String)nextEntry.getKey(),
									(Collection)nextEntry.getValue()) == false)
				return false;
		}

		// Visit any sub-components.
		entries = comp.getMergedComponents().entrySet();
		for(Iterator itt = entries.iterator(); itt.hasNext();)
		{
			Map.Entry nextEntry = (Map.Entry)itt.next();
			Component nextComp =
				(Component)nextEntry.getValue();
			if (visit(nextComp) == false)
				return false;
		}

		// Visit any components in the data section b/c they may have merged
		// components on them.
		Iterator groupIter = comp.getDataSpec().getGroups().iterator();
		while (groupIter.hasNext())
		{
			AbstractGroupSpec group = (AbstractGroupSpec) groupIter.next();
			if (group instanceof ComponentGroupSpec)
			{
				ComponentGroupSpec compGroup =
					(ComponentGroupSpec)group;
				Component subComp = compGroup.getComponent();
				if (visit(subComp) == false)
					return false;
			}
		}

		return true;
	}


	/**
	   Visit the specified field
	   @return true to continue visiting, false otherwise.
	**/
	abstract public boolean visit(FieldSpec field);


	/**
	   Visit the specified group.
	   @return true to continue visiting, false otherwise.
	**/
	public boolean visit(AbstractGroupSpec group)
	{
		if (group instanceof GroupSpec)
		{
			GroupSpec fieldGroup =
				(GroupSpec)group;

			Iterator fieldIter = fieldGroup.getFields().iterator();
			while (fieldIter.hasNext())
			{
				FieldSpec field = (FieldSpec) fieldIter.next();
				if (visit(field) == false)
					return false;
			}
		}
		else
		{
			// Else, we have a component group so drill down into it.
			Vector kids = group.getChildren();
			for(Iterator itt = kids.iterator(); itt.hasNext();)
			{
				if (visit((AbstractGroupSpec)itt.next()) == false)
					return false;
			}
		}

		return true;
	}

}
