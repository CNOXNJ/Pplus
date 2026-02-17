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

import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateDeferredCommissionArea;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateSalaryAllowanceArea;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateMiscellaneousDeductions;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplatePayInformation;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateAchievementArea;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateAgentECommerceData;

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
public class AgentTemplateCopyObject
    extends CopyObject 
    implements AgentTemplate 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support AgentTemplateDeferredCommissionArea external group. */
    private AgentTemplateDeferredCommissionAreaCopyObject agentTemplateDeferredCommissionAreaCopyObject;
    
    /** Object to support AgentTemplateSalaryAllowanceArea external group. */
    private AgentTemplateSalaryAllowanceAreaCopyObject agentTemplateSalaryAllowanceAreaCopyObject;
  
    /** List to support AgentTemplateMiscellaneousDeductions occurs. */
    private List<AgentTemplateMiscellaneousDeductions> agentTemplateMiscellaneousDeductions;
  
    /** List to support AgentTemplatePayInformation occurs. */
    private List<AgentTemplatePayInformation> agentTemplatePayInformation;
  
    /** List to support AgentTemplateAchievementArea occurs. */
    private List<AgentTemplateAchievementArea> agentTemplateAchievementArea;
    
    /** Object to support AgentTemplateAgentECommerceData external group. */
    private AgentTemplateAgentECommerceDataCopyObject agentTemplateAgentECommerceDataCopyObject;

    /**
	 * Default AgentTemplateCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentTemplateCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[5289];
        try {
            setMasterAgentId("");
            setMasterCompanyCode("");
            setPersonalCompanyCode("");
            setPersonalAgentId("");
            setCompanyCode("");
            setAgentId("");
            setTemplateId("");
            setEffectiveDate(null);
            try {
            	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            setLastChangeOperator("");
            setLastChangeDate(null);
            setLastStatusChangeDate(null);
            setInactiveBeginDate(null);
            setInactiveEndDate(null);
            setAgentStatus("");
            setTaxNumber("");
            setTaxSuffix("");
            setPayeeInd("");
            setInactiveReasonCode("");
            setTerminationReasonCode("");
            setHoldCode("");
            setHoldEffectiveDate(null);
            setLastName("");
            setFirstName("");
            setNamePrefix("");
            setNameSuffix("");
            setMiddleName("");
            setAddressLine1("");
            setAddressLine2("");
            setAddressLine3("");
            setAddressLine4("");
            setAddressLine5("");
            setZipPostalCode("");
            setCountryCode("");
            setSexCode("");
            setBirthDate(null);
            setMprPayNameCode("");
            setPaidThisPeriodInd("");
            replaceBytes(444, 472, convertToHost(Converter.ALPHANUM, 28, 0, ""));
            setCorporateName("");
            setEmployeeInd("");
            setAgencyNumber("");
            setPrimDebitBalEffectDate(null);
            setAdvanceBalance(new Double(0.0));
            setAdvanceInterestRateCode("");
            setAdvanceInterestCalcDate(null);
            setPendingAdvanceBalance(new Double(0.0));
            setPendingAdvanceCredits(new Double(0.0));
            setMaximumAdvanceBalance(new Double(0.0));
            setProtectedCommissionLimit(new Double(0.0));
            setAccountBalance1(new Double(0.0));
            setSecDebitBalEffectDate1(null);
            setPayoffType1("");
            setPayoffRule1("");
            setPayoffDefinition1("");
            setPayoffAmtPct1(new Double(0.0));
            setFrequencyCode1("");
            setNextPayoffDate1(null);
            setLastInterestCalcDate1(null);
            setInterestRateCode1("");
            setAccountBalance2(new Double(0.0));
            setSecDebitBalEffectDate2(null);
            setPayoffType2("");
            setPayoffRule2("");
            setPayoffDefinition2("");
            setPayoffAmtPct2(new Double(0.0));
            setFrequencyCode2("");
            setNextPayoffDate2(null);
            setLastInterestCalcDate2(null);
            setInterestRateCode2("");
            agentTemplateDeferredCommissionAreaCopyObject = new AgentTemplateDeferredCommissionAreaCopyObject();
            replaceBytes(689, 721, agentTemplateDeferredCommissionAreaCopyObject.toBytes());
            agentTemplateSalaryAllowanceAreaCopyObject = new AgentTemplateSalaryAllowanceAreaCopyObject();
            replaceBytes(721, 755, agentTemplateSalaryAllowanceAreaCopyObject.toBytes());
            agentTemplateMiscellaneousDeductions = new FixedSizeArrayList<AgentTemplateMiscellaneousDeductions>(10);
            AgentTemplateMiscellaneousDeductionsCopyObject agentTemplateMiscellaneousDeductionsCopyObject = new AgentTemplateMiscellaneousDeductionsCopyObject();
            for (int i=0; i<10; i++) {
                int start = 755 + (i * 54);
                int end = start + 54;
                replaceBytes(start, end, agentTemplateMiscellaneousDeductionsCopyObject.toBytes());
            }
            setLastActivityDate(null);
            agentTemplatePayInformation = new FixedSizeArrayList<AgentTemplatePayInformation>(5);
            AgentTemplatePayInformationCopyObject agentTemplatePayInformationCopyObject = new AgentTemplatePayInformationCopyObject();
            for (int i=0; i<5; i++) {
                int start = 1303 + (i * 36);
                int end = start + 36;
                replaceBytes(start, end, agentTemplatePayInformationCopyObject.toBytes());
            }
            setTransitRoutingNumber("");
            setAccountNumber("");
            setPayNameCode("");
            setPayAddrCode("");
            agentTemplateAchievementArea = new FixedSizeArrayList<AgentTemplateAchievementArea>(15);
            AgentTemplateAchievementAreaCopyObject agentTemplateAchievementAreaCopyObject = new AgentTemplateAchievementAreaCopyObject();
            for (int i=0; i<15; i++) {
                int start = 1514 + (i * 10);
                int end = start + 10;
                replaceBytes(start, end, agentTemplateAchievementAreaCopyObject.toBytes());
            }
            setUserArea1("");
            setUserArea2("");
            setCorpTaxNumber("");
            setCorpTaxSuffix("");
            setPendPrimAcctAdjustments(new Double(0.0));
            setNetCommissionInd("");
            setNetCommEligibilityDate(null);
            setRetainedCommBalance(new Double(0.0));
            setMinCheckOverride(new Double(0.0));
            setMinCheckOverrideInd("");
            setNextFileCode(new Long(0));
            setRegionCode("");
            setSsnVerifyInd("");
            setTermAlert("");
            setAgentAprCount(new Long(0));
            setAgentType("");
            setOverCtrNumber("");
            agentTemplateAgentECommerceDataCopyObject = new AgentTemplateAgentECommerceDataCopyObject();
            replaceBytes(1851, 5111, agentTemplateAgentECommerceDataCopyObject.toBytes());
            setPrefProdEffDate(null);
            setPrefProdInd("");
            setTimeStamp("");
            setCrdNumber("");
            setNasdLastVerDate(null);
            setFieldLocation("");
            setTemplateInd("");
            setAccountType("");
            setStatementInd("");
            setOriginalCompCode("");
            setMaxPolAdvAmt(new Double(0.0));
            setDistributionTblTermInd("");
            setServiceDate(null);
            setEoPolicyNumber("");
            setEoEffectiveDate(null);
            setEoEndDate(null);
            setNationalProdNo("");
            setDoNotMail("");
            setNationalProducerNumber("");
            setEntityId("");
            setRevertBalanceTo("");
            setSalesForceId("");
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
            setCompanyCode(getDefaultString("companyCode", AgentTemplate.class));
            setHoldCode(getDefaultString("holdCode", AgentTemplate.class));
            setCountryCode(getDefaultString("countryCode", AgentTemplate.class));
            setAdvanceInterestRateCode(getDefaultString("advanceInterestRateCode", AgentTemplate.class));
            agentTemplateDeferredCommissionAreaCopyObject.init(userContext);
            replaceBytes(689, 721, agentTemplateDeferredCommissionAreaCopyObject.toBytes());
            agentTemplateSalaryAllowanceAreaCopyObject.init(userContext);
            replaceBytes(721, 755, agentTemplateSalaryAllowanceAreaCopyObject.toBytes());
            //bypass occurs group agentTemplateMiscellaneousDeductions
            //bypass occurs group agentTemplatePayInformation
            //bypass occurs group agentTemplateAchievementArea
            setRegionCode(getDefaultString("regionCode", AgentTemplate.class));
            setAgentType(getDefaultString("agentType", AgentTemplate.class));
            agentTemplateAgentECommerceDataCopyObject.init(userContext);
            replaceBytes(1851, 5111, agentTemplateAgentECommerceDataCopyObject.toBytes());
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentTemplateCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentTemplateCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 5289)
            throw new CopyObjectException("Invalid length for AgentTemplate copybook, length must be less than 5289 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentTemplateDeferredCommissionAreaCopyObject = new AgentTemplateDeferredCommissionAreaCopyObject(userContext, getBytes(689, 721));
        agentTemplateSalaryAllowanceAreaCopyObject = new AgentTemplateSalaryAllowanceAreaCopyObject(userContext, getBytes(721, 755));
        agentTemplateMiscellaneousDeductions = new FixedSizeArrayList<AgentTemplateMiscellaneousDeductions>(10);
        for (int i=0; i<10; i++) {
            int start = 755 + (i * 54);
            int end = start + 54;
            AgentTemplateMiscellaneousDeductionsCopyObject agentTemplateMiscellaneousDeductionsCopyObject = new AgentTemplateMiscellaneousDeductionsCopyObject(userContext, getBytes(start, end));
            if (agentTemplateMiscellaneousDeductionsCopyObject.isAgentTemplateMiscellaneousDeductionsPopulated())
                agentTemplateMiscellaneousDeductions.add(agentTemplateMiscellaneousDeductionsCopyObject);
            else
                break;
        }
        agentTemplatePayInformation = new FixedSizeArrayList<AgentTemplatePayInformation>(5);
        for (int i=0; i<5; i++) {
            int start = 1303 + (i * 36);
            int end = start + 36;
            AgentTemplatePayInformationCopyObject agentTemplatePayInformationCopyObject = new AgentTemplatePayInformationCopyObject(userContext, getBytes(start, end));
            if (agentTemplatePayInformationCopyObject.isAgentTemplatePayInformationPopulated())
                agentTemplatePayInformation.add(agentTemplatePayInformationCopyObject);
            else
                break;
        }
        agentTemplateAchievementArea = new FixedSizeArrayList<AgentTemplateAchievementArea>(15);
        for (int i=0; i<15; i++) {
            int start = 1514 + (i * 10);
            int end = start + 10;
            AgentTemplateAchievementAreaCopyObject agentTemplateAchievementAreaCopyObject = new AgentTemplateAchievementAreaCopyObject(userContext, getBytes(start, end));
            if (agentTemplateAchievementAreaCopyObject.isAgentTemplateAchievementAreaPopulated())
                agentTemplateAchievementArea.add(agentTemplateAchievementAreaCopyObject);
            else
                break;
        }
        agentTemplateAgentECommerceDataCopyObject = new AgentTemplateAgentECommerceDataCopyObject(userContext, getBytes(1851, 5111));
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
        replaceBytes(689, 721, agentTemplateDeferredCommissionAreaCopyObject.toBytes());
        replaceBytes(721, 755, agentTemplateSalaryAllowanceAreaCopyObject.toBytes());
        for (int i=0; i<agentTemplateMiscellaneousDeductions.size(); i++) {
            int start = 755 + (i * 54);
            int end = start + 54;
            replaceBytes(start, end, ((AgentTemplateMiscellaneousDeductionsCopyObject)agentTemplateMiscellaneousDeductions.get(i)).toBytes());
        }
        
        AgentTemplateMiscellaneousDeductionsCopyObject agentTemplateMiscellaneousDeductionsCopyObject = new AgentTemplateMiscellaneousDeductionsCopyObject();
        for (int i=agentTemplateMiscellaneousDeductions.size(); i<10; i++) {
            int start = 755 + (i * 54);
            int end = start + 54;
            replaceBytes(start, end, agentTemplateMiscellaneousDeductionsCopyObject.toBytes());
        }
        for (int i=0; i<agentTemplatePayInformation.size(); i++) {
            int start = 1303 + (i * 36);
            int end = start + 36;
            replaceBytes(start, end, ((AgentTemplatePayInformationCopyObject)agentTemplatePayInformation.get(i)).toBytes());
        }
        
        AgentTemplatePayInformationCopyObject agentTemplatePayInformationCopyObject = new AgentTemplatePayInformationCopyObject();
        for (int i=agentTemplatePayInformation.size(); i<5; i++) {
            int start = 1303 + (i * 36);
            int end = start + 36;
            replaceBytes(start, end, agentTemplatePayInformationCopyObject.toBytes());
        }
        for (int i=0; i<agentTemplateAchievementArea.size(); i++) {
            int start = 1514 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, ((AgentTemplateAchievementAreaCopyObject)agentTemplateAchievementArea.get(i)).toBytes());
        }
        
        AgentTemplateAchievementAreaCopyObject agentTemplateAchievementAreaCopyObject = new AgentTemplateAchievementAreaCopyObject();
        for (int i=agentTemplateAchievementArea.size(); i<15; i++) {
            int start = 1514 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, agentTemplateAchievementAreaCopyObject.toBytes());
        }
        replaceBytes(1851, 5111, agentTemplateAgentECommerceDataCopyObject.toBytes());
        return bytes;
    }
    
    /**
     * Get the value of masterAgentId.
	 * @return the value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterAgentId
     */
    public String getMasterAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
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
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of masterCompanyCode.
	 * @return the value of masterCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterCompanyCode
     */
    public String getMasterCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of masterCompanyCode.
	 * @param value the new value of masterCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterCompanyCode
     */
    public void setMasterCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("masterCompanyCode", 3, value);
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of personalCompanyCode.
	 * @return the value of personalCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPersonalCompanyCode
     */
    public String getPersonalCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of personalCompanyCode.
	 * @param value the new value of personalCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPersonalCompanyCode
     */
    public void setPersonalCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("personalCompanyCode", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of personalAgentId.
	 * @return the value of personalAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPersonalAgentId
     */
    public String getPersonalAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(16, 26)).trim();
    }
    	
    /**
     * Set the value of personalAgentId.
	 * @param value the new value of personalAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPersonalAgentId
     */
    public void setPersonalAgentId(String value)
        throws CopyObjectException
    {
        validateString("personalAgentId", 10, value);
        replaceBytes(16, 26, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(26, 29)).trim();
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
        replaceBytes(26, 29, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(29, 39)).trim();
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
        replaceBytes(29, 39, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of templateId.
	 * @return the value of templateId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateId
     */
    public String getTemplateId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(39, 49)).trim();
    }
    	
    /**
     * Set the value of templateId.
	 * @param value the new value of templateId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateId
     */
    public void setTemplateId(String value)
        throws CopyObjectException
    {
        validateString("templateId", 10, value);
        replaceBytes(39, 49, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(49, 57);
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
        setDate("effectiveDate", 49, 57, value);
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(57, 65);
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
        setDate("terminationDate", 57, 65, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(65, 73)).trim();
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
        replaceBytes(65, 73, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(73, 81);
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
        setDate("lastChangeDate", 73, 81, value);
    }
    
    /**
     * Get the value of lastStatusChangeDate.
	 * @return the value of lastStatusChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastStatusChangeDate
     */
    public Date getLastStatusChangeDate()
    {
        return getDate(81, 89);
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
        setDate("lastStatusChangeDate", 81, 89, value);
    }
    
    /**
     * Get the value of inactiveBeginDate.
	 * @return the value of inactiveBeginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInactiveBeginDate
     */
    public Date getInactiveBeginDate()
    {
        return getDate(89, 97);
    }
    	
    /**
     * Set the value of inactiveBeginDate.
	 * @param value the new value of inactiveBeginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInactiveBeginDate
     */
    public void setInactiveBeginDate(Date value)
        throws CopyObjectException
    {
        setDate("inactiveBeginDate", 89, 97, value);
    }
    
    /**
     * Get the value of inactiveEndDate.
	 * @return the value of inactiveEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInactiveEndDate
     */
    public Date getInactiveEndDate()
    {
        return getDate(97, 105);
    }
    	
    /**
     * Set the value of inactiveEndDate.
	 * @param value the new value of inactiveEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInactiveEndDate
     */
    public void setInactiveEndDate(Date value)
        throws CopyObjectException
    {
        setDate("inactiveEndDate", 97, 105, value);
    }
    
    /**
     * Get the value of agentStatus.
	 * @return the value of agentStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentStatus
     */
    public String getAgentStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(105, 106)).trim();
    }
    	
    /**
     * Set the value of agentStatus.
	 * @param value the new value of agentStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentStatus
     */
    public void setAgentStatus(String value)
        throws CopyObjectException
    {
        validateString("agentStatus", 1, value);
        replaceBytes(105, 106, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of taxNumber.
	 * @return the value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxNumber
     */
    public String getTaxNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(106, 121)).trim();
    }
    	
    /**
     * Set the value of taxNumber.
	 * @param value the new value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxNumber
     */
    public void setTaxNumber(String value)
        throws CopyObjectException
    {
        validateString("taxNumber", 15, value);
        replaceBytes(106, 121, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of taxSuffix.
	 * @return the value of taxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxSuffix
     */
    public String getTaxSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(121, 122)).trim();
    }
    	
    /**
     * Set the value of taxSuffix.
	 * @param value the new value of taxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxSuffix
     */
    public void setTaxSuffix(String value)
        throws CopyObjectException
    {
        validateString("taxSuffix", 1, value);
        replaceBytes(121, 122, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payeeInd.
	 * @return the value of payeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeInd
     */
    public String getPayeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(122, 123)).trim();
    }
    	
    /**
     * Set the value of payeeInd.
	 * @param value the new value of payeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeInd
     */
    public void setPayeeInd(String value)
        throws CopyObjectException
    {
        validateString("payeeInd", 1, value);
        replaceBytes(122, 123, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of inactiveReasonCode.
	 * @return the value of inactiveReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInactiveReasonCode
     */
    public String getInactiveReasonCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(123, 125)).trim();
    }
    	
    /**
     * Set the value of inactiveReasonCode.
	 * @param value the new value of inactiveReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInactiveReasonCode
     */
    public void setInactiveReasonCode(String value)
        throws CopyObjectException
    {
        validateString("inactiveReasonCode", 2, value);
        replaceBytes(123, 125, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of terminationReasonCode.
	 * @return the value of terminationReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationReasonCode
     */
    public String getTerminationReasonCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(125, 127)).trim();
    }
    	
    /**
     * Set the value of terminationReasonCode.
	 * @param value the new value of terminationReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationReasonCode
     */
    public void setTerminationReasonCode(String value)
        throws CopyObjectException
    {
        validateString("terminationReasonCode", 2, value);
        replaceBytes(125, 127, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of holdCode.
	 * @return the value of holdCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHoldCode
     */
    public String getHoldCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(127, 128)).trim();
    }
    	
    /**
     * Set the value of holdCode.
	 * @param value the new value of holdCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHoldCode
     */
    public void setHoldCode(String value)
        throws CopyObjectException
    {
        validateString("holdCode", 1, value);
        replaceBytes(127, 128, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of holdEffectiveDate.
	 * @return the value of holdEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHoldEffectiveDate
     */
    public Date getHoldEffectiveDate()
    {
        return getDate(128, 136);
    }
    	
    /**
     * Set the value of holdEffectiveDate.
	 * @param value the new value of holdEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHoldEffectiveDate
     */
    public void setHoldEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("holdEffectiveDate", 128, 136, value);
    }
    
    /**
     * Get the value of lastName.
	 * @return the value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastName
     */
    public String getLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(136, 171)).trim();
    }
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastName
     */
    public void setLastName(String value)
        throws CopyObjectException
    {
        validateString("lastName", 35, value);
        replaceBytes(136, 171, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of firstName.
	 * @return the value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstName
     */
    public String getFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(171, 196)).trim();
    }
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstName
     */
    public void setFirstName(String value)
        throws CopyObjectException
    {
        validateString("firstName", 25, value);
        replaceBytes(171, 196, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of namePrefix.
	 * @return the value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNamePrefix
     */
    public String getNamePrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(196, 206)).trim();
    }
    	
    /**
     * Set the value of namePrefix.
	 * @param value the new value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNamePrefix
     */
    public void setNamePrefix(String value)
        throws CopyObjectException
    {
        validateString("namePrefix", 10, value);
        replaceBytes(196, 206, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of nameSuffix.
	 * @return the value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameSuffix
     */
    public String getNameSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(206, 216)).trim();
    }
    	
    /**
     * Set the value of nameSuffix.
	 * @param value the new value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNameSuffix
     */
    public void setNameSuffix(String value)
        throws CopyObjectException
    {
        validateString("nameSuffix", 10, value);
        replaceBytes(206, 216, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of middleName.
	 * @return the value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiddleName
     */
    public String getMiddleName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(216, 241)).trim();
    }
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value)
        throws CopyObjectException
    {
        validateString("middleName", 25, value);
        replaceBytes(216, 241, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of addressLine1.
	 * @return the value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1
     */
    public String getAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(241, 276)).trim();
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
        replaceBytes(241, 276, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine2.
	 * @return the value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2
     */
    public String getAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(276, 311)).trim();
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
        replaceBytes(276, 311, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine3.
	 * @return the value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3
     */
    public String getAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(311, 346)).trim();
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
        replaceBytes(311, 346, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine4.
	 * @return the value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4
     */
    public String getAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(346, 381)).trim();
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
        replaceBytes(346, 381, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine5.
	 * @return the value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine5
     */
    public String getAddressLine5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(381, 416)).trim();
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
        replaceBytes(381, 416, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of cityCode.
	 * @return the value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCode
     */
    public String getCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(381, 411)).trim();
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
        replaceBytes(381, 411, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(411, 414)).trim();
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
        replaceBytes(411, 414, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of zipPostalCode.
	 * @return the value of zipPostalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPostalCode
     */
    public String getZipPostalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(416, 431)).trim();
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
        replaceBytes(416, 431, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of zipPrefix.
	 * @return the value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPrefix
     */
    public String getZipPrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(416, 421)).trim();
    }
    	
    /**
     * Set the value of zipPrefix.
	 * @param value the new value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPrefix
     */
    public void setZipPrefix(String value)
        throws CopyObjectException
    {
        validateString("zipPrefix", 5, value);
        replaceBytes(416, 421, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of zipSuffix.
	 * @return the value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipSuffix
     */
    public String getZipSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(421, 425)).trim();
    }
    	
    /**
     * Set the value of zipSuffix.
	 * @param value the new value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipSuffix
     */
    public void setZipSuffix(String value)
        throws CopyObjectException
    {
        validateString("zipSuffix", 4, value);
        replaceBytes(421, 425, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(431, 433)).trim();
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
        replaceBytes(431, 433, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of sexCode.
	 * @return the value of sexCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSexCode
     */
    public String getSexCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(433, 434)).trim();
    }
    	
    /**
     * Set the value of sexCode.
	 * @param value the new value of sexCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSexCode
     */
    public void setSexCode(String value)
        throws CopyObjectException
    {
        validateString("sexCode", 1, value);
        replaceBytes(433, 434, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of birthDate.
	 * @return the value of birthDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBirthDate
     */
    public Date getBirthDate()
    {
        return getDate(434, 442);
    }
    	
    /**
     * Set the value of birthDate.
	 * @param value the new value of birthDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBirthDate
     */
    public void setBirthDate(Date value)
        throws CopyObjectException
    {
        setDate("birthDate", 434, 442, value);
    }
    
    /**
     * Get the value of mprPayNameCode.
	 * @return the value of mprPayNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMprPayNameCode
     */
    public String getMprPayNameCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(442, 443)).trim();
    }
    	
    /**
     * Set the value of mprPayNameCode.
	 * @param value the new value of mprPayNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMprPayNameCode
     */
    public void setMprPayNameCode(String value)
        throws CopyObjectException
    {
        validateString("mprPayNameCode", 1, value);
        replaceBytes(442, 443, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of paidThisPeriodInd.
	 * @return the value of paidThisPeriodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidThisPeriodInd
     */
    public String getPaidThisPeriodInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(443, 444)).trim();
    }
    	
    /**
     * Set the value of paidThisPeriodInd.
	 * @param value the new value of paidThisPeriodInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidThisPeriodInd
     */
    public void setPaidThisPeriodInd(String value)
        throws CopyObjectException
    {
        validateString("paidThisPeriodInd", 1, value);
        replaceBytes(443, 444, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of corporateName.
	 * @return the value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorporateName
     */
    public String getCorporateName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(472, 552)).trim();
    }
    	
    /**
     * Set the value of corporateName.
	 * @param value the new value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorporateName
     */
    public void setCorporateName(String value)
        throws CopyObjectException
    {
        validateString("corporateName", 80, value);
        replaceBytes(472, 552, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of employeeInd.
	 * @return the value of employeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEmployeeInd
     */
    public String getEmployeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(552, 553)).trim();
    }
    	
    /**
     * Set the value of employeeInd.
	 * @param value the new value of employeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEmployeeInd
     */
    public void setEmployeeInd(String value)
        throws CopyObjectException
    {
        validateString("employeeInd", 1, value);
        replaceBytes(552, 553, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(553, 559)).trim();
    }
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyNumber", 6, value);
        replaceBytes(553, 559, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of primDebitBalEffectDate.
	 * @return the value of primDebitBalEffectDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrimDebitBalEffectDate
     */
    public Date getPrimDebitBalEffectDate()
    {
        return getDate(559, 567);
    }
    	
    /**
     * Set the value of primDebitBalEffectDate.
	 * @param value the new value of primDebitBalEffectDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrimDebitBalEffectDate
     */
    public void setPrimDebitBalEffectDate(Date value)
        throws CopyObjectException
    {
        setDate("primDebitBalEffectDate", 559, 567, value);
    }
    
    /**
     * Get the value of advanceBalance.
	 * @return the value of advanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceBalance
     */
    public Double getAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(567, 573)));
    }
    	
    /**
     * Set the value of advanceBalance.
	 * @param value the new value of advanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceBalance
     */
    public void setAdvanceBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("advanceBalance", 6, 2, value);
        replaceBytes(567, 573, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advanceInterestRateCode.
	 * @return the value of advanceInterestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceInterestRateCode
     */
    public String getAdvanceInterestRateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(573, 575)).trim();
    }
    	
    /**
     * Set the value of advanceInterestRateCode.
	 * @param value the new value of advanceInterestRateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceInterestRateCode
     */
    public void setAdvanceInterestRateCode(String value)
        throws CopyObjectException
    {
        validateString("advanceInterestRateCode", 2, value);
        replaceBytes(573, 575, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of advanceInterestCalcDate.
	 * @return the value of advanceInterestCalcDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceInterestCalcDate
     */
    public Date getAdvanceInterestCalcDate()
    {
        return getDate(575, 583);
    }
    	
    /**
     * Set the value of advanceInterestCalcDate.
	 * @param value the new value of advanceInterestCalcDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceInterestCalcDate
     */
    public void setAdvanceInterestCalcDate(Date value)
        throws CopyObjectException
    {
        setDate("advanceInterestCalcDate", 575, 583, value);
    }
    
    /**
     * Get the value of pendingAdvanceBalance.
	 * @return the value of pendingAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPendingAdvanceBalance
     */
    public Double getPendingAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(583, 589)));
    }
    	
    /**
     * Set the value of pendingAdvanceBalance.
	 * @param value the new value of pendingAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPendingAdvanceBalance
     */
    public void setPendingAdvanceBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("pendingAdvanceBalance", 6, 2, value);
        replaceBytes(583, 589, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of pendingAdvanceCredits.
	 * @return the value of pendingAdvanceCredits.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPendingAdvanceCredits
     */
    public Double getPendingAdvanceCredits()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(589, 595)));
    }
    	
    /**
     * Set the value of pendingAdvanceCredits.
	 * @param value the new value of pendingAdvanceCredits.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPendingAdvanceCredits
     */
    public void setPendingAdvanceCredits(Double value)
        throws CopyObjectException
    {
        validateDouble("pendingAdvanceCredits", 6, 2, value);
        replaceBytes(589, 595, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of maximumAdvanceBalance.
	 * @return the value of maximumAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaximumAdvanceBalance
     */
    public Double getMaximumAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(595, 601)));
    }
    	
    /**
     * Set the value of maximumAdvanceBalance.
	 * @param value the new value of maximumAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaximumAdvanceBalance
     */
    public void setMaximumAdvanceBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("maximumAdvanceBalance", 6, 2, value);
        replaceBytes(595, 601, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of protectedCommissionLimit.
	 * @return the value of protectedCommissionLimit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProtectedCommissionLimit
     */
    public Double getProtectedCommissionLimit()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(601, 607)));
    }
    	
    /**
     * Set the value of protectedCommissionLimit.
	 * @param value the new value of protectedCommissionLimit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProtectedCommissionLimit
     */
    public void setProtectedCommissionLimit(Double value)
        throws CopyObjectException
    {
        validateDouble("protectedCommissionLimit", 6, 2, value);
        replaceBytes(601, 607, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of accountBalance1.
	 * @return the value of accountBalance1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountBalance1
     */
    public Double getAccountBalance1()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(607, 613)));
    }
    	
    /**
     * Set the value of accountBalance1.
	 * @param value the new value of accountBalance1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountBalance1
     */
    public void setAccountBalance1(Double value)
        throws CopyObjectException
    {
        validateDouble("accountBalance1", 6, 2, value);
        replaceBytes(607, 613, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of secDebitBalEffectDate1.
	 * @return the value of secDebitBalEffectDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecDebitBalEffectDate1
     */
    public Date getSecDebitBalEffectDate1()
    {
        return getDate(613, 621);
    }
    	
    /**
     * Set the value of secDebitBalEffectDate1.
	 * @param value the new value of secDebitBalEffectDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecDebitBalEffectDate1
     */
    public void setSecDebitBalEffectDate1(Date value)
        throws CopyObjectException
    {
        setDate("secDebitBalEffectDate1", 613, 621, value);
    }
    
    /**
     * Get the value of payoffType1.
	 * @return the value of payoffType1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffType1
     */
    public String getPayoffType1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(621, 622)).trim();
    }
    	
    /**
     * Set the value of payoffType1.
	 * @param value the new value of payoffType1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffType1
     */
    public void setPayoffType1(String value)
        throws CopyObjectException
    {
        validateString("payoffType1", 1, value);
        replaceBytes(621, 622, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffRule1.
	 * @return the value of payoffRule1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffRule1
     */
    public String getPayoffRule1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(622, 623)).trim();
    }
    	
    /**
     * Set the value of payoffRule1.
	 * @param value the new value of payoffRule1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffRule1
     */
    public void setPayoffRule1(String value)
        throws CopyObjectException
    {
        validateString("payoffRule1", 1, value);
        replaceBytes(622, 623, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffDefinition1.
	 * @return the value of payoffDefinition1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffDefinition1
     */
    public String getPayoffDefinition1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(623, 624)).trim();
    }
    	
    /**
     * Set the value of payoffDefinition1.
	 * @param value the new value of payoffDefinition1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffDefinition1
     */
    public void setPayoffDefinition1(String value)
        throws CopyObjectException
    {
        validateString("payoffDefinition1", 1, value);
        replaceBytes(623, 624, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffAmtPct1.
	 * @return the value of payoffAmtPct1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffAmtPct1
     */
    public Double getPayoffAmtPct1()
    {
        return new Double(convertFromHost(Converter.SPACKED, 4, 2, getBytes(624, 628)));
    }
    	
    /**
     * Set the value of payoffAmtPct1.
	 * @param value the new value of payoffAmtPct1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffAmtPct1
     */
    public void setPayoffAmtPct1(Double value)
        throws CopyObjectException
    {
        validateDouble("payoffAmtPct1", 4, 2, value);
        replaceBytes(624, 628, convertToHost(Converter.SPACKED, 4, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of frequencyCode1.
	 * @return the value of frequencyCode1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCode1
     */
    public String getFrequencyCode1()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(628, 630)).trim();
    }
    	
    /**
     * Set the value of frequencyCode1.
	 * @param value the new value of frequencyCode1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyCode1
     */
    public void setFrequencyCode1(String value)
        throws CopyObjectException
    {
        validateString("frequencyCode1", 2, value);
        replaceBytes(628, 630, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of nextPayoffDate1.
	 * @return the value of nextPayoffDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextPayoffDate1
     */
    public Date getNextPayoffDate1()
    {
        return getDate(630, 638);
    }
    	
    /**
     * Set the value of nextPayoffDate1.
	 * @param value the new value of nextPayoffDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextPayoffDate1
     */
    public void setNextPayoffDate1(Date value)
        throws CopyObjectException
    {
        setDate("nextPayoffDate1", 630, 638, value);
    }
    
    /**
     * Get the value of lastInterestCalcDate1.
	 * @return the value of lastInterestCalcDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastInterestCalcDate1
     */
    public Date getLastInterestCalcDate1()
    {
        return getDate(638, 646);
    }
    	
    /**
     * Set the value of lastInterestCalcDate1.
	 * @param value the new value of lastInterestCalcDate1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastInterestCalcDate1
     */
    public void setLastInterestCalcDate1(Date value)
        throws CopyObjectException
    {
        setDate("lastInterestCalcDate1", 638, 646, value);
    }
    
    /**
     * Get the value of interestRateCode1.
	 * @return the value of interestRateCode1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInterestRateCode1
     */
    public String getInterestRateCode1()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(646, 648)).trim();
    }
    	
    /**
     * Set the value of interestRateCode1.
	 * @param value the new value of interestRateCode1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInterestRateCode1
     */
    public void setInterestRateCode1(String value)
        throws CopyObjectException
    {
        validateString("interestRateCode1", 2, value);
        replaceBytes(646, 648, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of accountBalance2.
	 * @return the value of accountBalance2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountBalance2
     */
    public Double getAccountBalance2()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(648, 654)));
    }
    	
    /**
     * Set the value of accountBalance2.
	 * @param value the new value of accountBalance2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountBalance2
     */
    public void setAccountBalance2(Double value)
        throws CopyObjectException
    {
        validateDouble("accountBalance2", 6, 2, value);
        replaceBytes(648, 654, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of secDebitBalEffectDate2.
	 * @return the value of secDebitBalEffectDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecDebitBalEffectDate2
     */
    public Date getSecDebitBalEffectDate2()
    {
        return getDate(654, 662);
    }
    	
    /**
     * Set the value of secDebitBalEffectDate2.
	 * @param value the new value of secDebitBalEffectDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecDebitBalEffectDate2
     */
    public void setSecDebitBalEffectDate2(Date value)
        throws CopyObjectException
    {
        setDate("secDebitBalEffectDate2", 654, 662, value);
    }
    
    /**
     * Get the value of payoffType2.
	 * @return the value of payoffType2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffType2
     */
    public String getPayoffType2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(662, 663)).trim();
    }
    	
    /**
     * Set the value of payoffType2.
	 * @param value the new value of payoffType2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffType2
     */
    public void setPayoffType2(String value)
        throws CopyObjectException
    {
        validateString("payoffType2", 1, value);
        replaceBytes(662, 663, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffRule2.
	 * @return the value of payoffRule2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffRule2
     */
    public String getPayoffRule2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(663, 664)).trim();
    }
    	
    /**
     * Set the value of payoffRule2.
	 * @param value the new value of payoffRule2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffRule2
     */
    public void setPayoffRule2(String value)
        throws CopyObjectException
    {
        validateString("payoffRule2", 1, value);
        replaceBytes(663, 664, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffDefinition2.
	 * @return the value of payoffDefinition2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffDefinition2
     */
    public String getPayoffDefinition2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(664, 665)).trim();
    }
    	
    /**
     * Set the value of payoffDefinition2.
	 * @param value the new value of payoffDefinition2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffDefinition2
     */
    public void setPayoffDefinition2(String value)
        throws CopyObjectException
    {
        validateString("payoffDefinition2", 1, value);
        replaceBytes(664, 665, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payoffAmtPct2.
	 * @return the value of payoffAmtPct2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffAmtPct2
     */
    public Double getPayoffAmtPct2()
    {
        return new Double(convertFromHost(Converter.SPACKED, 4, 2, getBytes(665, 669)));
    }
    	
    /**
     * Set the value of payoffAmtPct2.
	 * @param value the new value of payoffAmtPct2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffAmtPct2
     */
    public void setPayoffAmtPct2(Double value)
        throws CopyObjectException
    {
        validateDouble("payoffAmtPct2", 4, 2, value);
        replaceBytes(665, 669, convertToHost(Converter.SPACKED, 4, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of frequencyCode2.
	 * @return the value of frequencyCode2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCode2
     */
    public String getFrequencyCode2()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(669, 671)).trim();
    }
    	
    /**
     * Set the value of frequencyCode2.
	 * @param value the new value of frequencyCode2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyCode2
     */
    public void setFrequencyCode2(String value)
        throws CopyObjectException
    {
        validateString("frequencyCode2", 2, value);
        replaceBytes(669, 671, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of nextPayoffDate2.
	 * @return the value of nextPayoffDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextPayoffDate2
     */
    public Date getNextPayoffDate2()
    {
        return getDate(671, 679);
    }
    	
    /**
     * Set the value of nextPayoffDate2.
	 * @param value the new value of nextPayoffDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextPayoffDate2
     */
    public void setNextPayoffDate2(Date value)
        throws CopyObjectException
    {
        setDate("nextPayoffDate2", 671, 679, value);
    }
    
    /**
     * Get the value of lastInterestCalcDate2.
	 * @return the value of lastInterestCalcDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastInterestCalcDate2
     */
    public Date getLastInterestCalcDate2()
    {
        return getDate(679, 687);
    }
    	
    /**
     * Set the value of lastInterestCalcDate2.
	 * @param value the new value of lastInterestCalcDate2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastInterestCalcDate2
     */
    public void setLastInterestCalcDate2(Date value)
        throws CopyObjectException
    {
        setDate("lastInterestCalcDate2", 679, 687, value);
    }
    
    /**
     * Get the value of interestRateCode2.
	 * @return the value of interestRateCode2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInterestRateCode2
     */
    public String getInterestRateCode2()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(687, 689)).trim();
    }
    	
    /**
     * Set the value of interestRateCode2.
	 * @param value the new value of interestRateCode2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInterestRateCode2
     */
    public void setInterestRateCode2(String value)
        throws CopyObjectException
    {
        validateString("interestRateCode2", 2, value);
        replaceBytes(687, 689, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     *  Get Object to support AgentTemplateDeferredCommissionArea external group.
	 *  @return the Object to support AgentTemplateDeferredCommissionArea external group.
	 *  @see #setAgentTemplateDeferredCommissionArea
     */
    public AgentTemplateDeferredCommissionArea getAgentTemplateDeferredCommissionArea() {
        return agentTemplateDeferredCommissionAreaCopyObject;
    }
    
    /**
     *  Set Object to support AgentTemplateDeferredCommissionArea external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentTemplateDeferredCommissionArea
     */
    public void setAgentTemplateDeferredCommissionArea(AgentTemplateDeferredCommissionArea value) {
        agentTemplateDeferredCommissionAreaCopyObject = (AgentTemplateDeferredCommissionAreaCopyObject)value;
    }
    
    /**
     *  Get Object to support AgentTemplateSalaryAllowanceArea external group.
	 *  @return the Object to support AgentTemplateSalaryAllowanceArea external group.
	 *  @see #setAgentTemplateSalaryAllowanceArea
     */
    public AgentTemplateSalaryAllowanceArea getAgentTemplateSalaryAllowanceArea() {
        return agentTemplateSalaryAllowanceAreaCopyObject;
    }
    
    /**
     *  Set Object to support AgentTemplateSalaryAllowanceArea external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentTemplateSalaryAllowanceArea
     */
    public void setAgentTemplateSalaryAllowanceArea(AgentTemplateSalaryAllowanceArea value) {
        agentTemplateSalaryAllowanceAreaCopyObject = (AgentTemplateSalaryAllowanceAreaCopyObject)value;
    }
    
    /**
     * Get List supporting agentTemplateMiscellaneousDeductions occurs.
	 * @return the list supporting agentTemplateMiscellaneousDeductions occurs.
	 */
    public List<AgentTemplateMiscellaneousDeductions> getAgentTemplateMiscellaneousDeductions() {
        return agentTemplateMiscellaneousDeductions;
    }
    
    /**
     * Create an new instance of AgentTemplateMiscellaneousDeductionsCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentTemplateMiscellaneousDeductions createAgentTemplateMiscellaneousDeductions() 
        throws CopyObjectException
    {
        AgentTemplateMiscellaneousDeductionsCopyObject obj = new AgentTemplateMiscellaneousDeductionsCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentTemplateMiscellaneousDeductionsCopyObject from List supporting agentTemplateMiscellaneousDeductions occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentTemplateMiscellaneousDeductions(AgentTemplateMiscellaneousDeductions value) {
        return agentTemplateMiscellaneousDeductions.remove(value);
    }
    
    /**
     * Get the value of lastActivityDate.
	 * @return the value of lastActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastActivityDate
     */
    public Date getLastActivityDate()
    {
        return getDate(1295, 1303);
    }
    	
    /**
     * Set the value of lastActivityDate.
	 * @param value the new value of lastActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastActivityDate
     */
    public void setLastActivityDate(Date value)
        throws CopyObjectException
    {
        setDate("lastActivityDate", 1295, 1303, value);
    }
    
    /**
     * Get List supporting agentTemplatePayInformation occurs.
	 * @return the list supporting agentTemplatePayInformation occurs.
	 */
    public List<AgentTemplatePayInformation> getAgentTemplatePayInformation() {
        return agentTemplatePayInformation;
    }
    
    /**
     * Create an new instance of AgentTemplatePayInformationCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentTemplatePayInformation createAgentTemplatePayInformation() 
        throws CopyObjectException
    {
        AgentTemplatePayInformationCopyObject obj = new AgentTemplatePayInformationCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentTemplatePayInformationCopyObject from List supporting agentTemplatePayInformation occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentTemplatePayInformation(AgentTemplatePayInformation value) {
        return agentTemplatePayInformation.remove(value);
    }
    
    /**
     * Get the value of transitRoutingNumber.
	 * @return the value of transitRoutingNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTransitRoutingNumber
     */
    public String getTransitRoutingNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(1483, 1492)).trim();
    }
    	
    /**
     * Set the value of transitRoutingNumber.
	 * @param value the new value of transitRoutingNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTransitRoutingNumber
     */
    public void setTransitRoutingNumber(String value)
        throws CopyObjectException
    {
        validateString("transitRoutingNumber", 9, value);
        replaceBytes(1483, 1492, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of accountNumber.
	 * @return the value of accountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountNumber
     */
    public String getAccountNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(1492, 1512)).trim();
    }
    	
    /**
     * Set the value of accountNumber.
	 * @param value the new value of accountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountNumber
     */
    public void setAccountNumber(String value)
        throws CopyObjectException
    {
        validateString("accountNumber", 20, value);
        replaceBytes(1492, 1512, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of payNameCode.
	 * @return the value of payNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayNameCode
     */
    public String getPayNameCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1512, 1513)).trim();
    }
    	
    /**
     * Set the value of payNameCode.
	 * @param value the new value of payNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayNameCode
     */
    public void setPayNameCode(String value)
        throws CopyObjectException
    {
        validateString("payNameCode", 1, value);
        replaceBytes(1512, 1513, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payAddrCode.
	 * @return the value of payAddrCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayAddrCode
     */
    public String getPayAddrCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1513, 1514)).trim();
    }
    	
    /**
     * Set the value of payAddrCode.
	 * @param value the new value of payAddrCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayAddrCode
     */
    public void setPayAddrCode(String value)
        throws CopyObjectException
    {
        validateString("payAddrCode", 1, value);
        replaceBytes(1513, 1514, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get List supporting agentTemplateAchievementArea occurs.
	 * @return the list supporting agentTemplateAchievementArea occurs.
	 */
    public List<AgentTemplateAchievementArea> getAgentTemplateAchievementArea() {
        return agentTemplateAchievementArea;
    }
    
    /**
     * Create an new instance of AgentTemplateAchievementAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentTemplateAchievementArea createAgentTemplateAchievementArea() 
        throws CopyObjectException
    {
        AgentTemplateAchievementAreaCopyObject obj = new AgentTemplateAchievementAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentTemplateAchievementAreaCopyObject from List supporting agentTemplateAchievementArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentTemplateAchievementArea(AgentTemplateAchievementArea value) {
        return agentTemplateAchievementArea.remove(value);
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(1664, 1724)).trim();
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
        replaceBytes(1664, 1724, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(1724, 1784)).trim();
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
        replaceBytes(1724, 1784, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of corpTaxNumber.
	 * @return the value of corpTaxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorpTaxNumber
     */
    public String getCorpTaxNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(1784, 1799)).trim();
    }
    	
    /**
     * Set the value of corpTaxNumber.
	 * @param value the new value of corpTaxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorpTaxNumber
     */
    public void setCorpTaxNumber(String value)
        throws CopyObjectException
    {
        validateString("corpTaxNumber", 15, value);
        replaceBytes(1784, 1799, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of corpTaxSuffix.
	 * @return the value of corpTaxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorpTaxSuffix
     */
    public String getCorpTaxSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1799, 1800)).trim();
    }
    	
    /**
     * Set the value of corpTaxSuffix.
	 * @param value the new value of corpTaxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorpTaxSuffix
     */
    public void setCorpTaxSuffix(String value)
        throws CopyObjectException
    {
        validateString("corpTaxSuffix", 1, value);
        replaceBytes(1799, 1800, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of pendPrimAcctAdjustments.
	 * @return the value of pendPrimAcctAdjustments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPendPrimAcctAdjustments
     */
    public Double getPendPrimAcctAdjustments()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1800, 1806)));
    }
    	
    /**
     * Set the value of pendPrimAcctAdjustments.
	 * @param value the new value of pendPrimAcctAdjustments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPendPrimAcctAdjustments
     */
    public void setPendPrimAcctAdjustments(Double value)
        throws CopyObjectException
    {
        validateDouble("pendPrimAcctAdjustments", 6, 2, value);
        replaceBytes(1800, 1806, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of netCommissionInd.
	 * @return the value of netCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommissionInd
     */
    public String getNetCommissionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1806, 1807)).trim();
    }
    	
    /**
     * Set the value of netCommissionInd.
	 * @param value the new value of netCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommissionInd
     */
    public void setNetCommissionInd(String value)
        throws CopyObjectException
    {
        validateString("netCommissionInd", 1, value);
        replaceBytes(1806, 1807, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommEligibilityDate.
	 * @return the value of netCommEligibilityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommEligibilityDate
     */
    public Date getNetCommEligibilityDate()
    {
        return getDate(1807, 1815);
    }
    	
    /**
     * Set the value of netCommEligibilityDate.
	 * @param value the new value of netCommEligibilityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommEligibilityDate
     */
    public void setNetCommEligibilityDate(Date value)
        throws CopyObjectException
    {
        setDate("netCommEligibilityDate", 1807, 1815, value);
    }
    
    /**
     * Get the value of retainedCommBalance.
	 * @return the value of retainedCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRetainedCommBalance
     */
    public Double getRetainedCommBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1815, 1821)));
    }
    	
    /**
     * Set the value of retainedCommBalance.
	 * @param value the new value of retainedCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRetainedCommBalance
     */
    public void setRetainedCommBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("retainedCommBalance", 6, 2, value);
        replaceBytes(1815, 1821, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of minCheckOverride.
	 * @return the value of minCheckOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinCheckOverride
     */
    public Double getMinCheckOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1821, 1827)));
    }
    	
    /**
     * Set the value of minCheckOverride.
	 * @param value the new value of minCheckOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinCheckOverride
     */
    public void setMinCheckOverride(Double value)
        throws CopyObjectException
    {
        validateDouble("minCheckOverride", 6, 2, value);
        replaceBytes(1821, 1827, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of minCheckOverrideInd.
	 * @return the value of minCheckOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMinCheckOverrideInd
     */
    public String getMinCheckOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1827, 1828)).trim();
    }
    	
    /**
     * Set the value of minCheckOverrideInd.
	 * @param value the new value of minCheckOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMinCheckOverrideInd
     */
    public void setMinCheckOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("minCheckOverrideInd", 1, value);
        replaceBytes(1827, 1828, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nextFileCode.
	 * @return the value of nextFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextFileCode
     */
    public Long getNextFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 5, 0, getBytes(1828, 1833)));
    }
    	
    /**
     * Set the value of nextFileCode.
	 * @param value the new value of nextFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextFileCode
     */
    public void setNextFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("nextFileCode", 5, 0, value);
        replaceBytes(1828, 1833, convertToHost(Converter.SPACKED, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of regionCode.
	 * @return the value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionCode
     */
    public String getRegionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1833, 1835)).trim();
    }
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value)
        throws CopyObjectException
    {
        validateString("regionCode", 2, value);
        replaceBytes(1833, 1835, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of ssnVerifyInd.
	 * @return the value of ssnVerifyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSsnVerifyInd
     */
    public String getSsnVerifyInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1835, 1836)).trim();
    }
    	
    /**
     * Set the value of ssnVerifyInd.
	 * @param value the new value of ssnVerifyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSsnVerifyInd
     */
    public void setSsnVerifyInd(String value)
        throws CopyObjectException
    {
        validateString("ssnVerifyInd", 1, value);
        replaceBytes(1835, 1836, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of termAlert.
	 * @return the value of termAlert.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermAlert
     */
    public String getTermAlert()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1836, 1837)).trim();
    }
    	
    /**
     * Set the value of termAlert.
	 * @param value the new value of termAlert.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermAlert
     */
    public void setTermAlert(String value)
        throws CopyObjectException
    {
        validateString("termAlert", 1, value);
        replaceBytes(1836, 1837, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentAprCount.
	 * @return the value of agentAprCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAprCount
     */
    public Long getAgentAprCount()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(1837, 1840)));
    }
    	
    /**
     * Set the value of agentAprCount.
	 * @param value the new value of agentAprCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAprCount
     */
    public void setAgentAprCount(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("agentAprCount", 3, 0, value);
        replaceBytes(1837, 1840, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of agentType.
	 * @return the value of agentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentType
     */
    public String getAgentType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1840, 1841)).trim();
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
        replaceBytes(1840, 1841, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of overCtrNumber.
	 * @return the value of overCtrNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverCtrNumber
     */
    public String getOverCtrNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1841, 1851)).trim();
    }
    	
    /**
     * Set the value of overCtrNumber.
	 * @param value the new value of overCtrNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverCtrNumber
     */
    public void setOverCtrNumber(String value)
        throws CopyObjectException
    {
        validateString("overCtrNumber", 10, value);
        replaceBytes(1841, 1851, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     *  Get Object to support AgentTemplateAgentECommerceData external group.
	 *  @return the Object to support AgentTemplateAgentECommerceData external group.
	 *  @see #setAgentTemplateAgentECommerceData
     */
    public AgentTemplateAgentECommerceData getAgentTemplateAgentECommerceData() {
        return agentTemplateAgentECommerceDataCopyObject;
    }
    
    /**
     *  Set Object to support AgentTemplateAgentECommerceData external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentTemplateAgentECommerceData
     */
    public void setAgentTemplateAgentECommerceData(AgentTemplateAgentECommerceData value) {
        agentTemplateAgentECommerceDataCopyObject = (AgentTemplateAgentECommerceDataCopyObject)value;
    }
    
    /**
     * Get the value of prefProdEffDate.
	 * @return the value of prefProdEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrefProdEffDate
     */
    public Date getPrefProdEffDate()
    {
        return getDate(5111, 5119);
    }
    	
    /**
     * Set the value of prefProdEffDate.
	 * @param value the new value of prefProdEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrefProdEffDate
     */
    public void setPrefProdEffDate(Date value)
        throws CopyObjectException
    {
        setDate("prefProdEffDate", 5111, 5119, value);
    }
    
    /**
     * Get the value of prefProdInd.
	 * @return the value of prefProdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrefProdInd
     */
    public String getPrefProdInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5119, 5120)).trim();
    }
    	
    /**
     * Set the value of prefProdInd.
	 * @param value the new value of prefProdInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrefProdInd
     */
    public void setPrefProdInd(String value)
        throws CopyObjectException
    {
        validateString("prefProdInd", 1, value);
        replaceBytes(5119, 5120, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(5120, 5146)).trim();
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
        replaceBytes(5120, 5146, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of crdNumber.
	 * @return the value of crdNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCrdNumber
     */
    public String getCrdNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(5146, 5155)).trim();
    }
    	
    /**
     * Set the value of crdNumber.
	 * @param value the new value of crdNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCrdNumber
     */
    public void setCrdNumber(String value)
        throws CopyObjectException
    {
        validateString("crdNumber", 9, value);
        replaceBytes(5146, 5155, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of nasdLastVerDate.
	 * @return the value of nasdLastVerDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNasdLastVerDate
     */
    public Date getNasdLastVerDate()
    {
        return getDate(5155, 5163);
    }
    	
    /**
     * Set the value of nasdLastVerDate.
	 * @param value the new value of nasdLastVerDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNasdLastVerDate
     */
    public void setNasdLastVerDate(Date value)
        throws CopyObjectException
    {
        setDate("nasdLastVerDate", 5155, 5163, value);
    }
    
    /**
     * Get the value of fieldLocation.
	 * @return the value of fieldLocation.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFieldLocation
     */
    public String getFieldLocation()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(5163, 5168)).trim();
    }
    	
    /**
     * Set the value of fieldLocation.
	 * @param value the new value of fieldLocation.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFieldLocation
     */
    public void setFieldLocation(String value)
        throws CopyObjectException
    {
        validateString("fieldLocation", 5, value);
        replaceBytes(5163, 5168, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of templateInd.
	 * @return the value of templateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateInd
     */
    public String getTemplateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5168, 5169)).trim();
    }
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value)
        throws CopyObjectException
    {
        validateString("templateInd", 1, value);
        replaceBytes(5168, 5169, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of accountType.
	 * @return the value of accountType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountType
     */
    public String getAccountType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5169, 5170)).trim();
    }
    	
    /**
     * Set the value of accountType.
	 * @param value the new value of accountType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountType
     */
    public void setAccountType(String value)
        throws CopyObjectException
    {
        validateString("accountType", 1, value);
        replaceBytes(5169, 5170, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of statementInd.
	 * @return the value of statementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatementInd
     */
    public String getStatementInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5170, 5171)).trim();
    }
    	
    /**
     * Set the value of statementInd.
	 * @param value the new value of statementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatementInd
     */
    public void setStatementInd(String value)
        throws CopyObjectException
    {
        validateString("statementInd", 1, value);
        replaceBytes(5170, 5171, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of originalCompCode.
	 * @return the value of originalCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalCompCode
     */
    public String getOriginalCompCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(5171, 5174)).trim();
    }
    	
    /**
     * Set the value of originalCompCode.
	 * @param value the new value of originalCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalCompCode
     */
    public void setOriginalCompCode(String value)
        throws CopyObjectException
    {
        validateString("originalCompCode", 3, value);
        replaceBytes(5171, 5174, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of maxPolAdvAmt.
	 * @return the value of maxPolAdvAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaxPolAdvAmt
     */
    public Double getMaxPolAdvAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(5174, 5180)));
    }
    	
    /**
     * Set the value of maxPolAdvAmt.
	 * @param value the new value of maxPolAdvAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaxPolAdvAmt
     */
    public void setMaxPolAdvAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("maxPolAdvAmt", 6, 2, value);
        replaceBytes(5174, 5180, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of distributionTblTermInd.
	 * @return the value of distributionTblTermInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistributionTblTermInd
     */
    public String getDistributionTblTermInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5180, 5181)).trim();
    }
    	
    /**
     * Set the value of distributionTblTermInd.
	 * @param value the new value of distributionTblTermInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistributionTblTermInd
     */
    public void setDistributionTblTermInd(String value)
        throws CopyObjectException
    {
        validateString("distributionTblTermInd", 1, value);
        replaceBytes(5180, 5181, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of serviceDate.
	 * @return the value of serviceDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServiceDate
     */
    public Date getServiceDate()
    {
        return getDate(5181, 5189);
    }
    	
    /**
     * Set the value of serviceDate.
	 * @param value the new value of serviceDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServiceDate
     */
    public void setServiceDate(Date value)
        throws CopyObjectException
    {
        setDate("serviceDate", 5181, 5189, value);
    }
    
    /**
     * Get the value of eoPolicyNumber.
	 * @return the value of eoPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEoPolicyNumber
     */
    public String getEoPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(5189, 5204)).trim();
    }
    	
    /**
     * Set the value of eoPolicyNumber.
	 * @param value the new value of eoPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEoPolicyNumber
     */
    public void setEoPolicyNumber(String value)
        throws CopyObjectException
    {
        validateString("eoPolicyNumber", 15, value);
        replaceBytes(5189, 5204, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of eoEffectiveDate.
	 * @return the value of eoEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEoEffectiveDate
     */
    public Date getEoEffectiveDate()
    {
        return getDate(5204, 5212);
    }
    	
    /**
     * Set the value of eoEffectiveDate.
	 * @param value the new value of eoEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEoEffectiveDate
     */
    public void setEoEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("eoEffectiveDate", 5204, 5212, value);
    }
    
    /**
     * Get the value of eoEndDate.
	 * @return the value of eoEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEoEndDate
     */
    public Date getEoEndDate()
    {
        return getDate(5212, 5220);
    }
    	
    /**
     * Set the value of eoEndDate.
	 * @param value the new value of eoEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEoEndDate
     */
    public void setEoEndDate(Date value)
        throws CopyObjectException
    {
        setDate("eoEndDate", 5212, 5220, value);
    }
    
    /**
     * Get the value of nationalProdNo.
	 * @return the value of nationalProdNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNationalProdNo
     */
    public String getNationalProdNo()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(5220, 5230)).trim();
    }
    	
    /**
     * Set the value of nationalProdNo.
	 * @param value the new value of nationalProdNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNationalProdNo
     */
    public void setNationalProdNo(String value)
        throws CopyObjectException
    {
        validateString("nationalProdNo", 10, value);
        replaceBytes(5220, 5230, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of doNotMail.
	 * @return the value of doNotMail.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDoNotMail
     */
    public String getDoNotMail()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5230, 5231)).trim();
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
        replaceBytes(5230, 5231, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nationalProducerNumber.
	 * @return the value of nationalProducerNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNationalProducerNumber
     */
    public String getNationalProducerNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(5231, 5246)).trim();
    }
    	
    /**
     * Set the value of nationalProducerNumber.
	 * @param value the new value of nationalProducerNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNationalProducerNumber
     */
    public void setNationalProducerNumber(String value)
        throws CopyObjectException
    {
        validateString("nationalProducerNumber", 15, value);
        replaceBytes(5231, 5246, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of entityId.
	 * @return the value of entityId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEntityId
     */
    public String getEntityId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(5246, 5261)).trim();
    }
    	
    /**
     * Set the value of entityId.
	 * @param value the new value of entityId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEntityId
     */
    public void setEntityId(String value)
        throws CopyObjectException
    {
        validateString("entityId", 15, value);
        replaceBytes(5246, 5261, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of revertBalanceTo.
	 * @return the value of revertBalanceTo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertBalanceTo
     */
    public String getRevertBalanceTo()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(5261, 5271)).trim();
    }
    	
    /**
     * Set the value of revertBalanceTo.
	 * @param value the new value of revertBalanceTo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertBalanceTo
     */
    public void setRevertBalanceTo(String value)
        throws CopyObjectException
    {
        validateString("revertBalanceTo", 10, value);
        replaceBytes(5261, 5271, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of salesForceId.
	 * @return the value of salesForceId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSalesForceId
     */
    public String getSalesForceId()
    {
        return convertFromHost(Converter.ALPHANUM, 18, 0, getBytes(5271, 5289)).trim();
    }
    	
    /**
     * Set the value of salesForceId.
	 * @param value the new value of salesForceId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSalesForceId
     */
    public void setSalesForceId(String value)
        throws CopyObjectException
    {
        validateString("salesForceId", 18, value);
        replaceBytes(5271, 5289, convertToHost(Converter.ALPHANUM, 18, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("companyCode", getCompanyCode(), e);
		validateField("holdCode", getHoldCode(), e);
		validateField("stateCode", getStateCode(), e);
		validateField("countryCode", getCountryCode(), e);
		validateField("advanceInterestRateCode", getAdvanceInterestRateCode(), e);
        validate((CopyObject)getAgentTemplateDeferredCommissionArea(), e);
        validate((CopyObject)getAgentTemplateSalaryAllowanceArea(), e);
        validate(getAgentTemplateMiscellaneousDeductions(), e);
        validate(getAgentTemplatePayInformation(), e);
        validate(getAgentTemplateAchievementArea(), e);
		validateField("regionCode", getRegionCode(), e);
		validateField("agentType", getAgentType(), e);
        validate((CopyObject)getAgentTemplateAgentECommerceData(), e);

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
        addDetail(prefix, "MasterAgentId", detailList);
        addDetail(prefix, "MasterCompanyCode", detailList);
        addDetail(prefix, "PersonalCompanyCode", detailList);
        addDetail(prefix, "PersonalAgentId", detailList);
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "TemplateId", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "LastStatusChangeDate", detailList);
        addDetail(prefix, "InactiveBeginDate", detailList);
        addDetail(prefix, "InactiveEndDate", detailList);
        addDetail(prefix, "AgentStatus", detailList);
        addDetail(prefix, "TaxNumber", detailList);
        addDetail(prefix, "TaxSuffix", detailList);
        addDetail(prefix, "PayeeInd", detailList);
        addDetail(prefix, "InactiveReasonCode", detailList);
        addDetail(prefix, "TerminationReasonCode", detailList);
        addDetail(prefix, "HoldCode", detailList);
        addDetail(prefix, "HoldEffectiveDate", detailList);
        addDetail(prefix, "LastName", detailList);
        addDetail(prefix, "FirstName", detailList);
        addDetail(prefix, "NamePrefix", detailList);
        addDetail(prefix, "NameSuffix", detailList);
        addDetail(prefix, "MiddleName", detailList);
        addDetail(prefix, "AddressLine1", detailList);
        addDetail(prefix, "AddressLine2", detailList);
        addDetail(prefix, "AddressLine3", detailList);
        addDetail(prefix, "AddressLine4", detailList);
        addDetail(prefix, "AddressLine5", detailList);
        addDetail(prefix, "ZipPostalCode", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "SexCode", detailList);
        addDetail(prefix, "BirthDate", detailList);
        addDetail(prefix, "MprPayNameCode", detailList);
        addDetail(prefix, "PaidThisPeriodInd", detailList);
        addDetail(prefix, "CorporateName", detailList);
        addDetail(prefix, "EmployeeInd", detailList);
        addDetail(prefix, "AgencyNumber", detailList);
        addDetail(prefix, "PrimDebitBalEffectDate", detailList);
        addDetail(prefix, "AdvanceBalance", detailList);
        addDetail(prefix, "AdvanceInterestRateCode", detailList);
        addDetail(prefix, "AdvanceInterestCalcDate", detailList);
        addDetail(prefix, "PendingAdvanceBalance", detailList);
        addDetail(prefix, "PendingAdvanceCredits", detailList);
        addDetail(prefix, "MaximumAdvanceBalance", detailList);
        addDetail(prefix, "ProtectedCommissionLimit", detailList);
        addDetail(prefix, "AccountBalance1", detailList);
        addDetail(prefix, "SecDebitBalEffectDate1", detailList);
        addDetail(prefix, "PayoffType1", detailList);
        addDetail(prefix, "PayoffRule1", detailList);
        addDetail(prefix, "PayoffDefinition1", detailList);
        addDetail(prefix, "PayoffAmtPct1", detailList);
        addDetail(prefix, "FrequencyCode1", detailList);
        addDetail(prefix, "NextPayoffDate1", detailList);
        addDetail(prefix, "LastInterestCalcDate1", detailList);
        addDetail(prefix, "InterestRateCode1", detailList);
        addDetail(prefix, "AccountBalance2", detailList);
        addDetail(prefix, "SecDebitBalEffectDate2", detailList);
        addDetail(prefix, "PayoffType2", detailList);
        addDetail(prefix, "PayoffRule2", detailList);
        addDetail(prefix, "PayoffDefinition2", detailList);
        addDetail(prefix, "PayoffAmtPct2", detailList);
        addDetail(prefix, "FrequencyCode2", detailList);
        addDetail(prefix, "NextPayoffDate2", detailList);
        addDetail(prefix, "LastInterestCalcDate2", detailList);
        addDetail(prefix, "InterestRateCode2", detailList);
        if (getAgentTemplateDeferredCommissionArea() != null)
		    detailList.addAll(((CopyObject)getAgentTemplateDeferredCommissionArea()).toDetailList(prefix + "AgentTemplateDeferredCommissionArea."));
        if (getAgentTemplateSalaryAllowanceArea() != null)
		    detailList.addAll(((CopyObject)getAgentTemplateSalaryAllowanceArea()).toDetailList(prefix + "AgentTemplateSalaryAllowanceArea."));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentTemplateMiscellaneousDeductions", getAgentTemplateMiscellaneousDeductions()));
        addDetail(prefix, "LastActivityDate", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentTemplatePayInformation", getAgentTemplatePayInformation()));
        addDetail(prefix, "TransitRoutingNumber", detailList);
        addDetail(prefix, "AccountNumber", detailList);
        addDetail(prefix, "PayNameCode", detailList);
        addDetail(prefix, "PayAddrCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentTemplateAchievementArea", getAgentTemplateAchievementArea()));
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "CorpTaxNumber", detailList);
        addDetail(prefix, "CorpTaxSuffix", detailList);
        addDetail(prefix, "PendPrimAcctAdjustments", detailList);
        addDetail(prefix, "NetCommissionInd", detailList);
        addDetail(prefix, "NetCommEligibilityDate", detailList);
        addDetail(prefix, "RetainedCommBalance", detailList);
        addDetail(prefix, "MinCheckOverride", detailList);
        addDetail(prefix, "MinCheckOverrideInd", detailList);
        addDetail(prefix, "NextFileCode", detailList);
        addDetail(prefix, "RegionCode", detailList);
        addDetail(prefix, "SsnVerifyInd", detailList);
        addDetail(prefix, "TermAlert", detailList);
        addDetail(prefix, "AgentAprCount", detailList);
        addDetail(prefix, "AgentType", detailList);
        addDetail(prefix, "OverCtrNumber", detailList);
        if (getAgentTemplateAgentECommerceData() != null)
		    detailList.addAll(((CopyObject)getAgentTemplateAgentECommerceData()).toDetailList(prefix + "AgentTemplateAgentECommerceData."));
        addDetail(prefix, "PrefProdEffDate", detailList);
        addDetail(prefix, "PrefProdInd", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "CrdNumber", detailList);
        addDetail(prefix, "NasdLastVerDate", detailList);
        addDetail(prefix, "FieldLocation", detailList);
        addDetail(prefix, "TemplateInd", detailList);
        addDetail(prefix, "AccountType", detailList);
        addDetail(prefix, "StatementInd", detailList);
        addDetail(prefix, "OriginalCompCode", detailList);
        addDetail(prefix, "MaxPolAdvAmt", detailList);
        addDetail(prefix, "DistributionTblTermInd", detailList);
        addDetail(prefix, "ServiceDate", detailList);
        addDetail(prefix, "EoPolicyNumber", detailList);
        addDetail(prefix, "EoEffectiveDate", detailList);
        addDetail(prefix, "EoEndDate", detailList);
        addDetail(prefix, "NationalProdNo", detailList);
        addDetail(prefix, "DoNotMail", detailList);
        addDetail(prefix, "NationalProducerNumber", detailList);
        addDetail(prefix, "EntityId", detailList);
        addDetail(prefix, "RevertBalanceTo", detailList);
        addDetail(prefix, "SalesForceId", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("MasterAgentId", getMasterAgentId());
        builder.append("MasterCompanyCode", getMasterCompanyCode());
        builder.append("PersonalCompanyCode", getPersonalCompanyCode());
        builder.append("PersonalAgentId", getPersonalAgentId());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AgentId", getAgentId());
        builder.append("TemplateId", getTemplateId());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("LastStatusChangeDate", getLastStatusChangeDate());
        builder.append("InactiveBeginDate", getInactiveBeginDate());
        builder.append("InactiveEndDate", getInactiveEndDate());
        builder.append("AgentStatus", getAgentStatus());
        builder.append("TaxNumber", getTaxNumber());
        builder.append("TaxSuffix", getTaxSuffix());
        builder.append("PayeeInd", getPayeeInd());
        builder.append("InactiveReasonCode", getInactiveReasonCode());
        builder.append("TerminationReasonCode", getTerminationReasonCode());
        builder.append("HoldCode", getHoldCode());
        builder.append("HoldEffectiveDate", getHoldEffectiveDate());
        builder.append("LastName", getLastName());
        builder.append("FirstName", getFirstName());
        builder.append("NamePrefix", getNamePrefix());
        builder.append("NameSuffix", getNameSuffix());
        builder.append("MiddleName", getMiddleName());
        builder.append("AddressLine1", getAddressLine1());
        builder.append("AddressLine2", getAddressLine2());
        builder.append("AddressLine3", getAddressLine3());
        builder.append("AddressLine4", getAddressLine4());
        builder.append("AddressLine5", getAddressLine5());
        builder.append("CityCode", getCityCode());
        builder.append("StateCode", getStateCode());
        builder.append("ZipPostalCode", getZipPostalCode());
        builder.append("ZipPrefix", getZipPrefix());
        builder.append("ZipSuffix", getZipSuffix());
        builder.append("CountryCode", getCountryCode());
        builder.append("SexCode", getSexCode());
        builder.append("BirthDate", getBirthDate());
        builder.append("MprPayNameCode", getMprPayNameCode());
        builder.append("PaidThisPeriodInd", getPaidThisPeriodInd());
        builder.append("CorporateName", getCorporateName());
        builder.append("EmployeeInd", getEmployeeInd());
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("PrimDebitBalEffectDate", getPrimDebitBalEffectDate());
        builder.append("AdvanceBalance", getAdvanceBalance());
        builder.append("AdvanceInterestRateCode", getAdvanceInterestRateCode());
        builder.append("AdvanceInterestCalcDate", getAdvanceInterestCalcDate());
        builder.append("PendingAdvanceBalance", getPendingAdvanceBalance());
        builder.append("PendingAdvanceCredits", getPendingAdvanceCredits());
        builder.append("MaximumAdvanceBalance", getMaximumAdvanceBalance());
        builder.append("ProtectedCommissionLimit", getProtectedCommissionLimit());
        builder.append("AccountBalance1", getAccountBalance1());
        builder.append("SecDebitBalEffectDate1", getSecDebitBalEffectDate1());
        builder.append("PayoffType1", getPayoffType1());
        builder.append("PayoffRule1", getPayoffRule1());
        builder.append("PayoffDefinition1", getPayoffDefinition1());
        builder.append("PayoffAmtPct1", getPayoffAmtPct1());
        builder.append("FrequencyCode1", getFrequencyCode1());
        builder.append("NextPayoffDate1", getNextPayoffDate1());
        builder.append("LastInterestCalcDate1", getLastInterestCalcDate1());
        builder.append("InterestRateCode1", getInterestRateCode1());
        builder.append("AccountBalance2", getAccountBalance2());
        builder.append("SecDebitBalEffectDate2", getSecDebitBalEffectDate2());
        builder.append("PayoffType2", getPayoffType2());
        builder.append("PayoffRule2", getPayoffRule2());
        builder.append("PayoffDefinition2", getPayoffDefinition2());
        builder.append("PayoffAmtPct2", getPayoffAmtPct2());
        builder.append("FrequencyCode2", getFrequencyCode2());
        builder.append("NextPayoffDate2", getNextPayoffDate2());
        builder.append("LastInterestCalcDate2", getLastInterestCalcDate2());
        builder.append("InterestRateCode2", getInterestRateCode2());
        builder.append("AgentTemplateDeferredCommissionArea", getAgentTemplateDeferredCommissionArea());
        builder.append("AgentTemplateSalaryAllowanceArea", getAgentTemplateSalaryAllowanceArea());
        builder.append("AgentTemplateMiscellaneousDeductions", getAgentTemplateMiscellaneousDeductions());
        builder.append("LastActivityDate", getLastActivityDate());
        builder.append("AgentTemplatePayInformation", getAgentTemplatePayInformation());
        builder.append("TransitRoutingNumber", getTransitRoutingNumber());
        builder.append("AccountNumber", getAccountNumber());
        builder.append("PayNameCode", getPayNameCode());
        builder.append("PayAddrCode", getPayAddrCode());
        builder.append("AgentTemplateAchievementArea", getAgentTemplateAchievementArea());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("CorpTaxNumber", getCorpTaxNumber());
        builder.append("CorpTaxSuffix", getCorpTaxSuffix());
        builder.append("PendPrimAcctAdjustments", getPendPrimAcctAdjustments());
        builder.append("NetCommissionInd", getNetCommissionInd());
        builder.append("NetCommEligibilityDate", getNetCommEligibilityDate());
        builder.append("RetainedCommBalance", getRetainedCommBalance());
        builder.append("MinCheckOverride", getMinCheckOverride());
        builder.append("MinCheckOverrideInd", getMinCheckOverrideInd());
        builder.append("NextFileCode", getNextFileCode());
        builder.append("RegionCode", getRegionCode());
        builder.append("SsnVerifyInd", getSsnVerifyInd());
        builder.append("TermAlert", getTermAlert());
        builder.append("AgentAprCount", getAgentAprCount());
        builder.append("AgentType", getAgentType());
        builder.append("OverCtrNumber", getOverCtrNumber());
        builder.append("AgentTemplateAgentECommerceData", getAgentTemplateAgentECommerceData());
        builder.append("PrefProdEffDate", getPrefProdEffDate());
        builder.append("PrefProdInd", getPrefProdInd());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("CrdNumber", getCrdNumber());
        builder.append("NasdLastVerDate", getNasdLastVerDate());
        builder.append("FieldLocation", getFieldLocation());
        builder.append("TemplateInd", getTemplateInd());
        builder.append("AccountType", getAccountType());
        builder.append("StatementInd", getStatementInd());
        builder.append("OriginalCompCode", getOriginalCompCode());
        builder.append("MaxPolAdvAmt", getMaxPolAdvAmt());
        builder.append("DistributionTblTermInd", getDistributionTblTermInd());
        builder.append("ServiceDate", getServiceDate());
        builder.append("EoPolicyNumber", getEoPolicyNumber());
        builder.append("EoEffectiveDate", getEoEffectiveDate());
        builder.append("EoEndDate", getEoEndDate());
        builder.append("NationalProdNo", getNationalProdNo());
        builder.append("DoNotMail", getDoNotMail());
        builder.append("NationalProducerNumber", getNationalProducerNumber());
        builder.append("EntityId", getEntityId());
        builder.append("RevertBalanceTo", getRevertBalanceTo());
        builder.append("SalesForceId", getSalesForceId());
        return builder.toString();
	}
}
