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

import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustmentTransactionData;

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
 *  Copy Object class that represents copybook CIUAOPK1.
 */
public class AgentPolicyCommissionAdjustmentTransactionDataCopyObject
    extends CopyObject 
    implements AgentPolicyCommissionAdjustmentTransactionData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentPolicyCommissionAdjustmentTransactionDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentPolicyCommissionAdjustmentTransactionDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[378];
        try {
            setStatCompanyCode("");
            setInsuredLastName("");
            setProducerGroup("");
            setWritingAgentRoleCode("");
            setWritingAgentId("");
            setWritingAgentProfile("");
            setAgentName("");
            setCommAdjAmt(new Double(0.0));
            setCommCategoryInd("");
            setDbCrInd("");
            setEraServiceFeeCode("");
            setDurationInd(new Long(0));
            setReasonCodeInd("");
            setJournalizationInd("");
            setSourceCodeInd("");
            setMemoCodeInd("");
            setReportToStatementInd("");
            setAdjEarningsInd("");
            setAdjDescription("");
            setBwPlanId("");
            replaceBytes(170, 378, convertToHost(Converter.ALPHANUM, 208, 0, ""));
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
            setDbCrInd(getDefaultString("dbCrInd", AgentPolicyCommissionAdjustmentTransactionData.class));
            setReasonCodeInd(getDefaultString("reasonCodeInd", AgentPolicyCommissionAdjustmentTransactionData.class));
            setSourceCodeInd(getDefaultString("sourceCodeInd", AgentPolicyCommissionAdjustmentTransactionData.class));
            setMemoCodeInd(getDefaultString("memoCodeInd", AgentPolicyCommissionAdjustmentTransactionData.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentPolicyCommissionAdjustmentTransactionDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentPolicyCommissionAdjustmentTransactionDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 378)
            throw new CopyObjectException("Invalid length for AgentPolicyCommissionAdjustmentTransactionData copybook, length must be less than 378 but length is " + copybookData.length);
               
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
		return "CIUAOPK1";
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
     * Get the value of statCompanyCode.
	 * @return the value of statCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatCompanyCode
     */
    public String getStatCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of statCompanyCode.
	 * @param value the new value of statCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatCompanyCode
     */
    public void setStatCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("statCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of insuredLastName.
	 * @return the value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredLastName
     */
    public String getInsuredLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(3, 38)).trim();
    }
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value)
        throws CopyObjectException
    {
        validateString("insuredLastName", 35, value);
        replaceBytes(3, 38, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of producerGroup.
	 * @return the value of producerGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGroup
     */
    public String getProducerGroup()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(38, 40)).trim();
    }
    	
    /**
     * Set the value of producerGroup.
	 * @param value the new value of producerGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerGroup
     */
    public void setProducerGroup(String value)
        throws CopyObjectException
    {
        validateString("producerGroup", 2, value);
        replaceBytes(38, 40, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of writingAgentRoleCode.
	 * @return the value of writingAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentRoleCode
     */
    public String getWritingAgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(40, 42)).trim();
    }
    	
    /**
     * Set the value of writingAgentRoleCode.
	 * @param value the new value of writingAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWritingAgentRoleCode
     */
    public void setWritingAgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("writingAgentRoleCode", 2, value);
        replaceBytes(40, 42, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of writingAgentId.
	 * @return the value of writingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentId
     */
    public String getWritingAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(42, 52)).trim();
    }
    	
    /**
     * Set the value of writingAgentId.
	 * @param value the new value of writingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWritingAgentId
     */
    public void setWritingAgentId(String value)
        throws CopyObjectException
    {
        validateString("writingAgentId", 10, value);
        replaceBytes(42, 52, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of writingAgentProfile.
	 * @return the value of writingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentProfile
     */
    public String getWritingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(52, 55)).trim();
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
        replaceBytes(52, 55, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName.
	 * @return the value of agentName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName
     */
    public String getAgentName()
    {
        return convertFromHost(Converter.ALPHANUM, 42, 0, getBytes(55, 97)).trim();
    }
    	
    /**
     * Set the value of agentName.
	 * @param value the new value of agentName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName
     */
    public void setAgentName(String value)
        throws CopyObjectException
    {
        validateString("agentName", 42, value);
        replaceBytes(55, 97, convertToHost(Converter.ALPHANUM, 42, 0, value));
    }
    
    /**
     * Get the value of commAdjAmt.
	 * @return the value of commAdjAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommAdjAmt
     */
    public Double getCommAdjAmt()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 11, 2, getBytes(97, 108)));
    }
    	
    /**
     * Set the value of commAdjAmt.
	 * @param value the new value of commAdjAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommAdjAmt
     */
    public void setCommAdjAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("commAdjAmt", 11, 2, value);
        replaceBytes(97, 108, convertToHost(Converter.NUMERIC, 11, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commAdjAmtAlpha.
	 * @return the value of commAdjAmtAlpha.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommAdjAmtAlpha
     */
    public String getCommAdjAmtAlpha()
    {
        return convertFromHost(Converter.ALPHANUM, 11, 0, getBytes(97, 108)).trim();
    }
    	
    /**
     * Set the value of commAdjAmtAlpha.
	 * @param value the new value of commAdjAmtAlpha.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommAdjAmtAlpha
     */
    public void setCommAdjAmtAlpha(String value)
        throws CopyObjectException
    {
        validateString("commAdjAmtAlpha", 11, value);
        replaceBytes(97, 108, convertToHost(Converter.ALPHANUM, 11, 0, value));
    }
    
    /**
     * Get the value of commCategoryInd.
	 * @return the value of commCategoryInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommCategoryInd
     */
    public String getCommCategoryInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(108, 109)).trim();
    }
    	
    /**
     * Set the value of commCategoryInd.
	 * @param value the new value of commCategoryInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommCategoryInd
     */
    public void setCommCategoryInd(String value)
        throws CopyObjectException
    {
        validateString("commCategoryInd", 1, value);
        replaceBytes(108, 109, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of dbCrInd.
	 * @return the value of dbCrInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDbCrInd
     */
    public String getDbCrInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(109, 110)).trim();
    }
    	
    /**
     * Set the value of dbCrInd.
	 * @param value the new value of dbCrInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDbCrInd
     */
    public void setDbCrInd(String value)
        throws CopyObjectException
    {
        validateString("dbCrInd", 1, value);
        replaceBytes(109, 110, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of eraServiceFeeCode.
	 * @return the value of eraServiceFeeCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEraServiceFeeCode
     */
    public String getEraServiceFeeCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(110, 111)).trim();
    }
    	
    /**
     * Set the value of eraServiceFeeCode.
	 * @param value the new value of eraServiceFeeCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEraServiceFeeCode
     */
    public void setEraServiceFeeCode(String value)
        throws CopyObjectException
    {
        validateString("eraServiceFeeCode", 1, value);
        replaceBytes(110, 111, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of durationInd.
	 * @return the value of durationInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDurationInd
     */
    public Long getDurationInd()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(111, 113)));
    }
    	
    /**
     * Set the value of durationInd.
	 * @param value the new value of durationInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDurationInd
     */
    public void setDurationInd(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("durationInd", 2, 0, value);
        replaceBytes(111, 113, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of reasonCodeInd.
	 * @return the value of reasonCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReasonCodeInd
     */
    public String getReasonCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(113, 115)).trim();
    }
    	
    /**
     * Set the value of reasonCodeInd.
	 * @param value the new value of reasonCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReasonCodeInd
     */
    public void setReasonCodeInd(String value)
        throws CopyObjectException
    {
        validateString("reasonCodeInd", 2, value);
        replaceBytes(113, 115, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of journalizationInd.
	 * @return the value of journalizationInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setJournalizationInd
     */
    public String getJournalizationInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(115, 116)).trim();
    }
    	
    /**
     * Set the value of journalizationInd.
	 * @param value the new value of journalizationInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getJournalizationInd
     */
    public void setJournalizationInd(String value)
        throws CopyObjectException
    {
        validateString("journalizationInd", 1, value);
        replaceBytes(115, 116, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of sourceCodeInd.
	 * @return the value of sourceCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSourceCodeInd
     */
    public String getSourceCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(116, 118)).trim();
    }
    	
    /**
     * Set the value of sourceCodeInd.
	 * @param value the new value of sourceCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSourceCodeInd
     */
    public void setSourceCodeInd(String value)
        throws CopyObjectException
    {
        validateString("sourceCodeInd", 2, value);
        replaceBytes(116, 118, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of memoCodeInd.
	 * @return the value of memoCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMemoCodeInd
     */
    public String getMemoCodeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(118, 120)).trim();
    }
    	
    /**
     * Set the value of memoCodeInd.
	 * @param value the new value of memoCodeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMemoCodeInd
     */
    public void setMemoCodeInd(String value)
        throws CopyObjectException
    {
        validateString("memoCodeInd", 2, value);
        replaceBytes(118, 120, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of reportToStatementInd.
	 * @return the value of reportToStatementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReportToStatementInd
     */
    public String getReportToStatementInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(120, 121)).trim();
    }
    	
    /**
     * Set the value of reportToStatementInd.
	 * @param value the new value of reportToStatementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReportToStatementInd
     */
    public void setReportToStatementInd(String value)
        throws CopyObjectException
    {
        validateString("reportToStatementInd", 1, value);
        replaceBytes(120, 121, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of adjEarningsInd.
	 * @return the value of adjEarningsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdjEarningsInd
     */
    public String getAdjEarningsInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(121, 122)).trim();
    }
    	
    /**
     * Set the value of adjEarningsInd.
	 * @param value the new value of adjEarningsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdjEarningsInd
     */
    public void setAdjEarningsInd(String value)
        throws CopyObjectException
    {
        validateString("adjEarningsInd", 1, value);
        replaceBytes(121, 122, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of adjDescription.
	 * @return the value of adjDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdjDescription
     */
    public String getAdjDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(122, 162)).trim();
    }
    	
    /**
     * Set the value of adjDescription.
	 * @param value the new value of adjDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdjDescription
     */
    public void setAdjDescription(String value)
        throws CopyObjectException
    {
        validateString("adjDescription", 40, value);
        replaceBytes(122, 162, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of bwPlanId.
	 * @return the value of bwPlanId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBwPlanId
     */
    public String getBwPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(162, 170)).trim();
    }
    	
    /**
     * Set the value of bwPlanId.
	 * @param value the new value of bwPlanId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBwPlanId
     */
    public void setBwPlanId(String value)
        throws CopyObjectException
    {
        validateString("bwPlanId", 8, value);
        replaceBytes(162, 170, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("dbCrInd", getDbCrInd(), e);
		validateField("reasonCodeInd", getReasonCodeInd(), e);
		validateField("sourceCodeInd", getSourceCodeInd(), e);
		validateField("memoCodeInd", getMemoCodeInd(), e);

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
        addDetail(prefix, "StatCompanyCode", detailList);
        addDetail(prefix, "InsuredLastName", detailList);
        addDetail(prefix, "ProducerGroup", detailList);
        addDetail(prefix, "WritingAgentRoleCode", detailList);
        addDetail(prefix, "WritingAgentId", detailList);
        addDetail(prefix, "WritingAgentProfile", detailList);
        addDetail(prefix, "AgentName", detailList);
        addDetail(prefix, "CommAdjAmt", detailList);
        addDetail(prefix, "CommCategoryInd", detailList);
        addDetail(prefix, "DbCrInd", detailList);
        addDetail(prefix, "EraServiceFeeCode", detailList);
        addDetail(prefix, "DurationInd", detailList);
        addDetail(prefix, "ReasonCodeInd", detailList);
        addDetail(prefix, "JournalizationInd", detailList);
        addDetail(prefix, "SourceCodeInd", detailList);
        addDetail(prefix, "MemoCodeInd", detailList);
        addDetail(prefix, "ReportToStatementInd", detailList);
        addDetail(prefix, "AdjEarningsInd", detailList);
        addDetail(prefix, "AdjDescription", detailList);
        addDetail(prefix, "BwPlanId", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("StatCompanyCode", getStatCompanyCode());
        builder.append("InsuredLastName", getInsuredLastName());
        builder.append("ProducerGroup", getProducerGroup());
        builder.append("WritingAgentRoleCode", getWritingAgentRoleCode());
        builder.append("WritingAgentId", getWritingAgentId());
        builder.append("WritingAgentProfile", getWritingAgentProfile());
        builder.append("AgentName", getAgentName());
        builder.append("CommAdjAmt", getCommAdjAmt());
        builder.append("CommAdjAmtAlpha", getCommAdjAmtAlpha());
        builder.append("CommCategoryInd", getCommCategoryInd());
        builder.append("DbCrInd", getDbCrInd());
        builder.append("EraServiceFeeCode", getEraServiceFeeCode());
        builder.append("DurationInd", getDurationInd());
        builder.append("ReasonCodeInd", getReasonCodeInd());
        builder.append("JournalizationInd", getJournalizationInd());
        builder.append("SourceCodeInd", getSourceCodeInd());
        builder.append("MemoCodeInd", getMemoCodeInd());
        builder.append("ReportToStatementInd", getReportToStatementInd());
        builder.append("AdjEarningsInd", getAdjEarningsInd());
        builder.append("AdjDescription", getAdjDescription());
        builder.append("BwPlanId", getBwPlanId());
        return builder.toString();
	}
}
