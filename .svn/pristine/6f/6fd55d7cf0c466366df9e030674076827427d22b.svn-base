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

import com.csc.fsg.life.pplus.arch.bo.ErrorEventReverrIndexLine;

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
 *  Copy Object class that represents copybook CXGDOIRE.
 */
public class ErrorEventReverrIndexLineCopyObject
    extends CopyObject 
    implements ErrorEventReverrIndexLine 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ErrorEventReverrIndexLineCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ErrorEventReverrIndexLineCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[166];
        try {
            setCompanyCode("");
            setPolicyNumber("");
            setAgentId("");
            setAgentProfile("");
            setTrxCode("");
            setEffDate(null);
            setErrorCode("");
            setOriginatorCode("");
            setDeletedRevisedInd("");
            setReversalCode("");
            setTrxAmount(new Double(0.0));
            setProcessDate(null);
            setLastName("");
            setSystemSourceCode("");
            setCoverageSeqNum("");
            setTimeProcessed(new Long(0));
            setDateProcessed(new Long(0));
            setGroupProcessInd("");
            setCoverageQualifier("");
            setDeleteFlag("");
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
            setDeleteFlag(getDefaultString("deleteFlag", ErrorEventReverrIndexLine.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ErrorEventReverrIndexLineCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ErrorEventReverrIndexLineCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 166)
            throw new CopyObjectException("Invalid length for ErrorEventReverrIndexLine copybook, length must be less than 166 but length is " + copybookData.length);
               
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
		return "CXGDOIRE";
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
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isErrorEventReverrIndexLinePopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPolicyNumber().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getTrxCode().trim().length() != 0)
            return true;
        if (getEffDate() != null)
            return true;
        if (getErrorCode().trim().length() != 0)
            return true;
        if (getOriginatorCode().trim().length() != 0)
            return true;
        if (getDeletedRevisedInd().trim().length() != 0)
            return true;
        if (getReversalCode().trim().length() != 0)
            return true;
        if (getTrxAmount().doubleValue() != 0.0)
            return true;
        if (getProcessDate() != null)
            return true;
        if (getLastName().trim().length() != 0)
            return true;
        if (getSystemSourceCode().trim().length() != 0)
            return true;
        if (getCoverageSeqNum().trim().length() != 0)
            return true;
        if (getTimeProcessed().longValue() != 0)
            return true;
        if (getDateProcessed().longValue() != 0)
            return true;
        if (getGroupProcessInd().trim().length() != 0)
            return true;
        if (getCoverageQualifier().trim().length() != 0)
            return true;
        if (getDeleteFlag().trim().length() != 0)
            return true;
        return false;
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
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(18, 28)).trim();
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
        replaceBytes(18, 28, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(28, 31)).trim();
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
        replaceBytes(28, 31, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of trxCode.
	 * @return the value of trxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxCode
     */
    public String getTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(31, 35)).trim();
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
        replaceBytes(31, 35, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of effDate.
	 * @return the value of effDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffDate
     */
    public Date getEffDate()
    {
        return getDate(35, 43);
    }
    	
    /**
     * Set the value of effDate.
	 * @param value the new value of effDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffDate
     */
    public void setEffDate(Date value)
        throws CopyObjectException
    {
        setDate("effDate", 35, 43, value);
    }
    
    /**
     * Get the value of errorCode.
	 * @return the value of errorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorCode
     */
    public String getErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(43, 47)).trim();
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
        replaceBytes(43, 47, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of originatorCode.
	 * @return the value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginatorCode
     */
    public String getOriginatorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(47, 55)).trim();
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
        replaceBytes(47, 55, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of deletedRevisedInd.
	 * @return the value of deletedRevisedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeletedRevisedInd
     */
    public String getDeletedRevisedInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(55, 56)).trim();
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
        replaceBytes(55, 56, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reversalCode.
	 * @return the value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalCode
     */
    public String getReversalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(56, 57)).trim();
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
        replaceBytes(56, 57, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of trxAmount.
	 * @return the value of trxAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxAmount
     */
    public Double getTrxAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(57, 63)));
    }
    	
    /**
     * Set the value of trxAmount.
	 * @param value the new value of trxAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxAmount
     */
    public void setTrxAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("trxAmount", 6, 2, value);
        replaceBytes(57, 63, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(63, 71);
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
        setDate("processDate", 63, 71, value);
    }
    
    /**
     * Get the value of lastName.
	 * @return the value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastName
     */
    public String getLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(71, 106)).trim();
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
        replaceBytes(71, 106, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of systemSourceCode.
	 * @return the value of systemSourceCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemSourceCode
     */
    public String getSystemSourceCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(106, 108)).trim();
    }
    	
    /**
     * Set the value of systemSourceCode.
	 * @param value the new value of systemSourceCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSystemSourceCode
     */
    public void setSystemSourceCode(String value)
        throws CopyObjectException
    {
        validateString("systemSourceCode", 2, value);
        replaceBytes(106, 108, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of coverageSeqNum.
	 * @return the value of coverageSeqNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageSeqNum
     */
    public String getCoverageSeqNum()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(108, 110)).trim();
    }
    	
    /**
     * Set the value of coverageSeqNum.
	 * @param value the new value of coverageSeqNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageSeqNum
     */
    public void setCoverageSeqNum(String value)
        throws CopyObjectException
    {
        validateString("coverageSeqNum", 2, value);
        replaceBytes(108, 110, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of timeProcessed.
	 * @return the value of timeProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeProcessed
     */
    public Long getTimeProcessed()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 7, 0, getBytes(110, 117)));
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
            validateLong("timeProcessed", 7, 0, value);
        replaceBytes(110, 117, convertToHost(Converter.NUMERIC, 7, 0, value.toString()));
    }
    
    /**
     * Get the value of dateProcessed.
	 * @return the value of dateProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDateProcessed
     */
    public Long getDateProcessed()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 7, 0, getBytes(117, 124)));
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
            validateLong("dateProcessed", 7, 0, value);
        replaceBytes(117, 124, convertToHost(Converter.NUMERIC, 7, 0, value.toString()));
    }
    
    /**
     * Get the value of groupProcessInd.
	 * @return the value of groupProcessInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupProcessInd
     */
    public String getGroupProcessInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(124, 125)).trim();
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
        replaceBytes(124, 125, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of coverageQualifier.
	 * @return the value of coverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageQualifier
     */
    public String getCoverageQualifier()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(125, 165)).trim();
    }
    	
    /**
     * Set the value of coverageQualifier.
	 * @param value the new value of coverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageQualifier
     */
    public void setCoverageQualifier(String value)
        throws CopyObjectException
    {
        validateString("coverageQualifier", 40, value);
        replaceBytes(125, 165, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of deleteFlag.
	 * @return the value of deleteFlag.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeleteFlag
     */
    public String getDeleteFlag()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(165, 166)).trim();
    }
    	
    /**
     * Set the value of deleteFlag.
	 * @param value the new value of deleteFlag.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeleteFlag
     */
    public void setDeleteFlag(String value)
        throws CopyObjectException
    {
        validateString("deleteFlag", 1, value);
        replaceBytes(165, 166, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("deleteFlag", getDeleteFlag(), e);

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
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "TrxCode", detailList);
        addDetail(prefix, "EffDate", detailList);
        addDetail(prefix, "ErrorCode", detailList);
        addDetail(prefix, "OriginatorCode", detailList);
        addDetail(prefix, "DeletedRevisedInd", detailList);
        addDetail(prefix, "ReversalCode", detailList);
        addDetail(prefix, "TrxAmount", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "LastName", detailList);
        addDetail(prefix, "SystemSourceCode", detailList);
        addDetail(prefix, "CoverageSeqNum", detailList);
        addDetail(prefix, "TimeProcessed", detailList);
        addDetail(prefix, "DateProcessed", detailList);
        addDetail(prefix, "GroupProcessInd", detailList);
        addDetail(prefix, "CoverageQualifier", detailList);
        addDetail(prefix, "DeleteFlag", detailList);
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
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("TrxCode", getTrxCode());
        builder.append("EffDate", getEffDate());
        builder.append("ErrorCode", getErrorCode());
        builder.append("OriginatorCode", getOriginatorCode());
        builder.append("DeletedRevisedInd", getDeletedRevisedInd());
        builder.append("ReversalCode", getReversalCode());
        builder.append("TrxAmount", getTrxAmount());
        builder.append("ProcessDate", getProcessDate());
        builder.append("LastName", getLastName());
        builder.append("SystemSourceCode", getSystemSourceCode());
        builder.append("CoverageSeqNum", getCoverageSeqNum());
        builder.append("TimeProcessed", getTimeProcessed());
        builder.append("DateProcessed", getDateProcessed());
        builder.append("GroupProcessInd", getGroupProcessInd());
        builder.append("CoverageQualifier", getCoverageQualifier());
        builder.append("DeleteFlag", getDeleteFlag());
        return builder.toString();
	}
}
