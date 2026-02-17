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

import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionFirstYearPremiums;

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
public class PolicyCommissionFirstYearPremiumsCopyObject
    extends CopyObject 
    implements PolicyCommissionFirstYearPremiums 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyCommissionFirstYearPremiumsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyCommissionFirstYearPremiumsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[48];
        try {
            setRegularPremiums(new Double(0.0));
            setDumpInPremiums(new Double(0.0));
            setCategory1Premiums(new Double(0.0));
            setCategory2Premiums(new Double(0.0));
            setCategory3Premiums(new Double(0.0));
            setSurrenderedRegularPremiums(new Double(0.0));
            setSurrenderedDumpInPremiums(new Double(0.0));
            setNonCommissionablePremiums(new Double(0.0));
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
	 * Create a PolicyCommissionFirstYearPremiumsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyCommissionFirstYearPremiumsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 48)
            throw new CopyObjectException("Invalid length for PolicyCommissionFirstYearPremiums copybook, length must be less than 48 but length is " + copybookData.length);
               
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
     * Get the value of regularPremiums.
	 * @return the value of regularPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegularPremiums
     */
    public Double getRegularPremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(0, 6)));
    }
    	
    /**
     * Set the value of regularPremiums.
	 * @param value the new value of regularPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegularPremiums
     */
    public void setRegularPremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("regularPremiums", 6, 2, value);
        replaceBytes(0, 6, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of dumpInPremiums.
	 * @return the value of dumpInPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDumpInPremiums
     */
    public Double getDumpInPremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(6, 12)));
    }
    	
    /**
     * Set the value of dumpInPremiums.
	 * @param value the new value of dumpInPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDumpInPremiums
     */
    public void setDumpInPremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("dumpInPremiums", 6, 2, value);
        replaceBytes(6, 12, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of category1Premiums.
	 * @return the value of category1Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategory1Premiums
     */
    public Double getCategory1Premiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(12, 18)));
    }
    	
    /**
     * Set the value of category1Premiums.
	 * @param value the new value of category1Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategory1Premiums
     */
    public void setCategory1Premiums(Double value)
        throws CopyObjectException
    {
        validateDouble("category1Premiums", 6, 2, value);
        replaceBytes(12, 18, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of category2Premiums.
	 * @return the value of category2Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategory2Premiums
     */
    public Double getCategory2Premiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(18, 24)));
    }
    	
    /**
     * Set the value of category2Premiums.
	 * @param value the new value of category2Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategory2Premiums
     */
    public void setCategory2Premiums(Double value)
        throws CopyObjectException
    {
        validateDouble("category2Premiums", 6, 2, value);
        replaceBytes(18, 24, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of category3Premiums.
	 * @return the value of category3Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategory3Premiums
     */
    public Double getCategory3Premiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(24, 30)));
    }
    	
    /**
     * Set the value of category3Premiums.
	 * @param value the new value of category3Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategory3Premiums
     */
    public void setCategory3Premiums(Double value)
        throws CopyObjectException
    {
        validateDouble("category3Premiums", 6, 2, value);
        replaceBytes(24, 30, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of surrenderedRegularPremiums.
	 * @return the value of surrenderedRegularPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSurrenderedRegularPremiums
     */
    public Double getSurrenderedRegularPremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(30, 36)));
    }
    	
    /**
     * Set the value of surrenderedRegularPremiums.
	 * @param value the new value of surrenderedRegularPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSurrenderedRegularPremiums
     */
    public void setSurrenderedRegularPremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("surrenderedRegularPremiums", 6, 2, value);
        replaceBytes(30, 36, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of surrenderedDumpInPremiums.
	 * @return the value of surrenderedDumpInPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSurrenderedDumpInPremiums
     */
    public Double getSurrenderedDumpInPremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(36, 42)));
    }
    	
    /**
     * Set the value of surrenderedDumpInPremiums.
	 * @param value the new value of surrenderedDumpInPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSurrenderedDumpInPremiums
     */
    public void setSurrenderedDumpInPremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("surrenderedDumpInPremiums", 6, 2, value);
        replaceBytes(36, 42, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nonCommissionablePremiums.
	 * @return the value of nonCommissionablePremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonCommissionablePremiums
     */
    public Double getNonCommissionablePremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(42, 48)));
    }
    	
    /**
     * Set the value of nonCommissionablePremiums.
	 * @param value the new value of nonCommissionablePremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNonCommissionablePremiums
     */
    public void setNonCommissionablePremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("nonCommissionablePremiums", 6, 2, value);
        replaceBytes(42, 48, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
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
        addDetail(prefix, "RegularPremiums", detailList);
        addDetail(prefix, "DumpInPremiums", detailList);
        addDetail(prefix, "Category1Premiums", detailList);
        addDetail(prefix, "Category2Premiums", detailList);
        addDetail(prefix, "Category3Premiums", detailList);
        addDetail(prefix, "SurrenderedRegularPremiums", detailList);
        addDetail(prefix, "SurrenderedDumpInPremiums", detailList);
        addDetail(prefix, "NonCommissionablePremiums", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("RegularPremiums", getRegularPremiums());
        builder.append("DumpInPremiums", getDumpInPremiums());
        builder.append("Category1Premiums", getCategory1Premiums());
        builder.append("Category2Premiums", getCategory2Premiums());
        builder.append("Category3Premiums", getCategory3Premiums());
        builder.append("SurrenderedRegularPremiums", getSurrenderedRegularPremiums());
        builder.append("SurrenderedDumpInPremiums", getSurrenderedDumpInPremiums());
        builder.append("NonCommissionablePremiums", getNonCommissionablePremiums());
        return builder.toString();
	}
}
