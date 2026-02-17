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

import com.csc.fsg.life.pplus.producer.bo.CngTrnAgentOccurrence;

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
 *  Copy Object class that represents copybook CXGDOCH1.
 */
public class CngTrnAgentOccurrenceCopyObject
    extends CopyObject 
    implements CngTrnAgentOccurrence 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default CngTrnAgentOccurrenceCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public CngTrnAgentOccurrenceCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[21];
        try {
            setEditAgentId("");
            setEditAgentProfile("");
            setEditAgentLevel(new Long(0));
            setEditContractType("");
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
	 * Create a CngTrnAgentOccurrenceCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public CngTrnAgentOccurrenceCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 21)
            throw new CopyObjectException("Invalid length for CngTrnAgentOccurrence copybook, length must be less than 21 but length is " + copybookData.length);
               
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
		return "CXGDOCH1";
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
     * Get the value of editAgentId.
	 * @return the value of editAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEditAgentId
     */
    public String getEditAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
    }
    	
    /**
     * Set the value of editAgentId.
	 * @param value the new value of editAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEditAgentId
     */
    public void setEditAgentId(String value)
        throws CopyObjectException
    {
        validateString("editAgentId", 10, value);
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of editAgentProfile.
	 * @return the value of editAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEditAgentProfile
     */
    public String getEditAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of editAgentProfile.
	 * @param value the new value of editAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEditAgentProfile
     */
    public void setEditAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("editAgentProfile", 3, value);
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of editAgentLevel.
	 * @return the value of editAgentLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEditAgentLevel
     */
    public Long getEditAgentLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(13, 15)));
    }
    	
    /**
     * Set the value of editAgentLevel.
	 * @param value the new value of editAgentLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEditAgentLevel
     */
    public void setEditAgentLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("editAgentLevel", 2, 0, value);
        replaceBytes(13, 15, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of editContractType.
	 * @return the value of editContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEditContractType
     */
    public String getEditContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(15, 21)).trim();
    }
    	
    /**
     * Set the value of editContractType.
	 * @param value the new value of editContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEditContractType
     */
    public void setEditContractType(String value)
        throws CopyObjectException
    {
        validateString("editContractType", 6, value);
        replaceBytes(15, 21, convertToHost(Converter.ALPHANUM, 6, 0, value));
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
        addDetail(prefix, "EditAgentId", detailList);
        addDetail(prefix, "EditAgentProfile", detailList);
        addDetail(prefix, "EditAgentLevel", detailList);
        addDetail(prefix, "EditContractType", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("EditAgentId", getEditAgentId());
        builder.append("EditAgentProfile", getEditAgentProfile());
        builder.append("EditAgentLevel", getEditAgentLevel());
        builder.append("EditContractType", getEditContractType());
        return builder.toString();
	}
}
