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

import com.csc.fsg.life.pplus.producer.bo.AgentPersonalMiscellaneousDeductions;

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
 *  Copy Object class that represents copybook CXGUOAP1.
 */
public class AgentPersonalMiscellaneousDeductionsCopyObject
    extends CopyObject 
    implements AgentPersonalMiscellaneousDeductions 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentPersonalMiscellaneousDeductionsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentPersonalMiscellaneousDeductionsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[54];
        try {
            setDeductionType("");
            setDeductionDescription("");
            setFrequencyCode("");
            setDeductionAmount(new Double(0.0));
            setBeginDeductionDate(null);
            setEndDeductionDate(null);
            setNextDeductionDate(null);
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
            setDeductionType(getDefaultString("deductionType", AgentPersonalMiscellaneousDeductions.class));
            setFrequencyCode(getDefaultString("frequencyCode", AgentPersonalMiscellaneousDeductions.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentPersonalMiscellaneousDeductionsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentPersonalMiscellaneousDeductionsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 54)
            throw new CopyObjectException("Invalid length for AgentPersonalMiscellaneousDeductions copybook, length must be less than 54 but length is " + copybookData.length);
               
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
		return "CXGUOAP1";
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
    public boolean isAgentPersonalMiscellaneousDeductionsPopulated()
        throws CopyObjectException
    {
        if (getDeductionType().trim().length() != 0)
            return true;
        if (getDeductionDescription().trim().length() != 0)
            return true;
        if (getFrequencyCode().trim().length() != 0)
            return true;
        if (getDeductionAmount().doubleValue() != 0.0)
            return true;
        if (getBeginDeductionDate() != null)
            return true;
        if (getEndDeductionDate() != null)
            return true;
        if (getNextDeductionDate() != null)
            return true;
        return false;
    }
    
    /**
     * Get the value of deductionType.
	 * @return the value of deductionType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeductionType
     */
    public String getDeductionType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of deductionType.
	 * @param value the new value of deductionType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeductionType
     */
    public void setDeductionType(String value)
        throws CopyObjectException
    {
        validateString("deductionType", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of deductionDescription.
	 * @return the value of deductionDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeductionDescription
     */
    public String getDeductionDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(2, 22)).trim();
    }
    	
    /**
     * Set the value of deductionDescription.
	 * @param value the new value of deductionDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeductionDescription
     */
    public void setDeductionDescription(String value)
        throws CopyObjectException
    {
        validateString("deductionDescription", 20, value);
        replaceBytes(2, 22, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of frequencyCode.
	 * @return the value of frequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCode
     */
    public String getFrequencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(22, 24)).trim();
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
        replaceBytes(22, 24, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of deductionAmount.
	 * @return the value of deductionAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeductionAmount
     */
    public Double getDeductionAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(24, 30)));
    }
    	
    /**
     * Set the value of deductionAmount.
	 * @param value the new value of deductionAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeductionAmount
     */
    public void setDeductionAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("deductionAmount", 6, 2, value);
        replaceBytes(24, 30, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of beginDeductionDate.
	 * @return the value of beginDeductionDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBeginDeductionDate
     */
    public Date getBeginDeductionDate()
    {
        return getDate(30, 38);
    }
    	
    /**
     * Set the value of beginDeductionDate.
	 * @param value the new value of beginDeductionDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBeginDeductionDate
     */
    public void setBeginDeductionDate(Date value)
        throws CopyObjectException
    {
        setDate("beginDeductionDate", 30, 38, value);
    }
    
    /**
     * Get the value of endDeductionDate.
	 * @return the value of endDeductionDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEndDeductionDate
     */
    public Date getEndDeductionDate()
    {
        return getDate(38, 46);
    }
    	
    /**
     * Set the value of endDeductionDate.
	 * @param value the new value of endDeductionDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEndDeductionDate
     */
    public void setEndDeductionDate(Date value)
        throws CopyObjectException
    {
        setDate("endDeductionDate", 38, 46, value);
    }
    
    /**
     * Get the value of nextDeductionDate.
	 * @return the value of nextDeductionDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextDeductionDate
     */
    public Date getNextDeductionDate()
    {
        return getDate(46, 54);
    }
    	
    /**
     * Set the value of nextDeductionDate.
	 * @param value the new value of nextDeductionDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextDeductionDate
     */
    public void setNextDeductionDate(Date value)
        throws CopyObjectException
    {
        setDate("nextDeductionDate", 46, 54, value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("deductionType", getDeductionType(), e);
		validateField("frequencyCode", getFrequencyCode(), e);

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
        addDetail(prefix, "DeductionType", detailList);
        addDetail(prefix, "DeductionDescription", detailList);
        addDetail(prefix, "FrequencyCode", detailList);
        addDetail(prefix, "DeductionAmount", detailList);
        addDetail(prefix, "BeginDeductionDate", detailList);
        addDetail(prefix, "EndDeductionDate", detailList);
        addDetail(prefix, "NextDeductionDate", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("DeductionType", getDeductionType());
        builder.append("DeductionDescription", getDeductionDescription());
        builder.append("FrequencyCode", getFrequencyCode());
        builder.append("DeductionAmount", getDeductionAmount());
        builder.append("BeginDeductionDate", getBeginDeductionDate());
        builder.append("EndDeductionDate", getEndDeductionDate());
        builder.append("NextDeductionDate", getNextDeductionDate());
        return builder.toString();
	}
}
