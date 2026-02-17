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

import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionOriginalLevel1Info;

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
 *  Copy Object class that represents copybook CXGDOPCI.
 */
public class PolicyCommissionOriginalLevel1InfoCopyObject
    extends CopyObject 
    implements PolicyCommissionOriginalLevel1Info 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyCommissionOriginalLevel1InfoCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyCommissionOriginalLevel1InfoCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[13];
        setOriginalLevel1AgentId("");
        setOriginalLevel1AgentProfile("");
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

        initialized = true;
    }

    /**
	 * Create a PolicyCommissionOriginalLevel1InfoCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyCommissionOriginalLevel1InfoCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 13)
            throw new CopyObjectException("Invalid length for PolicyCommissionOriginalLevel1Info copybook, length must be less than 13 but length is " + copybookData.length);
               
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
		return "CXGDOPCI";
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
    public boolean isPolicyCommissionOriginalLevel1InfoPopulated()
        throws CopyObjectException
    {
        if (getOriginalLevel1AgentId().trim().length() != 0)
            return true;
        if (getOriginalLevel1AgentProfile().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of originalLevel1AgentId.
	 * @return the value of originalLevel1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalLevel1AgentId
     */
    public String getOriginalLevel1AgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
    }
    	
    /**
     * Set the value of originalLevel1AgentId.
	 * @param value the new value of originalLevel1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalLevel1AgentId
     */
    public void setOriginalLevel1AgentId(String value)
        throws CopyObjectException
    {
        validateString("originalLevel1AgentId", 10, value);
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of originalLevel1AgentProfile.
	 * @return the value of originalLevel1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalLevel1AgentProfile
     */
    public String getOriginalLevel1AgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of originalLevel1AgentProfile.
	 * @param value the new value of originalLevel1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalLevel1AgentProfile
     */
    public void setOriginalLevel1AgentProfile(String value)
        throws CopyObjectException
    {
        validateString("originalLevel1AgentProfile", 3, value);
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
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
        addDetail(prefix, "OriginalLevel1AgentId", detailList);
        addDetail(prefix, "OriginalLevel1AgentProfile", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("OriginalLevel1AgentId", getOriginalLevel1AgentId());
        builder.append("OriginalLevel1AgentProfile", getOriginalLevel1AgentProfile());
        return builder.toString();
	}
}
