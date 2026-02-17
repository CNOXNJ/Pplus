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

import com.csc.fsg.life.pplus.policy.bo.PolicyHistory;
import com.csc.fsg.life.pplus.policy.bo.PolicyHistoryPolhistIndexLine;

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
 *  Copy Object class that represents copybook CXGDOAH1.
 */
public class PolicyHistoryCopyObject
    extends CopyObject 
    implements PolicyHistory 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PolicyHistoryPolhistIndexLine occurs. */
    private List<PolicyHistoryPolhistIndexLine> policyHistoryPolhistIndexLine;

    /**
	 * Default PolicyHistoryCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyHistoryCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[130973];
        try {
            setNumberOfOccurrences(new Long(0));
            setMoreOccursIndicator(false);
            setNextKey(new byte[100]);
            policyHistoryPolhistIndexLine = new FixedSizeArrayList<PolicyHistoryPolhistIndexLine>(999);
            PolicyHistoryPolhistIndexLineCopyObject policyHistoryPolhistIndexLineCopyObject = new PolicyHistoryPolhistIndexLineCopyObject();
            for (int i=0; i<999; i++) {
                int start = 104 + (i * 131);
                int end = start + 131;
                replaceBytes(start, end, policyHistoryPolhistIndexLineCopyObject.toBytes());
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
            //bypass occurs group policyHistoryPolhistIndexLine
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PolicyHistoryCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyHistoryCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 130973)
            throw new CopyObjectException("Invalid length for PolicyHistory copybook, length must be less than 130973 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        policyHistoryPolhistIndexLine = new FixedSizeArrayList<PolicyHistoryPolhistIndexLine>(999);
        for (int i=0; i<999; i++) {
            int start = 104 + (i * 131);
            int end = start + 131;
            PolicyHistoryPolhistIndexLineCopyObject policyHistoryPolhistIndexLineCopyObject = new PolicyHistoryPolhistIndexLineCopyObject(userContext, getBytes(start, end));
            if (policyHistoryPolhistIndexLineCopyObject.isPolicyHistoryPolhistIndexLinePopulated())
                policyHistoryPolhistIndexLine.add(policyHistoryPolhistIndexLineCopyObject);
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
		return "CXGDOAH1";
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
        for (int i=0; i<policyHistoryPolhistIndexLine.size(); i++) {
            int start = 104 + (i * 131);
            int end = start + 131;
            replaceBytes(start, end, ((PolicyHistoryPolhistIndexLineCopyObject)policyHistoryPolhistIndexLine.get(i)).toBytes());
        }
        
        PolicyHistoryPolhistIndexLineCopyObject policyHistoryPolhistIndexLineCopyObject = new PolicyHistoryPolhistIndexLineCopyObject();
        for (int i=policyHistoryPolhistIndexLine.size(); i<999; i++) {
            int start = 104 + (i * 131);
            int end = start + 131;
            replaceBytes(start, end, policyHistoryPolhistIndexLineCopyObject.toBytes());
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
    public boolean getMoreOccursIndicator()
    {
        if (convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3, 4)).equals("Y"))
            return true;
        return false;
    }
    	
    /**
     * Set the value of moreOccursIndicator.
	 * @param value the new value of moreOccursIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMoreOccursIndicator
     */
    public void setMoreOccursIndicator(boolean value)
        throws CopyObjectException
    {
        if (value)
            replaceBytes(3, 4, convertToHost(Converter.ALPHANUM, 1, 0, "Y"));
        else
            replaceBytes(3, 4, convertToHost(Converter.ALPHANUM, 1, 0, "N"));
    }
    
    /**
     * Get the value of nextKey.
	 * @return the value of nextKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextKey
     */
    public byte[] getNextKey()
    {
        return getBytes(4, 104);
    }
    	
    /**
     * Set the value of nextKey.
	 * @param value the new value of nextKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextKey
     */
    public void setNextKey(byte[] value)
        throws CopyObjectException
    {
            replaceBytes(4, 104, value);
    }
    
    /**
     * Get List supporting policyHistoryPolhistIndexLine occurs.
	 * @return the list supporting policyHistoryPolhistIndexLine occurs.
	 */
    public List<PolicyHistoryPolhistIndexLine> getPolicyHistoryPolhistIndexLine() {
        return policyHistoryPolhistIndexLine;
    }
    
    /**
     * Create an new instance of PolicyHistoryPolhistIndexLineCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyHistoryPolhistIndexLine createPolicyHistoryPolhistIndexLine() 
        throws CopyObjectException
    {
        PolicyHistoryPolhistIndexLineCopyObject obj = new PolicyHistoryPolhistIndexLineCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyHistoryPolhistIndexLineCopyObject from List supporting policyHistoryPolhistIndexLine occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyHistoryPolhistIndexLine(PolicyHistoryPolhistIndexLine value) {
        return policyHistoryPolhistIndexLine.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getPolicyHistoryPolhistIndexLine(), e);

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
        addDetail(prefix, "NextKey", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyHistoryPolhistIndexLine", getPolicyHistoryPolhistIndexLine()));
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
        builder.append("NextKey", getNextKey());
        builder.append("PolicyHistoryPolhistIndexLine", getPolicyHistoryPolhistIndexLine());
        return builder.toString();
	}
}
