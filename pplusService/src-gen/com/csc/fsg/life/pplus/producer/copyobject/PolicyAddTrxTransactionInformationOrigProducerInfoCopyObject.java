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

import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformationOrigProducerInfo;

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
 *  Copy Object class that represents copybook CIUAOEA1.
 */
public class PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject
    extends CopyObject 
    implements PolicyAddTrxTransactionInformationOrigProducerInfo 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[13];
        setOrigLevel1Id("");
        setOrigLevel1Profile("");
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
	 * Create a PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject(UserContext userContext, byte[] copybookData) 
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
            throw new CopyObjectException("Invalid length for PolicyAddTrxTransactionInformationOrigProducerInfo copybook, length must be less than 13 but length is " + copybookData.length);
               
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
		return "CIUAOEA1";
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
    public boolean isPolicyAddTrxTransactionInformationOrigProducerInfoPopulated()
        throws CopyObjectException
    {
        if (getOrigLevel1Id().trim().length() != 0)
            return true;
        if (getOrigLevel1Profile().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of origLevel1Id.
	 * @return the value of origLevel1Id.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigLevel1Id
     */
    public String getOrigLevel1Id()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
    }
    	
    /**
     * Set the value of origLevel1Id.
	 * @param value the new value of origLevel1Id.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrigLevel1Id
     */
    public void setOrigLevel1Id(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("origLevel1Id", 10, value);
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of origLevel1Profile.
	 * @return the value of origLevel1Profile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigLevel1Profile
     */
    public String getOrigLevel1Profile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of origLevel1Profile.
	 * @param value the new value of origLevel1Profile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrigLevel1Profile
     */
    public void setOrigLevel1Profile(String value)
        throws CopyObjectException
    {
        validateString("origLevel1Profile", 3, value);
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
        addDetail(prefix, "OrigLevel1Id", detailList);
        addDetail(prefix, "OrigLevel1Profile", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("OrigLevel1Id", getOrigLevel1Id());
        builder.append("OrigLevel1Profile", getOrigLevel1Profile());
        return builder.toString();
	}
}
