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

import com.csc.fsg.life.pplus.producer.bo.AddressDetail;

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
 *  Copy Object class that represents copybook CMUAONA1.
 */
public class AddressDetailCopyObject
    extends CopyObject 
    implements AddressDetail 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AddressDetailCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AddressDetailCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[278];
        try {
            setCompanyCode("");
            setAddressId("");
            setRecordType(new Long(0));
            setAddressType(new Long(0));
            setAddressLine1("");
            setAddressLine2("");
            setAddressLine3("");
            setAddressLine4("");
            setAddressLine5("");
            setZipPostalCode("");
            setCountryCode("");
            setPhysicalRefer("");
            setEffectiveDate(null);
            setLastChgOperator("");
            setLastChgDate(null);
            setReferCompCode("");
            setReferAddressId("");
            setReferRecordType(new Long(0));
            setReferAddressType(new Long(0));
            setTimeStamp("");
            setDoNotMail("");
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
            setCountryCode(getDefaultString("countryCode", AddressDetail.class));
            setPhysicalRefer(getDefaultString("physicalRefer", AddressDetail.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AddressDetailCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AddressDetailCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 278)
            throw new CopyObjectException("Invalid length for AddressDetail copybook, length must be less than 278 but length is " + copybookData.length);
               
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
		return "CMUAONA1";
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
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of addressId.
	 * @return the value of addressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressId
     */
    public String getAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of addressId.
	 * @param value the new value of addressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressId
     */
    public void setAddressId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("addressId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of addrSpace.
	 * @return the value of addrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddrSpace
     */
    public String getAddrSpace()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(3, 7)).trim();
    }
    	
    /**
     * Set the value of addrSpace.
	 * @param value the new value of addrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddrSpace
     */
    public void setAddrSpace(String value)
        throws CopyObjectException
    {
        validateString("addrSpace", 4, value);
        replaceBytes(3, 7, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of testAddrAgency.
	 * @return the value of testAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTestAddrAgency
     */
    public String getTestAddrAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(7, 13)).trim();
    }
    	
    /**
     * Set the value of testAddrAgency.
	 * @param value the new value of testAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTestAddrAgency
     */
    public void setTestAddrAgency(String value)
        throws CopyObjectException
    {
        validateString("testAddrAgency", 6, value);
        replaceBytes(7, 13, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public Long getRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(13, 15)));
    }
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordType
     */
    public void setRecordType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("recordType", 2, 0, value);
        replaceBytes(13, 15, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressType.
	 * @return the value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressType
     */
    public Long getAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(15, 17)));
    }
    	
    /**
     * Set the value of addressType.
	 * @param value the new value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressType
     */
    public void setAddressType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("addressType", 2, 0, value);
        replaceBytes(15, 17, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressTypeR.
	 * @return the value of addressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressTypeR
     */
    public String getAddressTypeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(15, 17)).trim();
    }
    	
    /**
     * Set the value of addressTypeR.
	 * @param value the new value of addressTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressTypeR
     */
    public void setAddressTypeR(String value)
        throws CopyObjectException
    {
        validateString("addressTypeR", 2, value);
        replaceBytes(15, 17, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of addressLine1.
	 * @return the value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1
     */
    public String getAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(17, 52)).trim();
    }
    	
    /**
     * Set the value of addressLine1.
	 * @param value the new value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine1
     */
    public void setAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("addressLine1", 35, value);
        replaceBytes(17, 52, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine2.
	 * @return the value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2
     */
    public String getAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(52, 87)).trim();
    }
    	
    /**
     * Set the value of addressLine2.
	 * @param value the new value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine2
     */
    public void setAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("addressLine2", 35, value);
        replaceBytes(52, 87, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine3.
	 * @return the value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3
     */
    public String getAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(87, 122)).trim();
    }
    	
    /**
     * Set the value of addressLine3.
	 * @param value the new value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine3
     */
    public void setAddressLine3(String value)
        throws CopyObjectException
    {
        validateString("addressLine3", 35, value);
        replaceBytes(87, 122, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine4.
	 * @return the value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4
     */
    public String getAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(122, 157)).trim();
    }
    	
    /**
     * Set the value of addressLine4.
	 * @param value the new value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine4
     */
    public void setAddressLine4(String value)
        throws CopyObjectException
    {
        validateString("addressLine4", 35, value);
        replaceBytes(122, 157, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine5.
	 * @return the value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine5
     */
    public String getAddressLine5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(157, 192)).trim();
    }
    	
    /**
     * Set the value of addressLine5.
	 * @param value the new value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine5
     */
    public void setAddressLine5(String value)
        throws CopyObjectException
    {
        validateString("addressLine5", 35, value);
        replaceBytes(157, 192, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of cityCode.
	 * @return the value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCode
     */
    public String getCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(157, 187)).trim();
    }
    	
    /**
     * Set the value of cityCode.
	 * @param value the new value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCityCode
     */
    public void setCityCode(String value)
        throws CopyObjectException
    {
        validateString("cityCode", 30, value);
        replaceBytes(157, 187, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(187, 190)).trim();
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
        replaceBytes(187, 190, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of zipPostalCode.
	 * @return the value of zipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPostalCode
     */
    public String getZipPostalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(192, 207)).trim();
    }
    	
    /**
     * Set the value of zipPostalCode.
	 * @param value the new value of zipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPostalCode
     */
    public void setZipPostalCode(String value)
        throws CopyObjectException
    {
        validateString("zipPostalCode", 15, value);
        replaceBytes(192, 207, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of zipCodeSegment1.
	 * @return the value of zipCodeSegment1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipCodeSegment1
     */
    public String getZipCodeSegment1()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(192, 194)).trim();
    }
    	
    /**
     * Set the value of zipCodeSegment1.
	 * @param value the new value of zipCodeSegment1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipCodeSegment1
     */
    public void setZipCodeSegment1(String value)
        throws CopyObjectException
    {
        validateString("zipCodeSegment1", 2, value);
        replaceBytes(192, 194, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of zipCodeSegment2.
	 * @return the value of zipCodeSegment2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipCodeSegment2
     */
    public String getZipCodeSegment2()
    {
        return convertFromHost(Converter.ALPHANUM, 7, 0, getBytes(194, 201)).trim();
    }
    	
    /**
     * Set the value of zipCodeSegment2.
	 * @param value the new value of zipCodeSegment2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipCodeSegment2
     */
    public void setZipCodeSegment2(String value)
        throws CopyObjectException
    {
        validateString("zipCodeSegment2", 7, value);
        replaceBytes(194, 201, convertToHost(Converter.ALPHANUM, 7, 0, value));
    }
    
    /**
     * Get the value of zipCodeSegment3.
	 * @return the value of zipCodeSegment3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipCodeSegment3
     */
    public String getZipCodeSegment3()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(201, 207)).trim();
    }
    	
    /**
     * Set the value of zipCodeSegment3.
	 * @param value the new value of zipCodeSegment3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipCodeSegment3
     */
    public void setZipCodeSegment3(String value)
        throws CopyObjectException
    {
        validateString("zipCodeSegment3", 6, value);
        replaceBytes(201, 207, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(207, 209)).trim();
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
        replaceBytes(207, 209, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of physicalRefer.
	 * @return the value of physicalRefer.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPhysicalRefer
     */
    public String getPhysicalRefer()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(209, 210)).trim();
    }
    	
    /**
     * Set the value of physicalRefer.
	 * @param value the new value of physicalRefer.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPhysicalRefer
     */
    public void setPhysicalRefer(String value)
        throws CopyObjectException
    {
        validateString("physicalRefer", 1, value);
        replaceBytes(209, 210, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(210, 218);
    }
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("effectiveDate", 210, 218, value);
    }
    
    /**
     * Get the value of lastChgOperator.
	 * @return the value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgOperator
     */
    public String getLastChgOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(218, 226)).trim();
    }
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChgOperator", 8, value);
        replaceBytes(218, 226, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChgDate.
	 * @return the value of lastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgDate
     */
    public Date getLastChgDate()
    {
        return getDate(226, 234);
    }
    	
    /**
     * Set the value of lastChgDate.
	 * @param value the new value of lastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChgDate
     */
    public void setLastChgDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChgDate", 226, 234, value);
    }
    
    /**
     * Get the value of referCompCode.
	 * @return the value of referCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferCompCode
     */
    public String getReferCompCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(234, 237)).trim();
    }
    	
    /**
     * Set the value of referCompCode.
	 * @param value the new value of referCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferCompCode
     */
    public void setReferCompCode(String value)
        throws CopyObjectException
    {
        validateString("referCompCode", 3, value);
        replaceBytes(234, 237, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of referAddressId.
	 * @return the value of referAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressId
     */
    public String getReferAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(237, 247)).trim();
    }
    	
    /**
     * Set the value of referAddressId.
	 * @param value the new value of referAddressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferAddressId
     */
    public void setReferAddressId(String value)
        throws CopyObjectException
    {
        validateString("referAddressId", 10, value);
        replaceBytes(237, 247, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of refAddrSpace.
	 * @return the value of refAddrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddrSpace
     */
    public String getRefAddrSpace()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(237, 241)).trim();
    }
    	
    /**
     * Set the value of refAddrSpace.
	 * @param value the new value of refAddrSpace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddrSpace
     */
    public void setRefAddrSpace(String value)
        throws CopyObjectException
    {
        validateString("refAddrSpace", 4, value);
        replaceBytes(237, 241, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of refAddrAgency.
	 * @return the value of refAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRefAddrAgency
     */
    public String getRefAddrAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(241, 247)).trim();
    }
    	
    /**
     * Set the value of refAddrAgency.
	 * @param value the new value of refAddrAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRefAddrAgency
     */
    public void setRefAddrAgency(String value)
        throws CopyObjectException
    {
        validateString("refAddrAgency", 6, value);
        replaceBytes(241, 247, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of referRecordType.
	 * @return the value of referRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferRecordType
     */
    public Long getReferRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(247, 249)));
    }
    	
    /**
     * Set the value of referRecordType.
	 * @param value the new value of referRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferRecordType
     */
    public void setReferRecordType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("referRecordType", 2, 0, value);
        replaceBytes(247, 249, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of referRecordTypeR.
	 * @return the value of referRecordTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferRecordTypeR
     */
    public String getReferRecordTypeR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(247, 249)).trim();
    }
    	
    /**
     * Set the value of referRecordTypeR.
	 * @param value the new value of referRecordTypeR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferRecordTypeR
     */
    public void setReferRecordTypeR(String value)
        throws CopyObjectException
    {
        validateString("referRecordTypeR", 2, value);
        replaceBytes(247, 249, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of referAddressType.
	 * @return the value of referAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferAddressType
     */
    public Long getReferAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(249, 251)));
    }
    	
    /**
     * Set the value of referAddressType.
	 * @param value the new value of referAddressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferAddressType
     */
    public void setReferAddressType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("referAddressType", 2, 0, value);
        replaceBytes(249, 251, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(251, 277)).trim();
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
        replaceBytes(251, 277, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of doNotMail.
	 * @return the value of doNotMail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDoNotMail
     */
    public String getDoNotMail()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(277, 278)).trim();
    }
    	
    /**
     * Set the value of doNotMail.
	 * @param value the new value of doNotMail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDoNotMail
     */
    public void setDoNotMail(String value)
        throws CopyObjectException
    {
        validateString("doNotMail", 1, value);
        replaceBytes(277, 278, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
		validateField("countryCode", getCountryCode(), e);
		validateField("physicalRefer", getPhysicalRefer(), e);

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
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AddressId", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "AddressType", detailList);
        addDetail(prefix, "AddressLine1", detailList);
        addDetail(prefix, "AddressLine2", detailList);
        addDetail(prefix, "AddressLine3", detailList);
        addDetail(prefix, "AddressLine4", detailList);
        addDetail(prefix, "AddressLine5", detailList);
        addDetail(prefix, "ZipPostalCode", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "PhysicalRefer", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "LastChgOperator", detailList);
        addDetail(prefix, "LastChgDate", detailList);
        addDetail(prefix, "ReferCompCode", detailList);
        addDetail(prefix, "ReferAddressId", detailList);
        addDetail(prefix, "ReferRecordType", detailList);
        addDetail(prefix, "ReferAddressType", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "DoNotMail", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AddressId", getAddressId());
        builder.append("AddrSpace", getAddrSpace());
        builder.append("TestAddrAgency", getTestAddrAgency());
        builder.append("RecordType", getRecordType());
        builder.append("AddressType", getAddressType());
        builder.append("AddressTypeR", getAddressTypeR());
        builder.append("AddressLine1", getAddressLine1());
        builder.append("AddressLine2", getAddressLine2());
        builder.append("AddressLine3", getAddressLine3());
        builder.append("AddressLine4", getAddressLine4());
        builder.append("AddressLine5", getAddressLine5());
        builder.append("CityCode", getCityCode());
        builder.append("StateCode", getStateCode());
        builder.append("ZipPostalCode", getZipPostalCode());
        builder.append("ZipCodeSegment1", getZipCodeSegment1());
        builder.append("ZipCodeSegment2", getZipCodeSegment2());
        builder.append("ZipCodeSegment3", getZipCodeSegment3());
        builder.append("CountryCode", getCountryCode());
        builder.append("PhysicalRefer", getPhysicalRefer());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("LastChgOperator", getLastChgOperator());
        builder.append("LastChgDate", getLastChgDate());
        builder.append("ReferCompCode", getReferCompCode());
        builder.append("ReferAddressId", getReferAddressId());
        builder.append("RefAddrSpace", getRefAddrSpace());
        builder.append("RefAddrAgency", getRefAddrAgency());
        builder.append("ReferRecordType", getReferRecordType());
        builder.append("ReferRecordTypeR", getReferRecordTypeR());
        builder.append("ReferAddressType", getReferAddressType());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("DoNotMail", getDoNotMail());
        return builder.toString();
	}
}
