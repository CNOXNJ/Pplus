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

import com.csc.fsg.life.pplus.producer.bo.AgentTemplateDeferredCommissionArea;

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
 *  Copy Object class that represents copybook CIUAOAP1.
 */
public class AgentTemplateDeferredCommissionAreaCopyObject
    extends CopyObject 
    implements AgentTemplateDeferredCommissionArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentTemplateDeferredCommissionAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentTemplateDeferredCommissionAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[32];
        try {
            setAccountBalance(new Double(0.0));
            setDeferralType("");
            setDeferralDefinition("");
            setDeferralAmtPct(new Double(0.0));
            setFrequencyCode("");
            setLastInterestCalcDate(null);
            setInterestRateCode("");
            setNextDeferralDate(null);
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
	 * Create a AgentTemplateDeferredCommissionAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentTemplateDeferredCommissionAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 32)
            throw new CopyObjectException("Invalid length for AgentTemplateDeferredCommissionArea copybook, length must be less than 32 but length is " + copybookData.length);
               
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
		return "CIUAOAP1";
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
     * Get the value of accountBalance.
	 * @return the value of accountBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountBalance
     */
    public Double getAccountBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(0, 6)));
    }
    	
    /**
     * Set the value of accountBalance.
	 * @param value the new value of accountBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountBalance
     */
    public void setAccountBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("accountBalance", 6, 2, value);
        replaceBytes(0, 6, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of deferralType.
	 * @return the value of deferralType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeferralType
     */
    public String getDeferralType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(6, 7)).trim();
    }
    	
    /**
     * Set the value of deferralType.
	 * @param value the new value of deferralType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeferralType
     */
    public void setDeferralType(String value)
        throws CopyObjectException
    {
        validateString("deferralType", 1, value);
        replaceBytes(6, 7, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of deferralDefinition.
	 * @return the value of deferralDefinition.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeferralDefinition
     */
    public String getDeferralDefinition()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(7, 8)).trim();
    }
    	
    /**
     * Set the value of deferralDefinition.
	 * @param value the new value of deferralDefinition.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeferralDefinition
     */
    public void setDeferralDefinition(String value)
        throws CopyObjectException
    {
        validateString("deferralDefinition", 1, value);
        replaceBytes(7, 8, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of deferralAmtPct.
	 * @return the value of deferralAmtPct.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeferralAmtPct
     */
    public Double getDeferralAmtPct()
    {
        return new Double(convertFromHost(Converter.SPACKED, 4, 2, getBytes(8, 12)));
    }
    	
    /**
     * Set the value of deferralAmtPct.
	 * @param value the new value of deferralAmtPct.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeferralAmtPct
     */
    public void setDeferralAmtPct(Double value)
        throws CopyObjectException
    {
        validateDouble("deferralAmtPct", 4, 2, value);
        replaceBytes(8, 12, convertToHost(Converter.SPACKED, 4, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of frequencyCode.
	 * @return the value of frequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCode
     */
    public String getFrequencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(12, 14)).trim();
    }
    	
    /**
     * Set the value of frequencyCode.
	 * @param value the new value of frequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyCode
     */
    public void setFrequencyCode(String value)
        throws CopyObjectException
    {
        validateString("frequencyCode", 2, value);
        replaceBytes(12, 14, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of lastInterestCalcDate.
	 * @return the value of lastInterestCalcDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastInterestCalcDate
     */
    public Date getLastInterestCalcDate()
    {
        return getDate(14, 22);
    }
    	
    /**
     * Set the value of lastInterestCalcDate.
	 * @param value the new value of lastInterestCalcDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastInterestCalcDate
     */
    public void setLastInterestCalcDate(Date value)
        throws CopyObjectException
    {
        setDate("lastInterestCalcDate", 14, 22, value);
    }
    
    /**
     * Get the value of interestRateCode.
	 * @return the value of interestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInterestRateCode
     */
    public String getInterestRateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(22, 24)).trim();
    }
    	
    /**
     * Set the value of interestRateCode.
	 * @param value the new value of interestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInterestRateCode
     */
    public void setInterestRateCode(String value)
        throws CopyObjectException
    {
        validateString("interestRateCode", 2, value);
        replaceBytes(22, 24, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of nextDeferralDate.
	 * @return the value of nextDeferralDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextDeferralDate
     */
    public Date getNextDeferralDate()
    {
        return getDate(24, 32);
    }
    	
    /**
     * Set the value of nextDeferralDate.
	 * @param value the new value of nextDeferralDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextDeferralDate
     */
    public void setNextDeferralDate(Date value)
        throws CopyObjectException
    {
        setDate("nextDeferralDate", 24, 32, value);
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
        addDetail(prefix, "AccountBalance", detailList);
        addDetail(prefix, "DeferralType", detailList);
        addDetail(prefix, "DeferralDefinition", detailList);
        addDetail(prefix, "DeferralAmtPct", detailList);
        addDetail(prefix, "FrequencyCode", detailList);
        addDetail(prefix, "LastInterestCalcDate", detailList);
        addDetail(prefix, "InterestRateCode", detailList);
        addDetail(prefix, "NextDeferralDate", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AccountBalance", getAccountBalance());
        builder.append("DeferralType", getDeferralType());
        builder.append("DeferralDefinition", getDeferralDefinition());
        builder.append("DeferralAmtPct", getDeferralAmtPct());
        builder.append("FrequencyCode", getFrequencyCode());
        builder.append("LastInterestCalcDate", getLastInterestCalcDate());
        builder.append("InterestRateCode", getInterestRateCode());
        builder.append("NextDeferralDate", getNextDeferralDate());
        return builder.toString();
	}
}
