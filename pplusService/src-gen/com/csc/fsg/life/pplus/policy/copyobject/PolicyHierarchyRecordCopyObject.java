package com.csc.fsg.life.pplus.policy.copyobject;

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

import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordAlternatePhrKey;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordFirstYearCommissions;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordRenewalCommissions;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordServiceFees;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordCoveragePhaseEntries;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordSequenceNoEntries;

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
 *  Copy Object class that represents copybook CIUAOPH1.
 */
public class PolicyHierarchyRecordCopyObject
    extends CopyObject 
    implements PolicyHierarchyRecord 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support PolicyHierarchyRecordAlternatePhrKey external group. */
    private PolicyHierarchyRecordAlternatePhrKeyCopyObject policyHierarchyRecordAlternatePhrKeyCopyObject;
    
    /** Object to support PolicyHierarchyRecordFirstYearCommissions external group. */
    private PolicyHierarchyRecordFirstYearCommissionsCopyObject policyHierarchyRecordFirstYearCommissionsCopyObject;
    
    /** Object to support PolicyHierarchyRecordRenewalCommissions external group. */
    private PolicyHierarchyRecordRenewalCommissionsCopyObject policyHierarchyRecordRenewalCommissionsCopyObject;
    
    /** Object to support PolicyHierarchyRecordServiceFees external group. */
    private PolicyHierarchyRecordServiceFeesCopyObject policyHierarchyRecordServiceFeesCopyObject;
  
    /** List to support PolicyHierarchyRecordCoveragePhaseEntries occurs. */
    private List<PolicyHierarchyRecordCoveragePhaseEntries> policyHierarchyRecordCoveragePhaseEntries;
  
    /** List to support PolicyHierarchyRecordSequenceNoEntries occurs. */
    private List<PolicyHierarchyRecordSequenceNoEntries> policyHierarchyRecordSequenceNoEntries;

    /**
	 * Default PolicyHierarchyRecordCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyHierarchyRecordCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[777];
        try {
            policyHierarchyRecordAlternatePhrKeyCopyObject = new PolicyHierarchyRecordAlternatePhrKeyCopyObject();
            replaceBytes(0, 56, policyHierarchyRecordAlternatePhrKeyCopyObject.toBytes());
            setCompanyCode("");
            setPolicyNumber("");
            setProducerGroupCode("");
            setLevel1AgentRoleCode("");
            setLevel1AgentId("");
            setLevel1AgentProfile("");
            try {
            	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            setHierarchyLevel("");
            setAgentId("");
            setAgentProfile("");
            setLastChangeOperator("");
            setLastChangeDate(null);
            setHierarchyEffectiveDate(null);
            setAdvanceBalance(new Double(0.0));
            setContractTypeCode("");
            policyHierarchyRecordFirstYearCommissionsCopyObject = new PolicyHierarchyRecordFirstYearCommissionsCopyObject();
            replaceBytes(150, 174, policyHierarchyRecordFirstYearCommissionsCopyObject.toBytes());
            policyHierarchyRecordRenewalCommissionsCopyObject = new PolicyHierarchyRecordRenewalCommissionsCopyObject();
            replaceBytes(174, 198, policyHierarchyRecordRenewalCommissionsCopyObject.toBytes());
            setAssetBasedCommissions(new Double(0.0));
            setCoiCommissions(new Double(0.0));
            setSurrenderedCommissions(new Double(0.0));
            setNextScheduledRecoupmentDate(null);
            policyHierarchyRecordServiceFeesCopyObject = new PolicyHierarchyRecordServiceFeesCopyObject();
            replaceBytes(224, 248, policyHierarchyRecordServiceFeesCopyObject.toBytes());
            setExpenseAllowances(new Double(0.0));
            setSurrenderedExpAllowances(new Double(0.0));
            setCpmCounter(new Long(0));
            setWaccIndicator("");
            setLicenseErrorCode("");
            setCafOtoCode("");
            replaceBytes(273, 317, convertToHost(Converter.ALPHANUM, 44, 0, ""));
            setRetainedCommBalance(new Double(0.0));
            setCommissionRateOverride(new Double(0.0));
            setTableEntryOverride("");
            setOverrideIndicator("");
            policyHierarchyRecordCoveragePhaseEntries = new FixedSizeArrayList<PolicyHierarchyRecordCoveragePhaseEntries>(99);
            PolicyHierarchyRecordCoveragePhaseEntriesCopyObject policyHierarchyRecordCoveragePhaseEntriesCopyObject = new PolicyHierarchyRecordCoveragePhaseEntriesCopyObject();
            for (int i=0; i<99; i++) {
                int start = 332 + (i * 3);
                int end = start + 3;
                replaceBytes(start, end, policyHierarchyRecordCoveragePhaseEntriesCopyObject.toBytes());
            }
            policyHierarchyRecordSequenceNoEntries = new FixedSizeArrayList<PolicyHierarchyRecordSequenceNoEntries>(40);
            PolicyHierarchyRecordSequenceNoEntriesCopyObject policyHierarchyRecordSequenceNoEntriesCopyObject = new PolicyHierarchyRecordSequenceNoEntriesCopyObject();
            for (int i=0; i<40; i++) {
                int start = 629 + (i * 3);
                int end = start + 3;
                replaceBytes(start, end, policyHierarchyRecordSequenceNoEntriesCopyObject.toBytes());
            }
            setTimeStamp("");
            setPositionTypeInd("");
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
            policyHierarchyRecordAlternatePhrKeyCopyObject.init(userContext);
            replaceBytes(0, 56, policyHierarchyRecordAlternatePhrKeyCopyObject.toBytes());
            policyHierarchyRecordFirstYearCommissionsCopyObject.init(userContext);
            replaceBytes(150, 174, policyHierarchyRecordFirstYearCommissionsCopyObject.toBytes());
            policyHierarchyRecordRenewalCommissionsCopyObject.init(userContext);
            replaceBytes(174, 198, policyHierarchyRecordRenewalCommissionsCopyObject.toBytes());
            policyHierarchyRecordServiceFeesCopyObject.init(userContext);
            replaceBytes(224, 248, policyHierarchyRecordServiceFeesCopyObject.toBytes());
            //bypass occurs group policyHierarchyRecordCoveragePhaseEntries
            //bypass occurs group policyHierarchyRecordSequenceNoEntries
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PolicyHierarchyRecordCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyHierarchyRecordCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 777)
            throw new CopyObjectException("Invalid length for PolicyHierarchyRecord copybook, length must be less than 777 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        policyHierarchyRecordAlternatePhrKeyCopyObject = new PolicyHierarchyRecordAlternatePhrKeyCopyObject(userContext, getBytes(0, 56));
        policyHierarchyRecordFirstYearCommissionsCopyObject = new PolicyHierarchyRecordFirstYearCommissionsCopyObject(userContext, getBytes(150, 174));
        policyHierarchyRecordRenewalCommissionsCopyObject = new PolicyHierarchyRecordRenewalCommissionsCopyObject(userContext, getBytes(174, 198));
        policyHierarchyRecordServiceFeesCopyObject = new PolicyHierarchyRecordServiceFeesCopyObject(userContext, getBytes(224, 248));
        policyHierarchyRecordCoveragePhaseEntries = new FixedSizeArrayList<PolicyHierarchyRecordCoveragePhaseEntries>(99);
        for (int i=0; i<99; i++) {
            int start = 332 + (i * 3);
            int end = start + 3;
            PolicyHierarchyRecordCoveragePhaseEntriesCopyObject policyHierarchyRecordCoveragePhaseEntriesCopyObject = new PolicyHierarchyRecordCoveragePhaseEntriesCopyObject(userContext, getBytes(start, end));
            if (policyHierarchyRecordCoveragePhaseEntriesCopyObject.isPolicyHierarchyRecordCoveragePhaseEntriesPopulated())
                policyHierarchyRecordCoveragePhaseEntries.add(policyHierarchyRecordCoveragePhaseEntriesCopyObject);
            else
                break;
        }
        policyHierarchyRecordSequenceNoEntries = new FixedSizeArrayList<PolicyHierarchyRecordSequenceNoEntries>(40);
        for (int i=0; i<40; i++) {
            int start = 629 + (i * 3);
            int end = start + 3;
            PolicyHierarchyRecordSequenceNoEntriesCopyObject policyHierarchyRecordSequenceNoEntriesCopyObject = new PolicyHierarchyRecordSequenceNoEntriesCopyObject(userContext, getBytes(start, end));
            if (policyHierarchyRecordSequenceNoEntriesCopyObject.isPolicyHierarchyRecordSequenceNoEntriesPopulated())
                policyHierarchyRecordSequenceNoEntries.add(policyHierarchyRecordSequenceNoEntriesCopyObject);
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
		return "CIUAOPH1";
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
        replaceBytes(0, 56, policyHierarchyRecordAlternatePhrKeyCopyObject.toBytes());
        replaceBytes(150, 174, policyHierarchyRecordFirstYearCommissionsCopyObject.toBytes());
        replaceBytes(174, 198, policyHierarchyRecordRenewalCommissionsCopyObject.toBytes());
        replaceBytes(224, 248, policyHierarchyRecordServiceFeesCopyObject.toBytes());
        for (int i=0; i<policyHierarchyRecordCoveragePhaseEntries.size(); i++) {
            int start = 332 + (i * 3);
            int end = start + 3;
            replaceBytes(start, end, ((PolicyHierarchyRecordCoveragePhaseEntriesCopyObject)policyHierarchyRecordCoveragePhaseEntries.get(i)).toBytes());
        }
        
        PolicyHierarchyRecordCoveragePhaseEntriesCopyObject policyHierarchyRecordCoveragePhaseEntriesCopyObject = new PolicyHierarchyRecordCoveragePhaseEntriesCopyObject();
        for (int i=policyHierarchyRecordCoveragePhaseEntries.size(); i<99; i++) {
            int start = 332 + (i * 3);
            int end = start + 3;
            replaceBytes(start, end, policyHierarchyRecordCoveragePhaseEntriesCopyObject.toBytes());
        }
        for (int i=0; i<policyHierarchyRecordSequenceNoEntries.size(); i++) {
            int start = 629 + (i * 3);
            int end = start + 3;
            replaceBytes(start, end, ((PolicyHierarchyRecordSequenceNoEntriesCopyObject)policyHierarchyRecordSequenceNoEntries.get(i)).toBytes());
        }
        
        PolicyHierarchyRecordSequenceNoEntriesCopyObject policyHierarchyRecordSequenceNoEntriesCopyObject = new PolicyHierarchyRecordSequenceNoEntriesCopyObject();
        for (int i=policyHierarchyRecordSequenceNoEntries.size(); i<40; i++) {
            int start = 629 + (i * 3);
            int end = start + 3;
            replaceBytes(start, end, policyHierarchyRecordSequenceNoEntriesCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     *  Get Object to support PolicyHierarchyRecordAlternatePhrKey external group.
	 *  @return the Object to support PolicyHierarchyRecordAlternatePhrKey external group.
	 *  @see #setPolicyHierarchyRecordAlternatePhrKey
     */
    public PolicyHierarchyRecordAlternatePhrKey getPolicyHierarchyRecordAlternatePhrKey() {
        return policyHierarchyRecordAlternatePhrKeyCopyObject;
    }
    
    /**
     *  Set Object to support PolicyHierarchyRecordAlternatePhrKey external group.
	 *  @param value The new value for the support object.
	 *  @see #getPolicyHierarchyRecordAlternatePhrKey
     */
    public void setPolicyHierarchyRecordAlternatePhrKey(PolicyHierarchyRecordAlternatePhrKey value) {
        policyHierarchyRecordAlternatePhrKeyCopyObject = (PolicyHierarchyRecordAlternatePhrKeyCopyObject)value;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(56, 59)).trim();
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
        replaceBytes(56, 59, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(59, 74)).trim();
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
        replaceBytes(59, 74, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of producerGroupCode.
	 * @return the value of producerGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGroupCode
     */
    public String getProducerGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(74, 76)).trim();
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
        replaceBytes(74, 76, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of level1AgentRoleCode.
	 * @return the value of level1AgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentRoleCode
     */
    public String getLevel1AgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(76, 78)).trim();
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
        replaceBytes(76, 78, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of level1AgentId.
	 * @return the value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentId
     */
    public String getLevel1AgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(78, 88)).trim();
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
        replaceBytes(78, 88, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of level1AgentProfile.
	 * @return the value of level1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentProfile
     */
    public String getLevel1AgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(88, 91)).trim();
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
        replaceBytes(88, 91, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(91, 99);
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
        setDate("terminationDate", 91, 99, value);
    }
    
    /**
     * Get the value of hierarchyLevel.
	 * @return the value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyLevel
     */
    public String getHierarchyLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(99, 101)).trim();
    }
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(String value)
        throws CopyObjectException
    {
        validateString("hierarchyLevel", 2, value);
        replaceBytes(99, 101, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(101, 111)).trim();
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
        replaceBytes(101, 111, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(111, 114)).trim();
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
        replaceBytes(111, 114, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(114, 122)).trim();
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
        replaceBytes(114, 122, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(122, 130);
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
        setDate("lastChangeDate", 122, 130, value);
    }
    
    /**
     * Get the value of hierarchyEffectiveDate.
	 * @return the value of hierarchyEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyEffectiveDate
     */
    public Date getHierarchyEffectiveDate()
    {
        return getDate(130, 138);
    }
    	
    /**
     * Set the value of hierarchyEffectiveDate.
	 * @param value the new value of hierarchyEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyEffectiveDate
     */
    public void setHierarchyEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("hierarchyEffectiveDate", 130, 138, value);
    }
    
    /**
     * Get the value of advanceBalance.
	 * @return the value of advanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceBalance
     */
    public Double getAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(138, 144)));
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
        replaceBytes(138, 144, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of contractTypeCode.
	 * @return the value of contractTypeCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractTypeCode
     */
    public String getContractTypeCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(144, 150)).trim();
    }
    	
    /**
     * Set the value of contractTypeCode.
	 * @param value the new value of contractTypeCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContractTypeCode
     */
    public void setContractTypeCode(String value)
        throws CopyObjectException
    {
        validateString("contractTypeCode", 6, value);
        replaceBytes(144, 150, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     *  Get Object to support PolicyHierarchyRecordFirstYearCommissions external group.
	 *  @return the Object to support PolicyHierarchyRecordFirstYearCommissions external group.
	 *  @see #setPolicyHierarchyRecordFirstYearCommissions
     */
    public PolicyHierarchyRecordFirstYearCommissions getPolicyHierarchyRecordFirstYearCommissions() {
        return policyHierarchyRecordFirstYearCommissionsCopyObject;
    }
    
    /**
     *  Set Object to support PolicyHierarchyRecordFirstYearCommissions external group.
	 *  @param value The new value for the support object.
	 *  @see #getPolicyHierarchyRecordFirstYearCommissions
     */
    public void setPolicyHierarchyRecordFirstYearCommissions(PolicyHierarchyRecordFirstYearCommissions value) {
        policyHierarchyRecordFirstYearCommissionsCopyObject = (PolicyHierarchyRecordFirstYearCommissionsCopyObject)value;
    }
    
    /**
     *  Get Object to support PolicyHierarchyRecordRenewalCommissions external group.
	 *  @return the Object to support PolicyHierarchyRecordRenewalCommissions external group.
	 *  @see #setPolicyHierarchyRecordRenewalCommissions
     */
    public PolicyHierarchyRecordRenewalCommissions getPolicyHierarchyRecordRenewalCommissions() {
        return policyHierarchyRecordRenewalCommissionsCopyObject;
    }
    
    /**
     *  Set Object to support PolicyHierarchyRecordRenewalCommissions external group.
	 *  @param value The new value for the support object.
	 *  @see #getPolicyHierarchyRecordRenewalCommissions
     */
    public void setPolicyHierarchyRecordRenewalCommissions(PolicyHierarchyRecordRenewalCommissions value) {
        policyHierarchyRecordRenewalCommissionsCopyObject = (PolicyHierarchyRecordRenewalCommissionsCopyObject)value;
    }
    
    /**
     * Get the value of assetBasedCommissions.
	 * @return the value of assetBasedCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssetBasedCommissions
     */
    public Double getAssetBasedCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(198, 204)));
    }
    	
    /**
     * Set the value of assetBasedCommissions.
	 * @param value the new value of assetBasedCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAssetBasedCommissions
     */
    public void setAssetBasedCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("assetBasedCommissions", 6, 2, value);
        replaceBytes(198, 204, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of coiCommissions.
	 * @return the value of coiCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoiCommissions
     */
    public Double getCoiCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(204, 210)));
    }
    	
    /**
     * Set the value of coiCommissions.
	 * @param value the new value of coiCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoiCommissions
     */
    public void setCoiCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("coiCommissions", 6, 2, value);
        replaceBytes(204, 210, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of surrenderedCommissions.
	 * @return the value of surrenderedCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSurrenderedCommissions
     */
    public Double getSurrenderedCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(210, 216)));
    }
    	
    /**
     * Set the value of surrenderedCommissions.
	 * @param value the new value of surrenderedCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSurrenderedCommissions
     */
    public void setSurrenderedCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("surrenderedCommissions", 6, 2, value);
        replaceBytes(210, 216, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nextScheduledRecoupmentDate.
	 * @return the value of nextScheduledRecoupmentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextScheduledRecoupmentDate
     */
    public Date getNextScheduledRecoupmentDate()
    {
        return getDate(216, 224);
    }
    	
    /**
     * Set the value of nextScheduledRecoupmentDate.
	 * @param value the new value of nextScheduledRecoupmentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextScheduledRecoupmentDate
     */
    public void setNextScheduledRecoupmentDate(Date value)
        throws CopyObjectException
    {
        setDate("nextScheduledRecoupmentDate", 216, 224, value);
    }
    
    /**
     *  Get Object to support PolicyHierarchyRecordServiceFees external group.
	 *  @return the Object to support PolicyHierarchyRecordServiceFees external group.
	 *  @see #setPolicyHierarchyRecordServiceFees
     */
    public PolicyHierarchyRecordServiceFees getPolicyHierarchyRecordServiceFees() {
        return policyHierarchyRecordServiceFeesCopyObject;
    }
    
    /**
     *  Set Object to support PolicyHierarchyRecordServiceFees external group.
	 *  @param value The new value for the support object.
	 *  @see #getPolicyHierarchyRecordServiceFees
     */
    public void setPolicyHierarchyRecordServiceFees(PolicyHierarchyRecordServiceFees value) {
        policyHierarchyRecordServiceFeesCopyObject = (PolicyHierarchyRecordServiceFeesCopyObject)value;
    }
    
    /**
     * Get the value of expenseAllowances.
	 * @return the value of expenseAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpenseAllowances
     */
    public Double getExpenseAllowances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(248, 254)));
    }
    	
    /**
     * Set the value of expenseAllowances.
	 * @param value the new value of expenseAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExpenseAllowances
     */
    public void setExpenseAllowances(Double value)
        throws CopyObjectException
    {
        validateDouble("expenseAllowances", 6, 2, value);
        replaceBytes(248, 254, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of surrenderedExpAllowances.
	 * @return the value of surrenderedExpAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSurrenderedExpAllowances
     */
    public Double getSurrenderedExpAllowances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(254, 260)));
    }
    	
    /**
     * Set the value of surrenderedExpAllowances.
	 * @param value the new value of surrenderedExpAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSurrenderedExpAllowances
     */
    public void setSurrenderedExpAllowances(Double value)
        throws CopyObjectException
    {
        validateDouble("surrenderedExpAllowances", 6, 2, value);
        replaceBytes(254, 260, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of cpmCounter.
	 * @return the value of cpmCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCpmCounter
     */
    public Long getCpmCounter()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(260, 262)));
    }
    	
    /**
     * Set the value of cpmCounter.
	 * @param value the new value of cpmCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCpmCounter
     */
    public void setCpmCounter(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("cpmCounter", 2, 0, value);
        replaceBytes(260, 262, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of waccIndicator.
	 * @return the value of waccIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWaccIndicator
     */
    public String getWaccIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(262, 263)).trim();
    }
    	
    /**
     * Set the value of waccIndicator.
	 * @param value the new value of waccIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWaccIndicator
     */
    public void setWaccIndicator(String value)
        throws CopyObjectException
    {
        validateString("waccIndicator", 1, value);
        replaceBytes(262, 263, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licenseErrorCode.
	 * @return the value of licenseErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseErrorCode
     */
    public String getLicenseErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(263, 267)).trim();
    }
    	
    /**
     * Set the value of licenseErrorCode.
	 * @param value the new value of licenseErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseErrorCode
     */
    public void setLicenseErrorCode(String value)
        throws CopyObjectException
    {
        validateString("licenseErrorCode", 4, value);
        replaceBytes(263, 267, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of cafOtoCode.
	 * @return the value of cafOtoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCafOtoCode
     */
    public String getCafOtoCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(267, 273)).trim();
    }
    	
    /**
     * Set the value of cafOtoCode.
	 * @param value the new value of cafOtoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCafOtoCode
     */
    public void setCafOtoCode(String value)
        throws CopyObjectException
    {
        validateString("cafOtoCode", 6, value);
        replaceBytes(267, 273, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of retainedCommBalance.
	 * @return the value of retainedCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRetainedCommBalance
     */
    public Double getRetainedCommBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(317, 323)));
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
        replaceBytes(317, 323, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionRateOverride.
	 * @return the value of commissionRateOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionRateOverride
     */
    public Double getCommissionRateOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 5, 6, getBytes(323, 328)));
    }
    	
    /**
     * Set the value of commissionRateOverride.
	 * @param value the new value of commissionRateOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionRateOverride
     */
    public void setCommissionRateOverride(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionRateOverride", 5, 6, value);
        replaceBytes(323, 328, convertToHost(Converter.SPACKED, 5, 6, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionRatePercent.
	 * @return the value of commissionRatePercent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionRatePercent
     */
    public Double getCommissionRatePercent()
    {
        return new Double(convertFromHost(Converter.SPACKED, 5, 8, getBytes(323, 328)));
    }
    	
    /**
     * Set the value of commissionRatePercent.
	 * @param value the new value of commissionRatePercent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionRatePercent
     */
    public void setCommissionRatePercent(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionRatePercent", 5, 8, value);
        replaceBytes(323, 328, convertToHost(Converter.SPACKED, 5, 8, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionRatePct.
	 * @return the value of commissionRatePct.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionRatePct
     */
    public Long getCommissionRatePct()
    {
        return new Long(convertFromHost(Converter.SPACKED, 5, 0, getBytes(323, 328)));
    }
    	
    /**
     * Set the value of commissionRatePct.
	 * @param value the new value of commissionRatePct.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionRatePct
     */
    public void setCommissionRatePct(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("commissionRatePct", 5, 0, value);
        replaceBytes(323, 328, convertToHost(Converter.SPACKED, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of tableEntryOverride.
	 * @return the value of tableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTableEntryOverride
     */
    public String getTableEntryOverride()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(328, 331)).trim();
    }
    	
    /**
     * Set the value of tableEntryOverride.
	 * @param value the new value of tableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTableEntryOverride
     */
    public void setTableEntryOverride(String value)
        throws CopyObjectException
    {
        validateString("tableEntryOverride", 3, value);
        replaceBytes(328, 331, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of overrideIndicator.
	 * @return the value of overrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverrideIndicator
     */
    public String getOverrideIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(331, 332)).trim();
    }
    	
    /**
     * Set the value of overrideIndicator.
	 * @param value the new value of overrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverrideIndicator
     */
    public void setOverrideIndicator(String value)
        throws CopyObjectException
    {
        validateString("overrideIndicator", 1, value);
        replaceBytes(331, 332, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get List supporting policyHierarchyRecordCoveragePhaseEntries occurs.
	 * @return the list supporting policyHierarchyRecordCoveragePhaseEntries occurs.
	 */
    public List<PolicyHierarchyRecordCoveragePhaseEntries> getPolicyHierarchyRecordCoveragePhaseEntries() {
        return policyHierarchyRecordCoveragePhaseEntries;
    }
    
    /**
     * Create an new instance of PolicyHierarchyRecordCoveragePhaseEntriesCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyHierarchyRecordCoveragePhaseEntries createPolicyHierarchyRecordCoveragePhaseEntries() 
        throws CopyObjectException
    {
        PolicyHierarchyRecordCoveragePhaseEntriesCopyObject obj = new PolicyHierarchyRecordCoveragePhaseEntriesCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyHierarchyRecordCoveragePhaseEntriesCopyObject from List supporting policyHierarchyRecordCoveragePhaseEntries occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyHierarchyRecordCoveragePhaseEntries(PolicyHierarchyRecordCoveragePhaseEntries value) {
        return policyHierarchyRecordCoveragePhaseEntries.remove(value);
    }
    
    /**
     * Get List supporting policyHierarchyRecordSequenceNoEntries occurs.
	 * @return the list supporting policyHierarchyRecordSequenceNoEntries occurs.
	 */
    public List<PolicyHierarchyRecordSequenceNoEntries> getPolicyHierarchyRecordSequenceNoEntries() {
        return policyHierarchyRecordSequenceNoEntries;
    }
    
    /**
     * Create an new instance of PolicyHierarchyRecordSequenceNoEntriesCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyHierarchyRecordSequenceNoEntries createPolicyHierarchyRecordSequenceNoEntries() 
        throws CopyObjectException
    {
        PolicyHierarchyRecordSequenceNoEntriesCopyObject obj = new PolicyHierarchyRecordSequenceNoEntriesCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyHierarchyRecordSequenceNoEntriesCopyObject from List supporting policyHierarchyRecordSequenceNoEntries occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyHierarchyRecordSequenceNoEntries(PolicyHierarchyRecordSequenceNoEntries value) {
        return policyHierarchyRecordSequenceNoEntries.remove(value);
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(749, 775)).trim();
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
        replaceBytes(749, 775, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of positionTypeInd.
	 * @return the value of positionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeInd
     */
    public String getPositionTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(775, 777)).trim();
    }
    	
    /**
     * Set the value of positionTypeInd.
	 * @param value the new value of positionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPositionTypeInd
     */
    public void setPositionTypeInd(String value)
        throws CopyObjectException
    {
        validateString("positionTypeInd", 2, value);
        replaceBytes(775, 777, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of positionTypeIndNum.
	 * @return the value of positionTypeIndNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeIndNum
     */
    public Long getPositionTypeIndNum()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(775, 777)));
    }
    	
    /**
     * Set the value of positionTypeIndNum.
	 * @param value the new value of positionTypeIndNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPositionTypeIndNum
     */
    public void setPositionTypeIndNum(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("positionTypeIndNum", 2, 0, value);
        replaceBytes(775, 777, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate((CopyObject)getPolicyHierarchyRecordAlternatePhrKey(), e);
        validate((CopyObject)getPolicyHierarchyRecordFirstYearCommissions(), e);
        validate((CopyObject)getPolicyHierarchyRecordRenewalCommissions(), e);
        validate((CopyObject)getPolicyHierarchyRecordServiceFees(), e);
        validate(getPolicyHierarchyRecordCoveragePhaseEntries(), e);
        validate(getPolicyHierarchyRecordSequenceNoEntries(), e);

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
        if (getPolicyHierarchyRecordAlternatePhrKey() != null)
		    detailList.addAll(((CopyObject)getPolicyHierarchyRecordAlternatePhrKey()).toDetailList(prefix + "PolicyHierarchyRecordAlternatePhrKey."));
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "ProducerGroupCode", detailList);
        addDetail(prefix, "Level1AgentRoleCode", detailList);
        addDetail(prefix, "Level1AgentId", detailList);
        addDetail(prefix, "Level1AgentProfile", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "HierarchyLevel", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "HierarchyEffectiveDate", detailList);
        addDetail(prefix, "AdvanceBalance", detailList);
        addDetail(prefix, "ContractTypeCode", detailList);
        if (getPolicyHierarchyRecordFirstYearCommissions() != null)
		    detailList.addAll(((CopyObject)getPolicyHierarchyRecordFirstYearCommissions()).toDetailList(prefix + "PolicyHierarchyRecordFirstYearCommissions."));
        if (getPolicyHierarchyRecordRenewalCommissions() != null)
		    detailList.addAll(((CopyObject)getPolicyHierarchyRecordRenewalCommissions()).toDetailList(prefix + "PolicyHierarchyRecordRenewalCommissions."));
        addDetail(prefix, "AssetBasedCommissions", detailList);
        addDetail(prefix, "CoiCommissions", detailList);
        addDetail(prefix, "SurrenderedCommissions", detailList);
        addDetail(prefix, "NextScheduledRecoupmentDate", detailList);
        if (getPolicyHierarchyRecordServiceFees() != null)
		    detailList.addAll(((CopyObject)getPolicyHierarchyRecordServiceFees()).toDetailList(prefix + "PolicyHierarchyRecordServiceFees."));
        addDetail(prefix, "ExpenseAllowances", detailList);
        addDetail(prefix, "SurrenderedExpAllowances", detailList);
        addDetail(prefix, "CpmCounter", detailList);
        addDetail(prefix, "WaccIndicator", detailList);
        addDetail(prefix, "LicenseErrorCode", detailList);
        addDetail(prefix, "CafOtoCode", detailList);
        addDetail(prefix, "RetainedCommBalance", detailList);
        addDetail(prefix, "CommissionRateOverride", detailList);
        addDetail(prefix, "TableEntryOverride", detailList);
        addDetail(prefix, "OverrideIndicator", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyHierarchyRecordCoveragePhaseEntries", getPolicyHierarchyRecordCoveragePhaseEntries()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyHierarchyRecordSequenceNoEntries", getPolicyHierarchyRecordSequenceNoEntries()));
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "PositionTypeInd", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("PolicyHierarchyRecordAlternatePhrKey", getPolicyHierarchyRecordAlternatePhrKey());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("ProducerGroupCode", getProducerGroupCode());
        builder.append("Level1AgentRoleCode", getLevel1AgentRoleCode());
        builder.append("Level1AgentId", getLevel1AgentId());
        builder.append("Level1AgentProfile", getLevel1AgentProfile());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("HierarchyLevel", getHierarchyLevel());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("HierarchyEffectiveDate", getHierarchyEffectiveDate());
        builder.append("AdvanceBalance", getAdvanceBalance());
        builder.append("ContractTypeCode", getContractTypeCode());
        builder.append("PolicyHierarchyRecordFirstYearCommissions", getPolicyHierarchyRecordFirstYearCommissions());
        builder.append("PolicyHierarchyRecordRenewalCommissions", getPolicyHierarchyRecordRenewalCommissions());
        builder.append("AssetBasedCommissions", getAssetBasedCommissions());
        builder.append("CoiCommissions", getCoiCommissions());
        builder.append("SurrenderedCommissions", getSurrenderedCommissions());
        builder.append("NextScheduledRecoupmentDate", getNextScheduledRecoupmentDate());
        builder.append("PolicyHierarchyRecordServiceFees", getPolicyHierarchyRecordServiceFees());
        builder.append("ExpenseAllowances", getExpenseAllowances());
        builder.append("SurrenderedExpAllowances", getSurrenderedExpAllowances());
        builder.append("CpmCounter", getCpmCounter());
        builder.append("WaccIndicator", getWaccIndicator());
        builder.append("LicenseErrorCode", getLicenseErrorCode());
        builder.append("CafOtoCode", getCafOtoCode());
        builder.append("RetainedCommBalance", getRetainedCommBalance());
        builder.append("CommissionRateOverride", getCommissionRateOverride());
        builder.append("CommissionRatePercent", getCommissionRatePercent());
        builder.append("CommissionRatePct", getCommissionRatePct());
        builder.append("TableEntryOverride", getTableEntryOverride());
        builder.append("OverrideIndicator", getOverrideIndicator());
        builder.append("PolicyHierarchyRecordCoveragePhaseEntries", getPolicyHierarchyRecordCoveragePhaseEntries());
        builder.append("PolicyHierarchyRecordSequenceNoEntries", getPolicyHierarchyRecordSequenceNoEntries());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("PositionTypeInd", getPositionTypeInd());
        builder.append("PositionTypeIndNum", getPositionTypeIndNum());
        return builder.toString();
	}
}
