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

import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformation;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationRecoupDollars;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence;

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
 *  Copy Object class that represents copybook CIUAOAGE.
 */
public class AgentHierarchyChangeTrxTransactionInformationCopyObject
    extends CopyObject 
    implements AgentHierarchyChangeTrxTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence occurs. */
    private List<AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence> agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence;
  
    /** List to support AgentHierarchyChangeTrxTransactionInformationRecoupDollars occurs. */
    private List<AgentHierarchyChangeTrxTransactionInformationRecoupDollars> agentHierarchyChangeTrxTransactionInformationRecoupDollars;
  
    /** List to support AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence occurs. */
    private List<AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence> agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence;

    /**
	 * Default AgentHierarchyChangeTrxTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentHierarchyChangeTrxTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1579];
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
            setOldAgentHierarchyLevel(new Long(0));
            setNewAgentId("");
            setNewAgentProfile("");
            setNewAgentHierarchyLevel(new Long(0));
            setEarliestAbcEffectiveDate(null);
            setLastFinActivityDate(null);
            setLastNonFinActivityDate(null);
            setRecoupmentOccurredInd("");
            setOrigCommissionEndDate(null);
            setStatCompCode("");
            setInsLastName("");
            agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence = new FixedSizeArrayList<AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence>(20);
            AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject = new AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject();
            for (int i=0; i<20; i++) {
                int start = 160 + (i * 33);
                int end = start + 33;
                replaceBytes(start, end, agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject.toBytes());
            }
            agentHierarchyChangeTrxTransactionInformationRecoupDollars = new FixedSizeArrayList<AgentHierarchyChangeTrxTransactionInformationRecoupDollars>(20);
            AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject agentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject = new AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject();
            for (int i=0; i<20; i++) {
                int start = 820 + (i * 6);
                int end = start + 6;
                replaceBytes(start, end, agentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject.toBytes());
            }
            agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence = new FixedSizeArrayList<AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence>(20);
            AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject = new AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject();
            for (int i=0; i<20; i++) {
                int start = 940 + (i * 30);
                int end = start + 30;
                replaceBytes(start, end, agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject.toBytes());
            }
            setPplusCngTranOccCtr(new Long(0));
            replaceBytes(1542, 1579, convertToHost(Converter.ALPHANUM, 37, 0, ""));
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
            //bypass occurs group agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence
            //bypass occurs group agentHierarchyChangeTrxTransactionInformationRecoupDollars
            //bypass occurs group agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentHierarchyChangeTrxTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentHierarchyChangeTrxTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1579)
            throw new CopyObjectException("Invalid length for AgentHierarchyChangeTrxTransactionInformation copybook, length must be less than 1579 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence = new FixedSizeArrayList<AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence>(20);
        for (int i=0; i<20; i++) {
            int start = 160 + (i * 33);
            int end = start + 33;
            AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject = new AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject(userContext, getBytes(start, end));
            if (agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject.isAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurencePopulated())
                agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence.add(agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject);
            else
                break;
        }
        agentHierarchyChangeTrxTransactionInformationRecoupDollars = new FixedSizeArrayList<AgentHierarchyChangeTrxTransactionInformationRecoupDollars>(20);
        for (int i=0; i<20; i++) {
            int start = 820 + (i * 6);
            int end = start + 6;
            AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject agentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject = new AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject(userContext, getBytes(start, end));
            if (agentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject.isAgentHierarchyChangeTrxTransactionInformationRecoupDollarsPopulated())
                agentHierarchyChangeTrxTransactionInformationRecoupDollars.add(agentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject);
            else
                break;
        }
        agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence = new FixedSizeArrayList<AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence>(20);
        for (int i=0; i<20; i++) {
            int start = 940 + (i * 30);
            int end = start + 30;
            AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject = new AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject(userContext, getBytes(start, end));
            if (agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject.isAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurencePopulated())
                agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence.add(agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject);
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
		return "CIUAOAGE";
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
        for (int i=0; i<agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence.size(); i++) {
            int start = 160 + (i * 33);
            int end = start + 33;
            replaceBytes(start, end, ((AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject)agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence.get(i)).toBytes());
        }
        
        AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject = new AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject();
        for (int i=agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence.size(); i<20; i++) {
            int start = 160 + (i * 33);
            int end = start + 33;
            replaceBytes(start, end, agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject.toBytes());
        }
        for (int i=0; i<agentHierarchyChangeTrxTransactionInformationRecoupDollars.size(); i++) {
            int start = 820 + (i * 6);
            int end = start + 6;
            replaceBytes(start, end, ((AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject)agentHierarchyChangeTrxTransactionInformationRecoupDollars.get(i)).toBytes());
        }
        
        AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject agentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject = new AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject();
        for (int i=agentHierarchyChangeTrxTransactionInformationRecoupDollars.size(); i<20; i++) {
            int start = 820 + (i * 6);
            int end = start + 6;
            replaceBytes(start, end, agentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject.toBytes());
        }
        for (int i=0; i<agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence.size(); i++) {
            int start = 940 + (i * 30);
            int end = start + 30;
            replaceBytes(start, end, ((AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject)agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence.get(i)).toBytes());
        }
        
        AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject = new AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject();
        for (int i=agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence.size(); i<20; i++) {
            int start = 940 + (i * 30);
            int end = start + 30;
            replaceBytes(start, end, agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject.toBytes());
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
     * Get the value of oldAgentHierarchyLevel.
	 * @return the value of oldAgentHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentHierarchyLevel
     */
    public Long getOldAgentHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(72, 74)));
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
        replaceBytes(72, 74, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of newAgentId.
	 * @return the value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentId
     */
    public String getNewAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(74, 84)).trim();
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
        replaceBytes(74, 84, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newAgentProfile.
	 * @return the value of newAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentProfile
     */
    public String getNewAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(84, 87)).trim();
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
        replaceBytes(84, 87, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of newAgentHierarchyLevel.
	 * @return the value of newAgentHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentHierarchyLevel
     */
    public Long getNewAgentHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(87, 89)));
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
        replaceBytes(87, 89, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of earliestAbcEffectiveDate.
	 * @return the value of earliestAbcEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEarliestAbcEffectiveDate
     */
    public Date getEarliestAbcEffectiveDate()
    {
        return getDate(89, 97);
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
        setDate("earliestAbcEffectiveDate", 89, 97, value);
    }
    
    /**
     * Get the value of lastFinActivityDate.
	 * @return the value of lastFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastFinActivityDate
     */
    public Date getLastFinActivityDate()
    {
        return getDate(97, 105);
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
        setDate("lastFinActivityDate", 97, 105, value);
    }
    
    /**
     * Get the value of lastNonFinActivityDate.
	 * @return the value of lastNonFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastNonFinActivityDate
     */
    public Date getLastNonFinActivityDate()
    {
        return getDate(105, 113);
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
        setDate("lastNonFinActivityDate", 105, 113, value);
    }
    
    /**
     * Get the value of recoupmentOccurredInd.
	 * @return the value of recoupmentOccurredInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecoupmentOccurredInd
     */
    public String getRecoupmentOccurredInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(113, 114)).trim();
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
        replaceBytes(113, 114, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of origCommissionEndDate.
	 * @return the value of origCommissionEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigCommissionEndDate
     */
    public Date getOrigCommissionEndDate()
    {
        return getDate(114, 122);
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
        setDate("origCommissionEndDate", 114, 122, value);
    }
    
    /**
     * Get the value of statCompCode.
	 * @return the value of statCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatCompCode
     */
    public String getStatCompCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(122, 125)).trim();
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
        replaceBytes(122, 125, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of insLastName.
	 * @return the value of insLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsLastName
     */
    public String getInsLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(125, 160)).trim();
    }
    	
    /**
     * Set the value of insLastName.
	 * @param value the new value of insLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsLastName
     */
    public void setInsLastName(String value)
        throws CopyObjectException
    {
        validateString("insLastName", 35, value);
        replaceBytes(125, 160, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get List supporting agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence occurs.
	 * @return the list supporting agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence occurs.
	 */
    public List<AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence> getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence() {
        return agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence;
    }
    
    /**
     * Create an new instance of AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence createAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence() 
        throws CopyObjectException
    {
        AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject obj = new AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject from List supporting agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence(AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence value) {
        return agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence.remove(value);
    }
    
    /**
     * Get List supporting agentHierarchyChangeTrxTransactionInformationRecoupDollars occurs.
	 * @return the list supporting agentHierarchyChangeTrxTransactionInformationRecoupDollars occurs.
	 */
    public List<AgentHierarchyChangeTrxTransactionInformationRecoupDollars> getAgentHierarchyChangeTrxTransactionInformationRecoupDollars() {
        return agentHierarchyChangeTrxTransactionInformationRecoupDollars;
    }
    
    /**
     * Create an new instance of AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentHierarchyChangeTrxTransactionInformationRecoupDollars createAgentHierarchyChangeTrxTransactionInformationRecoupDollars() 
        throws CopyObjectException
    {
        AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject obj = new AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentHierarchyChangeTrxTransactionInformationRecoupDollarsCopyObject from List supporting agentHierarchyChangeTrxTransactionInformationRecoupDollars occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentHierarchyChangeTrxTransactionInformationRecoupDollars(AgentHierarchyChangeTrxTransactionInformationRecoupDollars value) {
        return agentHierarchyChangeTrxTransactionInformationRecoupDollars.remove(value);
    }
    
    /**
     * Get List supporting agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence occurs.
	 * @return the list supporting agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence occurs.
	 */
    public List<AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence> getAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence() {
        return agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence;
    }
    
    /**
     * Create an new instance of AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence createAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence() 
        throws CopyObjectException
    {
        AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject obj = new AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurenceCopyObject from List supporting agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence(AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence value) {
        return agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence.remove(value);
    }
    
    /**
     * Get the value of pplusCngTranOccCtr.
	 * @return the value of pplusCngTranOccCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusCngTranOccCtr
     */
    public Long getPplusCngTranOccCtr()
    {
        return new Long(convertFromHost(Converter.SNUMERIC, 2, 0, getBytes(1540, 1542)));
    }
    	
    /**
     * Set the value of pplusCngTranOccCtr.
	 * @param value the new value of pplusCngTranOccCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPplusCngTranOccCtr
     */
    public void setPplusCngTranOccCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("pplusCngTranOccCtr", 2, 0, value);
        replaceBytes(1540, 1542, convertToHost(Converter.SNUMERIC, 2, 0, value.toString()));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence(), e);
        validate(getAgentHierarchyChangeTrxTransactionInformationRecoupDollars(), e);
        validate(getAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence(), e);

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
        addDetail(prefix, "OldAgentHierarchyLevel", detailList);
        addDetail(prefix, "NewAgentId", detailList);
        addDetail(prefix, "NewAgentProfile", detailList);
        addDetail(prefix, "NewAgentHierarchyLevel", detailList);
        addDetail(prefix, "EarliestAbcEffectiveDate", detailList);
        addDetail(prefix, "LastFinActivityDate", detailList);
        addDetail(prefix, "LastNonFinActivityDate", detailList);
        addDetail(prefix, "RecoupmentOccurredInd", detailList);
        addDetail(prefix, "OrigCommissionEndDate", detailList);
        addDetail(prefix, "StatCompCode", detailList);
        addDetail(prefix, "InsLastName", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence", getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentHierarchyChangeTrxTransactionInformationRecoupDollars", getAgentHierarchyChangeTrxTransactionInformationRecoupDollars()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence", getAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence()));
        addDetail(prefix, "PplusCngTranOccCtr", detailList);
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
        builder.append("OldAgentHierarchyLevel", getOldAgentHierarchyLevel());
        builder.append("NewAgentId", getNewAgentId());
        builder.append("NewAgentProfile", getNewAgentProfile());
        builder.append("NewAgentHierarchyLevel", getNewAgentHierarchyLevel());
        builder.append("EarliestAbcEffectiveDate", getEarliestAbcEffectiveDate());
        builder.append("LastFinActivityDate", getLastFinActivityDate());
        builder.append("LastNonFinActivityDate", getLastNonFinActivityDate());
        builder.append("RecoupmentOccurredInd", getRecoupmentOccurredInd());
        builder.append("OrigCommissionEndDate", getOrigCommissionEndDate());
        builder.append("StatCompCode", getStatCompCode());
        builder.append("InsLastName", getInsLastName());
        builder.append("AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence", getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence());
        builder.append("AgentHierarchyChangeTrxTransactionInformationRecoupDollars", getAgentHierarchyChangeTrxTransactionInformationRecoupDollars());
        builder.append("AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence", getAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence());
        builder.append("PplusCngTranOccCtr", getPplusCngTranOccCtr());
        return builder.toString();
	}
}
