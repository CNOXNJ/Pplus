package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

public class ComponentGroupSpec
	extends AbstractGroupSpec
{
	private Component m_component;
	private String    m_componentName;


	/**
	   Creates a new, empty group specification.
	**/
	public ComponentGroupSpec(String    name,
							  int       numRows,
							  Component component,
							  String    componentName)
	{
		super(name, numRows);
		setComponent(component);
		m_componentName = componentName;
	}

	public String getObjectClassName()
	{
		String existingGroupJbo = m_component.getExistingJbo();
		if ((existingGroupJbo != null)  &&
			(existingGroupJbo.trim().length() > 0) )
			return existingGroupJbo;
		String n = m_componentName.replace('_', ' ');
		n = n.replace('.', ' ');
		return nameToId(n);
	}

	/**
	   Copy all data into the target.
	**/
	public void copyInto(ComponentGroupSpec target)
	{
		super.copyInto(target);

		// Not currently copied !!!!  Just referenced
		target.m_component = m_component;
	}

	/**
	   Get the component, returns null if this isn't a component.
	**/
	public Component getComponent()
	{
		return m_component;
	}

	/**
	   Sets the component name, set it to null to indicate that this isn't
	   a component.
	**/
	public void setComponent(Component comp)
	{
		m_component = comp;

		DataSpec dataSpec = m_component.getDataSpec();
		List groups = dataSpec.getGroups();

		for(Iterator itt = groups.iterator(); itt.hasNext();)
		{
			AbstractGroupSpec group = (AbstractGroupSpec)itt.next();
			group.setComponentDataSpecParent(dataSpec);

			addChild(group);
		}
	}

	/**
	 *	Helper method that returns true if this group
	 *	is an FSBusinessAttribute.
	 */
	public boolean isBusinessAttribute()
	{
		if (getNumRows() <= 1)
			return true;
		else
			return false;
	}

	public Vector getAllFields()
	{
		Vector fields = new Vector();
		Vector kids = getChildren();

		for (Iterator itt = kids.iterator(); itt.hasNext();) {
			AbstractGroupSpec spec = (AbstractGroupSpec)itt.next();

			// if we are a GroupSpec, get all fields
			if (spec instanceof GroupSpec) {
				GroupSpec group = (GroupSpec)spec;

				if (!group.isCollection())
					fields.addAll(group.getFields());
			}

		}

		return fields;
	}

	/**
	   For debugging.
	**/
	public void dumpAttributes(int debugLevel)
	{
		super.dumpAttributes(debugLevel);

		Iterator iter = getChildren().iterator();
		while (iter.hasNext())
		{
			AbstractGroupSpec spec = (AbstractGroupSpec)iter.next();
			spec.dumpAttributes(debugLevel);
		}
	}

}

