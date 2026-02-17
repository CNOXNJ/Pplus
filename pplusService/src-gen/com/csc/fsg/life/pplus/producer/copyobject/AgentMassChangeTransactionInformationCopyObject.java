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

import com.csc.fsg.life.pplus.producer.bo.AgentMassChangeTransactionInformation;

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
 *  Copy Object class that represents copybook CIUAOCM1.
 */
public class AgentMassChangeTransactionInformationCopyObject
    extends CopyObject 
    implements AgentMassChangeTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentMassChangeTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentMassChangeTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[274];
        try {
            setAgentRoleCode("");
            setAgentId("");
            setAgentProfile("");
            setServicingAgent("");
            setServicingAgency("");
            setPolicyStatus("");
            setProductCode("");
            setCoveragePlanCode("");
            setIssueState("");
            setPolicyFromNumber("");
            setPolicyThruNumber("");
            setPolicyFromDate(null);
            setPolicyThruDate(null);
            setOldAgentId("");
            setOldAgentProfile("");
            setNewAgentId("");
            setNewAgentProfile("");
            setOldAgentName("");
            setNewAgentName("");
            setOldHierarchyLevel("");
            setNewHierarchyLevel("");
            setOldServicingAgentId("");
            setNewServicingAgentId("");
            setOldServicingAgency("");
            setNewServicingAgency("");
            setReplacementHierInd("");
            setProcessDate(null);
            setCpmCounter(new Long(0));
            setComment("");
            replaceBytes(224, 274, convertToHost(Converter.ALPHANUM, 50, 0, ""));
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
            setAgentRoleCode(getDefaultString("agentRoleCode", AgentMassChangeTransactionInformation.class));
            setPolicyStatus(getDefaultString("policyStatus", AgentMassChangeTransactionInformation.class));
            setProductCode(getDefaultString("productCode", AgentMassChangeTransactionInformation.class));
            setIssueState(getDefaultString("issueState", AgentMassChangeTransactionInformation.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentMassChangeTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentMassChangeTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 274)
            throw new CopyObjectException("Invalid length for AgentMassChangeTransactionInformation copybook, length must be less than 274 but length is " + copybookData.length);
               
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
		return "CIUAOCM1";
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
     * Get the value of agentRoleCode.
	 * @return the value of agentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentRoleCode
     */
    public String getAgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of agentRoleCode.
	 * @param value the new value of agentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentRoleCode
     */
    public void setAgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("agentRoleCode", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(2, 12)).trim();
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
        replaceBytes(2, 12, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(12, 15)).trim();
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
        replaceBytes(12, 15, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of servicingAgent.
	 * @return the value of servicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgent
     */
    public String getServicingAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(15, 25)).trim();
    }
    	
    /**
     * Set the value of servicingAgent.
	 * @param value the new value of servicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgent
     */
    public void setServicingAgent(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("servicingAgent", 10, value);
        replaceBytes(15, 25, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of servicingAgency.
	 * @return the value of servicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgency
     */
    public String getServicingAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(25, 31)).trim();
    }
    	
    /**
     * Set the value of servicingAgency.
	 * @param value the new value of servicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgency
     */
    public void setServicingAgency(String value)
        throws CopyObjectException
    {
        validateString("servicingAgency", 6, value);
        replaceBytes(25, 31, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of policyStatus.
	 * @return the value of policyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyStatus
     */
    public String getPolicyStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(31, 32)).trim();
    }
    	
    /**
     * Set the value of policyStatus.
	 * @param value the new value of policyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyStatus
     */
    public void setPolicyStatus(String value)
        throws CopyObjectException
    {
        validateString("policyStatus", 1, value);
        replaceBytes(31, 32, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of productCode.
	 * @return the value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductCode
     */
    public String getProductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(32, 34)).trim();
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
        replaceBytes(32, 34, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(34, 40)).trim();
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
        replaceBytes(34, 40, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of issueState.
	 * @return the value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueState
     */
    public String getIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(40, 43)).trim();
    }
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueState
     */
    public void setIssueState(String value)
        throws CopyObjectException
    {
        validateString("issueState", 3, value);
        replaceBytes(40, 43, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of policyFromNumber.
	 * @return the value of policyFromNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyFromNumber
     */
    public String getPolicyFromNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(43, 58)).trim();
    }
    	
    /**
     * Set the value of policyFromNumber.
	 * @param value the new value of policyFromNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyFromNumber
     */
    public void setPolicyFromNumber(String value)
        throws CopyObjectException
    {
        validateString("policyFromNumber", 15, value);
        replaceBytes(43, 58, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of policyThruNumber.
	 * @return the value of policyThruNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyThruNumber
     */
    public String getPolicyThruNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(58, 73)).trim();
    }
    	
    /**
     * Set the value of policyThruNumber.
	 * @param value the new value of policyThruNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyThruNumber
     */
    public void setPolicyThruNumber(String value)
        throws CopyObjectException
    {
        validateString("policyThruNumber", 15, value);
        replaceBytes(58, 73, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of policyFromDate.
	 * @return the value of policyFromDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyFromDate
     */
    public Date getPolicyFromDate()
    {
        return getDate(73, 81);
    }
    	
    /**
     * Set the value of policyFromDate.
	 * @param value the new value of policyFromDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyFromDate
     */
    public void setPolicyFromDate(Date value)
        throws CopyObjectException
    {
        setDate("policyFromDate", 73, 81, value);
    }
    
    /**
     * Get the value of policyThruDate.
	 * @return the value of policyThruDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyThruDate
     */
    public Date getPolicyThruDate()
    {
        return getDate(81, 89);
    }
    	
    /**
     * Set the value of policyThruDate.
	 * @param value the new value of policyThruDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyThruDate
     */
    public void setPolicyThruDate(Date value)
        throws CopyObjectException
    {
        setDate("policyThruDate", 81, 89, value);
    }
    
    /**
     * Get the value of oldAgentId.
	 * @return the value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentId
     */
    public String getOldAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(89, 99)).trim();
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
        replaceBytes(89, 99, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldAgentProfile.
	 * @return the value of oldAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentProfile
     */
    public String getOldAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(99, 102)).trim();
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
        replaceBytes(99, 102, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of newAgentId.
	 * @return the value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentId
     */
    public String getNewAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(102, 112)).trim();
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
        replaceBytes(102, 112, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newAgentProfile.
	 * @return the value of newAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentProfile
     */
    public String getNewAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(112, 115)).trim();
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
        replaceBytes(112, 115, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldAgentName.
	 * @return the value of oldAgentName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentName
     */
    public String getOldAgentName()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(115, 120)).trim();
    }
    	
    /**
     * Set the value of oldAgentName.
	 * @param value the new value of oldAgentName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentName
     */
    public void setOldAgentName(String value)
        throws CopyObjectException
    {
        validateString("oldAgentName", 5, value);
        replaceBytes(115, 120, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of newAgentName.
	 * @return the value of newAgentName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentName
     */
    public String getNewAgentName()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(120, 125)).trim();
    }
    	
    /**
     * Set the value of newAgentName.
	 * @param value the new value of newAgentName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentName
     */
    public void setNewAgentName(String value)
        throws CopyObjectException
    {
        validateString("newAgentName", 5, value);
        replaceBytes(120, 125, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of oldHierarchyLevel.
	 * @return the value of oldHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldHierarchyLevel
     */
    public String getOldHierarchyLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(125, 127)).trim();
    }
    	
    /**
     * Set the value of oldHierarchyLevel.
	 * @param value the new value of oldHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldHierarchyLevel
     */
    public void setOldHierarchyLevel(String value)
        throws CopyObjectException
    {
        validateString("oldHierarchyLevel", 2, value);
        replaceBytes(125, 127, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of newHierarchyLevel.
	 * @return the value of newHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewHierarchyLevel
     */
    public String getNewHierarchyLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(127, 129)).trim();
    }
    	
    /**
     * Set the value of newHierarchyLevel.
	 * @param value the new value of newHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewHierarchyLevel
     */
    public void setNewHierarchyLevel(String value)
        throws CopyObjectException
    {
        validateString("newHierarchyLevel", 2, value);
        replaceBytes(127, 129, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of oldServicingAgentId.
	 * @return the value of oldServicingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldServicingAgentId
     */
    public String getOldServicingAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(129, 139)).trim();
    }
    	
    /**
     * Set the value of oldServicingAgentId.
	 * @param value the new value of oldServicingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldServicingAgentId
     */
    public void setOldServicingAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("oldServicingAgentId", 10, value);
        replaceBytes(129, 139, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newServicingAgentId.
	 * @return the value of newServicingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewServicingAgentId
     */
    public String getNewServicingAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(139, 149)).trim();
    }
    	
    /**
     * Set the value of newServicingAgentId.
	 * @param value the new value of newServicingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewServicingAgentId
     */
    public void setNewServicingAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("newServicingAgentId", 10, value);
        replaceBytes(139, 149, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldServicingAgency.
	 * @return the value of oldServicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldServicingAgency
     */
    public String getOldServicingAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(149, 155)).trim();
    }
    	
    /**
     * Set the value of oldServicingAgency.
	 * @param value the new value of oldServicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldServicingAgency
     */
    public void setOldServicingAgency(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("oldServicingAgency", 6, value);
        replaceBytes(149, 155, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of newServicingAgency.
	 * @return the value of newServicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewServicingAgency
     */
    public String getNewServicingAgency()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(155, 161)).trim();
    }
    	
    /**
     * Set the value of newServicingAgency.
	 * @param value the new value of newServicingAgency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewServicingAgency
     */
    public void setNewServicingAgency(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("newServicingAgency", 6, value);
        replaceBytes(155, 161, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of replacementHierInd.
	 * @return the value of replacementHierInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReplacementHierInd
     */
    public String getReplacementHierInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(161, 162)).trim();
    }
    	
    /**
     * Set the value of replacementHierInd.
	 * @param value the new value of replacementHierInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReplacementHierInd
     */
    public void setReplacementHierInd(String value)
        throws CopyObjectException
    {
        validateString("replacementHierInd", 1, value);
        replaceBytes(161, 162, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(162, 170);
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
        setDate("processDate", 162, 170, value);
    }
    
    /**
     * Get the value of cpmCounter.
	 * @return the value of cpmCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCpmCounter
     */
    public Long getCpmCounter()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(170, 174)));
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
            validateLong("cpmCounter", 4, 0, value);
        replaceBytes(170, 174, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of comment.
	 * @return the value of comment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setComment
     */
    public String getComment()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(174, 224)).trim();
    }
    	
    /**
     * Set the value of comment.
	 * @param value the new value of comment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getComment
     */
    public void setComment(String value)
        throws CopyObjectException
    {
        validateString("comment", 50, value);
        replaceBytes(174, 224, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("agentRoleCode", getAgentRoleCode(), e);
		validateField("policyStatus", getPolicyStatus(), e);
		validateField("productCode", getProductCode(), e);
		validateField("issueState", getIssueState(), e);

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
        addDetail(prefix, "AgentRoleCode", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "ServicingAgent", detailList);
        addDetail(prefix, "ServicingAgency", detailList);
        addDetail(prefix, "PolicyStatus", detailList);
        addDetail(prefix, "ProductCode", detailList);
        addDetail(prefix, "CoveragePlanCode", detailList);
        addDetail(prefix, "IssueState", detailList);
        addDetail(prefix, "PolicyFromNumber", detailList);
        addDetail(prefix, "PolicyThruNumber", detailList);
        addDetail(prefix, "PolicyFromDate", detailList);
        addDetail(prefix, "PolicyThruDate", detailList);
        addDetail(prefix, "OldAgentId", detailList);
        addDetail(prefix, "OldAgentProfile", detailList);
        addDetail(prefix, "NewAgentId", detailList);
        addDetail(prefix, "NewAgentProfile", detailList);
        addDetail(prefix, "OldAgentName", detailList);
        addDetail(prefix, "NewAgentName", detailList);
        addDetail(prefix, "OldHierarchyLevel", detailList);
        addDetail(prefix, "NewHierarchyLevel", detailList);
        addDetail(prefix, "OldServicingAgentId", detailList);
        addDetail(prefix, "NewServicingAgentId", detailList);
        addDetail(prefix, "OldServicingAgency", detailList);
        addDetail(prefix, "NewServicingAgency", detailList);
        addDetail(prefix, "ReplacementHierInd", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "CpmCounter", detailList);
        addDetail(prefix, "Comment", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AgentRoleCode", getAgentRoleCode());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("ServicingAgent", getServicingAgent());
        builder.append("ServicingAgency", getServicingAgency());
        builder.append("PolicyStatus", getPolicyStatus());
        builder.append("ProductCode", getProductCode());
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("IssueState", getIssueState());
        builder.append("PolicyFromNumber", getPolicyFromNumber());
        builder.append("PolicyThruNumber", getPolicyThruNumber());
        builder.append("PolicyFromDate", getPolicyFromDate());
        builder.append("PolicyThruDate", getPolicyThruDate());
        builder.append("OldAgentId", getOldAgentId());
        builder.append("OldAgentProfile", getOldAgentProfile());
        builder.append("NewAgentId", getNewAgentId());
        builder.append("NewAgentProfile", getNewAgentProfile());
        builder.append("OldAgentName", getOldAgentName());
        builder.append("NewAgentName", getNewAgentName());
        builder.append("OldHierarchyLevel", getOldHierarchyLevel());
        builder.append("NewHierarchyLevel", getNewHierarchyLevel());
        builder.append("OldServicingAgentId", getOldServicingAgentId());
        builder.append("NewServicingAgentId", getNewServicingAgentId());
        builder.append("OldServicingAgency", getOldServicingAgency());
        builder.append("NewServicingAgency", getNewServicingAgency());
        builder.append("ReplacementHierInd", getReplacementHierInd());
        builder.append("ProcessDate", getProcessDate());
        builder.append("CpmCounter", getCpmCounter());
        builder.append("Comment", getComment());
        return builder.toString();
	}
}
