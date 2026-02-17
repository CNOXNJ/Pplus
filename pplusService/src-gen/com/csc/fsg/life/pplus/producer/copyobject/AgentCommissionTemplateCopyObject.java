package com.csc.fsg.life.pplus.producer.copyobject;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.common.util.ToStringBuilder;

import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateAgentCommissionData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatePlanTableOverrideData;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

/* $#(c)
 * This software contains trade secrets and confidential information,
 * which are proprietary to Computer Sciences Corporation. The use,
 * reproduction, distribution, or disclosure of this software, in whole
 * or in part, without the express written permission of Computer
 * Sciences Corporation is prohibited. This software is also an
 * unpublished work protected under the copyright laws of the United
 * States of America and other countries. If this software becomes
 * published, the following notice shall apply:
 * 
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 *  Copy Object class that represents copybook CXGDOACX.
 */
public class AgentCommissionTemplateCopyObject
    extends CopyObject 
    implements AgentCommissionTemplate 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support AgentCommissionTemplateAgentCommissionData external group. */
    private AgentCommissionTemplateAgentCommissionDataCopyObject agentCommissionTemplateAgentCommissionDataCopyObject;
  
    /** List to support AgentCommissionTemplatePlanTableOverrideData occurs. */
    private List<AgentCommissionTemplatePlanTableOverrideData> agentCommissionTemplatePlanTableOverrideData;

    /**
	 * Default AgentCommissionTemplateCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentCommissionTemplateCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[722];
        setCompanyCode("");
        setAgentId("");
        setAgentProfile("");
        setCompEffDate(null);
        setSuperiorAgentId("");
        setSuperiorAgentProfile("");
        setLastChangeOperator("");
        setLastChangeDate(null);
        setReplaceInd("");
        agentCommissionTemplateAgentCommissionDataCopyObject = new AgentCommissionTemplateAgentCommissionDataCopyObject();
        replaceBytes(54, 422, agentCommissionTemplateAgentCommissionDataCopyObject.toBytes());
        agentCommissionTemplatePlanTableOverrideData = new FixedSizeArrayList<AgentCommissionTemplatePlanTableOverrideData>(20);
        AgentCommissionTemplatePlanTableOverrideDataCopyObject agentCommissionTemplatePlanTableOverrideDataCopyObject = new AgentCommissionTemplatePlanTableOverrideDataCopyObject();
        for (int i=0; i<20; i++) {
            int start = 422 + (i * 15);
            int end = start + 15;
            replaceBytes(start, end, agentCommissionTemplatePlanTableOverrideDataCopyObject.toBytes());
        }
    }
    
    /**
	 * Creates this object and initializes all fields and sub-objects 
	 * with default values.   In addition, initializes the user context.
	 * @param userContext the user context.
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);
        agentCommissionTemplateAgentCommissionDataCopyObject.init(userContext);
        replaceBytes(54, 422, agentCommissionTemplateAgentCommissionDataCopyObject.toBytes());
        //bypass occurs group agentCommissionTemplatePlanTableOverrideData

        initialized = true;
    }

    /**
	 * Create a AgentCommissionTemplateCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentCommissionTemplateCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	 * Initialization method for this copy object.  This initializes the copy object 
	 * using the data contained in the given byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 722)
            throw new CopyObjectException("Invalid length for AgentCommissionTemplate copybook, length must be less than 722 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentCommissionTemplateAgentCommissionDataCopyObject = new AgentCommissionTemplateAgentCommissionDataCopyObject(userContext, getBytes(54, 422));
        agentCommissionTemplatePlanTableOverrideData = new FixedSizeArrayList<AgentCommissionTemplatePlanTableOverrideData>(20);
        for (int i=0; i<20; i++) {
            int start = 422 + (i * 15);
            int end = start + 15;
            AgentCommissionTemplatePlanTableOverrideDataCopyObject agentCommissionTemplatePlanTableOverrideDataCopyObject = new AgentCommissionTemplatePlanTableOverrideDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionTemplatePlanTableOverrideDataCopyObject.isAgentCommissionTemplatePlanTableOverrideDataPopulated())
                agentCommissionTemplatePlanTableOverrideData.add(agentCommissionTemplatePlanTableOverrideDataCopyObject);
            else
                break;
        }
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOACX";
	}

	/**
	 * Returns a byte array that represents the copybook.  This byte array is
	 * already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	 * as defined by the converter.
	 * @return a byte array that represents the copybook. 
	 * @throws CopyObjectException If conversion fails.
	 */
    public byte[] toBytes()
        throws CopyObjectException
    {
        replaceBytes(54, 422, agentCommissionTemplateAgentCommissionDataCopyObject.toBytes());
        for (int i=0; i<agentCommissionTemplatePlanTableOverrideData.size(); i++) {
            int start = 422 + (i * 15);
            int end = start + 15;
            replaceBytes(start, end, ((AgentCommissionTemplatePlanTableOverrideDataCopyObject)agentCommissionTemplatePlanTableOverrideData.get(i)).toBytes());
        }
        
        AgentCommissionTemplatePlanTableOverrideDataCopyObject agentCommissionTemplatePlanTableOverrideDataCopyObject = new AgentCommissionTemplatePlanTableOverrideDataCopyObject();
        for (int i=agentCommissionTemplatePlanTableOverrideData.size(); i<20; i++) {
            int start = 422 + (i * 15);
            int end = start + 15;
            replaceBytes(start, end, agentCommissionTemplatePlanTableOverrideDataCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId
     */
    public void setAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("agentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("agentProfile", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of compEffDate.
	 * @return the value of compEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompEffDate
     */
    public Date getCompEffDate()
    {
        return getDate(16, 24);
    }
    	
    /**
     * Set the value of compEffDate.
	 * @param value the new value of compEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompEffDate
     */
    public void setCompEffDate(Date value)
        throws CopyObjectException
    {
        setDate("compEffDate", 16, 24, value);
    }
    
    /**
     * Get the value of superiorAgentId.
	 * @return the value of superiorAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSuperiorAgentId
     */
    public String getSuperiorAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(24, 34)).trim();
    }
    	
    /**
     * Set the value of superiorAgentId.
	 * @param value the new value of superiorAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSuperiorAgentId
     */
    public void setSuperiorAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("superiorAgentId", 10, value);
        replaceBytes(24, 34, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of superiorAgentProfile.
	 * @return the value of superiorAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSuperiorAgentProfile
     */
    public String getSuperiorAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(34, 37)).trim();
    }
    	
    /**
     * Set the value of superiorAgentProfile.
	 * @param value the new value of superiorAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSuperiorAgentProfile
     */
    public void setSuperiorAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("superiorAgentProfile", 3, value);
        replaceBytes(34, 37, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(37, 45)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(37, 45, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(45, 53);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 45, 53, value);
    }
    
    /**
     * Get the value of replaceInd.
	 * @return the value of replaceInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReplaceInd
     */
    public String getReplaceInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(53, 54)).trim();
    }
    	
    /**
     * Set the value of replaceInd.
	 * @param value the new value of replaceInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReplaceInd
     */
    public void setReplaceInd(String value)
        throws CopyObjectException
    {
        validateString("replaceInd", 1, value);
        replaceBytes(53, 54, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     *  Get Object to support AgentCommissionTemplateAgentCommissionData external group.
	 *  @return the Object to support AgentCommissionTemplateAgentCommissionData external group.
	 *  @see #setAgentCommissionTemplateAgentCommissionData
     */
    public AgentCommissionTemplateAgentCommissionData getAgentCommissionTemplateAgentCommissionData() {
        return agentCommissionTemplateAgentCommissionDataCopyObject;
    }
    
    /**
     *  Set Object to support AgentCommissionTemplateAgentCommissionData external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentCommissionTemplateAgentCommissionData
     */
    public void setAgentCommissionTemplateAgentCommissionData(AgentCommissionTemplateAgentCommissionData value) {
        agentCommissionTemplateAgentCommissionDataCopyObject = (AgentCommissionTemplateAgentCommissionDataCopyObject)value;
    }
    
    /**
     * Get List supporting agentCommissionTemplatePlanTableOverrideData occurs.
	 * @return the list supporting agentCommissionTemplatePlanTableOverrideData occurs.
	 */
    public List<AgentCommissionTemplatePlanTableOverrideData> getAgentCommissionTemplatePlanTableOverrideData() {
        return agentCommissionTemplatePlanTableOverrideData;
    }
    
    /**
     * Create an new instance of AgentCommissionTemplatePlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionTemplatePlanTableOverrideData createAgentCommissionTemplatePlanTableOverrideData() 
        throws CopyObjectException
    {
        AgentCommissionTemplatePlanTableOverrideDataCopyObject obj = new AgentCommissionTemplatePlanTableOverrideDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionTemplatePlanTableOverrideDataCopyObject from List supporting agentCommissionTemplatePlanTableOverrideData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionTemplatePlanTableOverrideData(AgentCommissionTemplatePlanTableOverrideData value) {
        return agentCommissionTemplatePlanTableOverrideData.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate((CopyObject)getAgentCommissionTemplateAgentCommissionData(), e);
        validate(getAgentCommissionTemplatePlanTableOverrideData(), e);

		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	 * Returns a list of detail objects.  Each object in the list represents one field 
	 * in the copybook.
	 * @param prefix A string to prefix field names with.
	 * @return a list of detail objects.
	 */
    public List<HistoryDetailItem> toDetailList(String prefix)
    {
	    List<HistoryDetailItem> detailList = new ArrayList<HistoryDetailItem>();
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "CompEffDate", detailList);
        addDetail(prefix, "SuperiorAgentId", detailList);
        addDetail(prefix, "SuperiorAgentProfile", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "ReplaceInd", detailList);
        if (getAgentCommissionTemplateAgentCommissionData() != null)
		    detailList.addAll(((CopyObject)getAgentCommissionTemplateAgentCommissionData()).toDetailList(prefix + "AgentCommissionTemplateAgentCommissionData."));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionTemplatePlanTableOverrideData", getAgentCommissionTemplatePlanTableOverrideData()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("CompEffDate", getCompEffDate());
        builder.append("SuperiorAgentId", getSuperiorAgentId());
        builder.append("SuperiorAgentProfile", getSuperiorAgentProfile());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("ReplaceInd", getReplaceInd());
        builder.append("AgentCommissionTemplateAgentCommissionData", getAgentCommissionTemplateAgentCommissionData());
        builder.append("AgentCommissionTemplatePlanTableOverrideData", getAgentCommissionTemplatePlanTableOverrideData());
        return builder.toString();
	}
}
