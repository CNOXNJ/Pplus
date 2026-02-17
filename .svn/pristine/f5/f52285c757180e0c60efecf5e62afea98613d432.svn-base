package com.csc.fsg.life.tools.xgen2.model;

public class GroupDetails
{
	private String m_viewTableName;
	private String m_requiredEditMode = RequiredEditMode_EditNoAdd;

    public static final String RequiredEditMode_Add    = "Add";
    public static final String RequiredEditMode_None   = "None";
    public static final String RequiredEditMode_EditAdd = "EditAdd";
	public static final String RequiredEditMode_EditNoAdd = "EditNoAdd";

	// Can rows be added/deleted/cloned in this group.
	private boolean m_add = false;
	private boolean m_clone = false;
	private boolean m_delete = false;
	
	
	public void setViewTable(String viewTableName)
	{
		m_viewTableName = viewTableName;
	}

    public String getViewTable()
	{
		return m_viewTableName;
	}

	public void setRequiredEditMode(String requiredEditMode)
	{
		m_requiredEditMode = requiredEditMode;
	}
	
	public String getRequiredEditMode()
	{
        if (m_requiredEditMode == null
        ||  m_requiredEditMode.trim().length() == 0)
            return RequiredEditMode_EditNoAdd;
        
		return m_requiredEditMode;
	}

	public void setAdd(boolean val) 
    { 
        m_add = val;
    }
    
	public boolean getAdd() 
    {
        return m_add;
    }

	public void setDelete(boolean val) 
    {
        m_delete = val;
    }
    
	public boolean getDelete() 
    {
        return m_delete; 
    }

	public void setClone(boolean val) 
    {
        m_clone = val;
    }
    
	public boolean getClone() 
    {
        return m_clone; 
    }
}
