package com.csc.fsg.life.pplus.office.copyobject;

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

import com.csc.fsg.life.pplus.office.bo.CompanyRules;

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
 *  Copy Object class that represents copybook CIUAOCR1.
 */
public class CompanyRulesCopyObject
    extends CopyObject 
    implements CompanyRules 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default CompanyRulesCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public CompanyRulesCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[419];
        try {
            setCompanyCode("");
            setCompanyName("");
            setAddress1("");
            setAddress2("");
            setAddress3("");
            setAddress4("");
            setAddress5("");
            setZipCodePref("");
            setZipCodeSuff("");
            replaceBytes(267, 273, convertToHost(Converter.ALPHANUM, 6, 0, ""));
            setCountryCode("");
            setCompanyTaxId("");
            setCompanyTaxInd("");
            setHomeOfficeAgentId("");
            setHomeOfficeAgentProfile("");
            setHomeOfficeRevrAgent("");
            setHomeOfficeRevrProfile("");
            setHomeOfficeRevrLevel(new Long(0));
            setMinimumCheckAmount(new Double(0.0));
            setMaximumAdvanceAmount(new Double(0.0));
            setSubmitRecoupmentDaysAnnuity(new Long(0));
            setSubmitRecoupmentDaysLife(new Long(0));
            setIssueRecoupmentDaysAnnuity(new Long(0));
            setIssueRecoupmentDaysLife(new Long(0));
            setIncreaseRecoupmentDays(new Long(0));
            setRecoupmentDateCalcIndicator("");
            setAgentVerifyDateUsageCode("");
            setHistoryDesiredInd("");
            setRetainedJournalIndicator("");
            setLastChangeDate(null);
            setLastChangeOperator("");
            setPremLicValidateInd("");
            setTimeStamp("");
            setExpPayProcInd("");
            setAgentDistribDateUsageCode("");
            setHomeOfficeAccountId("");
            setEarningsDirectionInd("");
            setMinimumAssgChkAmount(new Double(0.0));
            setMinimumAssgEftAmount(new Double(0.0));
            setDatamartInd("");
            setDeleteAfterDays(new Long(0));
            setMinimumEftAmount(new Double(0.0));
            setAdvanceTaxableInd("");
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
            setCountryCode(getDefaultString("countryCode", CompanyRules.class));
            setHomeOfficeAgentProfile(getDefaultString("homeOfficeAgentProfile", CompanyRules.class));
            setHomeOfficeRevrLevel(getDefaultLong("homeOfficeRevrLevel", CompanyRules.class));
            setRecoupmentDateCalcIndicator(getDefaultString("recoupmentDateCalcIndicator", CompanyRules.class));
            setAgentVerifyDateUsageCode(getDefaultString("agentVerifyDateUsageCode", CompanyRules.class));
            setAgentDistribDateUsageCode(getDefaultString("agentDistribDateUsageCode", CompanyRules.class));
            setEarningsDirectionInd(getDefaultString("earningsDirectionInd", CompanyRules.class));
            setAdvanceTaxableInd(getDefaultString("advanceTaxableInd", CompanyRules.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a CompanyRulesCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public CompanyRulesCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 419)
            throw new CopyObjectException("Invalid length for CompanyRules copybook, length must be less than 419 but length is " + copybookData.length);
               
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
		return "CIUAOCR1";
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
     * Get the value of companyName.
	 * @return the value of companyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyName
     */
    public String getCompanyName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(3, 83)).trim();
    }
    	
    /**
     * Set the value of companyName.
	 * @param value the new value of companyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyName
     */
    public void setCompanyName(String value)
        throws CopyObjectException
    {
        validateString("companyName", 80, value);
        replaceBytes(3, 83, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of address1.
	 * @return the value of address1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddress1
     */
    public String getAddress1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(83, 118)).trim();
    }
    	
    /**
     * Set the value of address1.
	 * @param value the new value of address1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddress1
     */
    public void setAddress1(String value)
        throws CopyObjectException
    {
        validateString("address1", 35, value);
        replaceBytes(83, 118, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of address2.
	 * @return the value of address2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddress2
     */
    public String getAddress2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(118, 153)).trim();
    }
    	
    /**
     * Set the value of address2.
	 * @param value the new value of address2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddress2
     */
    public void setAddress2(String value)
        throws CopyObjectException
    {
        validateString("address2", 35, value);
        replaceBytes(118, 153, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of address3.
	 * @return the value of address3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddress3
     */
    public String getAddress3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(153, 188)).trim();
    }
    	
    /**
     * Set the value of address3.
	 * @param value the new value of address3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddress3
     */
    public void setAddress3(String value)
        throws CopyObjectException
    {
        validateString("address3", 35, value);
        replaceBytes(153, 188, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of address4.
	 * @return the value of address4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddress4
     */
    public String getAddress4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(188, 223)).trim();
    }
    	
    /**
     * Set the value of address4.
	 * @param value the new value of address4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddress4
     */
    public void setAddress4(String value)
        throws CopyObjectException
    {
        validateString("address4", 35, value);
        replaceBytes(188, 223, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of address5.
	 * @return the value of address5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddress5
     */
    public String getAddress5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(223, 258)).trim();
    }
    	
    /**
     * Set the value of address5.
	 * @param value the new value of address5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddress5
     */
    public void setAddress5(String value)
        throws CopyObjectException
    {
        validateString("address5", 35, value);
        replaceBytes(223, 258, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of cityCode.
	 * @return the value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCode
     */
    public String getCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(223, 253)).trim();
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
        replaceBytes(223, 253, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(253, 256)).trim();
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
        replaceBytes(253, 256, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of zipCodePref.
	 * @return the value of zipCodePref.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipCodePref
     */
    public String getZipCodePref()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(258, 263)).trim();
    }
    	
    /**
     * Set the value of zipCodePref.
	 * @param value the new value of zipCodePref.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipCodePref
     */
    public void setZipCodePref(String value)
        throws CopyObjectException
    {
        validateString("zipCodePref", 5, value);
        replaceBytes(258, 263, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of zipCodeSuff.
	 * @return the value of zipCodeSuff.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipCodeSuff
     */
    public String getZipCodeSuff()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(263, 267)).trim();
    }
    	
    /**
     * Set the value of zipCodeSuff.
	 * @param value the new value of zipCodeSuff.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipCodeSuff
     */
    public void setZipCodeSuff(String value)
        throws CopyObjectException
    {
        validateString("zipCodeSuff", 4, value);
        replaceBytes(263, 267, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(273, 275)).trim();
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
        replaceBytes(273, 275, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of companyTaxId.
	 * @return the value of companyTaxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyTaxId
     */
    public String getCompanyTaxId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(275, 290)).trim();
    }
    	
    /**
     * Set the value of companyTaxId.
	 * @param value the new value of companyTaxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyTaxId
     */
    public void setCompanyTaxId(String value)
        throws CopyObjectException
    {
        validateString("companyTaxId", 15, value);
        replaceBytes(275, 290, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of companyTaxInd.
	 * @return the value of companyTaxInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyTaxInd
     */
    public String getCompanyTaxInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(290, 291)).trim();
    }
    	
    /**
     * Set the value of companyTaxInd.
	 * @param value the new value of companyTaxInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyTaxInd
     */
    public void setCompanyTaxInd(String value)
        throws CopyObjectException
    {
        validateString("companyTaxInd", 1, value);
        replaceBytes(290, 291, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of homeOfficeAgentId.
	 * @return the value of homeOfficeAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHomeOfficeAgentId
     */
    public String getHomeOfficeAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(291, 301)).trim();
    }
    	
    /**
     * Set the value of homeOfficeAgentId.
	 * @param value the new value of homeOfficeAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHomeOfficeAgentId
     */
    public void setHomeOfficeAgentId(String value)
        throws CopyObjectException
    {
        validateString("homeOfficeAgentId", 10, value);
        replaceBytes(291, 301, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of homeOfficeAgentProfile.
	 * @return the value of homeOfficeAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHomeOfficeAgentProfile
     */
    public String getHomeOfficeAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(301, 304)).trim();
    }
    	
    /**
     * Set the value of homeOfficeAgentProfile.
	 * @param value the new value of homeOfficeAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHomeOfficeAgentProfile
     */
    public void setHomeOfficeAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("homeOfficeAgentProfile", 3, value);
        replaceBytes(301, 304, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of homeOfficeRevrAgent.
	 * @return the value of homeOfficeRevrAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHomeOfficeRevrAgent
     */
    public String getHomeOfficeRevrAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(304, 314)).trim();
    }
    	
    /**
     * Set the value of homeOfficeRevrAgent.
	 * @param value the new value of homeOfficeRevrAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHomeOfficeRevrAgent
     */
    public void setHomeOfficeRevrAgent(String value)
        throws CopyObjectException
    {
        validateString("homeOfficeRevrAgent", 10, value);
        replaceBytes(304, 314, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of homeOfficeRevrProfile.
	 * @return the value of homeOfficeRevrProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHomeOfficeRevrProfile
     */
    public String getHomeOfficeRevrProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(314, 317)).trim();
    }
    	
    /**
     * Set the value of homeOfficeRevrProfile.
	 * @param value the new value of homeOfficeRevrProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHomeOfficeRevrProfile
     */
    public void setHomeOfficeRevrProfile(String value)
        throws CopyObjectException
    {
        validateString("homeOfficeRevrProfile", 3, value);
        replaceBytes(314, 317, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of homeOfficeRevrLevel.
	 * @return the value of homeOfficeRevrLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHomeOfficeRevrLevel
     */
    public Long getHomeOfficeRevrLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(317, 319)));
    }
    	
    /**
     * Set the value of homeOfficeRevrLevel.
	 * @param value the new value of homeOfficeRevrLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHomeOfficeRevrLevel
     */
    public void setHomeOfficeRevrLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("homeOfficeRevrLevel", 2, 0, value);
        replaceBytes(317, 319, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of minimumCheckAmount.
	 * @return the value of minimumCheckAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinimumCheckAmount
     */
    public Double getMinimumCheckAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(319, 325)));
    }
    	
    /**
     * Set the value of minimumCheckAmount.
	 * @param value the new value of minimumCheckAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinimumCheckAmount
     */
    public void setMinimumCheckAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("minimumCheckAmount", 6, 2, value);
        replaceBytes(319, 325, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of maximumAdvanceAmount.
	 * @return the value of maximumAdvanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaximumAdvanceAmount
     */
    public Double getMaximumAdvanceAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(325, 331)));
    }
    	
    /**
     * Set the value of maximumAdvanceAmount.
	 * @param value the new value of maximumAdvanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaximumAdvanceAmount
     */
    public void setMaximumAdvanceAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("maximumAdvanceAmount", 6, 2, value);
        replaceBytes(325, 331, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of submitRecoupmentDaysAnnuity.
	 * @return the value of submitRecoupmentDaysAnnuity.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubmitRecoupmentDaysAnnuity
     */
    public Long getSubmitRecoupmentDaysAnnuity()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(331, 333)));
    }
    	
    /**
     * Set the value of submitRecoupmentDaysAnnuity.
	 * @param value the new value of submitRecoupmentDaysAnnuity.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubmitRecoupmentDaysAnnuity
     */
    public void setSubmitRecoupmentDaysAnnuity(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("submitRecoupmentDaysAnnuity", 2, 0, value);
        replaceBytes(331, 333, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of submitRecoupmentDaysLife.
	 * @return the value of submitRecoupmentDaysLife.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubmitRecoupmentDaysLife
     */
    public Long getSubmitRecoupmentDaysLife()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(333, 335)));
    }
    	
    /**
     * Set the value of submitRecoupmentDaysLife.
	 * @param value the new value of submitRecoupmentDaysLife.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubmitRecoupmentDaysLife
     */
    public void setSubmitRecoupmentDaysLife(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("submitRecoupmentDaysLife", 2, 0, value);
        replaceBytes(333, 335, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of issueRecoupmentDaysAnnuity.
	 * @return the value of issueRecoupmentDaysAnnuity.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueRecoupmentDaysAnnuity
     */
    public Long getIssueRecoupmentDaysAnnuity()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(335, 337)));
    }
    	
    /**
     * Set the value of issueRecoupmentDaysAnnuity.
	 * @param value the new value of issueRecoupmentDaysAnnuity.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueRecoupmentDaysAnnuity
     */
    public void setIssueRecoupmentDaysAnnuity(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("issueRecoupmentDaysAnnuity", 2, 0, value);
        replaceBytes(335, 337, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of issueRecoupmentDaysLife.
	 * @return the value of issueRecoupmentDaysLife.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueRecoupmentDaysLife
     */
    public Long getIssueRecoupmentDaysLife()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(337, 339)));
    }
    	
    /**
     * Set the value of issueRecoupmentDaysLife.
	 * @param value the new value of issueRecoupmentDaysLife.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueRecoupmentDaysLife
     */
    public void setIssueRecoupmentDaysLife(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("issueRecoupmentDaysLife", 2, 0, value);
        replaceBytes(337, 339, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of increaseRecoupmentDays.
	 * @return the value of increaseRecoupmentDays.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIncreaseRecoupmentDays
     */
    public Long getIncreaseRecoupmentDays()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(339, 341)));
    }
    	
    /**
     * Set the value of increaseRecoupmentDays.
	 * @param value the new value of increaseRecoupmentDays.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIncreaseRecoupmentDays
     */
    public void setIncreaseRecoupmentDays(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("increaseRecoupmentDays", 2, 0, value);
        replaceBytes(339, 341, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of recoupmentDateCalcIndicator.
	 * @return the value of recoupmentDateCalcIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecoupmentDateCalcIndicator
     */
    public String getRecoupmentDateCalcIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(341, 342)).trim();
    }
    	
    /**
     * Set the value of recoupmentDateCalcIndicator.
	 * @param value the new value of recoupmentDateCalcIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecoupmentDateCalcIndicator
     */
    public void setRecoupmentDateCalcIndicator(String value)
        throws CopyObjectException
    {
        validateString("recoupmentDateCalcIndicator", 1, value);
        replaceBytes(341, 342, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentVerifyDateUsageCode.
	 * @return the value of agentVerifyDateUsageCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentVerifyDateUsageCode
     */
    public String getAgentVerifyDateUsageCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(342, 343)).trim();
    }
    	
    /**
     * Set the value of agentVerifyDateUsageCode.
	 * @param value the new value of agentVerifyDateUsageCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentVerifyDateUsageCode
     */
    public void setAgentVerifyDateUsageCode(String value)
        throws CopyObjectException
    {
        validateString("agentVerifyDateUsageCode", 1, value);
        replaceBytes(342, 343, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of historyDesiredInd.
	 * @return the value of historyDesiredInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryDesiredInd
     */
    public String getHistoryDesiredInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(343, 344)).trim();
    }
    	
    /**
     * Set the value of historyDesiredInd.
	 * @param value the new value of historyDesiredInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryDesiredInd
     */
    public void setHistoryDesiredInd(String value)
        throws CopyObjectException
    {
        validateString("historyDesiredInd", 1, value);
        replaceBytes(343, 344, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of retainedJournalIndicator.
	 * @return the value of retainedJournalIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRetainedJournalIndicator
     */
    public String getRetainedJournalIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(344, 345)).trim();
    }
    	
    /**
     * Set the value of retainedJournalIndicator.
	 * @param value the new value of retainedJournalIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRetainedJournalIndicator
     */
    public void setRetainedJournalIndicator(String value)
        throws CopyObjectException
    {
        validateString("retainedJournalIndicator", 1, value);
        replaceBytes(344, 345, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(345, 353);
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
        setDate("lastChangeDate", 345, 353, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(353, 361)).trim();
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
        replaceBytes(353, 361, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of premLicValidateInd.
	 * @return the value of premLicValidateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremLicValidateInd
     */
    public String getPremLicValidateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(361, 362)).trim();
    }
    	
    /**
     * Set the value of premLicValidateInd.
	 * @param value the new value of premLicValidateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremLicValidateInd
     */
    public void setPremLicValidateInd(String value)
        throws CopyObjectException
    {
        validateString("premLicValidateInd", 1, value);
        replaceBytes(361, 362, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(362, 388)).trim();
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
        replaceBytes(362, 388, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of expPayProcInd.
	 * @return the value of expPayProcInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpPayProcInd
     */
    public String getExpPayProcInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(388, 389)).trim();
    }
    	
    /**
     * Set the value of expPayProcInd.
	 * @param value the new value of expPayProcInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExpPayProcInd
     */
    public void setExpPayProcInd(String value)
        throws CopyObjectException
    {
        validateString("expPayProcInd", 1, value);
        replaceBytes(388, 389, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentDistribDateUsageCode.
	 * @return the value of agentDistribDateUsageCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentDistribDateUsageCode
     */
    public String getAgentDistribDateUsageCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(389, 390)).trim();
    }
    	
    /**
     * Set the value of agentDistribDateUsageCode.
	 * @param value the new value of agentDistribDateUsageCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentDistribDateUsageCode
     */
    public void setAgentDistribDateUsageCode(String value)
        throws CopyObjectException
    {
        validateString("agentDistribDateUsageCode", 1, value);
        replaceBytes(389, 390, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of homeOfficeAccountId.
	 * @return the value of homeOfficeAccountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHomeOfficeAccountId
     */
    public String getHomeOfficeAccountId()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(390, 396)).trim();
    }
    	
    /**
     * Set the value of homeOfficeAccountId.
	 * @param value the new value of homeOfficeAccountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHomeOfficeAccountId
     */
    public void setHomeOfficeAccountId(String value)
        throws CopyObjectException
    {
        validateString("homeOfficeAccountId", 6, value);
        replaceBytes(390, 396, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of earningsDirectionInd.
	 * @return the value of earningsDirectionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEarningsDirectionInd
     */
    public String getEarningsDirectionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(396, 397)).trim();
    }
    	
    /**
     * Set the value of earningsDirectionInd.
	 * @param value the new value of earningsDirectionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEarningsDirectionInd
     */
    public void setEarningsDirectionInd(String value)
        throws CopyObjectException
    {
        validateString("earningsDirectionInd", 1, value);
        replaceBytes(396, 397, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of minimumAssgChkAmount.
	 * @return the value of minimumAssgChkAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinimumAssgChkAmount
     */
    public Double getMinimumAssgChkAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(397, 403)));
    }
    	
    /**
     * Set the value of minimumAssgChkAmount.
	 * @param value the new value of minimumAssgChkAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinimumAssgChkAmount
     */
    public void setMinimumAssgChkAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("minimumAssgChkAmount", 6, 2, value);
        replaceBytes(397, 403, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of minimumAssgEftAmount.
	 * @return the value of minimumAssgEftAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinimumAssgEftAmount
     */
    public Double getMinimumAssgEftAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(403, 409)));
    }
    	
    /**
     * Set the value of minimumAssgEftAmount.
	 * @param value the new value of minimumAssgEftAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinimumAssgEftAmount
     */
    public void setMinimumAssgEftAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("minimumAssgEftAmount", 6, 2, value);
        replaceBytes(403, 409, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of datamartInd.
	 * @return the value of datamartInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDatamartInd
     */
    public String getDatamartInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(409, 410)).trim();
    }
    	
    /**
     * Set the value of datamartInd.
	 * @param value the new value of datamartInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDatamartInd
     */
    public void setDatamartInd(String value)
        throws CopyObjectException
    {
        validateString("datamartInd", 1, value);
        replaceBytes(409, 410, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of deleteAfterDays.
	 * @return the value of deleteAfterDays.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeleteAfterDays
     */
    public Long getDeleteAfterDays()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(410, 412)));
    }
    	
    /**
     * Set the value of deleteAfterDays.
	 * @param value the new value of deleteAfterDays.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeleteAfterDays
     */
    public void setDeleteAfterDays(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("deleteAfterDays", 2, 0, value);
        replaceBytes(410, 412, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of minimumEftAmount.
	 * @return the value of minimumEftAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinimumEftAmount
     */
    public Double getMinimumEftAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(412, 418)));
    }
    	
    /**
     * Set the value of minimumEftAmount.
	 * @param value the new value of minimumEftAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinimumEftAmount
     */
    public void setMinimumEftAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("minimumEftAmount", 6, 2, value);
        replaceBytes(412, 418, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advanceTaxableInd.
	 * @return the value of advanceTaxableInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceTaxableInd
     */
    public String getAdvanceTaxableInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(418, 419)).trim();
    }
    	
    /**
     * Set the value of advanceTaxableInd.
	 * @param value the new value of advanceTaxableInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceTaxableInd
     */
    public void setAdvanceTaxableInd(String value)
        throws CopyObjectException
    {
        validateString("advanceTaxableInd", 1, value);
        replaceBytes(418, 419, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
		validateField("homeOfficeAgentProfile", getHomeOfficeAgentProfile(), e);
		validateField("homeOfficeRevrLevel", getHomeOfficeRevrLevel(), e);
		validateField("recoupmentDateCalcIndicator", getRecoupmentDateCalcIndicator(), e);
		validateField("agentVerifyDateUsageCode", getAgentVerifyDateUsageCode(), e);
		validateField("agentDistribDateUsageCode", getAgentDistribDateUsageCode(), e);
		validateField("earningsDirectionInd", getEarningsDirectionInd(), e);
		validateField("advanceTaxableInd", getAdvanceTaxableInd(), e);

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
        addDetail(prefix, "CompanyName", detailList);
        addDetail(prefix, "Address1", detailList);
        addDetail(prefix, "Address2", detailList);
        addDetail(prefix, "Address3", detailList);
        addDetail(prefix, "Address4", detailList);
        addDetail(prefix, "Address5", detailList);
        addDetail(prefix, "ZipCodePref", detailList);
        addDetail(prefix, "ZipCodeSuff", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "CompanyTaxId", detailList);
        addDetail(prefix, "CompanyTaxInd", detailList);
        addDetail(prefix, "HomeOfficeAgentId", detailList);
        addDetail(prefix, "HomeOfficeAgentProfile", detailList);
        addDetail(prefix, "HomeOfficeRevrAgent", detailList);
        addDetail(prefix, "HomeOfficeRevrProfile", detailList);
        addDetail(prefix, "HomeOfficeRevrLevel", detailList);
        addDetail(prefix, "MinimumCheckAmount", detailList);
        addDetail(prefix, "MaximumAdvanceAmount", detailList);
        addDetail(prefix, "SubmitRecoupmentDaysAnnuity", detailList);
        addDetail(prefix, "SubmitRecoupmentDaysLife", detailList);
        addDetail(prefix, "IssueRecoupmentDaysAnnuity", detailList);
        addDetail(prefix, "IssueRecoupmentDaysLife", detailList);
        addDetail(prefix, "IncreaseRecoupmentDays", detailList);
        addDetail(prefix, "RecoupmentDateCalcIndicator", detailList);
        addDetail(prefix, "AgentVerifyDateUsageCode", detailList);
        addDetail(prefix, "HistoryDesiredInd", detailList);
        addDetail(prefix, "RetainedJournalIndicator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "PremLicValidateInd", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "ExpPayProcInd", detailList);
        addDetail(prefix, "AgentDistribDateUsageCode", detailList);
        addDetail(prefix, "HomeOfficeAccountId", detailList);
        addDetail(prefix, "EarningsDirectionInd", detailList);
        addDetail(prefix, "MinimumAssgChkAmount", detailList);
        addDetail(prefix, "MinimumAssgEftAmount", detailList);
        addDetail(prefix, "DatamartInd", detailList);
        addDetail(prefix, "DeleteAfterDays", detailList);
        addDetail(prefix, "MinimumEftAmount", detailList);
        addDetail(prefix, "AdvanceTaxableInd", detailList);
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
        builder.append("CompanyName", getCompanyName());
        builder.append("Address1", getAddress1());
        builder.append("Address2", getAddress2());
        builder.append("Address3", getAddress3());
        builder.append("Address4", getAddress4());
        builder.append("Address5", getAddress5());
        builder.append("CityCode", getCityCode());
        builder.append("StateCode", getStateCode());
        builder.append("ZipCodePref", getZipCodePref());
        builder.append("ZipCodeSuff", getZipCodeSuff());
        builder.append("CountryCode", getCountryCode());
        builder.append("CompanyTaxId", getCompanyTaxId());
        builder.append("CompanyTaxInd", getCompanyTaxInd());
        builder.append("HomeOfficeAgentId", getHomeOfficeAgentId());
        builder.append("HomeOfficeAgentProfile", getHomeOfficeAgentProfile());
        builder.append("HomeOfficeRevrAgent", getHomeOfficeRevrAgent());
        builder.append("HomeOfficeRevrProfile", getHomeOfficeRevrProfile());
        builder.append("HomeOfficeRevrLevel", getHomeOfficeRevrLevel());
        builder.append("MinimumCheckAmount", getMinimumCheckAmount());
        builder.append("MaximumAdvanceAmount", getMaximumAdvanceAmount());
        builder.append("SubmitRecoupmentDaysAnnuity", getSubmitRecoupmentDaysAnnuity());
        builder.append("SubmitRecoupmentDaysLife", getSubmitRecoupmentDaysLife());
        builder.append("IssueRecoupmentDaysAnnuity", getIssueRecoupmentDaysAnnuity());
        builder.append("IssueRecoupmentDaysLife", getIssueRecoupmentDaysLife());
        builder.append("IncreaseRecoupmentDays", getIncreaseRecoupmentDays());
        builder.append("RecoupmentDateCalcIndicator", getRecoupmentDateCalcIndicator());
        builder.append("AgentVerifyDateUsageCode", getAgentVerifyDateUsageCode());
        builder.append("HistoryDesiredInd", getHistoryDesiredInd());
        builder.append("RetainedJournalIndicator", getRetainedJournalIndicator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("PremLicValidateInd", getPremLicValidateInd());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("ExpPayProcInd", getExpPayProcInd());
        builder.append("AgentDistribDateUsageCode", getAgentDistribDateUsageCode());
        builder.append("HomeOfficeAccountId", getHomeOfficeAccountId());
        builder.append("EarningsDirectionInd", getEarningsDirectionInd());
        builder.append("MinimumAssgChkAmount", getMinimumAssgChkAmount());
        builder.append("MinimumAssgEftAmount", getMinimumAssgEftAmount());
        builder.append("DatamartInd", getDatamartInd());
        builder.append("DeleteAfterDays", getDeleteAfterDays());
        builder.append("MinimumEftAmount", getMinimumEftAmount());
        builder.append("AdvanceTaxableInd", getAdvanceTaxableInd());
        return builder.toString();
	}
}
