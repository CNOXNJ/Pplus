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

import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransactionTransactionInformation;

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
 *  Copy Object class that represents copybook CIUAOAD1.
 */
public class AgentChangeTransactionTransactionInformationCopyObject
    extends CopyObject 
    implements AgentChangeTransactionTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentChangeTransactionTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentChangeTransactionTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[219];
        try {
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
            setHierarchyLevel(new Long(0));
            setAgentId("");
            setAgentProfile("");
            setReversalCode("");
            setOldAgentId("");
            setOldAgentProfile("");
            setOldAgentRoleCode("");
            setOldAgentHierarchyLevel(new Long(0));
            setNewAgentId("");
            setNewAgentProfile("");
            setNewAgentRoleCode("");
            setNewAgentHierarchyLevel(new Long(0));
            setHierarchyDisposition("");
            setOldAgentLastName("");
            setNewAgentLastName("");
            setEarliestAbcEffectiveDate(null);
            setLastFinActivityDate(null);
            setLastNonFinActivityDate(null);
            setRecoupmentOccurredInd("");
            setHierarchyReplacementInd("");
            setCommissionPercentSplit1st(new Double(0.0));
            setCommissionPercentSplitRnl(new Double(0.0));
            setProductionPercentSplit1st(new Double(0.0));
            setProductionPercentSplitRnl(new Double(0.0));
            setCpmCounter(new Long(0));
            setOrigCommissionEndDate(null);
            replaceBytes(152, 219, convertToHost(Converter.ALPHANUM, 67, 0, ""));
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
	 * Create a AgentChangeTransactionTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentChangeTransactionTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 219)
            throw new CopyObjectException("Invalid length for AgentChangeTransactionTransactionInformation copybook, length must be less than 219 but length is " + copybookData.length);
               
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
		return "CIUAOAD1";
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
     * Get the value of producerGroupCode.
	 * @return the value of producerGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGroupCode
     */
    public String getProducerGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(18, 20)).trim();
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
        replaceBytes(18, 20, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of level1AgentRoleCode.
	 * @return the value of level1AgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentRoleCode
     */
    public String getLevel1AgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(20, 22)).trim();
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
        replaceBytes(20, 22, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of level1AgentId.
	 * @return the value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentId
     */
    public String getLevel1AgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(22, 32)).trim();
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
        replaceBytes(22, 32, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of level1AgentProfile.
	 * @return the value of level1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentProfile
     */
    public String getLevel1AgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(32, 35)).trim();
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
        replaceBytes(32, 35, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(35, 43);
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
        setDate("terminationDate", 35, 43, value);
    }
    
    /**
     * Get the value of hierarchyLevel.
	 * @return the value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyLevel
     */
    public Long getHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(43, 45)));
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
        replaceBytes(43, 45, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(45, 55)).trim();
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
        replaceBytes(45, 55, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(55, 58)).trim();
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
        replaceBytes(55, 58, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of reversalCode.
	 * @return the value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalCode
     */
    public String getReversalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(58, 59)).trim();
    }
    	
    /**
     * Set the value of reversalCode.
	 * @param value the new value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversalCode
     */
    public void setReversalCode(String value)
        throws CopyObjectException
    {
        validateString("reversalCode", 1, value);
        replaceBytes(58, 59, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of oldAgentId.
	 * @return the value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentId
     */
    public String getOldAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(59, 69)).trim();
    }
    	
    /**
     * Set the value of oldAgentId.
	 * @param value the new value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentId
     */
    public void setOldAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("oldAgentId", 10, value);
        replaceBytes(59, 69, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldAgentProfile.
	 * @return the value of oldAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentProfile
     */
    public String getOldAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(69, 72)).trim();
    }
    	
    /**
     * Set the value of oldAgentProfile.
	 * @param value the new value of oldAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentProfile
     */
    public void setOldAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("oldAgentProfile", 3, value);
        replaceBytes(69, 72, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldAgentRoleCode.
	 * @return the value of oldAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentRoleCode
     */
    public String getOldAgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(72, 74)).trim();
    }
    	
    /**
     * Set the value of oldAgentRoleCode.
	 * @param value the new value of oldAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentRoleCode
     */
    public void setOldAgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("oldAgentRoleCode", 2, value);
        replaceBytes(72, 74, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of oldAgentHierarchyLevel.
	 * @return the value of oldAgentHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentHierarchyLevel
     */
    public Long getOldAgentHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(74, 76)));
    }
    	
    /**
     * Set the value of oldAgentHierarchyLevel.
	 * @param value the new value of oldAgentHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentHierarchyLevel
     */
    public void setOldAgentHierarchyLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("oldAgentHierarchyLevel", 2, 0, value);
        replaceBytes(74, 76, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of newAgentId.
	 * @return the value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentId
     */
    public String getNewAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(76, 86)).trim();
    }
    	
    /**
     * Set the value of newAgentId.
	 * @param value the new value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentId
     */
    public void setNewAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("newAgentId", 10, value);
        replaceBytes(76, 86, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newAgentProfile.
	 * @return the value of newAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentProfile
     */
    public String getNewAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(86, 89)).trim();
    }
    	
    /**
     * Set the value of newAgentProfile.
	 * @param value the new value of newAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentProfile
     */
    public void setNewAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("newAgentProfile", 3, value);
        replaceBytes(86, 89, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of newAgentRoleCode.
	 * @return the value of newAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentRoleCode
     */
    public String getNewAgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(89, 91)).trim();
    }
    	
    /**
     * Set the value of newAgentRoleCode.
	 * @param value the new value of newAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentRoleCode
     */
    public void setNewAgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("newAgentRoleCode", 2, value);
        replaceBytes(89, 91, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of newAgentHierarchyLevel.
	 * @return the value of newAgentHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentHierarchyLevel
     */
    public Long getNewAgentHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(91, 93)));
    }
    	
    /**
     * Set the value of newAgentHierarchyLevel.
	 * @param value the new value of newAgentHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentHierarchyLevel
     */
    public void setNewAgentHierarchyLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("newAgentHierarchyLevel", 2, 0, value);
        replaceBytes(91, 93, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of hierarchyDisposition.
	 * @return the value of hierarchyDisposition.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyDisposition
     */
    public String getHierarchyDisposition()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(93, 94)).trim();
    }
    	
    /**
     * Set the value of hierarchyDisposition.
	 * @param value the new value of hierarchyDisposition.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyDisposition
     */
    public void setHierarchyDisposition(String value)
        throws CopyObjectException
    {
        validateString("hierarchyDisposition", 1, value);
        replaceBytes(93, 94, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of oldAgentLastName.
	 * @return the value of oldAgentLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentLastName
     */
    public String getOldAgentLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(94, 99)).trim();
    }
    	
    /**
     * Set the value of oldAgentLastName.
	 * @param value the new value of oldAgentLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentLastName
     */
    public void setOldAgentLastName(String value)
        throws CopyObjectException
    {
        validateString("oldAgentLastName", 5, value);
        replaceBytes(94, 99, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of newAgentLastName.
	 * @return the value of newAgentLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentLastName
     */
    public String getNewAgentLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(99, 104)).trim();
    }
    	
    /**
     * Set the value of newAgentLastName.
	 * @param value the new value of newAgentLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentLastName
     */
    public void setNewAgentLastName(String value)
        throws CopyObjectException
    {
        validateString("newAgentLastName", 5, value);
        replaceBytes(99, 104, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of earliestAbcEffectiveDate.
	 * @return the value of earliestAbcEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEarliestAbcEffectiveDate
     */
    public Date getEarliestAbcEffectiveDate()
    {
        return getDate(104, 112);
    }
    	
    /**
     * Set the value of earliestAbcEffectiveDate.
	 * @param value the new value of earliestAbcEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEarliestAbcEffectiveDate
     */
    public void setEarliestAbcEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("earliestAbcEffectiveDate", 104, 112, value);
    }
    
    /**
     * Get the value of lastFinActivityDate.
	 * @return the value of lastFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastFinActivityDate
     */
    public Date getLastFinActivityDate()
    {
        return getDate(112, 120);
    }
    	
    /**
     * Set the value of lastFinActivityDate.
	 * @param value the new value of lastFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastFinActivityDate
     */
    public void setLastFinActivityDate(Date value)
        throws CopyObjectException
    {
        setDate("lastFinActivityDate", 112, 120, value);
    }
    
    /**
     * Get the value of lastNonFinActivityDate.
	 * @return the value of lastNonFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastNonFinActivityDate
     */
    public Date getLastNonFinActivityDate()
    {
        return getDate(120, 128);
    }
    	
    /**
     * Set the value of lastNonFinActivityDate.
	 * @param value the new value of lastNonFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastNonFinActivityDate
     */
    public void setLastNonFinActivityDate(Date value)
        throws CopyObjectException
    {
        setDate("lastNonFinActivityDate", 120, 128, value);
    }
    
    /**
     * Get the value of recoupmentOccurredInd.
	 * @return the value of recoupmentOccurredInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecoupmentOccurredInd
     */
    public String getRecoupmentOccurredInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(128, 129)).trim();
    }
    	
    /**
     * Set the value of recoupmentOccurredInd.
	 * @param value the new value of recoupmentOccurredInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecoupmentOccurredInd
     */
    public void setRecoupmentOccurredInd(String value)
        throws CopyObjectException
    {
        validateString("recoupmentOccurredInd", 1, value);
        replaceBytes(128, 129, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of hierarchyReplacementInd.
	 * @return the value of hierarchyReplacementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyReplacementInd
     */
    public String getHierarchyReplacementInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(129, 130)).trim();
    }
    	
    /**
     * Set the value of hierarchyReplacementInd.
	 * @param value the new value of hierarchyReplacementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyReplacementInd
     */
    public void setHierarchyReplacementInd(String value)
        throws CopyObjectException
    {
        validateString("hierarchyReplacementInd", 1, value);
        replaceBytes(129, 130, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st.
	 * @return the value of commissionPercentSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st
     */
    public Double getCommissionPercentSplit1st()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(130, 133)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st.
	 * @param value the new value of commissionPercentSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st
     */
    public void setCommissionPercentSplit1st(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st", 3, 2, value);
        replaceBytes(130, 133, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPctSplit1st.
	 * @return the value of commissionPctSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPctSplit1st
     */
    public Double getCommissionPctSplit1st()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(130, 133)));
    }
    	
    /**
     * Set the value of commissionPctSplit1st.
	 * @param value the new value of commissionPctSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPctSplit1st
     */
    public void setCommissionPctSplit1st(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPctSplit1st", 3, 4, value);
        replaceBytes(130, 133, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl.
	 * @return the value of commissionPercentSplitRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl
     */
    public Double getCommissionPercentSplitRnl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(133, 136)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl.
	 * @param value the new value of commissionPercentSplitRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl
     */
    public void setCommissionPercentSplitRnl(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl", 3, 2, value);
        replaceBytes(133, 136, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPctSplitRnl.
	 * @return the value of commissionPctSplitRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPctSplitRnl
     */
    public Double getCommissionPctSplitRnl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(133, 136)));
    }
    	
    /**
     * Set the value of commissionPctSplitRnl.
	 * @param value the new value of commissionPctSplitRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPctSplitRnl
     */
    public void setCommissionPctSplitRnl(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPctSplitRnl", 3, 4, value);
        replaceBytes(133, 136, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st.
	 * @return the value of productionPercentSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st
     */
    public Double getProductionPercentSplit1st()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(136, 139)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st.
	 * @param value the new value of productionPercentSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st
     */
    public void setProductionPercentSplit1st(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st", 3, 2, value);
        replaceBytes(136, 139, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPctSplit1st.
	 * @return the value of productionPctSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPctSplit1st
     */
    public Double getProductionPctSplit1st()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(136, 139)));
    }
    	
    /**
     * Set the value of productionPctSplit1st.
	 * @param value the new value of productionPctSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPctSplit1st
     */
    public void setProductionPctSplit1st(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPctSplit1st", 3, 4, value);
        replaceBytes(136, 139, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl.
	 * @return the value of productionPercentSplitRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl
     */
    public Double getProductionPercentSplitRnl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(139, 142)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl.
	 * @param value the new value of productionPercentSplitRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl
     */
    public void setProductionPercentSplitRnl(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl", 3, 2, value);
        replaceBytes(139, 142, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPctSplitRnl.
	 * @return the value of productionPctSplitRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPctSplitRnl
     */
    public Double getProductionPctSplitRnl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(139, 142)));
    }
    	
    /**
     * Set the value of productionPctSplitRnl.
	 * @param value the new value of productionPctSplitRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPctSplitRnl
     */
    public void setProductionPctSplitRnl(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPctSplitRnl", 3, 4, value);
        replaceBytes(139, 142, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of cpmCounter.
	 * @return the value of cpmCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCpmCounter
     */
    public Long getCpmCounter()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(142, 144)));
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
        replaceBytes(142, 144, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of origCommissionEndDate.
	 * @return the value of origCommissionEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigCommissionEndDate
     */
    public Date getOrigCommissionEndDate()
    {
        return getDate(144, 152);
    }
    	
    /**
     * Set the value of origCommissionEndDate.
	 * @param value the new value of origCommissionEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrigCommissionEndDate
     */
    public void setOrigCommissionEndDate(Date value)
        throws CopyObjectException
    {
        setDate("origCommissionEndDate", 144, 152, value);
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
        addDetail(prefix, "ProducerGroupCode", detailList);
        addDetail(prefix, "Level1AgentRoleCode", detailList);
        addDetail(prefix, "Level1AgentId", detailList);
        addDetail(prefix, "Level1AgentProfile", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "HierarchyLevel", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "ReversalCode", detailList);
        addDetail(prefix, "OldAgentId", detailList);
        addDetail(prefix, "OldAgentProfile", detailList);
        addDetail(prefix, "OldAgentRoleCode", detailList);
        addDetail(prefix, "OldAgentHierarchyLevel", detailList);
        addDetail(prefix, "NewAgentId", detailList);
        addDetail(prefix, "NewAgentProfile", detailList);
        addDetail(prefix, "NewAgentRoleCode", detailList);
        addDetail(prefix, "NewAgentHierarchyLevel", detailList);
        addDetail(prefix, "HierarchyDisposition", detailList);
        addDetail(prefix, "OldAgentLastName", detailList);
        addDetail(prefix, "NewAgentLastName", detailList);
        addDetail(prefix, "EarliestAbcEffectiveDate", detailList);
        addDetail(prefix, "LastFinActivityDate", detailList);
        addDetail(prefix, "LastNonFinActivityDate", detailList);
        addDetail(prefix, "RecoupmentOccurredInd", detailList);
        addDetail(prefix, "HierarchyReplacementInd", detailList);
        addDetail(prefix, "CommissionPercentSplit1st", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl", detailList);
        addDetail(prefix, "ProductionPercentSplit1st", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl", detailList);
        addDetail(prefix, "CpmCounter", detailList);
        addDetail(prefix, "OrigCommissionEndDate", detailList);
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
        builder.append("ProducerGroupCode", getProducerGroupCode());
        builder.append("Level1AgentRoleCode", getLevel1AgentRoleCode());
        builder.append("Level1AgentId", getLevel1AgentId());
        builder.append("Level1AgentProfile", getLevel1AgentProfile());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("HierarchyLevel", getHierarchyLevel());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("ReversalCode", getReversalCode());
        builder.append("OldAgentId", getOldAgentId());
        builder.append("OldAgentProfile", getOldAgentProfile());
        builder.append("OldAgentRoleCode", getOldAgentRoleCode());
        builder.append("OldAgentHierarchyLevel", getOldAgentHierarchyLevel());
        builder.append("NewAgentId", getNewAgentId());
        builder.append("NewAgentProfile", getNewAgentProfile());
        builder.append("NewAgentRoleCode", getNewAgentRoleCode());
        builder.append("NewAgentHierarchyLevel", getNewAgentHierarchyLevel());
        builder.append("HierarchyDisposition", getHierarchyDisposition());
        builder.append("OldAgentLastName", getOldAgentLastName());
        builder.append("NewAgentLastName", getNewAgentLastName());
        builder.append("EarliestAbcEffectiveDate", getEarliestAbcEffectiveDate());
        builder.append("LastFinActivityDate", getLastFinActivityDate());
        builder.append("LastNonFinActivityDate", getLastNonFinActivityDate());
        builder.append("RecoupmentOccurredInd", getRecoupmentOccurredInd());
        builder.append("HierarchyReplacementInd", getHierarchyReplacementInd());
        builder.append("CommissionPercentSplit1st", getCommissionPercentSplit1st());
        builder.append("CommissionPctSplit1st", getCommissionPctSplit1st());
        builder.append("CommissionPercentSplitRnl", getCommissionPercentSplitRnl());
        builder.append("CommissionPctSplitRnl", getCommissionPctSplitRnl());
        builder.append("ProductionPercentSplit1st", getProductionPercentSplit1st());
        builder.append("ProductionPctSplit1st", getProductionPctSplit1st());
        builder.append("ProductionPercentSplitRnl", getProductionPercentSplitRnl());
        builder.append("ProductionPctSplitRnl", getProductionPctSplitRnl());
        builder.append("CpmCounter", getCpmCounter());
        builder.append("OrigCommissionEndDate", getOrigCommissionEndDate());
        return builder.toString();
	}
}
