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

import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordFirstYearCommissions;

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
 *  Copy Object class that represents copybook CIUAOPH1.
 */
public class PolicyHierarchyRecordFirstYearCommissionsCopyObject
    extends CopyObject 
    implements PolicyHierarchyRecordFirstYearCommissions 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyHierarchyRecordFirstYearCommissionsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyHierarchyRecordFirstYearCommissionsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[24];
        try {
            setCategory1Commissions(new Double(0.0));
            setCategory2Commissions(new Double(0.0));
            setCategory3Commissions(new Double(0.0));
            setDumpInCommissions(new Double(0.0));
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
	 * Create a PolicyHierarchyRecordFirstYearCommissionsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyHierarchyRecordFirstYearCommissionsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 24)
            throw new CopyObjectException("Invalid length for PolicyHierarchyRecordFirstYearCommissions copybook, length must be less than 24 but length is " + copybookData.length);
               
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
		return "CIUAOPH1";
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
     * Get the value of category1Commissions.
	 * @return the value of category1Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategory1Commissions
     */
    public Double getCategory1Commissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(0, 6)));
    }
    	
    /**
     * Set the value of category1Commissions.
	 * @param value the new value of category1Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategory1Commissions
     */
    public void setCategory1Commissions(Double value)
        throws CopyObjectException
    {
        validateDouble("category1Commissions", 6, 2, value);
        replaceBytes(0, 6, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of category2Commissions.
	 * @return the value of category2Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategory2Commissions
     */
    public Double getCategory2Commissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(6, 12)));
    }
    	
    /**
     * Set the value of category2Commissions.
	 * @param value the new value of category2Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategory2Commissions
     */
    public void setCategory2Commissions(Double value)
        throws CopyObjectException
    {
        validateDouble("category2Commissions", 6, 2, value);
        replaceBytes(6, 12, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of category3Commissions.
	 * @return the value of category3Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategory3Commissions
     */
    public Double getCategory3Commissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(12, 18)));
    }
    	
    /**
     * Set the value of category3Commissions.
	 * @param value the new value of category3Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategory3Commissions
     */
    public void setCategory3Commissions(Double value)
        throws CopyObjectException
    {
        validateDouble("category3Commissions", 6, 2, value);
        replaceBytes(12, 18, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of dumpInCommissions.
	 * @return the value of dumpInCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDumpInCommissions
     */
    public Double getDumpInCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(18, 24)));
    }
    	
    /**
     * Set the value of dumpInCommissions.
	 * @param value the new value of dumpInCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDumpInCommissions
     */
    public void setDumpInCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("dumpInCommissions", 6, 2, value);
        replaceBytes(18, 24, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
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
        addDetail(prefix, "Category1Commissions", detailList);
        addDetail(prefix, "Category2Commissions", detailList);
        addDetail(prefix, "Category3Commissions", detailList);
        addDetail(prefix, "DumpInCommissions", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("Category1Commissions", getCategory1Commissions());
        builder.append("Category2Commissions", getCategory2Commissions());
        builder.append("Category3Commissions", getCategory3Commissions());
        builder.append("DumpInCommissions", getDumpInCommissions());
        return builder.toString();
	}
}
