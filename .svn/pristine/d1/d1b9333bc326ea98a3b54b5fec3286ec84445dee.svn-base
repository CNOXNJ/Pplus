package com.csc.fsg.life.webapp.avm.common;

import java.io.Serializable;


// ------------------------------------------------------
//  This CANNOT be made into a singleton!!
//  One of these needs to exist for EACH logged in user!
//
//  Creation of one of these per user is handled by the
//  AVMBaseAction class.
// ------------------------------------------------------
public class AVMApplData implements Serializable
{    
	private String operatorId = null;
	private String activeApplKey = null;
	private String activeApplId = null;
	private String activeEnvrnmntKey = null;
	private String activeEnvrnmntId = null;
	private String activePageKey = null;
	private String activePageId = null;
	private String activePageDesc = null;
	private String activeCompanyKey = null;
	private String activeCompanyId = null;
	private String activeProduct = null;
	private String activeTrxCode = null;
	private String activeFieldKey = null;
	private String activeFieldName = null;
	private String activeFieldDesc = null;
	private String activeProjectId = null;
	private String definedApplKey = null;
	private String definedApplId = null;
	private String definedEnvrnmntKey = null;
	private String definedEnvrnmntId = null;
	
	// Constructor
	public AVMApplData()
	{
	}
	
	public String getOperatorId()
	{
		return operatorId;
	}
    
	public String getActiveApplKey()
	{
		return activeApplKey;
	}
	
	public String getActiveApplId()
	{
		return activeApplId;
	}
	
	public String getActiveEnvrnmntKey()
	{
		return activeEnvrnmntKey;
	}
	
	public String getActiveEnvrnmntId()
	{
		return activeEnvrnmntId;
	}
	
	public String getActivePageKey()
	{
		return activePageKey;
	}
	
	public String getActivePageId()
	{
		return activePageId;
	}
	
	public String getActivePageDesc()
	{
		return activePageDesc;
	}
	
	public String getActiveCompanyKey()
	{
		return activeCompanyKey;
	}
	
	public String getActiveCompanyId()
	{
		return activeCompanyId;
	}
	
	public String getActiveProduct()
	{
		return activeProduct;
	}
	
	public String getActiveTrxCode()
	{
		return activeTrxCode;
	}
	
	public String getActiveFieldKey()
	{
		return activeFieldKey;
	}
	
	public String getActiveFieldName()
	{
		return activeFieldName;
	}
	
	public String getActiveFieldDesc()
	{
		return activeFieldDesc;
	}
	
	public String getActiveProjectId()
	{
		return activeProjectId;
	}
    
	public String getDefinedApplKey()
	{
		return definedApplKey;
	}
    
	public String getDefinedApplId()
	{
		return definedApplId;
	}
	
	public String getDefinedEnvrnmntKey()
	{
		return definedEnvrnmntKey;
	}
    
	public String getDefinedEnvrnmntId()
	{
		return definedEnvrnmntId;
	}
	
	
	public void setOperatorId( String operatorIdIn )
	{
		operatorId = operatorIdIn;
	}
	
	public void setActiveApplKey( String activeApplKeyIn )
	{
		if (activeApplKey == null
        ||  activeApplKey.equals(activeApplKeyIn))
            activeApplId = null;
        activeApplKey = activeApplKeyIn;        
	}
	
	public void setActiveApplId( String activeApplIdIn )
	{
		activeApplId = activeApplIdIn;
	}
	
	public void setActiveEnvrnmntKey( String activeEnvrnmntKeyIn )
	{
		if (activeEnvrnmntKey == null
        ||  activeEnvrnmntKey.equals(activeEnvrnmntKeyIn))
            activeEnvrnmntId = null;
		activeEnvrnmntKey = activeEnvrnmntKeyIn;
	}
	
	public void setActiveEnvrnmntId( String activeEnvrnmntIdIn )
	{
		activeEnvrnmntId = activeEnvrnmntIdIn;
	}
	
	public void setActivePageKey( String activePageKeyIn )
	{
		if (activePageKey == null
        ||  activePageKey.equals(activePageKeyIn)) {
            activePageId = null;
            activePageDesc = null;
        }
		activePageKey = activePageKeyIn;
	}
	
	public void setActivePageId( String activePageIdIn )
	{
		activePageId = activePageIdIn;
	}
	
	public void setActivePageDesc( String activePageDescIn )
	{
		activePageDesc = activePageDescIn;
	}
	
	public void setActiveCompanyKey( String activeCompanyKeyIn )
	{
		if (activeCompanyKey == null
        ||  activeCompanyKey.equals(activeCompanyKeyIn))
            activeCompanyId = null;
		activeCompanyKey = activeCompanyKeyIn;
	}
	
	public void setActiveCompanyId( String activeCompanyIdIn )
	{
		activeCompanyId = activeCompanyIdIn;
	}
	
	public void setActiveProduct( String activeProductIn )
	{
		activeProduct = activeProductIn;
	}
	
	public void setActiveTrxCode( String activeTrxCodeIn )
	{
		activeTrxCode = activeTrxCodeIn;
	}
	
	public void setActiveFieldKey( String activeFieldKeyIn )
	{
		if (activeFieldKey == null
        ||  activeFieldKey.equals(activeFieldKeyIn)) {
            activeFieldName = null;
            activeFieldDesc = null;
        }
		activeFieldKey = activeFieldKeyIn;
	}
	
	public void setActiveFieldName( String activeFieldNameIn )
	{
		activeFieldName = activeFieldNameIn;
	}
	
	public void setActiveFieldDesc( String activeFieldDescIn )
	{
		activeFieldDesc = activeFieldDescIn;
	}
	
	public void setActiveProjectId( String activeProjectIdIn )
	{
		
        if (activeProjectIdIn != null 
        &&  activeProjectIdIn.trim().length() != 0)
            activeProjectId = activeProjectIdIn;
	}
    
	public void setDefinedApplKey( String definedApplKeyIn )
	{
		definedApplKey = definedApplKeyIn;
	}
    
	public void setDefinedApplId( String definedApplIdIn )
	{
		definedApplId = definedApplIdIn;
	}
    
	public void setDefinedEnvrnmntKey( String definedEnvrnmntKeyIn )
	{
		definedEnvrnmntKey = definedEnvrnmntKeyIn;
	}
    
	public void setDefinedEnvrnmntId( String definedEnvrnmntIdIn )
	{
		definedEnvrnmntId = definedEnvrnmntIdIn;
	}
}
