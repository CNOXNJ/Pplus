package com.csc.fsg.life.tools.xgen2.common;


public class MetaDataBoFieldInfo
{
    private String fieldName;
    private boolean isRequired = false;
    private String avRef;
    
    public MetaDataBoFieldInfo(String fieldName, 
                               boolean isRequired, 
                               String avref)
    {
       this.fieldName = fieldName;
       this.isRequired = isRequired;
       this.avRef = avref;
    }

    public MetaDataBoFieldInfo(String fieldName, 
                               String isRequired, 
                               String avRef)
    {
        this.fieldName = fieldName;
        if (isRequired != null
        &&  isRequired.equalsIgnoreCase("true"))
            this.isRequired = true;
        this.avRef = avRef;
    }

    public String getFieldName()
    {
        return fieldName;
    }
    
    public boolean isRequired()
    {
        return isRequired;
    }
    
    public void setIsRequired(boolean value)
    {
        this.isRequired = value;
    }
    
    public String getAvRef()
    {
    	if (avRef == null)
    		return "";
        return avRef;
    }
    
    public void setAvRef(String value)
    {
    	this.avRef = value;
    }
}
