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

import com.csc.fsg.life.pplus.producer.bo.AgentProfile;
import com.csc.fsg.life.pplus.producer.bo.AgentProfileProducerInfo;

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
 *  Copy Object class that represents copybook CXGMOPRR.
 */
public class AgentProfileCopyObject
    extends CopyObject 
    implements AgentProfile 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgentProfileProducerInfo occurs. */
    private List<AgentProfileProducerInfo> agentProfileProducerInfo;

    /**
	 * Default AgentProfileCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentProfileCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[31528];
        setRequestId("");
        setCompanyCode("");
        setProducerId("");
        replaceBytes(28, 31528, convertToHost(Converter.ALPHANUM, 31500, 0, ""));
        agentProfileProducerInfo = new FixedSizeArrayList<AgentProfileProducerInfo>(500);
        AgentProfileProducerInfoCopyObject agentProfileProducerInfoCopyObject = new AgentProfileProducerInfoCopyObject();
        for (int i=0; i<500; i++) {
            int start = 28 + (i * 63);
            int end = start + 63;
            replaceBytes(start, end, agentProfileProducerInfoCopyObject.toBytes());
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
        //bypass occurs group agentProfileProducerInfo

        initialized = true;
    }

    /**
	 * Create a AgentProfileCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentProfileCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 31528)
            throw new CopyObjectException("Invalid length for AgentProfile copybook, length must be less than 31528 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentProfileProducerInfo = new FixedSizeArrayList<AgentProfileProducerInfo>(500);
        for (int i=0; i<500; i++) {
            int start = 28 + (i * 63);
            int end = start + 63;
            AgentProfileProducerInfoCopyObject agentProfileProducerInfoCopyObject = new AgentProfileProducerInfoCopyObject(userContext, getBytes(start, end));
            if (agentProfileProducerInfoCopyObject.isAgentProfileProducerInfoPopulated())
                agentProfileProducerInfo.add(agentProfileProducerInfoCopyObject);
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
		return "CXGMOPRR";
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
        for (int i=0; i<agentProfileProducerInfo.size(); i++) {
            int start = 28 + (i * 63);
            int end = start + 63;
            replaceBytes(start, end, ((AgentProfileProducerInfoCopyObject)agentProfileProducerInfo.get(i)).toBytes());
        }
        
        AgentProfileProducerInfoCopyObject agentProfileProducerInfoCopyObject = new AgentProfileProducerInfoCopyObject();
        for (int i=agentProfileProducerInfo.size(); i<500; i++) {
            int start = 28 + (i * 63);
            int end = start + 63;
            replaceBytes(start, end, agentProfileProducerInfoCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of requestId.
	 * @return the value of requestId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRequestId
     */
    public String getRequestId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(0, 15)).trim();
    }
    	
    /**
     * Set the value of requestId.
	 * @param value the new value of requestId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRequestId
     */
    public void setRequestId(String value)
        throws CopyObjectException
    {
        validateString("requestId", 15, value);
        replaceBytes(0, 15, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(15, 18)).trim();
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
        replaceBytes(15, 18, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of producerId.
	 * @return the value of producerId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerId
     */
    public String getProducerId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(18, 28)).trim();
    }
    	
    /**
     * Set the value of producerId.
	 * @param value the new value of producerId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerId
     */
    public void setProducerId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("producerId", 10, value);
        replaceBytes(18, 28, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get List supporting agentProfileProducerInfo occurs.
	 * @return the list supporting agentProfileProducerInfo occurs.
	 */
    public List<AgentProfileProducerInfo> getAgentProfileProducerInfo() {
        return agentProfileProducerInfo;
    }
    
    /**
     * Create an new instance of AgentProfileProducerInfoCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentProfileProducerInfo createAgentProfileProducerInfo() 
        throws CopyObjectException
    {
        AgentProfileProducerInfoCopyObject obj = new AgentProfileProducerInfoCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentProfileProducerInfoCopyObject from List supporting agentProfileProducerInfo occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentProfileProducerInfo(AgentProfileProducerInfo value) {
        return agentProfileProducerInfo.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgentProfileProducerInfo(), e);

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
        addDetail(prefix, "RequestId", detailList);
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "ProducerId", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentProfileProducerInfo", getAgentProfileProducerInfo()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("RequestId", getRequestId());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("ProducerId", getProducerId());
        builder.append("AgentProfileProducerInfo", getAgentProfileProducerInfo());
        return builder.toString();
	}
}
