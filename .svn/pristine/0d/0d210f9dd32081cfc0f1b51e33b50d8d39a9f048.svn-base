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

import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence;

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
 *  Copy Object class that represents copybook CIUAOAGE.
 */
public class AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject
    extends CopyObject 
    implements AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[30];
        try {
            setHistoryAgentId("");
            setHistoryAgentProfile("");
            setHistoryHierarchyLevel(new Long(0));
            setHistoryContractType("");
            setHistoryCommRateOvride(new Double(0.0));
            setHistoryTableEntryOverride("");
            setHistoryOverrideIndicator("");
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
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 30)
            throw new CopyObjectException("Invalid length for AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence copybook, length must be less than 30 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CIUAOAGE";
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
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurencePopulated()
        throws CopyObjectException
    {
        if (getHistoryAgentId().trim().length() != 0)
            return true;
        if (getHistoryAgentProfile().trim().length() != 0)
            return true;
        if (getHistoryHierarchyLevel().longValue() != 0)
            return true;
        if (getHistoryContractType().trim().length() != 0)
            return true;
        if (getHistoryCommRateOvride().doubleValue() != 0.0)
            return true;
        if (getHistoryTableEntryOverride().trim().length() != 0)
            return true;
        if (getHistoryOverrideIndicator().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of historyAgentId.
	 * @return the value of historyAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryAgentId
     */
    public String getHistoryAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
    }
    	
    /**
     * Set the value of historyAgentId.
	 * @param value the new value of historyAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryAgentId
     */
    public void setHistoryAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("historyAgentId", 10, value);
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of historyAgentProfile.
	 * @return the value of historyAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryAgentProfile
     */
    public String getHistoryAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of historyAgentProfile.
	 * @param value the new value of historyAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryAgentProfile
     */
    public void setHistoryAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("historyAgentProfile", 3, value);
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of historyHierarchyLevel.
	 * @return the value of historyHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryHierarchyLevel
     */
    public Long getHistoryHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(13, 15)));
    }
    	
    /**
     * Set the value of historyHierarchyLevel.
	 * @param value the new value of historyHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryHierarchyLevel
     */
    public void setHistoryHierarchyLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("historyHierarchyLevel", 2, 0, value);
        replaceBytes(13, 15, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of historyContractType.
	 * @return the value of historyContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryContractType
     */
    public String getHistoryContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(15, 21)).trim();
    }
    	
    /**
     * Set the value of historyContractType.
	 * @param value the new value of historyContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryContractType
     */
    public void setHistoryContractType(String value)
        throws CopyObjectException
    {
        validateString("historyContractType", 6, value);
        replaceBytes(15, 21, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of historyCommRateOvride.
	 * @return the value of historyCommRateOvride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryCommRateOvride
     */
    public Double getHistoryCommRateOvride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 5, 6, getBytes(21, 26)));
    }
    	
    /**
     * Set the value of historyCommRateOvride.
	 * @param value the new value of historyCommRateOvride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryCommRateOvride
     */
    public void setHistoryCommRateOvride(Double value)
        throws CopyObjectException
    {
        validateDouble("historyCommRateOvride", 5, 6, value);
        replaceBytes(21, 26, convertToHost(Converter.SPACKED, 5, 6, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of historyTableEntryOverride.
	 * @return the value of historyTableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryTableEntryOverride
     */
    public String getHistoryTableEntryOverride()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(26, 29)).trim();
    }
    	
    /**
     * Set the value of historyTableEntryOverride.
	 * @param value the new value of historyTableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryTableEntryOverride
     */
    public void setHistoryTableEntryOverride(String value)
        throws CopyObjectException
    {
        validateString("historyTableEntryOverride", 3, value);
        replaceBytes(26, 29, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of historyOverrideIndicator.
	 * @return the value of historyOverrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryOverrideIndicator
     */
    public String getHistoryOverrideIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(29, 30)).trim();
    }
    	
    /**
     * Set the value of historyOverrideIndicator.
	 * @param value the new value of historyOverrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryOverrideIndicator
     */
    public void setHistoryOverrideIndicator(String value)
        throws CopyObjectException
    {
        validateString("historyOverrideIndicator", 1, value);
        replaceBytes(29, 30, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();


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
        addDetail(prefix, "HistoryAgentId", detailList);
        addDetail(prefix, "HistoryAgentProfile", detailList);
        addDetail(prefix, "HistoryHierarchyLevel", detailList);
        addDetail(prefix, "HistoryContractType", detailList);
        addDetail(prefix, "HistoryCommRateOvride", detailList);
        addDetail(prefix, "HistoryTableEntryOverride", detailList);
        addDetail(prefix, "HistoryOverrideIndicator", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("HistoryAgentId", getHistoryAgentId());
        builder.append("HistoryAgentProfile", getHistoryAgentProfile());
        builder.append("HistoryHierarchyLevel", getHistoryHierarchyLevel());
        builder.append("HistoryContractType", getHistoryContractType());
        builder.append("HistoryCommRateOvride", getHistoryCommRateOvride());
        builder.append("HistoryTableEntryOverride", getHistoryTableEntryOverride());
        builder.append("HistoryOverrideIndicator", getHistoryOverrideIndicator());
        return builder.toString();
	}
}
