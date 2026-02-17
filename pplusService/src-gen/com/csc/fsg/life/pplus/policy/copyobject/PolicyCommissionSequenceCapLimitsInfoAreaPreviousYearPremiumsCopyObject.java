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

import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums;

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
public class PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject
    extends CopyObject 
    implements PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[12];
        try {
            setFirstYearPremiumsPaid(new Double(0.0));
            setRenewalPremiumsPaid(new Double(0.0));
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
	 * Create a PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 12)
            throw new CopyObjectException("Invalid length for PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums copybook, length must be less than 12 but length is " + copybookData.length);
               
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
     * Get the value of firstYearPremiumsPaid.
	 * @return the value of firstYearPremiumsPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstYearPremiumsPaid
     */
    public Double getFirstYearPremiumsPaid()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(0, 6)));
    }
    	
    /**
     * Set the value of firstYearPremiumsPaid.
	 * @param value the new value of firstYearPremiumsPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstYearPremiumsPaid
     */
    public void setFirstYearPremiumsPaid(Double value)
        throws CopyObjectException
    {
        validateDouble("firstYearPremiumsPaid", 6, 2, value);
        replaceBytes(0, 6, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of renewalPremiumsPaid.
	 * @return the value of renewalPremiumsPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRenewalPremiumsPaid
     */
    public Double getRenewalPremiumsPaid()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(6, 12)));
    }
    	
    /**
     * Set the value of renewalPremiumsPaid.
	 * @param value the new value of renewalPremiumsPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRenewalPremiumsPaid
     */
    public void setRenewalPremiumsPaid(Double value)
        throws CopyObjectException
    {
        validateDouble("renewalPremiumsPaid", 6, 2, value);
        replaceBytes(6, 12, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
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
        addDetail(prefix, "FirstYearPremiumsPaid", detailList);
        addDetail(prefix, "RenewalPremiumsPaid", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("FirstYearPremiumsPaid", getFirstYearPremiumsPaid());
        builder.append("RenewalPremiumsPaid", getRenewalPremiumsPaid());
        return builder.toString();
	}
}
