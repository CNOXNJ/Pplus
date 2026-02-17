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

import com.csc.fsg.life.pplus.producer.bo.AgentValidationLinkOutputArea;
import com.csc.fsg.life.pplus.producer.bo.AgentValidationLinkOutputAreaAgentHierarchy;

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
 *  Copy Object class that represents copybook CIUAXHBB.
 */
public class AgentValidationLinkOutputAreaCopyObject
    extends CopyObject 
    implements AgentValidationLinkOutputArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgentValidationLinkOutputAreaAgentHierarchy occurs. */
    private List<AgentValidationLinkOutputAreaAgentHierarchy> agentValidationLinkOutputAreaAgentHierarchy;

    /**
	 * Default AgentValidationLinkOutputAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentValidationLinkOutputAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1197];
        try {
            setDb2DatabaseErrorSw("");
            setDb2DatabaseTableName("");
            setNumberOfAgents(new Long(0));
            setAbcIndicator("");
            setAbcEffectiveDate(null);
            setAbcValuationMethod("");
            setLastAbcValuationDate(null);
            setNextAbcValuationDate(null);
            replaceBytes(50, 53, convertToHost(Converter.ALPHANUM, 3, 0, ""));
            agentValidationLinkOutputAreaAgentHierarchy = new FixedSizeArrayList<AgentValidationLinkOutputAreaAgentHierarchy>(20);
            AgentValidationLinkOutputAreaAgentHierarchyCopyObject agentValidationLinkOutputAreaAgentHierarchyCopyObject = new AgentValidationLinkOutputAreaAgentHierarchyCopyObject();
            for (int i=0; i<20; i++) {
                int start = 53 + (i * 57);
                int end = start + 57;
                replaceBytes(start, end, agentValidationLinkOutputAreaAgentHierarchyCopyObject.toBytes());
            }
            setErrorByte1("");
            setErrorByte3("");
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
            //bypass occurs group agentValidationLinkOutputAreaAgentHierarchy
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentValidationLinkOutputAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentValidationLinkOutputAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1197)
            throw new CopyObjectException("Invalid length for AgentValidationLinkOutputArea copybook, length must be less than 1197 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentValidationLinkOutputAreaAgentHierarchy = new FixedSizeArrayList<AgentValidationLinkOutputAreaAgentHierarchy>(20);
        for (int i=0; i<20; i++) {
            int start = 53 + (i * 57);
            int end = start + 57;
            AgentValidationLinkOutputAreaAgentHierarchyCopyObject agentValidationLinkOutputAreaAgentHierarchyCopyObject = new AgentValidationLinkOutputAreaAgentHierarchyCopyObject(userContext, getBytes(start, end));
            if (agentValidationLinkOutputAreaAgentHierarchyCopyObject.isAgentValidationLinkOutputAreaAgentHierarchyPopulated())
                agentValidationLinkOutputAreaAgentHierarchy.add(agentValidationLinkOutputAreaAgentHierarchyCopyObject);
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
		return "CIUAXHBB";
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
        for (int i=0; i<agentValidationLinkOutputAreaAgentHierarchy.size(); i++) {
            int start = 53 + (i * 57);
            int end = start + 57;
            replaceBytes(start, end, ((AgentValidationLinkOutputAreaAgentHierarchyCopyObject)agentValidationLinkOutputAreaAgentHierarchy.get(i)).toBytes());
        }
        
        AgentValidationLinkOutputAreaAgentHierarchyCopyObject agentValidationLinkOutputAreaAgentHierarchyCopyObject = new AgentValidationLinkOutputAreaAgentHierarchyCopyObject();
        for (int i=agentValidationLinkOutputAreaAgentHierarchy.size(); i<20; i++) {
            int start = 53 + (i * 57);
            int end = start + 57;
            replaceBytes(start, end, agentValidationLinkOutputAreaAgentHierarchyCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of db2DatabaseErrorSw.
	 * @return the value of db2DatabaseErrorSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDb2DatabaseErrorSw
     */
    public String getDb2DatabaseErrorSw()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(0, 1)).trim();
    }
    	
    /**
     * Set the value of db2DatabaseErrorSw.
	 * @param value the new value of db2DatabaseErrorSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDb2DatabaseErrorSw
     */
    public void setDb2DatabaseErrorSw(String value)
        throws CopyObjectException
    {
        validateString("db2DatabaseErrorSw", 1, value);
        replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of db2DatabaseTableName.
	 * @return the value of db2DatabaseTableName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDb2DatabaseTableName
     */
    public String getDb2DatabaseTableName()
    {
        return convertFromHost(Converter.ALPHANUM, 21, 0, getBytes(1, 22)).trim();
    }
    	
    /**
     * Set the value of db2DatabaseTableName.
	 * @param value the new value of db2DatabaseTableName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDb2DatabaseTableName
     */
    public void setDb2DatabaseTableName(String value)
        throws CopyObjectException
    {
        validateString("db2DatabaseTableName", 21, value);
        replaceBytes(1, 22, convertToHost(Converter.ALPHANUM, 21, 0, value));
    }
    
    /**
     * Get the value of numberOfAgents.
	 * @return the value of numberOfAgents.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfAgents
     */
    public Long getNumberOfAgents()
    {
        return new Long(convertFromHost(Converter.SBINARY, 2, 0, getBytes(22, 24)));
    }
    	
    /**
     * Set the value of numberOfAgents.
	 * @param value the new value of numberOfAgents.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfAgents
     */
    public void setNumberOfAgents(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfAgents", 2, 0, value);
        replaceBytes(22, 24, convertToHost(Converter.SBINARY, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of abcIndicator.
	 * @return the value of abcIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcIndicator
     */
    public String getAbcIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(24, 25)).trim();
    }
    	
    /**
     * Set the value of abcIndicator.
	 * @param value the new value of abcIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcIndicator
     */
    public void setAbcIndicator(String value)
        throws CopyObjectException
    {
        validateString("abcIndicator", 1, value);
        replaceBytes(24, 25, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of abcEffectiveDate.
	 * @return the value of abcEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcEffectiveDate
     */
    public Date getAbcEffectiveDate()
    {
        return getDate(25, 33);
    }
    	
    /**
     * Set the value of abcEffectiveDate.
	 * @param value the new value of abcEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcEffectiveDate
     */
    public void setAbcEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("abcEffectiveDate", 25, 33, value);
    }
    
    /**
     * Get the value of abcValuationMethod.
	 * @return the value of abcValuationMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcValuationMethod
     */
    public String getAbcValuationMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(33, 34)).trim();
    }
    	
    /**
     * Set the value of abcValuationMethod.
	 * @param value the new value of abcValuationMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcValuationMethod
     */
    public void setAbcValuationMethod(String value)
        throws CopyObjectException
    {
        validateString("abcValuationMethod", 1, value);
        replaceBytes(33, 34, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lastAbcValuationDate.
	 * @return the value of lastAbcValuationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastAbcValuationDate
     */
    public Date getLastAbcValuationDate()
    {
        return getDate(34, 42);
    }
    	
    /**
     * Set the value of lastAbcValuationDate.
	 * @param value the new value of lastAbcValuationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastAbcValuationDate
     */
    public void setLastAbcValuationDate(Date value)
        throws CopyObjectException
    {
        setDate("lastAbcValuationDate", 34, 42, value);
    }
    
    /**
     * Get the value of nextAbcValuationDate.
	 * @return the value of nextAbcValuationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextAbcValuationDate
     */
    public Date getNextAbcValuationDate()
    {
        return getDate(42, 50);
    }
    	
    /**
     * Set the value of nextAbcValuationDate.
	 * @param value the new value of nextAbcValuationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextAbcValuationDate
     */
    public void setNextAbcValuationDate(Date value)
        throws CopyObjectException
    {
        setDate("nextAbcValuationDate", 42, 50, value);
    }
    
    /**
     * Get List supporting agentValidationLinkOutputAreaAgentHierarchy occurs.
	 * @return the list supporting agentValidationLinkOutputAreaAgentHierarchy occurs.
	 */
    public List<AgentValidationLinkOutputAreaAgentHierarchy> getAgentValidationLinkOutputAreaAgentHierarchy() {
        return agentValidationLinkOutputAreaAgentHierarchy;
    }
    
    /**
     * Create an new instance of AgentValidationLinkOutputAreaAgentHierarchyCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentValidationLinkOutputAreaAgentHierarchy createAgentValidationLinkOutputAreaAgentHierarchy() 
        throws CopyObjectException
    {
        AgentValidationLinkOutputAreaAgentHierarchyCopyObject obj = new AgentValidationLinkOutputAreaAgentHierarchyCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentValidationLinkOutputAreaAgentHierarchyCopyObject from List supporting agentValidationLinkOutputAreaAgentHierarchy occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentValidationLinkOutputAreaAgentHierarchy(AgentValidationLinkOutputAreaAgentHierarchy value) {
        return agentValidationLinkOutputAreaAgentHierarchy.remove(value);
    }
    
    /**
     * Get the value of errorByte1.
	 * @return the value of errorByte1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorByte1
     */
    public String getErrorByte1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1193, 1194)).trim();
    }
    	
    /**
     * Set the value of errorByte1.
	 * @param value the new value of errorByte1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorByte1
     */
    public void setErrorByte1(String value)
        throws CopyObjectException
    {
        validateString("errorByte1", 1, value);
        replaceBytes(1193, 1194, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errorByte3.
	 * @return the value of errorByte3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorByte3
     */
    public String getErrorByte3()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(1194, 1197)).trim();
    }
    	
    /**
     * Set the value of errorByte3.
	 * @param value the new value of errorByte3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorByte3
     */
    public void setErrorByte3(String value)
        throws CopyObjectException
    {
        validateString("errorByte3", 3, value);
        replaceBytes(1194, 1197, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgentValidationLinkOutputAreaAgentHierarchy(), e);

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
        addDetail(prefix, "Db2DatabaseErrorSw", detailList);
        addDetail(prefix, "Db2DatabaseTableName", detailList);
        addDetail(prefix, "NumberOfAgents", detailList);
        addDetail(prefix, "AbcIndicator", detailList);
        addDetail(prefix, "AbcEffectiveDate", detailList);
        addDetail(prefix, "AbcValuationMethod", detailList);
        addDetail(prefix, "LastAbcValuationDate", detailList);
        addDetail(prefix, "NextAbcValuationDate", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentValidationLinkOutputAreaAgentHierarchy", getAgentValidationLinkOutputAreaAgentHierarchy()));
        addDetail(prefix, "ErrorByte1", detailList);
        addDetail(prefix, "ErrorByte3", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("Db2DatabaseErrorSw", getDb2DatabaseErrorSw());
        builder.append("Db2DatabaseTableName", getDb2DatabaseTableName());
        builder.append("NumberOfAgents", getNumberOfAgents());
        builder.append("AbcIndicator", getAbcIndicator());
        builder.append("AbcEffectiveDate", getAbcEffectiveDate());
        builder.append("AbcValuationMethod", getAbcValuationMethod());
        builder.append("LastAbcValuationDate", getLastAbcValuationDate());
        builder.append("NextAbcValuationDate", getNextAbcValuationDate());
        builder.append("AgentValidationLinkOutputAreaAgentHierarchy", getAgentValidationLinkOutputAreaAgentHierarchy());
        builder.append("ErrorByte1", getErrorByte1());
        builder.append("ErrorByte3", getErrorByte3());
        return builder.toString();
	}
}
