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

import com.csc.fsg.life.pplus.producer.bo.AgentValidationLinkInputArea;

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
 *  Copy Object class that represents copybook CIUAXHBB.
 */
public class AgentValidationLinkInputAreaCopyObject
    extends CopyObject 
    implements AgentValidationLinkInputArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentValidationLinkInputAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentValidationLinkInputAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[160];
        setCompanyCode("");
        setPolicyNumber("");
        setLevel1AgentRoleCode("");
        setLevel1AgentId("");
        setLevel1AgentProfile("");
        setEffectiveDate(null);
        setPolicyEffectiveDate(null);
        setApplicationDate(null);
        setCoveragePlanCode("");
        setStatutoryCompanyCode("");
        setProductCode("");
        setStateCode("");
        setProducerGroupCode("");
        setBypassEditInd("");
        setResidentState("");
        setAgentReplacementVerify("");
        setIssueCounty("");
        setCommOption("");
        setHierarchyOverrideSw("");
        setCoverageAndSequenceAddedSw("");
        setTrxCode("");
        setPremiumIndicator("");
        setInitialPremInd("");
        setEventIssueState("");
        setPcrHoRecvdDate(null);
        setPcrApplnState("");
        setPcrDeliveryState("");
        setCovHoRecvdDate(null);
        setCoverageEffectiveDate(null);
        setCovIssueState("");
        setCovResidentState("");
        setCovApplnState("");
        setCovDeliveryState("");
        setCovIssueCounty("");
        setThirdPartyAgent("");
        setThirdPartyProfile("");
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

        initialized = true;
    }

    /**
	 * Create a AgentValidationLinkInputAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentValidationLinkInputAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 160)
            throw new CopyObjectException("Invalid length for AgentValidationLinkInputArea copybook, length must be less than 160 but length is " + copybookData.length);
               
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
		return "CIUAXHBB";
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
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3, 18)).trim();
    }
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("policyNumber", 15, value);
        replaceBytes(3, 18, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of level1AgentRoleCode.
	 * @return the value of level1AgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentRoleCode
     */
    public String getLevel1AgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(18, 20)).trim();
    }
    	
    /**
     * Set the value of level1AgentRoleCode.
	 * @param value the new value of level1AgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentRoleCode
     */
    public void setLevel1AgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("level1AgentRoleCode", 2, value);
        replaceBytes(18, 20, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of level1AgentId.
	 * @return the value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentId
     */
    public String getLevel1AgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(20, 30)).trim();
    }
    	
    /**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentId
     */
    public void setLevel1AgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("level1AgentId", 10, value);
        replaceBytes(20, 30, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of level1AgentProfile.
	 * @return the value of level1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentProfile
     */
    public String getLevel1AgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(30, 33)).trim();
    }
    	
    /**
     * Set the value of level1AgentProfile.
	 * @param value the new value of level1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentProfile
     */
    public void setLevel1AgentProfile(String value)
        throws CopyObjectException
    {
        validateString("level1AgentProfile", 3, value);
        replaceBytes(30, 33, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(33, 41);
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
        setDate("effectiveDate", 33, 41, value);
    }
    
    /**
     * Get the value of policyEffectiveDate.
	 * @return the value of policyEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyEffectiveDate
     */
    public Date getPolicyEffectiveDate()
    {
        return getDate(41, 49);
    }
    	
    /**
     * Set the value of policyEffectiveDate.
	 * @param value the new value of policyEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyEffectiveDate
     */
    public void setPolicyEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("policyEffectiveDate", 41, 49, value);
    }
    
    /**
     * Get the value of applicationDate.
	 * @return the value of applicationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplicationDate
     */
    public Date getApplicationDate()
    {
        return getDate(49, 57);
    }
    	
    /**
     * Set the value of applicationDate.
	 * @param value the new value of applicationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getApplicationDate
     */
    public void setApplicationDate(Date value)
        throws CopyObjectException
    {
        setDate("applicationDate", 49, 57, value);
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(57, 63)).trim();
    }
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value)
        throws CopyObjectException
    {
        validateString("coveragePlanCode", 6, value);
        replaceBytes(57, 63, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of statutoryCompanyCode.
	 * @return the value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatutoryCompanyCode
     */
    public String getStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(63, 66)).trim();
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
        replaceBytes(63, 66, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of productCode.
	 * @return the value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductCode
     */
    public String getProductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(66, 68)).trim();
    }
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductCode
     */
    public void setProductCode(String value)
        throws CopyObjectException
    {
        validateString("productCode", 2, value);
        replaceBytes(66, 68, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(68, 71)).trim();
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
        replaceBytes(68, 71, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of producerGroupCode.
	 * @return the value of producerGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGroupCode
     */
    public String getProducerGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(71, 73)).trim();
    }
    	
    /**
     * Set the value of producerGroupCode.
	 * @param value the new value of producerGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerGroupCode
     */
    public void setProducerGroupCode(String value)
        throws CopyObjectException
    {
        validateString("producerGroupCode", 2, value);
        replaceBytes(71, 73, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of bypassEditInd.
	 * @return the value of bypassEditInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBypassEditInd
     */
    public String getBypassEditInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(73, 74)).trim();
    }
    	
    /**
     * Set the value of bypassEditInd.
	 * @param value the new value of bypassEditInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBypassEditInd
     */
    public void setBypassEditInd(String value)
        throws CopyObjectException
    {
        validateString("bypassEditInd", 1, value);
        replaceBytes(73, 74, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of residentState.
	 * @return the value of residentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResidentState
     */
    public String getResidentState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(74, 77)).trim();
    }
    	
    /**
     * Set the value of residentState.
	 * @param value the new value of residentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getResidentState
     */
    public void setResidentState(String value)
        throws CopyObjectException
    {
        validateString("residentState", 3, value);
        replaceBytes(74, 77, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentReplacementVerify.
	 * @return the value of agentReplacementVerify.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentReplacementVerify
     */
    public String getAgentReplacementVerify()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(77, 78)).trim();
    }
    	
    /**
     * Set the value of agentReplacementVerify.
	 * @param value the new value of agentReplacementVerify.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentReplacementVerify
     */
    public void setAgentReplacementVerify(String value)
        throws CopyObjectException
    {
        validateString("agentReplacementVerify", 1, value);
        replaceBytes(77, 78, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of issueCounty.
	 * @return the value of issueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueCounty
     */
    public String getIssueCounty()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(78, 84)).trim();
    }
    	
    /**
     * Set the value of issueCounty.
	 * @param value the new value of issueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueCounty
     */
    public void setIssueCounty(String value)
        throws CopyObjectException
    {
        validateString("issueCounty", 6, value);
        replaceBytes(78, 84, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of commOption.
	 * @return the value of commOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOption
     */
    public String getCommOption()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(84, 88)).trim();
    }
    	
    /**
     * Set the value of commOption.
	 * @param value the new value of commOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommOption
     */
    public void setCommOption(String value)
        throws CopyObjectException
    {
        validateString("commOption", 4, value);
        replaceBytes(84, 88, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of hierarchyOverrideSw.
	 * @return the value of hierarchyOverrideSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyOverrideSw
     */
    public String getHierarchyOverrideSw()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(88, 89)).trim();
    }
    	
    /**
     * Set the value of hierarchyOverrideSw.
	 * @param value the new value of hierarchyOverrideSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyOverrideSw
     */
    public void setHierarchyOverrideSw(String value)
        throws CopyObjectException
    {
        validateString("hierarchyOverrideSw", 1, value);
        replaceBytes(88, 89, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of coverageAndSequenceAddedSw.
	 * @return the value of coverageAndSequenceAddedSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageAndSequenceAddedSw
     */
    public String getCoverageAndSequenceAddedSw()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(89, 90)).trim();
    }
    	
    /**
     * Set the value of coverageAndSequenceAddedSw.
	 * @param value the new value of coverageAndSequenceAddedSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageAndSequenceAddedSw
     */
    public void setCoverageAndSequenceAddedSw(String value)
        throws CopyObjectException
    {
        validateString("coverageAndSequenceAddedSw", 1, value);
        replaceBytes(89, 90, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of trxCode.
	 * @return the value of trxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxCode
     */
    public String getTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(90, 94)).trim();
    }
    	
    /**
     * Set the value of trxCode.
	 * @param value the new value of trxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxCode
     */
    public void setTrxCode(String value)
        throws CopyObjectException
    {
        validateString("trxCode", 4, value);
        replaceBytes(90, 94, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of premiumIndicator.
	 * @return the value of premiumIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumIndicator
     */
    public String getPremiumIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(94, 95)).trim();
    }
    	
    /**
     * Set the value of premiumIndicator.
	 * @param value the new value of premiumIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumIndicator
     */
    public void setPremiumIndicator(String value)
        throws CopyObjectException
    {
        validateString("premiumIndicator", 1, value);
        replaceBytes(94, 95, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of initialPremInd.
	 * @return the value of initialPremInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInitialPremInd
     */
    public String getInitialPremInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(95, 96)).trim();
    }
    	
    /**
     * Set the value of initialPremInd.
	 * @param value the new value of initialPremInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInitialPremInd
     */
    public void setInitialPremInd(String value)
        throws CopyObjectException
    {
        validateString("initialPremInd", 1, value);
        replaceBytes(95, 96, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eventIssueState.
	 * @return the value of eventIssueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEventIssueState
     */
    public String getEventIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(96, 99)).trim();
    }
    	
    /**
     * Set the value of eventIssueState.
	 * @param value the new value of eventIssueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEventIssueState
     */
    public void setEventIssueState(String value)
        throws CopyObjectException
    {
        validateString("eventIssueState", 3, value);
        replaceBytes(96, 99, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of pcrHoRecvdDate.
	 * @return the value of pcrHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrHoRecvdDate
     */
    public Date getPcrHoRecvdDate()
    {
        return getDate(99, 107);
    }
    	
    /**
     * Set the value of pcrHoRecvdDate.
	 * @param value the new value of pcrHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPcrHoRecvdDate
     */
    public void setPcrHoRecvdDate(Date value)
        throws CopyObjectException
    {
        setDate("pcrHoRecvdDate", 99, 107, value);
    }
    
    /**
     * Get the value of pcrApplnState.
	 * @return the value of pcrApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrApplnState
     */
    public String getPcrApplnState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(107, 110)).trim();
    }
    	
    /**
     * Set the value of pcrApplnState.
	 * @param value the new value of pcrApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPcrApplnState
     */
    public void setPcrApplnState(String value)
        throws CopyObjectException
    {
        validateString("pcrApplnState", 3, value);
        replaceBytes(107, 110, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of pcrDeliveryState.
	 * @return the value of pcrDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrDeliveryState
     */
    public String getPcrDeliveryState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(110, 113)).trim();
    }
    	
    /**
     * Set the value of pcrDeliveryState.
	 * @param value the new value of pcrDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPcrDeliveryState
     */
    public void setPcrDeliveryState(String value)
        throws CopyObjectException
    {
        validateString("pcrDeliveryState", 3, value);
        replaceBytes(110, 113, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covHoRecvdDate.
	 * @return the value of covHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovHoRecvdDate
     */
    public Date getCovHoRecvdDate()
    {
        return getDate(113, 121);
    }
    	
    /**
     * Set the value of covHoRecvdDate.
	 * @param value the new value of covHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovHoRecvdDate
     */
    public void setCovHoRecvdDate(Date value)
        throws CopyObjectException
    {
        setDate("covHoRecvdDate", 113, 121, value);
    }
    
    /**
     * Get the value of coverageEffectiveDate.
	 * @return the value of coverageEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageEffectiveDate
     */
    public Date getCoverageEffectiveDate()
    {
        return getDate(121, 129);
    }
    	
    /**
     * Set the value of coverageEffectiveDate.
	 * @param value the new value of coverageEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageEffectiveDate
     */
    public void setCoverageEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("coverageEffectiveDate", 121, 129, value);
    }
    
    /**
     * Get the value of covIssueState.
	 * @return the value of covIssueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovIssueState
     */
    public String getCovIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(129, 132)).trim();
    }
    	
    /**
     * Set the value of covIssueState.
	 * @param value the new value of covIssueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovIssueState
     */
    public void setCovIssueState(String value)
        throws CopyObjectException
    {
        validateString("covIssueState", 3, value);
        replaceBytes(129, 132, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covResidentState.
	 * @return the value of covResidentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovResidentState
     */
    public String getCovResidentState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(132, 135)).trim();
    }
    	
    /**
     * Set the value of covResidentState.
	 * @param value the new value of covResidentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovResidentState
     */
    public void setCovResidentState(String value)
        throws CopyObjectException
    {
        validateString("covResidentState", 3, value);
        replaceBytes(132, 135, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covApplnState.
	 * @return the value of covApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovApplnState
     */
    public String getCovApplnState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(135, 138)).trim();
    }
    	
    /**
     * Set the value of covApplnState.
	 * @param value the new value of covApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovApplnState
     */
    public void setCovApplnState(String value)
        throws CopyObjectException
    {
        validateString("covApplnState", 3, value);
        replaceBytes(135, 138, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covDeliveryState.
	 * @return the value of covDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovDeliveryState
     */
    public String getCovDeliveryState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(138, 141)).trim();
    }
    	
    /**
     * Set the value of covDeliveryState.
	 * @param value the new value of covDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovDeliveryState
     */
    public void setCovDeliveryState(String value)
        throws CopyObjectException
    {
        validateString("covDeliveryState", 3, value);
        replaceBytes(138, 141, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covIssueCounty.
	 * @return the value of covIssueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovIssueCounty
     */
    public String getCovIssueCounty()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(141, 147)).trim();
    }
    	
    /**
     * Set the value of covIssueCounty.
	 * @param value the new value of covIssueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovIssueCounty
     */
    public void setCovIssueCounty(String value)
        throws CopyObjectException
    {
        validateString("covIssueCounty", 6, value);
        replaceBytes(141, 147, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of thirdPartyAgent.
	 * @return the value of thirdPartyAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setThirdPartyAgent
     */
    public String getThirdPartyAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(147, 157)).trim();
    }
    	
    /**
     * Set the value of thirdPartyAgent.
	 * @param value the new value of thirdPartyAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getThirdPartyAgent
     */
    public void setThirdPartyAgent(String value)
        throws CopyObjectException
    {
        validateString("thirdPartyAgent", 10, value);
        replaceBytes(147, 157, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of thirdPartyProfile.
	 * @return the value of thirdPartyProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setThirdPartyProfile
     */
    public String getThirdPartyProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(157, 160)).trim();
    }
    	
    /**
     * Set the value of thirdPartyProfile.
	 * @param value the new value of thirdPartyProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getThirdPartyProfile
     */
    public void setThirdPartyProfile(String value)
        throws CopyObjectException
    {
        validateString("thirdPartyProfile", 3, value);
        replaceBytes(157, 160, convertToHost(Converter.ALPHANUM, 3, 0, value));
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
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "Level1AgentRoleCode", detailList);
        addDetail(prefix, "Level1AgentId", detailList);
        addDetail(prefix, "Level1AgentProfile", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "PolicyEffectiveDate", detailList);
        addDetail(prefix, "ApplicationDate", detailList);
        addDetail(prefix, "CoveragePlanCode", detailList);
        addDetail(prefix, "StatutoryCompanyCode", detailList);
        addDetail(prefix, "ProductCode", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "ProducerGroupCode", detailList);
        addDetail(prefix, "BypassEditInd", detailList);
        addDetail(prefix, "ResidentState", detailList);
        addDetail(prefix, "AgentReplacementVerify", detailList);
        addDetail(prefix, "IssueCounty", detailList);
        addDetail(prefix, "CommOption", detailList);
        addDetail(prefix, "HierarchyOverrideSw", detailList);
        addDetail(prefix, "CoverageAndSequenceAddedSw", detailList);
        addDetail(prefix, "TrxCode", detailList);
        addDetail(prefix, "PremiumIndicator", detailList);
        addDetail(prefix, "InitialPremInd", detailList);
        addDetail(prefix, "EventIssueState", detailList);
        addDetail(prefix, "PcrHoRecvdDate", detailList);
        addDetail(prefix, "PcrApplnState", detailList);
        addDetail(prefix, "PcrDeliveryState", detailList);
        addDetail(prefix, "CovHoRecvdDate", detailList);
        addDetail(prefix, "CoverageEffectiveDate", detailList);
        addDetail(prefix, "CovIssueState", detailList);
        addDetail(prefix, "CovResidentState", detailList);
        addDetail(prefix, "CovApplnState", detailList);
        addDetail(prefix, "CovDeliveryState", detailList);
        addDetail(prefix, "CovIssueCounty", detailList);
        addDetail(prefix, "ThirdPartyAgent", detailList);
        addDetail(prefix, "ThirdPartyProfile", detailList);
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
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("Level1AgentRoleCode", getLevel1AgentRoleCode());
        builder.append("Level1AgentId", getLevel1AgentId());
        builder.append("Level1AgentProfile", getLevel1AgentProfile());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("PolicyEffectiveDate", getPolicyEffectiveDate());
        builder.append("ApplicationDate", getApplicationDate());
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("StatutoryCompanyCode", getStatutoryCompanyCode());
        builder.append("ProductCode", getProductCode());
        builder.append("StateCode", getStateCode());
        builder.append("ProducerGroupCode", getProducerGroupCode());
        builder.append("BypassEditInd", getBypassEditInd());
        builder.append("ResidentState", getResidentState());
        builder.append("AgentReplacementVerify", getAgentReplacementVerify());
        builder.append("IssueCounty", getIssueCounty());
        builder.append("CommOption", getCommOption());
        builder.append("HierarchyOverrideSw", getHierarchyOverrideSw());
        builder.append("CoverageAndSequenceAddedSw", getCoverageAndSequenceAddedSw());
        builder.append("TrxCode", getTrxCode());
        builder.append("PremiumIndicator", getPremiumIndicator());
        builder.append("InitialPremInd", getInitialPremInd());
        builder.append("EventIssueState", getEventIssueState());
        builder.append("PcrHoRecvdDate", getPcrHoRecvdDate());
        builder.append("PcrApplnState", getPcrApplnState());
        builder.append("PcrDeliveryState", getPcrDeliveryState());
        builder.append("CovHoRecvdDate", getCovHoRecvdDate());
        builder.append("CoverageEffectiveDate", getCoverageEffectiveDate());
        builder.append("CovIssueState", getCovIssueState());
        builder.append("CovResidentState", getCovResidentState());
        builder.append("CovApplnState", getCovApplnState());
        builder.append("CovDeliveryState", getCovDeliveryState());
        builder.append("CovIssueCounty", getCovIssueCounty());
        builder.append("ThirdPartyAgent", getThirdPartyAgent());
        builder.append("ThirdPartyProfile", getThirdPartyProfile());
        return builder.toString();
	}
}
