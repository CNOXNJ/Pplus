package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

import org.springframework.util.*;

public class GroupSpec
	extends AbstractGroupSpec
{
	private String m_jboGroupSuperClass = null;
	private boolean m_submitTableModel = true;
	private String m_existingJbo = null;
	private String m_jboInterface = null;
	private String m_controlGroup = null;

	// User Object for project additions to the group spec object.
	private Object m_userObject = null;

	/**
	   This member is set when this group is flattened (with other
	   groups) into a single group.  If that happens this member is
	   set to indicate which group this group's fields were
	   flattened into.
	**/
	private GroupSpec m_groupFlattenedTo = null;

	/**
	   Creates a new, empty group specification.
	**/
	public GroupSpec(String name, int numRows)
	{
		super(name, numRows);
	}


	/**
	   Copy all data into the target.
	**/
	public void copyInto(GroupSpec target)
	{
		super.copyInto(target);
		target.m_jboGroupSuperClass = m_jboGroupSuperClass;
		target.m_existingJbo = m_existingJbo;
		target.m_jboInterface = m_jboInterface;
		target.m_controlGroup = m_controlGroup;
		target.m_groupFlattenedTo = m_groupFlattenedTo;
		target.m_submitTableModel = m_submitTableModel;

		// Rererenced only, not really copied.
		target.m_userObject = m_userObject;
	}


	public void addField(FieldSpec fs)
	{
		super.addChild(fs);
	}

	public void addField(FieldSpec fs, boolean reParent)
	{
		super.addChild(fs, reParent);
	}

	/**
	   Gets all of the fields that are not simply for presentation.
	   For example, labels, buttons, bookmarks are all just for presentation
	   not necessary in java layer.
	**/
	public List<LayoutFieldSpec> getFields()
	{
		List<LayoutFieldSpec> v = new ArrayList<LayoutFieldSpec>();
		Iterator iter = getAllFields().iterator();
		while (iter.hasNext())
		{
			Object n = iter.next();
			// CAC: skip nested groups for now - think about this later!
			if (n instanceof GroupSpec)
				continue;
			LayoutFieldSpec fs = (LayoutFieldSpec) n;
			if (fs instanceof FieldSpec)
				v.add(fs);
		}
		return v;
	}

	/**
	   Get a field by its specified name.
	**/
	public FieldSpec getField(String fieldName)
	//TODO: use base class to search for a child by name
	{
		Iterator<LayoutFieldSpec> fieldIter = getFields().iterator();
		while (fieldIter.hasNext()) {
			FieldSpec field = (FieldSpec) fieldIter.next();
			if (field.getName().equals(fieldName))
				return field;
		}
		return null;
	}


	/**
	   Get all of the fields in this group.
	**/
	public List getAllFields()
	{
		return getChildren();
	}

	/**
	   Gets all hidden fields.
	**/
	public List<FieldSpec> getAllHiddenFields()
	{
		// Limit to only fields that are displayed.
		List allFields = getAllFields();
		List<FieldSpec> hiddenFields = new ArrayList<FieldSpec>();
		for(Iterator itt = allFields.iterator(); itt.hasNext();)
		{
			AbstractCodeSpec s = (AbstractCodeSpec) itt.next();
			if (s instanceof FieldSpec)
			{
				FieldSpec fs = (FieldSpec)s;
				if (fs.isHidden())
					hiddenFields.add(fs);
			}
		}

		return hiddenFields;
	}

	/**
	   Get the count of all fields in this group.
	**/
	public int getFieldCount()
	{
		return getChildren().size();
	}


	/**
	   Gets the scoped name for this group when used as a parent.
	   A group is skipped, b/c a  field is scoped only by components.
	   @return The scoped name for this group. null if there isn't one.
	**/
	public String getParentScopedId()
	{
		// If there is an override, use it.
		if (getScopedIdOverride() != null)
			return getScopedIdOverride();

		// Else ...

		AbstractCodeSpec parent = getParent();

		// If the parent isn't a data spec, then return the scoped id
		// of the parent.
		if (! (parent instanceof DataSpec) )
			return parent.getParentScopedId();

		// Otherwise return null - there is no scoped id for a simple group
		// when used as a parent.
		return null;
	}

	/**
	 *	Helper method that returns true if this group
	 *	is an FSBusinessAttribute.
	 */
	public boolean isBusinessAttribute()
	{
		return false;
	}

	/**
	 **/
	public void setExistingJbo(String c)
	{
		if (hasValue(c))
			m_existingJbo = c;
	}

	/**
	 **/
	public String getExistingJbo()
	{
		return m_existingJbo;
	}

	/**
	 **/
	public void setJboInterface(String c)
	{
		if (hasValue(c))
			m_jboInterface = c;
	}

	/**
	 **/
	public String getJboInterface()
	{
		return m_jboInterface;
	}

	
	/**
	 **/
	public void setControlGroup(String c)
	{
		if (hasValue(c))
			m_controlGroup = c;
	}

	/**
	 **/
	public String getControlGroup()
	{
		return m_controlGroup;
	}

	/**
	 **/
	public boolean hasControlGroup()
	{
		return StringUtils.hasText(m_controlGroup);
	}
	
	/**
	 **/
	public void setJboGroupSuperClass(String c)
	{
		m_jboGroupSuperClass = c;
	}

	/**
	 **/
	public String getJboGroupSuperClass()
	{
		return m_jboGroupSuperClass;
	}

	/**
	 **/
	public void setSubmitTableModel(boolean val)
	{
		m_submitTableModel = val;
	}

	/**
	 **/
	public boolean getSubmitTableModel()
	{
		return m_submitTableModel;
	}


	/**
	   The group-flattened-to is a pointer to the
	   group this fields fields were flattend to.
	   This is only set when this group is part of a
	   component that is merged.
	**/
	public void setGroupFlattenedTo(GroupSpec g)
	{
		m_groupFlattenedTo = g;
	}

	/**
	 **/
	public GroupSpec getGroupFlattenedTo()
	{
		return m_groupFlattenedTo;
	}

	public Object getUserObject()
	{
		return m_userObject;
	}

	public void setUserObject(Object o)
	{
		m_userObject = o;
	}

    public String getBusinessObjectName()
    { 
        // get first field to determine business object name
        LayoutFieldSpec field = getFirstFullyQualifiedField();
        
        return field.getBOName();
    }
    
    /**
     * Return the name of the table unadorned with the suffix
     * indicating presence of a control table.
     */
    private String getTableBaseName()
    {
        String tableName = null;
        if (isCollection())
		{
            // get first fully qualified field to determine table name
            LayoutFieldSpec field = getFirstFullyQualifiedField();
            tableName = field.getBOListName();
        }
        
        return tableName;        
    }
    
    /**
     * Determine the name of the table by getting the first
     * fully qualified field in the group and getting the
     * last object node before the field name.
     * <p>
     * ex: "SampleBusinessObject.SampleListObject.field1" will
     *     return "SampleListObject"
     * 
     * @return
     */
    public String getTableName()
    {
    	// Get table base name
    	String tableName = getTableBaseName();

        // If the following are true:
        //  - this group is a collection
        //  - the collection is not based on a List object in the backing bean
        //  - the group is associated with the attribute control.group
        // then add to its name a suffix indicating that the group is controlled 
        // by another group, in order to avoid generating duplicate variable names.
		int boDepth = 0;
		List<LayoutFieldSpec> fields = getFields();
		if (fields.size() > 0)
		{
			Object field = fields.get(0);
			if (field instanceof FieldSpec)
				boDepth = ((FieldSpec) field).getBODepth(); 
		}
		
		boolean isListBasedCollection = isCollection() && boDepth == 1;
		if (!isListBasedCollection && hasControlGroup()) 
           	tableName += "ControlledTable";
        
        return tableName;
    }

	/**
	   Get table class.  Unless an override is specified, then the 
	   table name is returned.
	**/
	public String getTableClass()
	{
        if (isCollection() && hasValue(getExistingJbo()) )
			return getExistingJbo();

		return getTableBaseName();
	}
    
    /**
     * Returns the first field within this group that is fully qualified.
     * A field is considered fully qualified if it is utilizing dot
     * notation.
     * <p>
     * ex: "SampleBusinessObject.SampleListObject.field1" is fully
     *      qualified, but "field1" is not.
     */
    public LayoutFieldSpec getFirstFullyQualifiedField()
    {
        List fields = getAllFields();
        Iterator fieldsItt = fields.iterator();
        while (fieldsItt.hasNext()) {
            LayoutFieldSpec field = (LayoutFieldSpec)fieldsItt.next();
            String fieldName = field.getName();
            if (fieldName.lastIndexOf(".") != 0)
                return field;
        }
        
        return null;
    }
    
    public String getTablePath()
    {
        String tablePath = null;
        if (isCollection()) {
            
            // get first field to determine table name
            LayoutFieldSpec field = getFirstFullyQualifiedField();

            tablePath = field.getObjectPathLowercase();
        }
        
        return tablePath;
    }  
    
    /**
	   Dump class for debugging.
	**/
	public void dumpAttributes(int debugLevel)
	{
		super.dumpAttributes(debugLevel);

		if (debugLevel >= 3)
		{
			System.out.println("JBO Group Super Class: " +
							   m_jboGroupSuperClass);
			System.out.println("Submit Table Model: " + m_submitTableModel);
		}

		Iterator<LayoutFieldSpec> iter = getFields().iterator();
		while (iter.hasNext()) {
			FieldSpec spec = (FieldSpec) iter.next();
			spec.dumpAttributes(debugLevel);
		}
	}

}
