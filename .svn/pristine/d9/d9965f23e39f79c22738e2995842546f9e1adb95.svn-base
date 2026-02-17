// $HEADER$
package com.csc.fsg.life.tools.xgen2.model;


import java.util.*;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;


/**
 **/
public class PresentationNamedObjectFinder
	extends PresentationVisitor
{
	/** The name of the object to find. **/
	private String           m_id;

	/** The found object (if found).**/
	private AbstractCodeSpec m_object;



	/**
	 **/
	public PresentationNamedObjectFinder(Component comp, String id)
	{
		super(comp);
		m_id = id;
	}

	/**
	   @return the found object if found, otherwise null.
	**/
	public AbstractCodeSpec getFoundObject()
	{
		return m_object;
	}


	/**
	   Visit the specified group
	   @return false if the group has the specified id,
	   otherwise call the super classes method.
	**/
	public boolean visit(PresentationGroupSpec group)
		throws ParseException
	{
		String name = group.getName();
		if ( (name != null) && name.equals(m_id) )
		{
			m_object = group;
			return false;
		}
		return super.visit(group);
	}

	/**
	   Visit the specified field
	   @return false if the field has the specified id, true
	   otherwise.
	**/
	public boolean visit(LayoutFieldSpec field)
	{
		String name = field.getName();
		if (name == null) return true;

		if (name.equals(m_id))
		{
			m_object = field;
			return false;
		}
		return true;
	}
}

