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

import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries;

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
 *  Copy Object class that represents copybook CXGDOPHX.
 */
public class PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject
    extends CopyObject 
    implements PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[3];
        setCoveragePhase("");
        setValidationIndicator("");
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
	 * Create a PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 3)
            throw new CopyObjectException("Invalid length for PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries copybook, length must be less than 3 but length is " + copybookData.length);
               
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
		return "CXGDOPHX";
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
    public boolean isPolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesPopulated()
        throws CopyObjectException
    {
        if (getCoveragePhase().trim().length() != 0)
            return true;
        if (getValidationIndicator().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of coveragePhase.
	 * @return the value of coveragePhase.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePhase
     */
    public String getCoveragePhase()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of coveragePhase.
	 * @param value the new value of coveragePhase.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoveragePhase
     */
    public void setCoveragePhase(String value)
        throws CopyObjectException
    {
        validateString("coveragePhase", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of validationIndicator.
	 * @return the value of validationIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setValidationIndicator
     */
    public String getValidationIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2, 3)).trim();
    }
    	
    /**
     * Set the value of validationIndicator.
	 * @param value the new value of validationIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getValidationIndicator
     */
    public void setValidationIndicator(String value)
        throws CopyObjectException
    {
        validateString("validationIndicator", 1, value);
        replaceBytes(2, 3, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "CoveragePhase", detailList);
        addDetail(prefix, "ValidationIndicator", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CoveragePhase", getCoveragePhase());
        builder.append("ValidationIndicator", getValidationIndicator());
        return builder.toString();
	}
}
