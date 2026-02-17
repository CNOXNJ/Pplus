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

import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionsAcrArea;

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
 *  Copy Object class that represents copybook CXGDOACR.
 */
public class AgentCommissionsCopyObject
    extends CopyObject 
    implements AgentCommissions 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgentCommissionsAcrArea occurs. */
    private List<AgentCommissionsAcrArea> agentCommissionsAcrArea;

    /**
	 * Default AgentCommissionsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentCommissionsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[36255];
        try {
            setNumberOfOccurrences(new Long(0));
            setMoreOccursIndicator("");
            setPrevOccursIndicator("");
            setNextKey("");
            setPrevKey("");
            agentCommissionsAcrArea = new FixedSizeArrayList<AgentCommissionsAcrArea>(50);
            AgentCommissionsAcrAreaCopyObject agentCommissionsAcrAreaCopyObject = new AgentCommissionsAcrAreaCopyObject();
            for (int i=0; i<50; i++) {
                int start = 205 + (i * 721);
                int end = start + 721;
                replaceBytes(start, end, agentCommissionsAcrAreaCopyObject.toBytes());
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
            //bypass occurs group agentCommissionsAcrArea
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentCommissionsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentCommissionsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 36255)
            throw new CopyObjectException("Invalid length for AgentCommissions copybook, length must be less than 36255 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentCommissionsAcrArea = new FixedSizeArrayList<AgentCommissionsAcrArea>(50);
        for (int i=0; i<50; i++) {
            int start = 205 + (i * 721);
            int end = start + 721;
            AgentCommissionsAcrAreaCopyObject agentCommissionsAcrAreaCopyObject = new AgentCommissionsAcrAreaCopyObject(userContext, getBytes(start, end));
            if (agentCommissionsAcrAreaCopyObject.isAgentCommissionsAcrAreaPopulated())
                agentCommissionsAcrArea.add(agentCommissionsAcrAreaCopyObject);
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
		return "CXGDOACR";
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
        for (int i=0; i<agentCommissionsAcrArea.size(); i++) {
            int start = 205 + (i * 721);
            int end = start + 721;
            replaceBytes(start, end, ((AgentCommissionsAcrAreaCopyObject)agentCommissionsAcrArea.get(i)).toBytes());
        }
        
        AgentCommissionsAcrAreaCopyObject agentCommissionsAcrAreaCopyObject = new AgentCommissionsAcrAreaCopyObject();
        for (int i=agentCommissionsAcrArea.size(); i<50; i++) {
            int start = 205 + (i * 721);
            int end = start + 721;
            replaceBytes(start, end, agentCommissionsAcrAreaCopyObject.toBytes());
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
     * Get the value of moreOccursIndicator.
	 * @return the value of moreOccursIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMoreOccursIndicator
     */
    public String getMoreOccursIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3, 4)).trim();
    }
    	
    /**
     * Set the value of moreOccursIndicator.
	 * @param value the new value of moreOccursIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMoreOccursIndicator
     */
    public void setMoreOccursIndicator(String value)
        throws CopyObjectException
    {
        validateString("moreOccursIndicator", 1, value);
        replaceBytes(3, 4, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of prevOccursIndicator.
	 * @return the value of prevOccursIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrevOccursIndicator
     */
    public String getPrevOccursIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(4, 5)).trim();
    }
    	
    /**
     * Set the value of prevOccursIndicator.
	 * @param value the new value of prevOccursIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrevOccursIndicator
     */
    public void setPrevOccursIndicator(String value)
        throws CopyObjectException
    {
        validateString("prevOccursIndicator", 1, value);
        replaceBytes(4, 5, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nextKey.
	 * @return the value of nextKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextKey
     */
    public String getNextKey()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(5, 105)).trim();
    }
    	
    /**
     * Set the value of nextKey.
	 * @param value the new value of nextKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextKey
     */
    public void setNextKey(String value)
        throws CopyObjectException
    {
        validateString("nextKey", 100, value);
        replaceBytes(5, 105, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of prevKey.
	 * @return the value of prevKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrevKey
     */
    public String getPrevKey()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(105, 205)).trim();
    }
    	
    /**
     * Set the value of prevKey.
	 * @param value the new value of prevKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrevKey
     */
    public void setPrevKey(String value)
        throws CopyObjectException
    {
        validateString("prevKey", 100, value);
        replaceBytes(105, 205, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get List supporting agentCommissionsAcrArea occurs.
	 * @return the list supporting agentCommissionsAcrArea occurs.
	 */
    public List<AgentCommissionsAcrArea> getAgentCommissionsAcrArea() {
        return agentCommissionsAcrArea;
    }
    
    /**
     * Create an new instance of AgentCommissionsAcrAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentCommissionsAcrArea createAgentCommissionsAcrArea() 
        throws CopyObjectException
    {
        AgentCommissionsAcrAreaCopyObject obj = new AgentCommissionsAcrAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentCommissionsAcrAreaCopyObject from List supporting agentCommissionsAcrArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentCommissionsAcrArea(AgentCommissionsAcrArea value) {
        return agentCommissionsAcrArea.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgentCommissionsAcrArea(), e);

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
        addDetail(prefix, "MoreOccursIndicator", detailList);
        addDetail(prefix, "PrevOccursIndicator", detailList);
        addDetail(prefix, "NextKey", detailList);
        addDetail(prefix, "PrevKey", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentCommissionsAcrArea", getAgentCommissionsAcrArea()));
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
        builder.append("MoreOccursIndicator", getMoreOccursIndicator());
        builder.append("PrevOccursIndicator", getPrevOccursIndicator());
        builder.append("NextKey", getNextKey());
        builder.append("PrevKey", getPrevKey());
        builder.append("AgentCommissionsAcrArea", getAgentCommissionsAcrArea());
        return builder.toString();
	}
}
