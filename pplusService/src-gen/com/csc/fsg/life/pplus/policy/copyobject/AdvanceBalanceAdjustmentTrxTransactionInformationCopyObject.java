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

import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrxTransactionInformation;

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
 *  Copy Object class that represents copybook CIUAOAB1.
 */
public class AdvanceBalanceAdjustmentTrxTransactionInformationCopyObject
    extends CopyObject 
    implements AdvanceBalanceAdjustmentTrxTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AdvanceBalanceAdjustmentTrxTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AdvanceBalanceAdjustmentTrxTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[357];
        try {
            setCompanyCode("");
            setPolicyNumber("");
            setProducerGroupCode("");
            setLevel1AgentRoleCode("");
            setLevel1AgentId("");
            setLevel1AgentProfile("");
            setAgentId("");
            setAgentProfile("");
            setCoverageSequenceNo("");
            setAdvanceEffectiveDate(null);
            setInitialAdvanceAmount(new Double(0.0));
            setOffsetRecoupTotal(new Double(0.0));
            setScheduledRecoupmentDate(null);
            setAdvanceToDate(null);
            setUserArea1("");
            setPhrHierarchyLevel("");
            setPhrTerminationDate(null);
            setTrxAdjustmentAmount(new Double(0.0));
            setTrxDebitCredit("");
            setTrxAdvanceDateAdjustment(null);
            setTrxDescription("");
            replaceBytes(211, 241, convertToHost(Converter.ALPHANUM, 30, 0, ""));
            setLastFinActivityDate(null);
            setLastNonFinActivityDate(null);
            replaceBytes(257, 357, convertToHost(Converter.ALPHANUM, 100, 0, ""));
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
	 * Create a AdvanceBalanceAdjustmentTrxTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AdvanceBalanceAdjustmentTrxTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 357)
            throw new CopyObjectException("Invalid length for AdvanceBalanceAdjustmentTrxTransactionInformation copybook, length must be less than 357 but length is " + copybookData.length);
               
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
		return "CIUAOAB1";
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
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(35, 45)).trim();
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
        replaceBytes(35, 45, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(45, 48)).trim();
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
        replaceBytes(45, 48, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of coverageSequenceNo.
	 * @return the value of coverageSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageSequenceNo
     */
    public String getCoverageSequenceNo()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(48, 50)).trim();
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
        replaceBytes(48, 50, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of advanceEffectiveDate.
	 * @return the value of advanceEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceEffectiveDate
     */
    public Date getAdvanceEffectiveDate()
    {
        return getDate(50, 58);
    }
    	
    /**
     * Set the value of advanceEffectiveDate.
	 * @param value the new value of advanceEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceEffectiveDate
     */
    public void setAdvanceEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("advanceEffectiveDate", 50, 58, value);
    }
    
    /**
     * Get the value of initialAdvanceAmount.
	 * @return the value of initialAdvanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInitialAdvanceAmount
     */
    public Double getInitialAdvanceAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(58, 64)));
    }
    	
    /**
     * Set the value of initialAdvanceAmount.
	 * @param value the new value of initialAdvanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInitialAdvanceAmount
     */
    public void setInitialAdvanceAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("initialAdvanceAmount", 6, 2, value);
        replaceBytes(58, 64, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of offsetRecoupTotal.
	 * @return the value of offsetRecoupTotal.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOffsetRecoupTotal
     */
    public Double getOffsetRecoupTotal()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(64, 70)));
    }
    	
    /**
     * Set the value of offsetRecoupTotal.
	 * @param value the new value of offsetRecoupTotal.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOffsetRecoupTotal
     */
    public void setOffsetRecoupTotal(Double value)
        throws CopyObjectException
    {
        validateDouble("offsetRecoupTotal", 6, 2, value);
        replaceBytes(64, 70, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of scheduledRecoupmentDate.
	 * @return the value of scheduledRecoupmentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setScheduledRecoupmentDate
     */
    public Date getScheduledRecoupmentDate()
    {
        return getDate(70, 78);
    }
    	
    /**
     * Set the value of scheduledRecoupmentDate.
	 * @param value the new value of scheduledRecoupmentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getScheduledRecoupmentDate
     */
    public void setScheduledRecoupmentDate(Date value)
        throws CopyObjectException
    {
        setDate("scheduledRecoupmentDate", 70, 78, value);
    }
    
    /**
     * Get the value of advanceToDate.
	 * @return the value of advanceToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceToDate
     */
    public Date getAdvanceToDate()
    {
        return getDate(78, 86);
    }
    	
    /**
     * Set the value of advanceToDate.
	 * @param value the new value of advanceToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceToDate
     */
    public void setAdvanceToDate(Date value)
        throws CopyObjectException
    {
        setDate("advanceToDate", 78, 86, value);
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(86, 146)).trim();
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
        replaceBytes(86, 146, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of phrHierarchyLevel.
	 * @return the value of phrHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPhrHierarchyLevel
     */
    public String getPhrHierarchyLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(146, 148)).trim();
    }
    	
    /**
     * Set the value of phrHierarchyLevel.
	 * @param value the new value of phrHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPhrHierarchyLevel
     */
    public void setPhrHierarchyLevel(String value)
        throws CopyObjectException
    {
        validateString("phrHierarchyLevel", 2, value);
        replaceBytes(146, 148, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of phrTerminationDate.
	 * @return the value of phrTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPhrTerminationDate
     */
    public Date getPhrTerminationDate()
    {
        return getDate(148, 156);
    }
    	
    /**
     * Set the value of phrTerminationDate.
	 * @param value the new value of phrTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPhrTerminationDate
     */
    public void setPhrTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("phrTerminationDate", 148, 156, value);
    }
    
    /**
     * Get the value of trxAdjustmentAmount.
	 * @return the value of trxAdjustmentAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxAdjustmentAmount
     */
    public Double getTrxAdjustmentAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(156, 162)));
    }
    	
    /**
     * Set the value of trxAdjustmentAmount.
	 * @param value the new value of trxAdjustmentAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxAdjustmentAmount
     */
    public void setTrxAdjustmentAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("trxAdjustmentAmount", 6, 2, value);
        replaceBytes(156, 162, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of trxDebitCredit.
	 * @return the value of trxDebitCredit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxDebitCredit
     */
    public String getTrxDebitCredit()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(162, 163)).trim();
    }
    	
    /**
     * Set the value of trxDebitCredit.
	 * @param value the new value of trxDebitCredit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxDebitCredit
     */
    public void setTrxDebitCredit(String value)
        throws CopyObjectException
    {
        validateString("trxDebitCredit", 1, value);
        replaceBytes(162, 163, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of trxAdvanceDateAdjustment.
	 * @return the value of trxAdvanceDateAdjustment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxAdvanceDateAdjustment
     */
    public Date getTrxAdvanceDateAdjustment()
    {
        return getDate(163, 171);
    }
    	
    /**
     * Set the value of trxAdvanceDateAdjustment.
	 * @param value the new value of trxAdvanceDateAdjustment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxAdvanceDateAdjustment
     */
    public void setTrxAdvanceDateAdjustment(Date value)
        throws CopyObjectException
    {
        setDate("trxAdvanceDateAdjustment", 163, 171, value);
    }
    
    /**
     * Get the value of trxDescription.
	 * @return the value of trxDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxDescription
     */
    public String getTrxDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(171, 211)).trim();
    }
    	
    /**
     * Set the value of trxDescription.
	 * @param value the new value of trxDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxDescription
     */
    public void setTrxDescription(String value)
        throws CopyObjectException
    {
        validateString("trxDescription", 40, value);
        replaceBytes(171, 211, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of lastFinActivityDate.
	 * @return the value of lastFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastFinActivityDate
     */
    public Date getLastFinActivityDate()
    {
        return getDate(241, 249);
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
        setDate("lastFinActivityDate", 241, 249, value);
    }
    
    /**
     * Get the value of lastNonFinActivityDate.
	 * @return the value of lastNonFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastNonFinActivityDate
     */
    public Date getLastNonFinActivityDate()
    {
        return getDate(249, 257);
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
        setDate("lastNonFinActivityDate", 249, 257, value);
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
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "CoverageSequenceNo", detailList);
        addDetail(prefix, "AdvanceEffectiveDate", detailList);
        addDetail(prefix, "InitialAdvanceAmount", detailList);
        addDetail(prefix, "OffsetRecoupTotal", detailList);
        addDetail(prefix, "ScheduledRecoupmentDate", detailList);
        addDetail(prefix, "AdvanceToDate", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "PhrHierarchyLevel", detailList);
        addDetail(prefix, "PhrTerminationDate", detailList);
        addDetail(prefix, "TrxAdjustmentAmount", detailList);
        addDetail(prefix, "TrxDebitCredit", detailList);
        addDetail(prefix, "TrxAdvanceDateAdjustment", detailList);
        addDetail(prefix, "TrxDescription", detailList);
        addDetail(prefix, "LastFinActivityDate", detailList);
        addDetail(prefix, "LastNonFinActivityDate", detailList);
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
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("CoverageSequenceNo", getCoverageSequenceNo());
        builder.append("AdvanceEffectiveDate", getAdvanceEffectiveDate());
        builder.append("InitialAdvanceAmount", getInitialAdvanceAmount());
        builder.append("OffsetRecoupTotal", getOffsetRecoupTotal());
        builder.append("ScheduledRecoupmentDate", getScheduledRecoupmentDate());
        builder.append("AdvanceToDate", getAdvanceToDate());
        builder.append("UserArea1", getUserArea1());
        builder.append("PhrHierarchyLevel", getPhrHierarchyLevel());
        builder.append("PhrTerminationDate", getPhrTerminationDate());
        builder.append("TrxAdjustmentAmount", getTrxAdjustmentAmount());
        builder.append("TrxDebitCredit", getTrxDebitCredit());
        builder.append("TrxAdvanceDateAdjustment", getTrxAdvanceDateAdjustment());
        builder.append("TrxDescription", getTrxDescription());
        builder.append("LastFinActivityDate", getLastFinActivityDate());
        builder.append("LastNonFinActivityDate", getLastNonFinActivityDate());
        return builder.toString();
	}
}
