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

import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoArea;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums;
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
public class PolicyCommissionSequenceCapLimitsInfoAreaCopyObject
    extends CopyObject 
    implements PolicyCommissionSequenceCapLimitsInfoArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums external group. */
    private PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject policyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject;
    
    /** Object to support PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums external group. */
    private PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject policyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject;

    /**
	 * Default PolicyCommissionSequenceCapLimitsInfoAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyCommissionSequenceCapLimitsInfoAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[52];
        try {
            setSequenceEffectiveDate(null);
            setProducerGroupCode("");
            setSequenceCapAmount(new Double(0.0));
            policyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject = new PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject();
            replaceBytes(16, 28, policyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject.toBytes());
            policyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject = new PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject();
            replaceBytes(28, 40, policyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject.toBytes());
            setSequenceDuration(new Long(0));
            replaceBytes(42, 52, convertToHost(Converter.ALPHANUM, 10, 0, ""));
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
            policyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject.init(userContext);
            replaceBytes(16, 28, policyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject.toBytes());
            policyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject.init(userContext);
            replaceBytes(28, 40, policyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject.toBytes());
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PolicyCommissionSequenceCapLimitsInfoAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyCommissionSequenceCapLimitsInfoAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 52)
            throw new CopyObjectException("Invalid length for PolicyCommissionSequenceCapLimitsInfoArea copybook, length must be less than 52 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        policyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject = new PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject(userContext, getBytes(16, 28));
        policyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject = new PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject(userContext, getBytes(28, 40));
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
        replaceBytes(16, 28, policyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject.toBytes());
        replaceBytes(28, 40, policyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject.toBytes());
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isPolicyCommissionSequenceCapLimitsInfoAreaPopulated()
        throws CopyObjectException
    {
        if (getSequenceEffectiveDate() != null)
            return true;
        if (getProducerGroupCode().trim().length() != 0)
            return true;
        if (getSequenceCapAmount().doubleValue() != 0.0)
            return true;
        if (getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums() != null)
        	return true;
        if (getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums() != null)
        	return true;
        if (getSequenceDuration().longValue() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of sequenceEffectiveDate.
	 * @return the value of sequenceEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSequenceEffectiveDate
     */
    public Date getSequenceEffectiveDate()
    {
        return getDate(0, 8);
    }
    	
    /**
     * Set the value of sequenceEffectiveDate.
	 * @param value the new value of sequenceEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSequenceEffectiveDate
     */
    public void setSequenceEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("sequenceEffectiveDate", 0, 8, value);
    }
    
    /**
     * Get the value of producerGroupCode.
	 * @return the value of producerGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGroupCode
     */
    public String getProducerGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(8, 10)).trim();
    }
    	
    /**
     * Set the value of producerGroupCode.
	 * @param value the new value of producerGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerGroupCode
     */
    public void setProducerGroupCode(String value)
        throws CopyObjectException
    {
        validateString("producerGroupCode", 2, value);
        replaceBytes(8, 10, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of sequenceCapAmount.
	 * @return the value of sequenceCapAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSequenceCapAmount
     */
    public Double getSequenceCapAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(10, 16)));
    }
    	
    /**
     * Set the value of sequenceCapAmount.
	 * @param value the new value of sequenceCapAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSequenceCapAmount
     */
    public void setSequenceCapAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("sequenceCapAmount", 6, 2, value);
        replaceBytes(10, 16, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     *  Get Object to support PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums external group.
	 *  @return the Object to support PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums external group.
	 *  @see #setPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums
     */
    public PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums() {
        return policyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject;
    }
    
    /**
     *  Set Object to support PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums external group.
	 *  @param value The new value for the support object.
	 *  @see #getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums
     */
    public void setPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums(PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums value) {
        policyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject = (PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiumsCopyObject)value;
    }
    
    /**
     *  Get Object to support PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums external group.
	 *  @return the Object to support PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums external group.
	 *  @see #setPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums
     */
    public PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums() {
        return policyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject;
    }
    
    /**
     *  Set Object to support PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums external group.
	 *  @param value The new value for the support object.
	 *  @see #getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums
     */
    public void setPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums(PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums value) {
        policyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject = (PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiumsCopyObject)value;
    }
    
    /**
     * Get the value of sequenceDuration.
	 * @return the value of sequenceDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSequenceDuration
     */
    public Long getSequenceDuration()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(40, 42)));
    }
    	
    /**
     * Set the value of sequenceDuration.
	 * @param value the new value of sequenceDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSequenceDuration
     */
    public void setSequenceDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("sequenceDuration", 2, 0, value);
        replaceBytes(40, 42, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate((CopyObject)getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums(), e);
        validate((CopyObject)getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums(), e);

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
        addDetail(prefix, "SequenceEffectiveDate", detailList);
        addDetail(prefix, "ProducerGroupCode", detailList);
        addDetail(prefix, "SequenceCapAmount", detailList);
        if (getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums() != null)
		    detailList.addAll(((CopyObject)getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums()).toDetailList(prefix + "PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums."));
        if (getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums() != null)
		    detailList.addAll(((CopyObject)getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums()).toDetailList(prefix + "PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums."));
        addDetail(prefix, "SequenceDuration", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("SequenceEffectiveDate", getSequenceEffectiveDate());
        builder.append("ProducerGroupCode", getProducerGroupCode());
        builder.append("SequenceCapAmount", getSequenceCapAmount());
        builder.append("PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums", getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums());
        builder.append("PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums", getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums());
        builder.append("SequenceDuration", getSequenceDuration());
        return builder.toString();
	}
}
