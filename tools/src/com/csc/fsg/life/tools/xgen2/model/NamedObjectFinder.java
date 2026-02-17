// $HEADER$
package com.csc.fsg.life.tools.xgen2.model;


import java.util.*;



/**
   This class is used to find a field or group with the specified
   name in the data section of the model.
   <p>
   This class has two modes:
     o First - Which just finds the first group/field that matches.
	 o All - Which finds all of the groups/fields that match.  There
	         may be more than one match due to components.
**/
public class NamedObjectFinder
	extends DataVisitor
{
	/** Find all matches or just the first match. **/
	private boolean          m_findAll = false;

	/** The name of the object to find. **/
	private String           m_id;
	private String           m_idAsId;

	/** The found object(s). **/
	private AbstractCodeSpec m_obj = null;
	private Collection       m_fields = null;
	private List<AbstractCodeSpec>             m_allFound = new ArrayList<AbstractCodeSpec>();
	

	/**
	 **/
	public NamedObjectFinder(Component comp, String id)
	{
		this(comp, id, false);
	}
	
	public NamedObjectFinder(Component comp, String id, boolean findAll)
	{
		super(comp);
		m_id = id;
		m_idAsId = AbstractCodeSpec.nameToId(m_id);
		m_findAll = findAll;
	}

	/**
	   Visit the specified field
	   @return false if the field has the specified id, false
	   otherwise.
	**/
	public boolean visit(FieldSpec field)
	{
		if (field.getName().equals(m_id))
		{
			addFound(field);
			if (m_findAll == false)
				return false;
		}
		return true;
	}
	
	/**
	   Visit the specified group.
	   @return false if this group was the match, true if not.
	**/
	public boolean visit(AbstractGroupSpec group)
	{
		// Check the group name to see if it is the match.
		if (group.getName().equals(m_id))
		{
			addFound(group);
			if (m_findAll == false)
				return false;
		}
		
		return super.visit(group);
	}
	
	/**
	 **/
	public boolean visitFlattenedGroup(String groupName, Collection fields)
	{
		if (groupName.equals(m_id))
		{
			m_fields = fields;
			if (m_findAll == false)
				return false;
		}
		
		return super.visitFlattenedGroup(groupName, fields);
	}

	public boolean visitFlattenedField(FieldSpec field)
	{
		//System.out.println("FLAT - " + field.getName() + " -> " + m_idAsId);
		if (field.getName().endsWith(m_idAsId))
		{
			addFound(field);
			if (m_findAll == false)
				return false;
		}
		return true;
	}
	
	/**
	   Returns the found object or null if it wasn't found.
	**/
	public AbstractCodeSpec getFoundObject()
	{
		return m_obj;
	}

	/**
	 **/
	public List<AbstractCodeSpec> getAllFoundObjects()
	{
		return m_allFound;
	}
	
	
	/**
	 **/
	public Collection getFlattenedGroup()
	{
		return m_fields;
	}

	/**
	 **/
	public void addFound(AbstractCodeSpec obj)
	{
		m_obj = obj;
		m_allFound.add(obj);
	}
	
}
