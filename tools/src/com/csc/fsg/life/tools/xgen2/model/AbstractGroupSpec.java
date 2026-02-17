package com.csc.fsg.life.tools.xgen2.model;

abstract public class AbstractGroupSpec
	extends ConditionHolder
{
	private int m_numRows;
	private boolean m_isStillCollection = true;

	/**
	   This is a pointer back to the component data spec parent
	   if there is one.  So a group may be part of a component,
	   and when that group is used in a use case (or another component)
	   the parent pointer point to the ComponentGroupSpec put in
	   that usecase, so we also need a pointer back to the origonal component
	   (or do we?) well anyway, we have it.
	**/
	private DataSpec m_componentDataSpecParent;

	/** attributes used in using an existing JBO. **/
	private String m_jboSuperBizAttributeClass = null;
	private String m_jboSuperBizAttributeMethodId = null;
	private boolean m_scopeMergedFields = true;


	/**
	   Creates a new, empty group specification.
	**/
	public AbstractGroupSpec(String name, int numRows)
	{
		setName(name);
		m_numRows = numRows;

	}

	public String getObjectClassName()
	{
		return getSimpleId();
	}

	/**
	   Data spec parent from component - see documentation above.
	**/
	public void setComponentDataSpecParent(DataSpec data)
	{
		m_componentDataSpecParent = data;
	}


	/**
	   Copy all data into the target.
	**/
	public void copyInto(AbstractGroupSpec target)
	{
		super.copyInto(target);
		target.m_numRows = m_numRows;
		target.m_jboSuperBizAttributeClass = m_jboSuperBizAttributeClass;
		target.m_jboSuperBizAttributeMethodId = m_jboSuperBizAttributeMethodId;
		target.m_scopeMergedFields = m_scopeMergedFields;

		// Only referred to, not copied !
		target.m_componentDataSpecParent = m_componentDataSpecParent;
	}

	public int getNumRows()
	{
		return m_numRows;
	}

	public void setNumRows(int numRows)
	{
		m_numRows = numRows;
	}

	/**
	 *	Helper method that returns true if this group
	 *	is an FSCollection.
	 */
	public boolean isCollection()
	{
		if (getNumRows() > 1)
			return true;
		else
			return false;
	}

	/**
	 *	Helper method that returns true if this group
	 *	is an FSCollection and is removed as collection for
	 * special index/detail case
	 */
	public boolean isStillCollection()
	{
		return m_isStillCollection;
	}


	public void setIsStillCollection(boolean isStillCollection)
	{
		m_isStillCollection = isStillCollection;
	}

	/**
	 **/
	public void setJboSuperBizAttributeClass(String val)
	{
		if (hasValue(val))
			m_jboSuperBizAttributeClass = val;
	}

	/**
	 **/
	public String getJboSuperBizAttributeClass()
	{
		return m_jboSuperBizAttributeClass;
	}


	/**
	 **/
	public void setJboSuperBizAttributeMethodId(String val)
	{
		if (hasValue(val))
			m_jboSuperBizAttributeMethodId = val;
	}

	/**
	 **/
	public String getJboSuperBizAttributeMethodId()
	{
		return m_jboSuperBizAttributeMethodId;
	}


	/**
	 **/
	public void setScopeMergedFields(boolean val)
	{
		m_scopeMergedFields = val;
	}

	/**
	 **/
	public boolean getScopeMergedFields()
	{
		return m_scopeMergedFields;
	}


	/**
	 *	Helper method that returns true if this group
	 *	is an FSBusinessAttribute.
	 */
	public boolean isBusinessAttribute()
	{
		return false;
	}

	public void dumpAttributes(int debugLevel)
	{
		System.out.println("Group: " + getName());
		if (debugLevel >= 3)
		{
			System.out.println("componentDataSpecParent: " +
							   ((m_componentDataSpecParent == null) ?
								"null" : m_componentDataSpecParent.getName()));
			System.out.println("jboSuperBizAttributeClass: " + m_jboSuperBizAttributeClass);
			System.out.println("jboSuperBizAttributeMethodId: " + m_jboSuperBizAttributeMethodId);
			System.out.println("scopeMergedFields: " + m_scopeMergedFields);
		}
	}
}
