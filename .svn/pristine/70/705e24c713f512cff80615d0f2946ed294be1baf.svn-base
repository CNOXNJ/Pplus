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

import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseSegment;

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
 *  Copy Object class that represents copybook CIUAOLI1.
 */
public class ProducerLicenseSegmentCopyObject
    extends CopyObject 
    implements ProducerLicenseSegment 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerLicenseSegmentCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerLicenseSegmentCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[168];
        setRecordType("");
        setMstrCompanyCode("");
        setMstrAgentId("");
        setStateCode("");
        setLicenseType("");
        setLicenseNumber("");
        setCorporateAgentId("");
        setCountryCode("");
        setResidentInd("");
        setLicExpirationDate(null);
        setLastChangeOperator("");
        setLastChangeDate(null);
        setUserArea("");
        setTimeStamp("");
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
        setStateCode(getDefaultString("stateCode", ProducerLicenseSegment.class));
        setLicenseType(getDefaultString("licenseType", ProducerLicenseSegment.class));
        setCountryCode(getDefaultString("countryCode", ProducerLicenseSegment.class));

        initialized = true;
    }

    /**
	 * Create a ProducerLicenseSegmentCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerLicenseSegmentCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 168)
            throw new CopyObjectException("Invalid length for ProducerLicenseSegment copybook, length must be less than 168 but length is " + copybookData.length);
               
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
		return "CIUAOLI1";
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
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public String getRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(0, 8)).trim();
    }
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordType
     */
    public void setRecordType(String value)
        throws CopyObjectException
    {
        validateString("recordType", 8, value);
        replaceBytes(0, 8, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of mstrCompanyCode.
	 * @return the value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrCompanyCode
     */
    public String getMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(8, 11)).trim();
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
        replaceBytes(8, 11, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of mstrAgentId.
	 * @return the value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(11, 21)).trim();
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
        replaceBytes(11, 21, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(21, 24)).trim();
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
        replaceBytes(21, 24, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of licenseType.
	 * @return the value of licenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseType
     */
    public String getLicenseType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(24, 25)).trim();
    }
    	
    /**
     * Set the value of licenseType.
	 * @param value the new value of licenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseType
     */
    public void setLicenseType(String value)
        throws CopyObjectException
    {
        validateString("licenseType", 1, value);
        replaceBytes(24, 25, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licenseNumber.
	 * @return the value of licenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseNumber
     */
    public String getLicenseNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(25, 45)).trim();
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
        replaceBytes(25, 45, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of corporateAgentId.
	 * @return the value of corporateAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorporateAgentId
     */
    public String getCorporateAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(45, 55)).trim();
    }
    	
    /**
     * Set the value of corporateAgentId.
	 * @param value the new value of corporateAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorporateAgentId
     */
    public void setCorporateAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("corporateAgentId", 10, value);
        replaceBytes(45, 55, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(55, 57)).trim();
    }
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value)
        throws CopyObjectException
    {
        validateString("countryCode", 2, value);
        replaceBytes(55, 57, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of residentInd.
	 * @return the value of residentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResidentInd
     */
    public String getResidentInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(57, 58)).trim();
    }
    	
    /**
     * Set the value of residentInd.
	 * @param value the new value of residentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getResidentInd
     */
    public void setResidentInd(String value)
        throws CopyObjectException
    {
        validateString("residentInd", 1, value);
        replaceBytes(57, 58, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licExpirationDate.
	 * @return the value of licExpirationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicExpirationDate
     */
    public Date getLicExpirationDate()
    {
        return getDate(58, 66);
    }
    	
    /**
     * Set the value of licExpirationDate.
	 * @param value the new value of licExpirationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicExpirationDate
     */
    public void setLicExpirationDate(Date value)
        throws CopyObjectException
    {
        setDate("licExpirationDate", 58, 66, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(66, 74)).trim();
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
        replaceBytes(66, 74, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(74, 82);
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
        setDate("lastChangeDate", 74, 82, value);
    }
    
    /**
     * Get the value of userArea.
	 * @return the value of userArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea
     */
    public String getUserArea()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(82, 142)).trim();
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
        replaceBytes(82, 142, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(142, 168)).trim();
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
        replaceBytes(142, 168, convertToHost(Converter.ALPHANUM, 26, 0, value));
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
		validateField("licenseType", getLicenseType(), e);
		validateField("countryCode", getCountryCode(), e);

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
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "MstrCompanyCode", detailList);
        addDetail(prefix, "MstrAgentId", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "LicenseType", detailList);
        addDetail(prefix, "LicenseNumber", detailList);
        addDetail(prefix, "CorporateAgentId", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "ResidentInd", detailList);
        addDetail(prefix, "LicExpirationDate", detailList);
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
        builder.append("RecordType", getRecordType());
        builder.append("MstrCompanyCode", getMstrCompanyCode());
        builder.append("MstrAgentId", getMstrAgentId());
        builder.append("StateCode", getStateCode());
        builder.append("LicenseType", getLicenseType());
        builder.append("LicenseNumber", getLicenseNumber());
        builder.append("CorporateAgentId", getCorporateAgentId());
        builder.append("CountryCode", getCountryCode());
        builder.append("ResidentInd", getResidentInd());
        builder.append("LicExpirationDate", getLicExpirationDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("UserArea", getUserArea());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
