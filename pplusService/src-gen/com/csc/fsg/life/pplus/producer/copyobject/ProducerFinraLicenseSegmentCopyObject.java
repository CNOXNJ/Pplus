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

import com.csc.fsg.life.pplus.producer.bo.ProducerFinraLicenseSegment;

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
 *  Copy Object class that represents copybook CXGUOFIN.
 */
public class ProducerFinraLicenseSegmentCopyObject
    extends CopyObject 
    implements ProducerFinraLicenseSegment 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerFinraLicenseSegmentCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerFinraLicenseSegmentCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[184];
        try {
            setOldMstrCompanyCode("");
            setOldMstrAgentId("");
            setOldStateCode("");
            setOldFinraSeriesCode(new Long(0));
            setOldFinraTermDate(null);
            setMstrCompanyCode("");
            setMstrAgentId("");
            setStateCode("");
            setFinraSeriesCode(new Long(0));
            setFinraTermDate(null);
            setLicenseNumber("");
            setFinraEffDate(null);
            setFinraTermReasonCode("");
            setLastChangeOperator("");
            setLastChangeDate(null);
            setUserArea("");
            setTimeStamp("");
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
            setStateCode(getDefaultString("stateCode", ProducerFinraLicenseSegment.class));
            setFinraSeriesCode(getDefaultLong("finraSeriesCode", ProducerFinraLicenseSegment.class));
            setFinraTermReasonCode(getDefaultString("finraTermReasonCode", ProducerFinraLicenseSegment.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ProducerFinraLicenseSegmentCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerFinraLicenseSegmentCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 184)
            throw new CopyObjectException("Invalid length for ProducerFinraLicenseSegment copybook, length must be less than 184 but length is " + copybookData.length);
               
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
		return "CXGUOFIN";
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
     * Get the value of oldMstrCompanyCode.
	 * @return the value of oldMstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldMstrCompanyCode
     */
    public String getOldMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of oldMstrCompanyCode.
	 * @param value the new value of oldMstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldMstrCompanyCode
     */
    public void setOldMstrCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("oldMstrCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldMstrAgentId.
	 * @return the value of oldMstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldMstrAgentId
     */
    public String getOldMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of oldMstrAgentId.
	 * @param value the new value of oldMstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldMstrAgentId
     */
    public void setOldMstrAgentId(String value)
        throws CopyObjectException
    {
        validateString("oldMstrAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldStateCode.
	 * @return the value of oldStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldStateCode
     */
    public String getOldStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of oldStateCode.
	 * @param value the new value of oldStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldStateCode
     */
    public void setOldStateCode(String value)
        throws CopyObjectException
    {
        validateString("oldStateCode", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldFinraSeriesCode.
	 * @return the value of oldFinraSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldFinraSeriesCode
     */
    public Long getOldFinraSeriesCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(16, 18)));
    }
    	
    /**
     * Set the value of oldFinraSeriesCode.
	 * @param value the new value of oldFinraSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldFinraSeriesCode
     */
    public void setOldFinraSeriesCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("oldFinraSeriesCode", 2, 0, value);
        replaceBytes(16, 18, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of oldFinraTermDate.
	 * @return the value of oldFinraTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldFinraTermDate
     */
    public Date getOldFinraTermDate()
    {
        return getDate(18, 26);
    }
    	
    /**
     * Set the value of oldFinraTermDate.
	 * @param value the new value of oldFinraTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldFinraTermDate
     */
    public void setOldFinraTermDate(Date value)
        throws CopyObjectException
    {
        setDate("oldFinraTermDate", 18, 26, value);
    }
    
    /**
     * Get the value of mstrCompanyCode.
	 * @return the value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrCompanyCode
     */
    public String getMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(26, 29)).trim();
    }
    	
    /**
     * Set the value of mstrCompanyCode.
	 * @param value the new value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrCompanyCode
     */
    public void setMstrCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("mstrCompanyCode", 3, value);
        replaceBytes(26, 29, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of mstrAgentId.
	 * @return the value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(29, 39)).trim();
    }
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("mstrAgentId", 10, value);
        replaceBytes(29, 39, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(39, 42)).trim();
    }
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCode
     */
    public void setStateCode(String value)
        throws CopyObjectException
    {
        validateString("stateCode", 3, value);
        replaceBytes(39, 42, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of finraSeriesCode.
	 * @return the value of finraSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFinraSeriesCode
     */
    public Long getFinraSeriesCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(42, 44)));
    }
    	
    /**
     * Set the value of finraSeriesCode.
	 * @param value the new value of finraSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFinraSeriesCode
     */
    public void setFinraSeriesCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("finraSeriesCode", 2, 0, value);
        replaceBytes(42, 44, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of finraTermDate.
	 * @return the value of finraTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFinraTermDate
     */
    public Date getFinraTermDate()
    {
        return getDate(44, 52);
    }
    	
    /**
     * Set the value of finraTermDate.
	 * @param value the new value of finraTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFinraTermDate
     */
    public void setFinraTermDate(Date value)
        throws CopyObjectException
    {
        setDate("finraTermDate", 44, 52, value);
    }
    
    /**
     * Get the value of licenseNumber.
	 * @return the value of licenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseNumber
     */
    public String getLicenseNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(52, 72)).trim();
    }
    	
    /**
     * Set the value of licenseNumber.
	 * @param value the new value of licenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseNumber
     */
    public void setLicenseNumber(String value)
        throws CopyObjectException
    {
        validateString("licenseNumber", 20, value);
        replaceBytes(52, 72, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of finraEffDate.
	 * @return the value of finraEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFinraEffDate
     */
    public Date getFinraEffDate()
    {
        return getDate(72, 80);
    }
    	
    /**
     * Set the value of finraEffDate.
	 * @param value the new value of finraEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFinraEffDate
     */
    public void setFinraEffDate(Date value)
        throws CopyObjectException
    {
        setDate("finraEffDate", 72, 80, value);
    }
    
    /**
     * Get the value of finraTermReasonCode.
	 * @return the value of finraTermReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFinraTermReasonCode
     */
    public String getFinraTermReasonCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(80, 82)).trim();
    }
    	
    /**
     * Set the value of finraTermReasonCode.
	 * @param value the new value of finraTermReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFinraTermReasonCode
     */
    public void setFinraTermReasonCode(String value)
        throws CopyObjectException
    {
        validateString("finraTermReasonCode", 2, value);
        replaceBytes(80, 82, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(82, 90)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(82, 90, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(90, 98);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 90, 98, value);
    }
    
    /**
     * Get the value of userArea.
	 * @return the value of userArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea
     */
    public String getUserArea()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(98, 158)).trim();
    }
    	
    /**
     * Set the value of userArea.
	 * @param value the new value of userArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea
     */
    public void setUserArea(String value)
        throws CopyObjectException
    {
        validateString("userArea", 60, value);
        replaceBytes(98, 158, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(158, 184)).trim();
    }
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("timeStamp", 26, value);
        replaceBytes(158, 184, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("stateCode", getStateCode(), e);
		validateField("finraSeriesCode", getFinraSeriesCode(), e);
		validateField("finraTermReasonCode", getFinraTermReasonCode(), e);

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
        addDetail(prefix, "OldMstrCompanyCode", detailList);
        addDetail(prefix, "OldMstrAgentId", detailList);
        addDetail(prefix, "OldStateCode", detailList);
        addDetail(prefix, "OldFinraSeriesCode", detailList);
        addDetail(prefix, "OldFinraTermDate", detailList);
        addDetail(prefix, "MstrCompanyCode", detailList);
        addDetail(prefix, "MstrAgentId", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "FinraSeriesCode", detailList);
        addDetail(prefix, "FinraTermDate", detailList);
        addDetail(prefix, "LicenseNumber", detailList);
        addDetail(prefix, "FinraEffDate", detailList);
        addDetail(prefix, "FinraTermReasonCode", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "UserArea", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("OldMstrCompanyCode", getOldMstrCompanyCode());
        builder.append("OldMstrAgentId", getOldMstrAgentId());
        builder.append("OldStateCode", getOldStateCode());
        builder.append("OldFinraSeriesCode", getOldFinraSeriesCode());
        builder.append("OldFinraTermDate", getOldFinraTermDate());
        builder.append("MstrCompanyCode", getMstrCompanyCode());
        builder.append("MstrAgentId", getMstrAgentId());
        builder.append("StateCode", getStateCode());
        builder.append("FinraSeriesCode", getFinraSeriesCode());
        builder.append("FinraTermDate", getFinraTermDate());
        builder.append("LicenseNumber", getLicenseNumber());
        builder.append("FinraEffDate", getFinraEffDate());
        builder.append("FinraTermReasonCode", getFinraTermReasonCode());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("UserArea", getUserArea());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
