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

import com.csc.fsg.life.pplus.producer.bo.AgentTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplatesAgtList;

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
 *  Copy Object class that represents copybook CXGDOTL2.
 */
public class AgentTemplatesCopyObject
    extends CopyObject 
    implements AgentTemplates 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgentTemplatesAgtList occurs. */
    private List<AgentTemplatesAgtList> agentTemplatesAgtList;

    /**
	 * Default AgentTemplatesCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentTemplatesCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[30003];
        try {
            setNumberOfOccurrences(new Long(0));
            agentTemplatesAgtList = new FixedSizeArrayList<AgentTemplatesAgtList>(300);
            AgentTemplatesAgtListCopyObject agentTemplatesAgtListCopyObject = new AgentTemplatesAgtListCopyObject();
            for (int i=0; i<300; i++) {
                int start = 3 + (i * 100);
                int end = start + 100;
                replaceBytes(start, end, agentTemplatesAgtListCopyObject.toBytes());
            }
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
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
        try {
            //bypass occurs group agentTemplatesAgtList
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentTemplatesCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentTemplatesCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 30003)
            throw new CopyObjectException("Invalid length for AgentTemplates copybook, length must be less than 30003 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentTemplatesAgtList = new FixedSizeArrayList<AgentTemplatesAgtList>(300);
        for (int i=0; i<300; i++) {
            int start = 3 + (i * 100);
            int end = start + 100;
            AgentTemplatesAgtListCopyObject agentTemplatesAgtListCopyObject = new AgentTemplatesAgtListCopyObject(userContext, getBytes(start, end));
            if (agentTemplatesAgtListCopyObject.isAgentTemplatesAgtListPopulated())
                agentTemplatesAgtList.add(agentTemplatesAgtListCopyObject);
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
		return "CXGDOTL2";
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
        for (int i=0; i<agentTemplatesAgtList.size(); i++) {
            int start = 3 + (i * 100);
            int end = start + 100;
            replaceBytes(start, end, ((AgentTemplatesAgtListCopyObject)agentTemplatesAgtList.get(i)).toBytes());
        }
        
        AgentTemplatesAgtListCopyObject agentTemplatesAgtListCopyObject = new AgentTemplatesAgtListCopyObject();
        for (int i=agentTemplatesAgtList.size(); i<300; i++) {
            int start = 3 + (i * 100);
            int end = start + 100;
            replaceBytes(start, end, agentTemplatesAgtListCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of numberOfOccurrences.
	 * @return the value of numberOfOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfOccurrences
     */
    public Long getNumberOfOccurrences()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(0, 3)));
    }
    	
    /**
     * Set the value of numberOfOccurrences.
	 * @param value the new value of numberOfOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfOccurrences
     */
    public void setNumberOfOccurrences(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfOccurrences", 3, 0, value);
        replaceBytes(0, 3, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get List supporting agentTemplatesAgtList occurs.
	 * @return the list supporting agentTemplatesAgtList occurs.
	 */
    public List<AgentTemplatesAgtList> getAgentTemplatesAgtList() {
        return agentTemplatesAgtList;
    }
    
    /**
     * Create an new instance of AgentTemplatesAgtListCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentTemplatesAgtList createAgentTemplatesAgtList() 
        throws CopyObjectException
    {
        AgentTemplatesAgtListCopyObject obj = new AgentTemplatesAgtListCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentTemplatesAgtListCopyObject from List supporting agentTemplatesAgtList occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentTemplatesAgtList(AgentTemplatesAgtList value) {
        return agentTemplatesAgtList.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgentTemplatesAgtList(), e);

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
        addDetail(prefix, "NumberOfOccurrences", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentTemplatesAgtList", getAgentTemplatesAgtList()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("NumberOfOccurrences", getNumberOfOccurrences());
        builder.append("AgentTemplatesAgtList", getAgentTemplatesAgtList());
        return builder.toString();
	}
}
