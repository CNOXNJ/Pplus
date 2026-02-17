package com.csc.fsg.life.pplus.arch.copyobject;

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

import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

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
 *  Copy Object class that represents copybook CXGMOKEY.
 */
public class InquiryRequestCopyObject
    extends CopyObject 
    implements InquiryRequest 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default InquiryRequestCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public InquiryRequestCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[758];
        try {
            setCompanyCode("");
            setMasterId("");
            setAgencyId("");
            setAgentId("");
            setAgentProfile("");
            setStatCompCode("");
            setPplusDateKey(null);
            setPplusPolNum("");
            setProducerGrp("");
            setPayeeTaxId("");
            setPayeeSufix("");
            setContractType("");
            setStateCode("");
            setLicenseType("");
            setLicenseNumber("");
            setPplusPayFrequency("");
            setPplusDcWritingAgent("");
            setWritingAgentProfile("");
            setTranslNumber("");
            setPplusTermDate(null);
            setAddressId("");
            setAddressRecordType(new Long(0));
            setAddressType(new Long(0));
            setMasterAgentId("");
            setPlanCode("");
            setHistoryCompanyCode("");
            setHistoryPolicyNumber("");
            setHistoryAgentId("");
            setPolicyFileCode(new Long(0));
            setProcessDate(null);
            setFunctionType("");
            setCoverageSequenceNo("");
            setDcTrx("");
            setStartDate(null);
            setEndDate(null);
            setDb2TimeStamp("");
            setPplusApptType("");
            setAgentFileCode(new Long(0));
            setTransId("");
            setHierarchyLevel(new Long(0));
            setNoteType("");
            setPlanId("");
            setAgentType("");
            setFetchDate(new Long(0));
            setFetchTime(new Long(0));
            setGroupProcessInd("");
            setRecordType("");
            setOrigEffectiveDate(null);
            setHistoryProcessDate(null);
            setRoleCode("");
            setSigningAgent("");
            setEffectiveDate(null);
            setEnteredName("");
            setEnteredFirstName("");
            setEnteredRecordType("");
            setAlfaNameKey("");
            setErrorCode("");
            setGroupProcInd("");
            setDateProcessed(new Long(0));
            setTimeProcessed(new Long(0));
            setOriginatorCode("");
            setDeletedRevisedInd("");
            setMoreIndicator("");
            setPreviousIndicator("");
            setNextInquiryRetrievalKey(new byte[100]);
            setPayHoldIndicator("");
            setGoalLevel("");
            replaceBytes(660, 758, convertToHost(Converter.ALPHANUM, 98, 0, ""));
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
	 * Create a InquiryRequestCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public InquiryRequestCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 758)
            throw new CopyObjectException("Invalid length for InquiryRequest copybook, length must be less than 758 but length is " + copybookData.length);
               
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
		return "CXGMOKEY";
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
     * Get the value of masterId.
	 * @return the value of masterId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterId
     */
    public String getMasterId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3, 18)).trim();
    }
    	
    /**
     * Set the value of masterId.
	 * @param value the new value of masterId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterId
     */
    public void setMasterId(String value)
        throws CopyObjectException
    {
        validateString("masterId", 15, value);
        replaceBytes(3, 18, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of agencyId.
	 * @return the value of agencyId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyId
     */
    public String getAgencyId()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(18, 24)).trim();
    }
    	
    /**
     * Set the value of agencyId.
	 * @param value the new value of agencyId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyId
     */
    public void setAgencyId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyId", 6, value);
        replaceBytes(18, 24, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(24, 34)).trim();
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
        replaceBytes(24, 34, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(34, 37)).trim();
    }
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("agentProfile", 3, value);
        replaceBytes(34, 37, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of statCompCode.
	 * @return the value of statCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatCompCode
     */
    public String getStatCompCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(37, 40)).trim();
    }
    	
    /**
     * Set the value of statCompCode.
	 * @param value the new value of statCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatCompCode
     */
    public void setStatCompCode(String value)
        throws CopyObjectException
    {
        validateString("statCompCode", 3, value);
        replaceBytes(37, 40, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of pplusDateKey.
	 * @return the value of pplusDateKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusDateKey
     */
    public Date getPplusDateKey()
    {
        return getDate(40, 48);
    }
    	
    /**
     * Set the value of pplusDateKey.
	 * @param value the new value of pplusDateKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPplusDateKey
     */
    public void setPplusDateKey(Date value)
        throws CopyObjectException
    {
        setDate("pplusDateKey", 40, 48, value);
    }
    
    /**
     * Get the value of pplusPolNum.
	 * @return the value of pplusPolNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusPolNum
     */
    public String getPplusPolNum()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(48, 63)).trim();
    }
    	
    /**
     * Set the value of pplusPolNum.
	 * @param value the new value of pplusPolNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPplusPolNum
     */
    public void setPplusPolNum(String value)
        throws CopyObjectException
    {
        validateString("pplusPolNum", 15, value);
        replaceBytes(48, 63, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of producerGrp.
	 * @return the value of producerGrp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGrp
     */
    public String getProducerGrp()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(63, 65)).trim();
    }
    	
    /**
     * Set the value of producerGrp.
	 * @param value the new value of producerGrp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerGrp
     */
    public void setProducerGrp(String value)
        throws CopyObjectException
    {
        validateString("producerGrp", 2, value);
        replaceBytes(63, 65, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of payeeTaxId.
	 * @return the value of payeeTaxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeTaxId
     */
    public String getPayeeTaxId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(65, 80)).trim();
    }
    	
    /**
     * Set the value of payeeTaxId.
	 * @param value the new value of payeeTaxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeTaxId
     */
    public void setPayeeTaxId(String value)
        throws CopyObjectException
    {
        validateString("payeeTaxId", 15, value);
        replaceBytes(65, 80, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of payeeSufix.
	 * @return the value of payeeSufix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeSufix
     */
    public String getPayeeSufix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(80, 81)).trim();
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
        replaceBytes(80, 81, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of contractType.
	 * @return the value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractType
     */
    public String getContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(81, 87)).trim();
    }
    	
    /**
     * Set the value of contractType.
	 * @param value the new value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContractType
     */
    public void setContractType(String value)
        throws CopyObjectException
    {
        validateString("contractType", 6, value);
        replaceBytes(81, 87, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(87, 90)).trim();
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
        replaceBytes(87, 90, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of licenseType.
	 * @return the value of licenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseType
     */
    public String getLicenseType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(90, 91)).trim();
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
        replaceBytes(90, 91, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licenseNumber.
	 * @return the value of licenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseNumber
     */
    public String getLicenseNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(91, 106)).trim();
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
        replaceBytes(91, 106, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of pplusPayFrequency.
	 * @return the value of pplusPayFrequency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusPayFrequency
     */
    public String getPplusPayFrequency()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(106, 108)).trim();
    }
    	
    /**
     * Set the value of pplusPayFrequency.
	 * @param value the new value of pplusPayFrequency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPplusPayFrequency
     */
    public void setPplusPayFrequency(String value)
        throws CopyObjectException
    {
        validateString("pplusPayFrequency", 2, value);
        replaceBytes(106, 108, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of pplusDcWritingAgent.
	 * @return the value of pplusDcWritingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusDcWritingAgent
     */
    public String getPplusDcWritingAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(108, 118)).trim();
    }
    	
    /**
     * Set the value of pplusDcWritingAgent.
	 * @param value the new value of pplusDcWritingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPplusDcWritingAgent
     */
    public void setPplusDcWritingAgent(String value)
        throws CopyObjectException
    {
        validateString("pplusDcWritingAgent", 10, value);
        replaceBytes(108, 118, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of writingAgentProfile.
	 * @return the value of writingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentProfile
     */
    public String getWritingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(118, 121)).trim();
    }
    	
    /**
     * Set the value of writingAgentProfile.
	 * @param value the new value of writingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWritingAgentProfile
     */
    public void setWritingAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("writingAgentProfile", 3, value);
        replaceBytes(118, 121, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of translNumber.
	 * @return the value of translNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTranslNumber
     */
    public String getTranslNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(121, 131)).trim();
    }
    	
    /**
     * Set the value of translNumber.
	 * @param value the new value of translNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTranslNumber
     */
    public void setTranslNumber(String value)
        throws CopyObjectException
    {
        validateString("translNumber", 10, value);
        replaceBytes(121, 131, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of pplusTermDate.
	 * @return the value of pplusTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusTermDate
     */
    public Date getPplusTermDate()
    {
        return getDate(131, 139);
    }
    	
    /**
     * Set the value of pplusTermDate.
	 * @param value the new value of pplusTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPplusTermDate
     */
    public void setPplusTermDate(Date value)
        throws CopyObjectException
    {
        setDate("pplusTermDate", 131, 139, value);
    }
    
    /**
     * Get the value of addressId.
	 * @return the value of addressId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressId
     */
    public String getAddressId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(139, 149)).trim();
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
        replaceBytes(139, 149, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of addressRecordType.
	 * @return the value of addressRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressRecordType
     */
    public Long getAddressRecordType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(149, 151)));
    }
    	
    /**
     * Set the value of addressRecordType.
	 * @param value the new value of addressRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressRecordType
     */
    public void setAddressRecordType(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("addressRecordType", 2, 0, value);
        replaceBytes(149, 151, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of addressType.
	 * @return the value of addressType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressType
     */
    public Long getAddressType()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(151, 153)));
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
        replaceBytes(151, 153, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of masterAgentId.
	 * @return the value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterAgentId
     */
    public String getMasterAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(153, 163)).trim();
    }
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value)
        throws CopyObjectException
    {
        validateString("masterAgentId", 10, value);
        replaceBytes(153, 163, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of planCode.
	 * @return the value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanCode
     */
    public String getPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(163, 169)).trim();
    }
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value)
        throws CopyObjectException
    {
        validateString("planCode", 6, value);
        replaceBytes(163, 169, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of historyCompanyCode.
	 * @return the value of historyCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryCompanyCode
     */
    public String getHistoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(169, 172)).trim();
    }
    	
    /**
     * Set the value of historyCompanyCode.
	 * @param value the new value of historyCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryCompanyCode
     */
    public void setHistoryCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("historyCompanyCode", 3, value);
        replaceBytes(169, 172, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of historyPolicyNumber.
	 * @return the value of historyPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryPolicyNumber
     */
    public String getHistoryPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(172, 187)).trim();
    }
    	
    /**
     * Set the value of historyPolicyNumber.
	 * @param value the new value of historyPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryPolicyNumber
     */
    public void setHistoryPolicyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("historyPolicyNumber", 15, value);
        replaceBytes(172, 187, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of historyAgentId.
	 * @return the value of historyAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryAgentId
     */
    public String getHistoryAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(187, 197)).trim();
    }
    	
    /**
     * Set the value of historyAgentId.
	 * @param value the new value of historyAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryAgentId
     */
    public void setHistoryAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("historyAgentId", 10, value);
        replaceBytes(187, 197, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of policyFileCode.
	 * @return the value of policyFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyFileCode
     */
    public Long getPolicyFileCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(197, 202)));
    }
    	
    /**
     * Set the value of policyFileCode.
	 * @param value the new value of policyFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyFileCode
     */
    public void setPolicyFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("policyFileCode", 5, 0, value);
        replaceBytes(197, 202, convertToHost(Converter.NUMERIC, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(202, 210);
    }
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value)
        throws CopyObjectException
    {
        setDate("processDate", 202, 210, value);
    }
    
    /**
     * Get the value of functionType.
	 * @return the value of functionType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFunctionType
     */
    public String getFunctionType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(210, 211)).trim();
    }
    	
    /**
     * Set the value of functionType.
	 * @param value the new value of functionType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFunctionType
     */
    public void setFunctionType(String value)
        throws CopyObjectException
    {
        validateString("functionType", 1, value);
        replaceBytes(210, 211, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of coverageSequenceNo.
	 * @return the value of coverageSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageSequenceNo
     */
    public String getCoverageSequenceNo()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(211, 213)).trim();
    }
    	
    /**
     * Set the value of coverageSequenceNo.
	 * @param value the new value of coverageSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageSequenceNo
     */
    public void setCoverageSequenceNo(String value)
        throws CopyObjectException
    {
        validateString("coverageSequenceNo", 2, value);
        replaceBytes(211, 213, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of dcTrx.
	 * @return the value of dcTrx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDcTrx
     */
    public String getDcTrx()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(213, 217)).trim();
    }
    	
    /**
     * Set the value of dcTrx.
	 * @param value the new value of dcTrx.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDcTrx
     */
    public void setDcTrx(String value)
        throws CopyObjectException
    {
        validateString("dcTrx", 4, value);
        replaceBytes(213, 217, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of startDate.
	 * @return the value of startDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStartDate
     */
    public Date getStartDate()
    {
        return getDate(217, 225);
    }
    	
    /**
     * Set the value of startDate.
	 * @param value the new value of startDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStartDate
     */
    public void setStartDate(Date value)
        throws CopyObjectException
    {
        setDate("startDate", 217, 225, value);
    }
    
    /**
     * Get the value of endDate.
	 * @return the value of endDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEndDate
     */
    public Date getEndDate()
    {
        return getDate(225, 233);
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
        setDate("endDate", 225, 233, value);
    }
    
    /**
     * Get the value of db2TimeStamp.
	 * @return the value of db2TimeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDb2TimeStamp
     */
    public String getDb2TimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(233, 259)).trim();
    }
    	
    /**
     * Set the value of db2TimeStamp.
	 * @param value the new value of db2TimeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDb2TimeStamp
     */
    public void setDb2TimeStamp(String value)
        throws CopyObjectException
    {
        validateString("db2TimeStamp", 26, value);
        replaceBytes(233, 259, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of pplusApptType.
	 * @return the value of pplusApptType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusApptType
     */
    public String getPplusApptType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(259, 260)).trim();
    }
    	
    /**
     * Set the value of pplusApptType.
	 * @param value the new value of pplusApptType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPplusApptType
     */
    public void setPplusApptType(String value)
        throws CopyObjectException
    {
        validateString("pplusApptType", 1, value);
        replaceBytes(259, 260, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentFileCode.
	 * @return the value of agentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentFileCode
     */
    public Long getAgentFileCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 9, 0, getBytes(260, 269)));
    }
    	
    /**
     * Set the value of agentFileCode.
	 * @param value the new value of agentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentFileCode
     */
    public void setAgentFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("agentFileCode", 9, 0, value);
        replaceBytes(260, 269, convertToHost(Converter.NUMERIC, 9, 0, value.toString()));
    }
    
    /**
     * Get the value of transId.
	 * @return the value of transId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTransId
     */
    public String getTransId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(269, 273)).trim();
    }
    	
    /**
     * Set the value of transId.
	 * @param value the new value of transId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTransId
     */
    public void setTransId(String value)
        throws CopyObjectException
    {
        validateString("transId", 4, value);
        replaceBytes(269, 273, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of hierarchyLevel.
	 * @return the value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyLevel
     */
    public Long getHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(273, 275)));
    }
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("hierarchyLevel", 2, 0, value);
        replaceBytes(273, 275, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of noteType.
	 * @return the value of noteType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoteType
     */
    public String getNoteType()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(275, 279)).trim();
    }
    	
    /**
     * Set the value of noteType.
	 * @param value the new value of noteType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoteType
     */
    public void setNoteType(String value)
        throws CopyObjectException
    {
        validateString("noteType", 4, value);
        replaceBytes(275, 279, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of planId.
	 * @return the value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanId
     */
    public String getPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(279, 294)).trim();
    }
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanId
     */
    public void setPlanId(String value)
        throws CopyObjectException
    {
        validateString("planId", 15, value);
        replaceBytes(279, 294, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of agentType.
	 * @return the value of agentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentType
     */
    public String getAgentType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(294, 295)).trim();
    }
    	
    /**
     * Set the value of agentType.
	 * @param value the new value of agentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentType
     */
    public void setAgentType(String value)
        throws CopyObjectException
    {
        validateString("agentType", 1, value);
        replaceBytes(294, 295, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of fetchDate.
	 * @return the value of fetchDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFetchDate
     */
    public Long getFetchDate()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 7, 0, getBytes(295, 302)));
    }
    	
    /**
     * Set the value of fetchDate.
	 * @param value the new value of fetchDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFetchDate
     */
    public void setFetchDate(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("fetchDate", 7, 0, value);
        replaceBytes(295, 302, convertToHost(Converter.NUMERIC, 7, 0, value.toString()));
    }
    
    /**
     * Get the value of fetchTime.
	 * @return the value of fetchTime.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFetchTime
     */
    public Long getFetchTime()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 7, 0, getBytes(302, 309)));
    }
    	
    /**
     * Set the value of fetchTime.
	 * @param value the new value of fetchTime.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFetchTime
     */
    public void setFetchTime(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("fetchTime", 7, 0, value);
        replaceBytes(302, 309, convertToHost(Converter.NUMERIC, 7, 0, value.toString()));
    }
    
    /**
     * Get the value of groupProcessInd.
	 * @return the value of groupProcessInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupProcessInd
     */
    public String getGroupProcessInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(309, 310)).trim();
    }
    	
    /**
     * Set the value of groupProcessInd.
	 * @param value the new value of groupProcessInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGroupProcessInd
     */
    public void setGroupProcessInd(String value)
        throws CopyObjectException
    {
        validateString("groupProcessInd", 1, value);
        replaceBytes(309, 310, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public String getRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(310, 311)).trim();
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
        validateString("recordType", 1, value);
        replaceBytes(310, 311, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of origEffectiveDate.
	 * @return the value of origEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigEffectiveDate
     */
    public Date getOrigEffectiveDate()
    {
        return getDate(311, 319);
    }
    	
    /**
     * Set the value of origEffectiveDate.
	 * @param value the new value of origEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrigEffectiveDate
     */
    public void setOrigEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("origEffectiveDate", 311, 319, value);
    }
    
    /**
     * Get the value of historyProcessDate.
	 * @return the value of historyProcessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryProcessDate
     */
    public Date getHistoryProcessDate()
    {
        return getDate(319, 327);
    }
    	
    /**
     * Set the value of historyProcessDate.
	 * @param value the new value of historyProcessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryProcessDate
     */
    public void setHistoryProcessDate(Date value)
        throws CopyObjectException
    {
        setDate("historyProcessDate", 319, 327, value);
    }
    
    /**
     * Get the value of roleCode.
	 * @return the value of roleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRoleCode
     */
    public String getRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(327, 329)).trim();
    }
    	
    /**
     * Set the value of roleCode.
	 * @param value the new value of roleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRoleCode
     */
    public void setRoleCode(String value)
        throws CopyObjectException
    {
        validateString("roleCode", 2, value);
        replaceBytes(327, 329, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of signingAgent.
	 * @return the value of signingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSigningAgent
     */
    public String getSigningAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(329, 339)).trim();
    }
    	
    /**
     * Set the value of signingAgent.
	 * @param value the new value of signingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSigningAgent
     */
    public void setSigningAgent(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("signingAgent", 10, value);
        replaceBytes(329, 339, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(339, 347);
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
        setDate("effectiveDate", 339, 347, value);
    }
    
    /**
     * Get the value of enteredName.
	 * @return the value of enteredName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEnteredName
     */
    public String getEnteredName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(347, 427)).trim();
    }
    	
    /**
     * Set the value of enteredName.
	 * @param value the new value of enteredName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEnteredName
     */
    public void setEnteredName(String value)
        throws CopyObjectException
    {
        validateString("enteredName", 80, value);
        replaceBytes(347, 427, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of enteredFirstName.
	 * @return the value of enteredFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEnteredFirstName
     */
    public String getEnteredFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(427, 452)).trim();
    }
    	
    /**
     * Set the value of enteredFirstName.
	 * @param value the new value of enteredFirstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEnteredFirstName
     */
    public void setEnteredFirstName(String value)
        throws CopyObjectException
    {
        validateString("enteredFirstName", 25, value);
        replaceBytes(427, 452, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of enteredRecordType.
	 * @return the value of enteredRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEnteredRecordType
     */
    public String getEnteredRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(452, 453)).trim();
    }
    	
    /**
     * Set the value of enteredRecordType.
	 * @param value the new value of enteredRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEnteredRecordType
     */
    public void setEnteredRecordType(String value)
        throws CopyObjectException
    {
        validateString("enteredRecordType", 1, value);
        replaceBytes(452, 453, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of alfaNameKey.
	 * @return the value of alfaNameKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAlfaNameKey
     */
    public String getAlfaNameKey()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(453, 533)).trim();
    }
    	
    /**
     * Set the value of alfaNameKey.
	 * @param value the new value of alfaNameKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAlfaNameKey
     */
    public void setAlfaNameKey(String value)
        throws CopyObjectException
    {
        validateString("alfaNameKey", 80, value);
        replaceBytes(453, 533, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of errorCode.
	 * @return the value of errorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorCode
     */
    public String getErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(533, 537)).trim();
    }
    	
    /**
     * Set the value of errorCode.
	 * @param value the new value of errorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorCode
     */
    public void setErrorCode(String value)
        throws CopyObjectException
    {
        validateString("errorCode", 4, value);
        replaceBytes(533, 537, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of groupProcInd.
	 * @return the value of groupProcInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupProcInd
     */
    public String getGroupProcInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(537, 538)).trim();
    }
    	
    /**
     * Set the value of groupProcInd.
	 * @param value the new value of groupProcInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGroupProcInd
     */
    public void setGroupProcInd(String value)
        throws CopyObjectException
    {
        validateString("groupProcInd", 1, value);
        replaceBytes(537, 538, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of dateProcessed.
	 * @return the value of dateProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDateProcessed
     */
    public Long getDateProcessed()
    {
        return new Long(convertFromHost(Converter.PACKED, 4, 0, getBytes(538, 542)));
    }
    	
    /**
     * Set the value of dateProcessed.
	 * @param value the new value of dateProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDateProcessed
     */
    public void setDateProcessed(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("dateProcessed", 4, 0, value);
        replaceBytes(538, 542, convertToHost(Converter.PACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of timeProcessed.
	 * @return the value of timeProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeProcessed
     */
    public Long getTimeProcessed()
    {
        return new Long(convertFromHost(Converter.PACKED, 4, 0, getBytes(542, 546)));
    }
    	
    /**
     * Set the value of timeProcessed.
	 * @param value the new value of timeProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeProcessed
     */
    public void setTimeProcessed(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("timeProcessed", 4, 0, value);
        replaceBytes(542, 546, convertToHost(Converter.PACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of originatorCode.
	 * @return the value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginatorCode
     */
    public String getOriginatorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(546, 554)).trim();
    }
    	
    /**
     * Set the value of originatorCode.
	 * @param value the new value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginatorCode
     */
    public void setOriginatorCode(String value)
        throws CopyObjectException
    {
        validateString("originatorCode", 8, value);
        replaceBytes(546, 554, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of deletedRevisedInd.
	 * @return the value of deletedRevisedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeletedRevisedInd
     */
    public String getDeletedRevisedInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(554, 555)).trim();
    }
    	
    /**
     * Set the value of deletedRevisedInd.
	 * @param value the new value of deletedRevisedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeletedRevisedInd
     */
    public void setDeletedRevisedInd(String value)
        throws CopyObjectException
    {
        validateString("deletedRevisedInd", 1, value);
        replaceBytes(554, 555, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of moreIndicator.
	 * @return the value of moreIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMoreIndicator
     */
    public String getMoreIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(555, 556)).trim();
    }
    	
    /**
     * Set the value of moreIndicator.
	 * @param value the new value of moreIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMoreIndicator
     */
    public void setMoreIndicator(String value)
        throws CopyObjectException
    {
        validateString("moreIndicator", 1, value);
        replaceBytes(555, 556, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of previousIndicator.
	 * @return the value of previousIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPreviousIndicator
     */
    public String getPreviousIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(556, 557)).trim();
    }
    	
    /**
     * Set the value of previousIndicator.
	 * @param value the new value of previousIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPreviousIndicator
     */
    public void setPreviousIndicator(String value)
        throws CopyObjectException
    {
        validateString("previousIndicator", 1, value);
        replaceBytes(556, 557, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nextInquiryRetrievalKey.
	 * @return the value of nextInquiryRetrievalKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextInquiryRetrievalKey
     */
    public byte[] getNextInquiryRetrievalKey()
    {
        return getBytes(557, 657);
    }
    	
    /**
     * Set the value of nextInquiryRetrievalKey.
	 * @param value the new value of nextInquiryRetrievalKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextInquiryRetrievalKey
     */
    public void setNextInquiryRetrievalKey(byte[] value)
        throws CopyObjectException
    {
            replaceBytes(557, 657, value);
    }
    
    /**
     * Get the value of payHoldIndicator.
	 * @return the value of payHoldIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayHoldIndicator
     */
    public String getPayHoldIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(657, 658)).trim();
    }
    	
    /**
     * Set the value of payHoldIndicator.
	 * @param value the new value of payHoldIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayHoldIndicator
     */
    public void setPayHoldIndicator(String value)
        throws CopyObjectException
    {
        validateString("payHoldIndicator", 1, value);
        replaceBytes(657, 658, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of goalLevel.
	 * @return the value of goalLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGoalLevel
     */
    public String getGoalLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(658, 660)).trim();
    }
    	
    /**
     * Set the value of goalLevel.
	 * @param value the new value of goalLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGoalLevel
     */
    public void setGoalLevel(String value)
        throws CopyObjectException
    {
        validateString("goalLevel", 2, value);
        replaceBytes(658, 660, convertToHost(Converter.ALPHANUM, 2, 0, value));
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
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "MasterId", detailList);
        addDetail(prefix, "AgencyId", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "StatCompCode", detailList);
        addDetail(prefix, "PplusDateKey", detailList);
        addDetail(prefix, "PplusPolNum", detailList);
        addDetail(prefix, "ProducerGrp", detailList);
        addDetail(prefix, "PayeeTaxId", detailList);
        addDetail(prefix, "PayeeSufix", detailList);
        addDetail(prefix, "ContractType", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "LicenseType", detailList);
        addDetail(prefix, "LicenseNumber", detailList);
        addDetail(prefix, "PplusPayFrequency", detailList);
        addDetail(prefix, "PplusDcWritingAgent", detailList);
        addDetail(prefix, "WritingAgentProfile", detailList);
        addDetail(prefix, "TranslNumber", detailList);
        addDetail(prefix, "PplusTermDate", detailList);
        addDetail(prefix, "AddressId", detailList);
        addDetail(prefix, "AddressRecordType", detailList);
        addDetail(prefix, "AddressType", detailList);
        addDetail(prefix, "MasterAgentId", detailList);
        addDetail(prefix, "PlanCode", detailList);
        addDetail(prefix, "HistoryCompanyCode", detailList);
        addDetail(prefix, "HistoryPolicyNumber", detailList);
        addDetail(prefix, "HistoryAgentId", detailList);
        addDetail(prefix, "PolicyFileCode", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "FunctionType", detailList);
        addDetail(prefix, "CoverageSequenceNo", detailList);
        addDetail(prefix, "DcTrx", detailList);
        addDetail(prefix, "StartDate", detailList);
        addDetail(prefix, "EndDate", detailList);
        addDetail(prefix, "Db2TimeStamp", detailList);
        addDetail(prefix, "PplusApptType", detailList);
        addDetail(prefix, "AgentFileCode", detailList);
        addDetail(prefix, "TransId", detailList);
        addDetail(prefix, "HierarchyLevel", detailList);
        addDetail(prefix, "NoteType", detailList);
        addDetail(prefix, "PlanId", detailList);
        addDetail(prefix, "AgentType", detailList);
        addDetail(prefix, "FetchDate", detailList);
        addDetail(prefix, "FetchTime", detailList);
        addDetail(prefix, "GroupProcessInd", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "OrigEffectiveDate", detailList);
        addDetail(prefix, "HistoryProcessDate", detailList);
        addDetail(prefix, "RoleCode", detailList);
        addDetail(prefix, "SigningAgent", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "EnteredName", detailList);
        addDetail(prefix, "EnteredFirstName", detailList);
        addDetail(prefix, "EnteredRecordType", detailList);
        addDetail(prefix, "AlfaNameKey", detailList);
        addDetail(prefix, "ErrorCode", detailList);
        addDetail(prefix, "GroupProcInd", detailList);
        addDetail(prefix, "DateProcessed", detailList);
        addDetail(prefix, "TimeProcessed", detailList);
        addDetail(prefix, "OriginatorCode", detailList);
        addDetail(prefix, "DeletedRevisedInd", detailList);
        addDetail(prefix, "MoreIndicator", detailList);
        addDetail(prefix, "PreviousIndicator", detailList);
        addDetail(prefix, "NextInquiryRetrievalKey", detailList);
        addDetail(prefix, "PayHoldIndicator", detailList);
        addDetail(prefix, "GoalLevel", detailList);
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
        builder.append("MasterId", getMasterId());
        builder.append("AgencyId", getAgencyId());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("StatCompCode", getStatCompCode());
        builder.append("PplusDateKey", getPplusDateKey());
        builder.append("PplusPolNum", getPplusPolNum());
        builder.append("ProducerGrp", getProducerGrp());
        builder.append("PayeeTaxId", getPayeeTaxId());
        builder.append("PayeeSufix", getPayeeSufix());
        builder.append("ContractType", getContractType());
        builder.append("StateCode", getStateCode());
        builder.append("LicenseType", getLicenseType());
        builder.append("LicenseNumber", getLicenseNumber());
        builder.append("PplusPayFrequency", getPplusPayFrequency());
        builder.append("PplusDcWritingAgent", getPplusDcWritingAgent());
        builder.append("WritingAgentProfile", getWritingAgentProfile());
        builder.append("TranslNumber", getTranslNumber());
        builder.append("PplusTermDate", getPplusTermDate());
        builder.append("AddressId", getAddressId());
        builder.append("AddressRecordType", getAddressRecordType());
        builder.append("AddressType", getAddressType());
        builder.append("MasterAgentId", getMasterAgentId());
        builder.append("PlanCode", getPlanCode());
        builder.append("HistoryCompanyCode", getHistoryCompanyCode());
        builder.append("HistoryPolicyNumber", getHistoryPolicyNumber());
        builder.append("HistoryAgentId", getHistoryAgentId());
        builder.append("PolicyFileCode", getPolicyFileCode());
        builder.append("ProcessDate", getProcessDate());
        builder.append("FunctionType", getFunctionType());
        builder.append("CoverageSequenceNo", getCoverageSequenceNo());
        builder.append("DcTrx", getDcTrx());
        builder.append("StartDate", getStartDate());
        builder.append("EndDate", getEndDate());
        builder.append("Db2TimeStamp", getDb2TimeStamp());
        builder.append("PplusApptType", getPplusApptType());
        builder.append("AgentFileCode", getAgentFileCode());
        builder.append("TransId", getTransId());
        builder.append("HierarchyLevel", getHierarchyLevel());
        builder.append("NoteType", getNoteType());
        builder.append("PlanId", getPlanId());
        builder.append("AgentType", getAgentType());
        builder.append("FetchDate", getFetchDate());
        builder.append("FetchTime", getFetchTime());
        builder.append("GroupProcessInd", getGroupProcessInd());
        builder.append("RecordType", getRecordType());
        builder.append("OrigEffectiveDate", getOrigEffectiveDate());
        builder.append("HistoryProcessDate", getHistoryProcessDate());
        builder.append("RoleCode", getRoleCode());
        builder.append("SigningAgent", getSigningAgent());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("EnteredName", getEnteredName());
        builder.append("EnteredFirstName", getEnteredFirstName());
        builder.append("EnteredRecordType", getEnteredRecordType());
        builder.append("AlfaNameKey", getAlfaNameKey());
        builder.append("ErrorCode", getErrorCode());
        builder.append("GroupProcInd", getGroupProcInd());
        builder.append("DateProcessed", getDateProcessed());
        builder.append("TimeProcessed", getTimeProcessed());
        builder.append("OriginatorCode", getOriginatorCode());
        builder.append("DeletedRevisedInd", getDeletedRevisedInd());
        builder.append("MoreIndicator", getMoreIndicator());
        builder.append("PreviousIndicator", getPreviousIndicator());
        builder.append("NextInquiryRetrievalKey", getNextInquiryRetrievalKey());
        builder.append("PayHoldIndicator", getPayHoldIndicator());
        builder.append("GoalLevel", getGoalLevel());
        return builder.toString();
	}
}
