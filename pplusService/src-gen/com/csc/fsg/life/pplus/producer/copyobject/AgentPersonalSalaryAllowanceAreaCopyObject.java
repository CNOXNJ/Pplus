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

import com.csc.fsg.life.pplus.producer.bo.AgentPersonalSalaryAllowanceArea;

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
public class AgentPersonalSalaryAllowanceAreaCopyObject
    extends CopyObject 
    implements AgentPersonalSalaryAllowanceArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentPersonalSalaryAllowanceAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentPersonalSalaryAllowanceAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[34];
        try {
            setAdministrationCode("");
            setFrequencyCode("");
            setBeginDate(null);
            setEndDate(null);
            setSalaryAllowanceAmount(new Double(0.0));
            setNextSalaryDate(null);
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
	 * Create a AgentPersonalSalaryAllowanceAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentPersonalSalaryAllowanceAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 34)
            throw new CopyObjectException("Invalid length for AgentPersonalSalaryAllowanceArea copybook, length must be less than 34 but length is " + copybookData.length);
               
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
     * Get the value of administrationCode.
	 * @return the value of administrationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdministrationCode
     */
    public String getAdministrationCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of administrationCode.
	 * @param value the new value of administrationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdministrationCode
     */
    public void setAdministrationCode(String value)
        throws CopyObjectException
    {
        validateString("administrationCode", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of frequencyCode.
	 * @return the value of frequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCode
     */
    public String getFrequencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(2, 4)).trim();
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
        replaceBytes(2, 4, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of beginDate.
	 * @return the value of beginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBeginDate
     */
    public Date getBeginDate()
    {
        return getDate(4, 12);
    }
    	
    /**
     * Set the value of beginDate.
	 * @param value the new value of beginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBeginDate
     */
    public void setBeginDate(Date value)
        throws CopyObjectException
    {
        setDate("beginDate", 4, 12, value);
    }
    
    /**
     * Get the value of endDate.
	 * @return the value of endDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEndDate
     */
    public Date getEndDate()
    {
        return getDate(12, 20);
    }
    	
    /**
     * Set the value of endDate.
	 * @param value the new value of endDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEndDate
     */
    public void setEndDate(Date value)
        throws CopyObjectException
    {
        setDate("endDate", 12, 20, value);
    }
    
    /**
     * Get the value of salaryAllowanceAmount.
	 * @return the value of salaryAllowanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSalaryAllowanceAmount
     */
    public Double getSalaryAllowanceAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(20, 26)));
    }
    	
    /**
     * Set the value of salaryAllowanceAmount.
	 * @param value the new value of salaryAllowanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSalaryAllowanceAmount
     */
    public void setSalaryAllowanceAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("salaryAllowanceAmount", 6, 2, value);
        replaceBytes(20, 26, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nextSalaryDate.
	 * @return the value of nextSalaryDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextSalaryDate
     */
    public Date getNextSalaryDate()
    {
        return getDate(26, 34);
    }
    	
    /**
     * Set the value of nextSalaryDate.
	 * @param value the new value of nextSalaryDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextSalaryDate
     */
    public void setNextSalaryDate(Date value)
        throws CopyObjectException
    {
        setDate("nextSalaryDate", 26, 34, value);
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
        addDetail(prefix, "AdministrationCode", detailList);
        addDetail(prefix, "FrequencyCode", detailList);
        addDetail(prefix, "BeginDate", detailList);
        addDetail(prefix, "EndDate", detailList);
        addDetail(prefix, "SalaryAllowanceAmount", detailList);
        addDetail(prefix, "NextSalaryDate", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AdministrationCode", getAdministrationCode());
        builder.append("FrequencyCode", getFrequencyCode());
        builder.append("BeginDate", getBeginDate());
        builder.append("EndDate", getEndDate());
        builder.append("SalaryAllowanceAmount", getSalaryAllowanceAmount());
        builder.append("NextSalaryDate", getNextSalaryDate());
        return builder.toString();
	}
}
