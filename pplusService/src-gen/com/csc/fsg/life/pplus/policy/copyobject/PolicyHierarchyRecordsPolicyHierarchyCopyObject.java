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

import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries;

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
 *  Copy Object class that represents copybook CXGDOPHX.
 */
public class PolicyHierarchyRecordsPolicyHierarchyCopyObject
    extends CopyObject 
    implements PolicyHierarchyRecordsPolicyHierarchy 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries occurs. */
    private List<PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries> policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries;
  
    /** List to support PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries occurs. */
    private List<PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries> policyHierarchyRecordsPolicyHierarchySequenceNoEntries;

    /**
	 * Default PolicyHierarchyRecordsPolicyHierarchyCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyHierarchyRecordsPolicyHierarchyCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1113];
        try {
            setXalternatePhrKey("");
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
            setCategory1Commssions(new Double(0.0));
            setCategory2Commssions(new Double(0.0));
            setCategory3Commssions(new Double(0.0));
            setDumpInCommissions(new Double(0.0));
            setCategry1Commssions(new Double(0.0));
            setCategry2Commssions(new Double(0.0));
            setCategry3Commssions(new Double(0.0));
            setDmpInCommissions(new Double(0.0));
            setAssetBasedCommissions(new Double(0.0));
            setCoiCommissions(new Double(0.0));
            setSurrenderCommissions(new Double(0.0));
            setNextSchdRecoupDate(null);
            setCat1Commissions(new Double(0.0));
            setCat2Commissions(new Double(0.0));
            setCat3Commissions(new Double(0.0));
            setDumpinCommissions(new Double(0.0));
            setExpenseAllowance(new Double(0.0));
            setSurrExpenseAllowance(new Double(0.0));
            setCpmCounter(new Long(0));
            setWaccIndicator("");
            replaceBytes(263, 317, convertToHost(Converter.ALPHANUM, 54, 0, ""));
            setRetainedCommissionsBal(new Double(0.0));
            setCommissionRateOr(new Double(0.0));
            setTableEntryOr("");
            setOverrideIndicator("");
            setSexCode("");
            setCorporateName("");
            setLastName("");
            setFirstName("");
            setNamePrefix("");
            setNameSuffix("");
            setTimeStamp("");
            policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries = new FixedSizeArrayList<PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries>(99);
            PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject = new PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject();
            for (int i=0; i<99; i++) {
                int start = 519 + (i * 3);
                int end = start + 3;
                replaceBytes(start, end, policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject.toBytes());
            }
            policyHierarchyRecordsPolicyHierarchySequenceNoEntries = new FixedSizeArrayList<PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries>(40);
            PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject policyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject = new PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject();
            for (int i=0; i<40; i++) {
                int start = 816 + (i * 3);
                int end = start + 3;
                replaceBytes(start, end, policyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject.toBytes());
            }
            setLicenseErrorCode("");
            replaceBytes(940, 1113, convertToHost(Converter.ALPHANUM, 173, 0, ""));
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
            //bypass occurs group policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries
            //bypass occurs group policyHierarchyRecordsPolicyHierarchySequenceNoEntries
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PolicyHierarchyRecordsPolicyHierarchyCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyHierarchyRecordsPolicyHierarchyCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1113)
            throw new CopyObjectException("Invalid length for PolicyHierarchyRecordsPolicyHierarchy copybook, length must be less than 1113 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries = new FixedSizeArrayList<PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries>(99);
        for (int i=0; i<99; i++) {
            int start = 519 + (i * 3);
            int end = start + 3;
            PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject = new PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject(userContext, getBytes(start, end));
            if (policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject.isPolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesPopulated())
                policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries.add(policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject);
            else
                break;
        }
        policyHierarchyRecordsPolicyHierarchySequenceNoEntries = new FixedSizeArrayList<PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries>(40);
        for (int i=0; i<40; i++) {
            int start = 816 + (i * 3);
            int end = start + 3;
            PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject policyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject = new PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject(userContext, getBytes(start, end));
            if (policyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject.isPolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesPopulated())
                policyHierarchyRecordsPolicyHierarchySequenceNoEntries.add(policyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject);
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
		return "CXGDOPHX";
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
        for (int i=0; i<policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries.size(); i++) {
            int start = 519 + (i * 3);
            int end = start + 3;
            replaceBytes(start, end, ((PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject)policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries.get(i)).toBytes());
        }
        
        PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject = new PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject();
        for (int i=policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries.size(); i<99; i++) {
            int start = 519 + (i * 3);
            int end = start + 3;
            replaceBytes(start, end, policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject.toBytes());
        }
        for (int i=0; i<policyHierarchyRecordsPolicyHierarchySequenceNoEntries.size(); i++) {
            int start = 816 + (i * 3);
            int end = start + 3;
            replaceBytes(start, end, ((PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject)policyHierarchyRecordsPolicyHierarchySequenceNoEntries.get(i)).toBytes());
        }
        
        PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject policyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject = new PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject();
        for (int i=policyHierarchyRecordsPolicyHierarchySequenceNoEntries.size(); i<40; i++) {
            int start = 816 + (i * 3);
            int end = start + 3;
            replaceBytes(start, end, policyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject.toBytes());
        }
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isPolicyHierarchyRecordsPolicyHierarchyPopulated()
        throws CopyObjectException
    {
        if (getXalternatePhrKey().trim().length() != 0)
            return true;
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPolicyNumber().trim().length() != 0)
            return true;
        if (getProducerGroupCode().trim().length() != 0)
            return true;
        if (getLevel1AgentRoleCode().trim().length() != 0)
            return true;
        if (getLevel1AgentId().trim().length() != 0)
            return true;
        if (getLevel1AgentProfile().trim().length() != 0)
            return true;
        try {
            if (getTerminationDate() == null || 
        		    !getTerminationDate().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
        	    return true;
        } catch(Exception e) { 
            throw new CopyObjectException(e.getMessage()); 
        }
        if (getHierarchyLevel().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getLastChangeOperator().trim().length() != 0)
            return true;
        if (getLastChangeDate() != null)
            return true;
        if (getHierarchyEffectiveDate() != null)
            return true;
        if (getAdvanceBalance().doubleValue() != 0.0)
            return true;
        if (getContractTypeCode().trim().length() != 0)
            return true;
        if (getCategory1Commssions().doubleValue() != 0.0)
            return true;
        if (getCategory2Commssions().doubleValue() != 0.0)
            return true;
        if (getCategory3Commssions().doubleValue() != 0.0)
            return true;
        if (getDumpInCommissions().doubleValue() != 0.0)
            return true;
        if (getCategry1Commssions().doubleValue() != 0.0)
            return true;
        if (getCategry2Commssions().doubleValue() != 0.0)
            return true;
        if (getCategry3Commssions().doubleValue() != 0.0)
            return true;
        if (getDmpInCommissions().doubleValue() != 0.0)
            return true;
        if (getAssetBasedCommissions().doubleValue() != 0.0)
            return true;
        if (getCoiCommissions().doubleValue() != 0.0)
            return true;
        if (getSurrenderCommissions().doubleValue() != 0.0)
            return true;
        if (getNextSchdRecoupDate() != null)
            return true;
        if (getCat1Commissions().doubleValue() != 0.0)
            return true;
        if (getCat2Commissions().doubleValue() != 0.0)
            return true;
        if (getCat3Commissions().doubleValue() != 0.0)
            return true;
        if (getDumpinCommissions().doubleValue() != 0.0)
            return true;
        if (getExpenseAllowance().doubleValue() != 0.0)
            return true;
        if (getSurrExpenseAllowance().doubleValue() != 0.0)
            return true;
        if (getCpmCounter().longValue() != 0)
            return true;
        if (getWaccIndicator().trim().length() != 0)
            return true;
        if (getRetainedCommissionsBal().doubleValue() != 0.0)
            return true;
        if (getCommissionRateOr().doubleValue() != 0.0)
            return true;
        if (getTableEntryOr().trim().length() != 0)
            return true;
        if (getOverrideIndicator().trim().length() != 0)
            return true;
        if (getSexCode().trim().length() != 0)
            return true;
        if (getCorporateName().trim().length() != 0)
            return true;
        if (getLastName().trim().length() != 0)
            return true;
        if (getFirstName().trim().length() != 0)
            return true;
        if (getNamePrefix().trim().length() != 0)
            return true;
        if (getNameSuffix().trim().length() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        for (int i=0; i<policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries.size(); i++) {
            PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject = (PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject)policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries.get(i); 
            if (policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject.isPolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesPopulated())
                return true;
        }
        for (int i=0; i<policyHierarchyRecordsPolicyHierarchySequenceNoEntries.size(); i++) {
            PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject policyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject = (PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject)policyHierarchyRecordsPolicyHierarchySequenceNoEntries.get(i); 
            if (policyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject.isPolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesPopulated())
                return true;
        }
        if (getLicenseErrorCode().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of xalternatePhrKey.
	 * @return the value of xalternatePhrKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setXalternatePhrKey
     */
    public String getXalternatePhrKey()
    {
        return convertFromHost(Converter.ALPHANUM, 56, 0, getBytes(0, 56)).trim();
    }
    	
    /**
     * Set the value of xalternatePhrKey.
	 * @param value the new value of xalternatePhrKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getXalternatePhrKey
     */
    public void setXalternatePhrKey(String value)
        throws CopyObjectException
    {
        validateString("xalternatePhrKey", 56, value);
        replaceBytes(0, 56, convertToHost(Converter.ALPHANUM, 56, 0, value));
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
     * Get the value of category1Commssions.
	 * @return the value of category1Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategory1Commssions
     */
    public Double getCategory1Commssions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(150, 156)));
    }
    	
    /**
     * Set the value of category1Commssions.
	 * @param value the new value of category1Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategory1Commssions
     */
    public void setCategory1Commssions(Double value)
        throws CopyObjectException
    {
        validateDouble("category1Commssions", 6, 2, value);
        replaceBytes(150, 156, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of category2Commssions.
	 * @return the value of category2Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategory2Commssions
     */
    public Double getCategory2Commssions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(156, 162)));
    }
    	
    /**
     * Set the value of category2Commssions.
	 * @param value the new value of category2Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategory2Commssions
     */
    public void setCategory2Commssions(Double value)
        throws CopyObjectException
    {
        validateDouble("category2Commssions", 6, 2, value);
        replaceBytes(156, 162, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of category3Commssions.
	 * @return the value of category3Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategory3Commssions
     */
    public Double getCategory3Commssions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(162, 168)));
    }
    	
    /**
     * Set the value of category3Commssions.
	 * @param value the new value of category3Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategory3Commssions
     */
    public void setCategory3Commssions(Double value)
        throws CopyObjectException
    {
        validateDouble("category3Commssions", 6, 2, value);
        replaceBytes(162, 168, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of dumpInCommissions.
	 * @return the value of dumpInCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDumpInCommissions
     */
    public Double getDumpInCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(168, 174)));
    }
    	
    /**
     * Set the value of dumpInCommissions.
	 * @param value the new value of dumpInCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDumpInCommissions
     */
    public void setDumpInCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("dumpInCommissions", 6, 2, value);
        replaceBytes(168, 174, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of categry1Commssions.
	 * @return the value of categry1Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategry1Commssions
     */
    public Double getCategry1Commssions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(174, 180)));
    }
    	
    /**
     * Set the value of categry1Commssions.
	 * @param value the new value of categry1Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategry1Commssions
     */
    public void setCategry1Commssions(Double value)
        throws CopyObjectException
    {
        validateDouble("categry1Commssions", 6, 2, value);
        replaceBytes(174, 180, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of categry2Commssions.
	 * @return the value of categry2Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategry2Commssions
     */
    public Double getCategry2Commssions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(180, 186)));
    }
    	
    /**
     * Set the value of categry2Commssions.
	 * @param value the new value of categry2Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategry2Commssions
     */
    public void setCategry2Commssions(Double value)
        throws CopyObjectException
    {
        validateDouble("categry2Commssions", 6, 2, value);
        replaceBytes(180, 186, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of categry3Commssions.
	 * @return the value of categry3Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCategry3Commssions
     */
    public Double getCategry3Commssions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(186, 192)));
    }
    	
    /**
     * Set the value of categry3Commssions.
	 * @param value the new value of categry3Commssions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCategry3Commssions
     */
    public void setCategry3Commssions(Double value)
        throws CopyObjectException
    {
        validateDouble("categry3Commssions", 6, 2, value);
        replaceBytes(186, 192, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of dmpInCommissions.
	 * @return the value of dmpInCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDmpInCommissions
     */
    public Double getDmpInCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(192, 198)));
    }
    	
    /**
     * Set the value of dmpInCommissions.
	 * @param value the new value of dmpInCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDmpInCommissions
     */
    public void setDmpInCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("dmpInCommissions", 6, 2, value);
        replaceBytes(192, 198, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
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
     * Get the value of surrenderCommissions.
	 * @return the value of surrenderCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSurrenderCommissions
     */
    public Double getSurrenderCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(210, 216)));
    }
    	
    /**
     * Set the value of surrenderCommissions.
	 * @param value the new value of surrenderCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSurrenderCommissions
     */
    public void setSurrenderCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("surrenderCommissions", 6, 2, value);
        replaceBytes(210, 216, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nextSchdRecoupDate.
	 * @return the value of nextSchdRecoupDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextSchdRecoupDate
     */
    public Date getNextSchdRecoupDate()
    {
        return getDate(216, 224);
    }
    	
    /**
     * Set the value of nextSchdRecoupDate.
	 * @param value the new value of nextSchdRecoupDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextSchdRecoupDate
     */
    public void setNextSchdRecoupDate(Date value)
        throws CopyObjectException
    {
        setDate("nextSchdRecoupDate", 216, 224, value);
    }
    
    /**
     * Get the value of cat1Commissions.
	 * @return the value of cat1Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCat1Commissions
     */
    public Double getCat1Commissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(224, 230)));
    }
    	
    /**
     * Set the value of cat1Commissions.
	 * @param value the new value of cat1Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCat1Commissions
     */
    public void setCat1Commissions(Double value)
        throws CopyObjectException
    {
        validateDouble("cat1Commissions", 6, 2, value);
        replaceBytes(224, 230, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of cat2Commissions.
	 * @return the value of cat2Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCat2Commissions
     */
    public Double getCat2Commissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(230, 236)));
    }
    	
    /**
     * Set the value of cat2Commissions.
	 * @param value the new value of cat2Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCat2Commissions
     */
    public void setCat2Commissions(Double value)
        throws CopyObjectException
    {
        validateDouble("cat2Commissions", 6, 2, value);
        replaceBytes(230, 236, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of cat3Commissions.
	 * @return the value of cat3Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCat3Commissions
     */
    public Double getCat3Commissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(236, 242)));
    }
    	
    /**
     * Set the value of cat3Commissions.
	 * @param value the new value of cat3Commissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCat3Commissions
     */
    public void setCat3Commissions(Double value)
        throws CopyObjectException
    {
        validateDouble("cat3Commissions", 6, 2, value);
        replaceBytes(236, 242, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of dumpinCommissions.
	 * @return the value of dumpinCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDumpinCommissions
     */
    public Double getDumpinCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(242, 248)));
    }
    	
    /**
     * Set the value of dumpinCommissions.
	 * @param value the new value of dumpinCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDumpinCommissions
     */
    public void setDumpinCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("dumpinCommissions", 6, 2, value);
        replaceBytes(242, 248, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of expenseAllowance.
	 * @return the value of expenseAllowance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpenseAllowance
     */
    public Double getExpenseAllowance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(248, 254)));
    }
    	
    /**
     * Set the value of expenseAllowance.
	 * @param value the new value of expenseAllowance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExpenseAllowance
     */
    public void setExpenseAllowance(Double value)
        throws CopyObjectException
    {
        validateDouble("expenseAllowance", 6, 2, value);
        replaceBytes(248, 254, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of surrExpenseAllowance.
	 * @return the value of surrExpenseAllowance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSurrExpenseAllowance
     */
    public Double getSurrExpenseAllowance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(254, 260)));
    }
    	
    /**
     * Set the value of surrExpenseAllowance.
	 * @param value the new value of surrExpenseAllowance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSurrExpenseAllowance
     */
    public void setSurrExpenseAllowance(Double value)
        throws CopyObjectException
    {
        validateDouble("surrExpenseAllowance", 6, 2, value);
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
     * Get the value of retainedCommissionsBal.
	 * @return the value of retainedCommissionsBal.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRetainedCommissionsBal
     */
    public Double getRetainedCommissionsBal()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(317, 323)));
    }
    	
    /**
     * Set the value of retainedCommissionsBal.
	 * @param value the new value of retainedCommissionsBal.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRetainedCommissionsBal
     */
    public void setRetainedCommissionsBal(Double value)
        throws CopyObjectException
    {
        validateDouble("retainedCommissionsBal", 6, 2, value);
        replaceBytes(317, 323, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionRateOr.
	 * @return the value of commissionRateOr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionRateOr
     */
    public Double getCommissionRateOr()
    {
        return new Double(convertFromHost(Converter.SPACKED, 5, 6, getBytes(323, 328)));
    }
    	
    /**
     * Set the value of commissionRateOr.
	 * @param value the new value of commissionRateOr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionRateOr
     */
    public void setCommissionRateOr(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionRateOr", 5, 6, value);
        replaceBytes(323, 328, convertToHost(Converter.SPACKED, 5, 6, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of tableEntryOr.
	 * @return the value of tableEntryOr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTableEntryOr
     */
    public String getTableEntryOr()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(328, 331)).trim();
    }
    	
    /**
     * Set the value of tableEntryOr.
	 * @param value the new value of tableEntryOr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTableEntryOr
     */
    public void setTableEntryOr(String value)
        throws CopyObjectException
    {
        validateString("tableEntryOr", 3, value);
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
     * Get the value of sexCode.
	 * @return the value of sexCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSexCode
     */
    public String getSexCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(332, 333)).trim();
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
        replaceBytes(332, 333, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of corporateName.
	 * @return the value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorporateName
     */
    public String getCorporateName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(333, 413)).trim();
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
        replaceBytes(333, 413, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of lastName.
	 * @return the value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastName
     */
    public String getLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(413, 448)).trim();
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
        replaceBytes(413, 448, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of firstName.
	 * @return the value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstName
     */
    public String getFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(448, 473)).trim();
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
        replaceBytes(448, 473, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of namePrefix.
	 * @return the value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNamePrefix
     */
    public String getNamePrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(473, 483)).trim();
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
        replaceBytes(473, 483, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of nameSuffix.
	 * @return the value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameSuffix
     */
    public String getNameSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(483, 493)).trim();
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
        replaceBytes(483, 493, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(493, 519)).trim();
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
        replaceBytes(493, 519, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get List supporting policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries occurs.
	 * @return the list supporting policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries occurs.
	 */
    public List<PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries> getPolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries() {
        return policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries;
    }
    
    /**
     * Create an new instance of PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries createPolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries() 
        throws CopyObjectException
    {
        PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject obj = new PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntriesCopyObject from List supporting policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries(PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries value) {
        return policyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries.remove(value);
    }
    
    /**
     * Get List supporting policyHierarchyRecordsPolicyHierarchySequenceNoEntries occurs.
	 * @return the list supporting policyHierarchyRecordsPolicyHierarchySequenceNoEntries occurs.
	 */
    public List<PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries> getPolicyHierarchyRecordsPolicyHierarchySequenceNoEntries() {
        return policyHierarchyRecordsPolicyHierarchySequenceNoEntries;
    }
    
    /**
     * Create an new instance of PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries createPolicyHierarchyRecordsPolicyHierarchySequenceNoEntries() 
        throws CopyObjectException
    {
        PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject obj = new PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyHierarchyRecordsPolicyHierarchySequenceNoEntriesCopyObject from List supporting policyHierarchyRecordsPolicyHierarchySequenceNoEntries occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyHierarchyRecordsPolicyHierarchySequenceNoEntries(PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries value) {
        return policyHierarchyRecordsPolicyHierarchySequenceNoEntries.remove(value);
    }
    
    /**
     * Get the value of licenseErrorCode.
	 * @return the value of licenseErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseErrorCode
     */
    public String getLicenseErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(936, 940)).trim();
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
        replaceBytes(936, 940, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getPolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries(), e);
        validate(getPolicyHierarchyRecordsPolicyHierarchySequenceNoEntries(), e);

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
        addDetail(prefix, "XalternatePhrKey", detailList);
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
        addDetail(prefix, "Category1Commssions", detailList);
        addDetail(prefix, "Category2Commssions", detailList);
        addDetail(prefix, "Category3Commssions", detailList);
        addDetail(prefix, "DumpInCommissions", detailList);
        addDetail(prefix, "Categry1Commssions", detailList);
        addDetail(prefix, "Categry2Commssions", detailList);
        addDetail(prefix, "Categry3Commssions", detailList);
        addDetail(prefix, "DmpInCommissions", detailList);
        addDetail(prefix, "AssetBasedCommissions", detailList);
        addDetail(prefix, "CoiCommissions", detailList);
        addDetail(prefix, "SurrenderCommissions", detailList);
        addDetail(prefix, "NextSchdRecoupDate", detailList);
        addDetail(prefix, "Cat1Commissions", detailList);
        addDetail(prefix, "Cat2Commissions", detailList);
        addDetail(prefix, "Cat3Commissions", detailList);
        addDetail(prefix, "DumpinCommissions", detailList);
        addDetail(prefix, "ExpenseAllowance", detailList);
        addDetail(prefix, "SurrExpenseAllowance", detailList);
        addDetail(prefix, "CpmCounter", detailList);
        addDetail(prefix, "WaccIndicator", detailList);
        addDetail(prefix, "RetainedCommissionsBal", detailList);
        addDetail(prefix, "CommissionRateOr", detailList);
        addDetail(prefix, "TableEntryOr", detailList);
        addDetail(prefix, "OverrideIndicator", detailList);
        addDetail(prefix, "SexCode", detailList);
        addDetail(prefix, "CorporateName", detailList);
        addDetail(prefix, "LastName", detailList);
        addDetail(prefix, "FirstName", detailList);
        addDetail(prefix, "NamePrefix", detailList);
        addDetail(prefix, "NameSuffix", detailList);
        addDetail(prefix, "TimeStamp", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries", getPolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries", getPolicyHierarchyRecordsPolicyHierarchySequenceNoEntries()));
        addDetail(prefix, "LicenseErrorCode", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("XalternatePhrKey", getXalternatePhrKey());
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
        builder.append("Category1Commssions", getCategory1Commssions());
        builder.append("Category2Commssions", getCategory2Commssions());
        builder.append("Category3Commssions", getCategory3Commssions());
        builder.append("DumpInCommissions", getDumpInCommissions());
        builder.append("Categry1Commssions", getCategry1Commssions());
        builder.append("Categry2Commssions", getCategry2Commssions());
        builder.append("Categry3Commssions", getCategry3Commssions());
        builder.append("DmpInCommissions", getDmpInCommissions());
        builder.append("AssetBasedCommissions", getAssetBasedCommissions());
        builder.append("CoiCommissions", getCoiCommissions());
        builder.append("SurrenderCommissions", getSurrenderCommissions());
        builder.append("NextSchdRecoupDate", getNextSchdRecoupDate());
        builder.append("Cat1Commissions", getCat1Commissions());
        builder.append("Cat2Commissions", getCat2Commissions());
        builder.append("Cat3Commissions", getCat3Commissions());
        builder.append("DumpinCommissions", getDumpinCommissions());
        builder.append("ExpenseAllowance", getExpenseAllowance());
        builder.append("SurrExpenseAllowance", getSurrExpenseAllowance());
        builder.append("CpmCounter", getCpmCounter());
        builder.append("WaccIndicator", getWaccIndicator());
        builder.append("RetainedCommissionsBal", getRetainedCommissionsBal());
        builder.append("CommissionRateOr", getCommissionRateOr());
        builder.append("TableEntryOr", getTableEntryOr());
        builder.append("OverrideIndicator", getOverrideIndicator());
        builder.append("SexCode", getSexCode());
        builder.append("CorporateName", getCorporateName());
        builder.append("LastName", getLastName());
        builder.append("FirstName", getFirstName());
        builder.append("NamePrefix", getNamePrefix());
        builder.append("NameSuffix", getNameSuffix());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries", getPolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries());
        builder.append("PolicyHierarchyRecordsPolicyHierarchySequenceNoEntries", getPolicyHierarchyRecordsPolicyHierarchySequenceNoEntries());
        builder.append("LicenseErrorCode", getLicenseErrorCode());
        return builder.toString();
	}
}
