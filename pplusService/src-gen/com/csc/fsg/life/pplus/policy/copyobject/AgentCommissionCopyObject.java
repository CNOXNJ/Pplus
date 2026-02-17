package com.csc.fsg.life.pplus.policy.copyobject;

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

import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionAgentCommissionData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;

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
 *  Copy Object class that represents copybook CXGDOCA1.
 */
public class AgentCommissionCopyObject
    extends CopyObject 
    implements AgentCommission 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support AgentCommissionAgentCommissionData external group. */
    private AgentCommissionAgentCommissionDataCopyObject agentCommissionAgentCommissionDataCopyObject;
  
    /** List to support AgentCommissionPlanTableOverrideData occurs. */
    private List<AgentCommissionPlanTableOverrideData> agentCommissionPlanTableOverrideData;

    /**
	 * Default AgentCommissionCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentCommissionCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[731];
        setCompanyCode("");
        setAgentId("");
        setAgentProfile("");
        setCompEffDate(null);
        setSuperiorAgentId("");
        setSuperiorAgentProfile("");
        setLastChangeOperator("");
        setLastChangeDate(null);
        setReplaceInd("");
        agentCommissionAgentCommissionDataCopyObject = new AgentCommissionAgentCommissionDataCopyObject();
        replaceBytes(54, 422, agentCommissionAgentCommissionDataCopyObject.toBytes());
        agentCommissionPlanTableOverrideData = new FixedSizeArrayList<AgentCommissionPlanTableOverrideData>(20);
        AgentCommissionPlanTableOverrideDataCopyObject agentCommissionPlanTableOverrideDataCopyObject = new AgentCommissionPlanTableOverrideDataCopyObject();
        for (int i=0; i<20; i++) {
            int start = 422 + (i * 15);
            int end = start + 15;
            replaceBytes(start, end, agentCommissionPlanTableOverrideDataCopyObject.toBytes());
        }
        setC763OverideInd("");
        setNewTerminationDate(null);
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
        agentCommissionAgentCommissionDataCopyObject.init(userContext);
        replaceBytes(54, 422, agentCommissionAgentCommissionDataCopyObject.toBytes());
        //bypass occurs group agentCommissionPlanTableOverrideData

        initialized = true;
    }

    /**
	 * Create a AgentCommissionCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentCommissionCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 731)
            throw new CopyObjectException("Invalid length for AgentCommission copybook, length must be less than 731 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentCommissionAgentCommissionDataCopyObject = new AgentCommissionAgentCommissionDataCopyObject(userContext, getBytes(54, 422));
        agentCommissionPlanTableOverrideData = new FixedSizeArrayList<AgentCommissionPlanTableOverrideData>(20);
        for (int i=0; i<20; i++) {
            int start = 422 + (i * 15);
            int end = start + 15;
            AgentCommissionPlanTableOverrideDataCopyObject agentCommissionPlanTableOverrideDataCopyObject = new AgentCommissionPlanTableOverrideDataCopyObject(userContext, getBytes(start, end));
            if (agentCommissionPlanTableOverrideDataCopyObject.isAgentCommissionPlanTableOverrideDataPopulated())
                agentCommissionPlanTableOverrideData.add(agentCommissionPlanTableOverrideDataCopyObject);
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
		return "CXGDOCA1";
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
        replaceBytes(54, 422, agentCommissionAgentCommissionDataCopyObject.toBytes());
        for (int i=0; i<agentCommissionPlanTableOverrideData.size(); i++) {
            int start = 422 + (i * 15);
            int end = start + 15;
            replaceBytes(start, end, ((AgentCommissionPlanTableOverrideDataCopyObject)agentCommissionPlanTableOverrideData.get(i)).toBytes());
        }
        
        AgentCommissionPlanTableOverrideDataCopyObject agentCommissionPlanTableOverrideDataCopyObject = new AgentCommissionPlanTableOverrideDataCopyObject();
        for (int i=agentCommissionPlanTableOverrideData.size(); i<20; i++) {
            int start = 422 + (i * 15);
            int end = start + 15;
            replaceBytes(start, end, agentCommissionPlanTableOverrideDataCopyObject.toBytes());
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
     *  Get Object to support AgentCommissionAgentCommissionData external group.
	 *  @return the Object to support AgentCommissionAgentCommissionData external group.
	 *  @see #setAgentCommissionAgentCommissionData
     */
    public AgentCommissionAgentCommissionData getAgentCommissionAgentCommissionData() {
        return agentCommissionAgentCommissionDataCopyObject;
    }
    
    /**
     *  Set Object to support AgentCommissionAgentCommissionData external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentCommissionAgentCommissionData
     */
    public void setAgentCommissionAgentCommissionData(AgentCommissionAgentCommissionData value) {
        agentCommissionAgentCommissionDataCopyObject = (AgentCommissionAgentCommissionDataCopyObject)value;
    }
    
    /**
     * Get List supporting agentCommissionPlanTableOverrideData occurs.
	 * @return the list supporting agentCommissionPlanTableOverrideData occurs.
	 */
    public List<AgentCommissionPlanTableOverrideData> getAgentCommissionPlanTableOverrideData() {
        return agentCommissionPlanTableOverrideData;
    }
    
    /**
     * Create an new instance of AgentCommissionPlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionPlanTableOverrideData createAgentCommissionPlanTableOverrideData() 
        throws CopyObjectException
    {
        AgentCommissionPlanTableOverrideDataCopyObject obj = new AgentCommissionPlanTableOverrideDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionPlanTableOverrideDataCopyObject from List supporting agentCommissionPlanTableOverrideData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionPlanTableOverrideData(AgentCommissionPlanTableOverrideData value) {
        return agentCommissionPlanTableOverrideData.remove(value);
    }
    
    /**
     * Get the value of c763OverideInd.
	 * @return the value of c763OverideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setC763OverideInd
     */
    public String getC763OverideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(722, 723)).trim();
    }
    	
    /**
     * Set the value of c763OverideInd.
	 * @param value the new value of c763OverideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getC763OverideInd
     */
    public void setC763OverideInd(String value)
        throws CopyObjectException
    {
        validateString("c763OverideInd", 1, value);
        replaceBytes(722, 723, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of newTerminationDate.
	 * @return the value of newTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewTerminationDate
     */
    public Date getNewTerminationDate()
    {
        return getDate(723, 731);
    }
    	
    /**
     * Set the value of newTerminationDate.
	 * @param value the new value of newTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewTerminationDate
     */
    public void setNewTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("newTerminationDate", 723, 731, value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate((CopyObject)getAgentCommissionAgentCommissionData(), e);
        validate(getAgentCommissionPlanTableOverrideData(), e);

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
        if (getAgentCommissionAgentCommissionData() != null)
		    detailList.addAll(((CopyObject)getAgentCommissionAgentCommissionData()).toDetailList(prefix + "AgentCommissionAgentCommissionData."));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionPlanTableOverrideData", getAgentCommissionPlanTableOverrideData()));
        addDetail(prefix, "C763OverideInd", detailList);
        addDetail(prefix, "NewTerminationDate", detailList);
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
        builder.append("AgentCommissionAgentCommissionData", getAgentCommissionAgentCommissionData());
        builder.append("AgentCommissionPlanTableOverrideData", getAgentCommissionPlanTableOverrideData());
        builder.append("C763OverideInd", getC763OverideInd());
        builder.append("NewTerminationDate", getNewTerminationDate());
        return builder.toString();
	}
}
