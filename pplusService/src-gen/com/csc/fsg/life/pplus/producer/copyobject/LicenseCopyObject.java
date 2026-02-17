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

import com.csc.fsg.life.pplus.producer.bo.License;
import com.csc.fsg.life.pplus.producer.bo.LicenseCtyStrmData;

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
 *  Copy Object class that represents copybook CXGDOLI1.
 */
public class LicenseCopyObject
    extends CopyObject 
    implements License 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support LicenseCtyStrmData occurs. */
    private List<LicenseCtyStrmData> licenseCtyStrmData;

    /**
	 * Default LicenseCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public LicenseCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[5432];
        try {
            setCompanyCode("");
            setAgentId("");
            setStateCode("");
            setLicenseType("");
            setStatutoryCompanyCode("");
            setLicenseNumber("");
            setLicenseEffectiveDate(null);
            try {
            	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            setLastChangeOperator("");
            setLastChangeDate(null);
            setLastStatusChangeDate(null);
            setLicRenewalDate(null);
            setLicRenewalDuration(new Long(0));
            setLicenseStatus("");
            setPriorStatus("");
            setCorporateAgentId("");
            setTerminationReason("");
            setCountryCode("");
            setResidentInd("");
            setContinuingEducationCode("");
            setNasdSeriesCode(new Long(0));
            setUserArea1("");
            setUserArea2("");
            setCountyInd("");
            setRenewalCompanyCode("");
            setNlicenseEffectiveDate(null);
            setNterminationDate(null);
            setNlicRenewalDate(null);
            setNlicRenewalDuration(new Long(0));
            setNlicenseStatus("");
            setNpriorStatus("");
            setTimeStamp("");
            setPayeeSufix("");
            licenseCtyStrmData = new FixedSizeArrayList<LicenseCtyStrmData>(99);
            LicenseCtyStrmDataCopyObject licenseCtyStrmDataCopyObject = new LicenseCtyStrmDataCopyObject();
            for (int i=0; i<99; i++) {
                int start = 284 + (i * 52);
                int end = start + 52;
                replaceBytes(start, end, licenseCtyStrmDataCopyObject.toBytes());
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
            setStateCode(getDefaultString("stateCode", License.class));
            setLicenseType(getDefaultString("licenseType", License.class));
            setStatutoryCompanyCode(getDefaultString("statutoryCompanyCode", License.class));
            setLicenseStatus(getDefaultString("licenseStatus", License.class));
            setTerminationReason(getDefaultString("terminationReason", License.class));
            setCountryCode(getDefaultString("countryCode", License.class));
            setContinuingEducationCode(getDefaultString("continuingEducationCode", License.class));
            setRenewalCompanyCode(getDefaultString("renewalCompanyCode", License.class));
            //bypass occurs group licenseCtyStrmData
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a LicenseCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public LicenseCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 5432)
            throw new CopyObjectException("Invalid length for License copybook, length must be less than 5432 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        licenseCtyStrmData = new FixedSizeArrayList<LicenseCtyStrmData>(99);
        for (int i=0; i<99; i++) {
            int start = 284 + (i * 52);
            int end = start + 52;
            LicenseCtyStrmDataCopyObject licenseCtyStrmDataCopyObject = new LicenseCtyStrmDataCopyObject(userContext, getBytes(start, end));
            if (licenseCtyStrmDataCopyObject.isLicenseCtyStrmDataPopulated())
                licenseCtyStrmData.add(licenseCtyStrmDataCopyObject);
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
		return "CXGDOLI1";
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
        for (int i=0; i<licenseCtyStrmData.size(); i++) {
            int start = 284 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, ((LicenseCtyStrmDataCopyObject)licenseCtyStrmData.get(i)).toBytes());
        }
        
        LicenseCtyStrmDataCopyObject licenseCtyStrmDataCopyObject = new LicenseCtyStrmDataCopyObject();
        for (int i=licenseCtyStrmData.size(); i<99; i++) {
            int start = 284 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, licenseCtyStrmDataCopyObject.toBytes());
        }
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
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId
     */
    public void setAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("agentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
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
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of licenseType.
	 * @return the value of licenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseType
     */
    public String getLicenseType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(16, 17)).trim();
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
        replaceBytes(16, 17, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of statutoryCompanyCode.
	 * @return the value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatutoryCompanyCode
     */
    public String getStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(17, 20)).trim();
    }
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("statutoryCompanyCode", 3, value);
        replaceBytes(17, 20, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of licenseNumber.
	 * @return the value of licenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseNumber
     */
    public String getLicenseNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(20, 35)).trim();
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
        validateString("licenseNumber", 15, value);
        replaceBytes(20, 35, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of licenseEffectiveDate.
	 * @return the value of licenseEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseEffectiveDate
     */
    public Date getLicenseEffectiveDate()
    {
        return getDate(35, 43);
    }
    	
    /**
     * Set the value of licenseEffectiveDate.
	 * @param value the new value of licenseEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseEffectiveDate
     */
    public void setLicenseEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("licenseEffectiveDate", 35, 43, value);
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(43, 51);
    }
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("terminationDate", 43, 51, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(51, 59)).trim();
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
        replaceBytes(51, 59, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(59, 67);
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
        setDate("lastChangeDate", 59, 67, value);
    }
    
    /**
     * Get the value of lastStatusChangeDate.
	 * @return the value of lastStatusChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastStatusChangeDate
     */
    public Date getLastStatusChangeDate()
    {
        return getDate(67, 75);
    }
    	
    /**
     * Set the value of lastStatusChangeDate.
	 * @param value the new value of lastStatusChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastStatusChangeDate
     */
    public void setLastStatusChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastStatusChangeDate", 67, 75, value);
    }
    
    /**
     * Get the value of licRenewalDate.
	 * @return the value of licRenewalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicRenewalDate
     */
    public Date getLicRenewalDate()
    {
        return getDate(75, 83);
    }
    	
    /**
     * Set the value of licRenewalDate.
	 * @param value the new value of licRenewalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicRenewalDate
     */
    public void setLicRenewalDate(Date value)
        throws CopyObjectException
    {
        setDate("licRenewalDate", 75, 83, value);
    }
    
    /**
     * Get the value of licRenewalDuration.
	 * @return the value of licRenewalDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicRenewalDuration
     */
    public Long getLicRenewalDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(83, 85)));
    }
    	
    /**
     * Set the value of licRenewalDuration.
	 * @param value the new value of licRenewalDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicRenewalDuration
     */
    public void setLicRenewalDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("licRenewalDuration", 2, 0, value);
        replaceBytes(83, 85, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of licenseStatus.
	 * @return the value of licenseStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseStatus
     */
    public String getLicenseStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(85, 86)).trim();
    }
    	
    /**
     * Set the value of licenseStatus.
	 * @param value the new value of licenseStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseStatus
     */
    public void setLicenseStatus(String value)
        throws CopyObjectException
    {
        validateString("licenseStatus", 1, value);
        replaceBytes(85, 86, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of priorStatus.
	 * @return the value of priorStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPriorStatus
     */
    public String getPriorStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(86, 87)).trim();
    }
    	
    /**
     * Set the value of priorStatus.
	 * @param value the new value of priorStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPriorStatus
     */
    public void setPriorStatus(String value)
        throws CopyObjectException
    {
        validateString("priorStatus", 1, value);
        replaceBytes(86, 87, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of corporateAgentId.
	 * @return the value of corporateAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorporateAgentId
     */
    public String getCorporateAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(87, 97)).trim();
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
        replaceBytes(87, 97, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of terminationReason.
	 * @return the value of terminationReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationReason
     */
    public String getTerminationReason()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(97, 99)).trim();
    }
    	
    /**
     * Set the value of terminationReason.
	 * @param value the new value of terminationReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationReason
     */
    public void setTerminationReason(String value)
        throws CopyObjectException
    {
        validateString("terminationReason", 2, value);
        replaceBytes(97, 99, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(99, 101)).trim();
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
        replaceBytes(99, 101, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of residentInd.
	 * @return the value of residentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResidentInd
     */
    public String getResidentInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(101, 102)).trim();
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
        replaceBytes(101, 102, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of continuingEducationCode.
	 * @return the value of continuingEducationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContinuingEducationCode
     */
    public String getContinuingEducationCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(102, 103)).trim();
    }
    	
    /**
     * Set the value of continuingEducationCode.
	 * @param value the new value of continuingEducationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContinuingEducationCode
     */
    public void setContinuingEducationCode(String value)
        throws CopyObjectException
    {
        validateString("continuingEducationCode", 1, value);
        replaceBytes(102, 103, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nasdSeriesCode.
	 * @return the value of nasdSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNasdSeriesCode
     */
    public Long getNasdSeriesCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(103, 105)));
    }
    	
    /**
     * Set the value of nasdSeriesCode.
	 * @param value the new value of nasdSeriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNasdSeriesCode
     */
    public void setNasdSeriesCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("nasdSeriesCode", 2, 0, value);
        replaceBytes(103, 105, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of nasdSeriesCodeRedef.
	 * @return the value of nasdSeriesCodeRedef.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNasdSeriesCodeRedef
     */
    public String getNasdSeriesCodeRedef()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(103, 105)).trim();
    }
    	
    /**
     * Set the value of nasdSeriesCodeRedef.
	 * @param value the new value of nasdSeriesCodeRedef.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNasdSeriesCodeRedef
     */
    public void setNasdSeriesCodeRedef(String value)
        throws CopyObjectException
    {
        validateString("nasdSeriesCodeRedef", 2, value);
        replaceBytes(103, 105, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(105, 165)).trim();
    }
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value)
        throws CopyObjectException
    {
        validateString("userArea1", 60, value);
        replaceBytes(105, 165, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(165, 225)).trim();
    }
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value)
        throws CopyObjectException
    {
        validateString("userArea2", 60, value);
        replaceBytes(165, 225, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of countyInd.
	 * @return the value of countyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyInd
     */
    public String getCountyInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(225, 226)).trim();
    }
    	
    /**
     * Set the value of countyInd.
	 * @param value the new value of countyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyInd
     */
    public void setCountyInd(String value)
        throws CopyObjectException
    {
        validateString("countyInd", 1, value);
        replaceBytes(225, 226, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of renewalCompanyCode.
	 * @return the value of renewalCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRenewalCompanyCode
     */
    public String getRenewalCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(226, 229)).trim();
    }
    	
    /**
     * Set the value of renewalCompanyCode.
	 * @param value the new value of renewalCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRenewalCompanyCode
     */
    public void setRenewalCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("renewalCompanyCode", 3, value);
        replaceBytes(226, 229, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of nlicenseEffectiveDate.
	 * @return the value of nlicenseEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNlicenseEffectiveDate
     */
    public Date getNlicenseEffectiveDate()
    {
        return getDate(229, 237);
    }
    	
    /**
     * Set the value of nlicenseEffectiveDate.
	 * @param value the new value of nlicenseEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNlicenseEffectiveDate
     */
    public void setNlicenseEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("nlicenseEffectiveDate", 229, 237, value);
    }
    
    /**
     * Get the value of nterminationDate.
	 * @return the value of nterminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNterminationDate
     */
    public Date getNterminationDate()
    {
        return getDate(237, 245);
    }
    	
    /**
     * Set the value of nterminationDate.
	 * @param value the new value of nterminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNterminationDate
     */
    public void setNterminationDate(Date value)
        throws CopyObjectException
    {
        setDate("nterminationDate", 237, 245, value);
    }
    
    /**
     * Get the value of nlicRenewalDate.
	 * @return the value of nlicRenewalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNlicRenewalDate
     */
    public Date getNlicRenewalDate()
    {
        return getDate(245, 253);
    }
    	
    /**
     * Set the value of nlicRenewalDate.
	 * @param value the new value of nlicRenewalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNlicRenewalDate
     */
    public void setNlicRenewalDate(Date value)
        throws CopyObjectException
    {
        setDate("nlicRenewalDate", 245, 253, value);
    }
    
    /**
     * Get the value of nlicRenewalDuration.
	 * @return the value of nlicRenewalDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNlicRenewalDuration
     */
    public Long getNlicRenewalDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(253, 255)));
    }
    	
    /**
     * Set the value of nlicRenewalDuration.
	 * @param value the new value of nlicRenewalDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNlicRenewalDuration
     */
    public void setNlicRenewalDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("nlicRenewalDuration", 2, 0, value);
        replaceBytes(253, 255, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of nlicenseStatus.
	 * @return the value of nlicenseStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNlicenseStatus
     */
    public String getNlicenseStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(255, 256)).trim();
    }
    	
    /**
     * Set the value of nlicenseStatus.
	 * @param value the new value of nlicenseStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNlicenseStatus
     */
    public void setNlicenseStatus(String value)
        throws CopyObjectException
    {
        validateString("nlicenseStatus", 1, value);
        replaceBytes(255, 256, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of npriorStatus.
	 * @return the value of npriorStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNpriorStatus
     */
    public String getNpriorStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(256, 257)).trim();
    }
    	
    /**
     * Set the value of npriorStatus.
	 * @param value the new value of npriorStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNpriorStatus
     */
    public void setNpriorStatus(String value)
        throws CopyObjectException
    {
        validateString("npriorStatus", 1, value);
        replaceBytes(256, 257, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(257, 283)).trim();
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
        replaceBytes(257, 283, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of payeeSufix.
	 * @return the value of payeeSufix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeSufix
     */
    public String getPayeeSufix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(283, 284)).trim();
    }
    	
    /**
     * Set the value of payeeSufix.
	 * @param value the new value of payeeSufix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeSufix
     */
    public void setPayeeSufix(String value)
        throws CopyObjectException
    {
        validateString("payeeSufix", 1, value);
        replaceBytes(283, 284, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get List supporting licenseCtyStrmData occurs.
	 * @return the list supporting licenseCtyStrmData occurs.
	 */
    public List<LicenseCtyStrmData> getLicenseCtyStrmData() {
        return licenseCtyStrmData;
    }
    
    /**
     * Create an new instance of LicenseCtyStrmDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public LicenseCtyStrmData createLicenseCtyStrmData() 
        throws CopyObjectException
    {
        LicenseCtyStrmDataCopyObject obj = new LicenseCtyStrmDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of LicenseCtyStrmDataCopyObject from List supporting licenseCtyStrmData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeLicenseCtyStrmData(LicenseCtyStrmData value) {
        return licenseCtyStrmData.remove(value);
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
		validateField("statutoryCompanyCode", getStatutoryCompanyCode(), e);
		validateField("licenseStatus", getLicenseStatus(), e);
		validateField("terminationReason", getTerminationReason(), e);
		validateField("countryCode", getCountryCode(), e);
		validateField("continuingEducationCode", getContinuingEducationCode(), e);
		validateField("nasdSeriesCodeRedef", getNasdSeriesCodeRedef(), e);
		validateField("renewalCompanyCode", getRenewalCompanyCode(), e);
        validate(getLicenseCtyStrmData(), e);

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
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "LicenseType", detailList);
        addDetail(prefix, "StatutoryCompanyCode", detailList);
        addDetail(prefix, "LicenseNumber", detailList);
        addDetail(prefix, "LicenseEffectiveDate", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "LastStatusChangeDate", detailList);
        addDetail(prefix, "LicRenewalDate", detailList);
        addDetail(prefix, "LicRenewalDuration", detailList);
        addDetail(prefix, "LicenseStatus", detailList);
        addDetail(prefix, "PriorStatus", detailList);
        addDetail(prefix, "CorporateAgentId", detailList);
        addDetail(prefix, "TerminationReason", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "ResidentInd", detailList);
        addDetail(prefix, "ContinuingEducationCode", detailList);
        addDetail(prefix, "NasdSeriesCode", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "CountyInd", detailList);
        addDetail(prefix, "RenewalCompanyCode", detailList);
        addDetail(prefix, "NlicenseEffectiveDate", detailList);
        addDetail(prefix, "NterminationDate", detailList);
        addDetail(prefix, "NlicRenewalDate", detailList);
        addDetail(prefix, "NlicRenewalDuration", detailList);
        addDetail(prefix, "NlicenseStatus", detailList);
        addDetail(prefix, "NpriorStatus", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "PayeeSufix", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "LicenseCtyStrmData", getLicenseCtyStrmData()));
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
        builder.append("AgentId", getAgentId());
        builder.append("StateCode", getStateCode());
        builder.append("LicenseType", getLicenseType());
        builder.append("StatutoryCompanyCode", getStatutoryCompanyCode());
        builder.append("LicenseNumber", getLicenseNumber());
        builder.append("LicenseEffectiveDate", getLicenseEffectiveDate());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("LastStatusChangeDate", getLastStatusChangeDate());
        builder.append("LicRenewalDate", getLicRenewalDate());
        builder.append("LicRenewalDuration", getLicRenewalDuration());
        builder.append("LicenseStatus", getLicenseStatus());
        builder.append("PriorStatus", getPriorStatus());
        builder.append("CorporateAgentId", getCorporateAgentId());
        builder.append("TerminationReason", getTerminationReason());
        builder.append("CountryCode", getCountryCode());
        builder.append("ResidentInd", getResidentInd());
        builder.append("ContinuingEducationCode", getContinuingEducationCode());
        builder.append("NasdSeriesCode", getNasdSeriesCode());
        builder.append("NasdSeriesCodeRedef", getNasdSeriesCodeRedef());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("CountyInd", getCountyInd());
        builder.append("RenewalCompanyCode", getRenewalCompanyCode());
        builder.append("NlicenseEffectiveDate", getNlicenseEffectiveDate());
        builder.append("NterminationDate", getNterminationDate());
        builder.append("NlicRenewalDate", getNlicRenewalDate());
        builder.append("NlicRenewalDuration", getNlicRenewalDuration());
        builder.append("NlicenseStatus", getNlicenseStatus());
        builder.append("NpriorStatus", getNpriorStatus());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("PayeeSufix", getPayeeSufix());
        builder.append("LicenseCtyStrmData", getLicenseCtyStrmData());
        return builder.toString();
	}
}
