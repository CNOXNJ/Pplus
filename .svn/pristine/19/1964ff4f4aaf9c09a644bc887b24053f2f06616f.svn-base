package com.csc.fsg.life.pplus.template.copyobject;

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

import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;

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
 *  Copy Object class that represents copybook CXGDOTL3.
 */
public class ContractsTemplateContractsCopyObject
    extends CopyObject 
    implements ContractsTemplateContracts 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ContractsTemplateContractsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ContractsTemplateContractsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[500];
        try {
            setCompanyCode("");
            setAgentId("");
            setSegmentId("");
            setContractType("");
            try {
            	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            replaceBytes(29, 45, convertToHost(Converter.ALPHANUM, 16, 0, ""));
            setTemplateId("");
            setLastChangeOperator("");
            setLastChangeDate(null);
            setEffectiveDate(null);
            setStatusCode("");
            replaceBytes(80, 82, convertToHost(Converter.ALPHANUM, 2, 0, ""));
            setReplacementContractType("");
            setCommissionVestingCode("");
            setCommissionVestingDuration(new Long(0));
            setAbcQualifier("");
            setAbcFactor(new Long(0));
            setPreviousContractType("");
            setServiceFeeVestingCode("");
            setServiceFeeVestingDuration(new Long(0));
            setExpAllowanceVestingCode("");
            setExpAllowanceVestingDuration(new Long(0));
            setAbcVestingCode("");
            setAbcVestingDuration(new Long(0));
            setTimeStamp("");
            setTemplateInd("");
            setVestingRule("");
            setDurationCalcRule("");
            replaceBytes(138, 500, convertToHost(Converter.ALPHANUM, 362, 0, ""));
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
            setContractType(getDefaultString("contractType", ContractsTemplateContracts.class));
            setStatusCode(getDefaultString("statusCode", ContractsTemplateContracts.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ContractsTemplateContractsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ContractsTemplateContractsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 500)
            throw new CopyObjectException("Invalid length for ContractsTemplateContracts copybook, length must be less than 500 but length is " + copybookData.length);
               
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
		return "CXGDOTL3";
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
    public boolean isContractsTemplateContractsPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getSegmentId().trim().length() != 0)
            return true;
        if (getContractType().trim().length() != 0)
            return true;
        try {
            if (getTerminationDate() == null || 
        		    !getTerminationDate().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
        	    return true;
        } catch(Exception e) { 
            throw new CopyObjectException(e.getMessage()); 
        }
        if (getTemplateId().trim().length() != 0)
            return true;
        if (getLastChangeOperator().trim().length() != 0)
            return true;
        if (getLastChangeDate() != null)
            return true;
        if (getEffectiveDate() != null)
            return true;
        if (getStatusCode().trim().length() != 0)
            return true;
        if (getReplacementContractType().trim().length() != 0)
            return true;
        if (getCommissionVestingCode().trim().length() != 0)
            return true;
        if (getCommissionVestingDuration().longValue() != 0)
            return true;
        if (getAbcQualifier().trim().length() != 0)
            return true;
        if (getAbcFactor().longValue() != 0)
            return true;
        if (getPreviousContractType().trim().length() != 0)
            return true;
        if (getServiceFeeVestingCode().trim().length() != 0)
            return true;
        if (getServiceFeeVestingDuration().longValue() != 0)
            return true;
        if (getExpAllowanceVestingCode().trim().length() != 0)
            return true;
        if (getExpAllowanceVestingDuration().longValue() != 0)
            return true;
        if (getAbcVestingCode().trim().length() != 0)
            return true;
        if (getAbcVestingDuration().longValue() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        if (getTemplateInd().trim().length() != 0)
            return true;
        if (getVestingRule().trim().length() != 0)
            return true;
        if (getDurationCalcRule().trim().length() != 0)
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
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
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
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of segmentId.
	 * @return the value of segmentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSegmentId
     */
    public String getSegmentId()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(13, 15)).trim();
    }
    	
    /**
     * Set the value of segmentId.
	 * @param value the new value of segmentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSegmentId
     */
    public void setSegmentId(String value)
        throws CopyObjectException
    {
        validateString("segmentId", 2, value);
        replaceBytes(13, 15, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of contractType.
	 * @return the value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractType
     */
    public String getContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(15, 21)).trim();
    }
    	
    /**
     * Set the value of contractType.
	 * @param value the new value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContractType
     */
    public void setContractType(String value)
        throws CopyObjectException
    {
        validateString("contractType", 6, value);
        replaceBytes(15, 21, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(21, 29);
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
        setDate("terminationDate", 21, 29, value);
    }
    
    /**
     * Get the value of templateId.
	 * @return the value of templateId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateId
     */
    public String getTemplateId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(45, 55)).trim();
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
        replaceBytes(45, 55, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(55, 63)).trim();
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
        replaceBytes(55, 63, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(63, 71);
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
        setDate("lastChangeDate", 63, 71, value);
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(71, 79);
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
        setDate("effectiveDate", 71, 79, value);
    }
    
    /**
     * Get the value of statusCode.
	 * @return the value of statusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatusCode
     */
    public String getStatusCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(79, 80)).trim();
    }
    	
    /**
     * Set the value of statusCode.
	 * @param value the new value of statusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatusCode
     */
    public void setStatusCode(String value)
        throws CopyObjectException
    {
        validateString("statusCode", 1, value);
        replaceBytes(79, 80, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of replacementContractType.
	 * @return the value of replacementContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReplacementContractType
     */
    public String getReplacementContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(82, 88)).trim();
    }
    	
    /**
     * Set the value of replacementContractType.
	 * @param value the new value of replacementContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReplacementContractType
     */
    public void setReplacementContractType(String value)
        throws CopyObjectException
    {
        validateString("replacementContractType", 6, value);
        replaceBytes(82, 88, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of commissionVestingCode.
	 * @return the value of commissionVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionVestingCode
     */
    public String getCommissionVestingCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(88, 89)).trim();
    }
    	
    /**
     * Set the value of commissionVestingCode.
	 * @param value the new value of commissionVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionVestingCode
     */
    public void setCommissionVestingCode(String value)
        throws CopyObjectException
    {
        validateString("commissionVestingCode", 1, value);
        replaceBytes(88, 89, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionVestingDuration.
	 * @return the value of commissionVestingDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionVestingDuration
     */
    public Long getCommissionVestingDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(89, 91)));
    }
    	
    /**
     * Set the value of commissionVestingDuration.
	 * @param value the new value of commissionVestingDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionVestingDuration
     */
    public void setCommissionVestingDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("commissionVestingDuration", 2, 0, value);
        replaceBytes(89, 91, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of abcQualifier.
	 * @return the value of abcQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcQualifier
     */
    public String getAbcQualifier()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(91, 92)).trim();
    }
    	
    /**
     * Set the value of abcQualifier.
	 * @param value the new value of abcQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcQualifier
     */
    public void setAbcQualifier(String value)
        throws CopyObjectException
    {
        validateString("abcQualifier", 1, value);
        replaceBytes(91, 92, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of abcFactor.
	 * @return the value of abcFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcFactor
     */
    public Long getAbcFactor()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(92, 94)));
    }
    	
    /**
     * Set the value of abcFactor.
	 * @param value the new value of abcFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcFactor
     */
    public void setAbcFactor(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("abcFactor", 2, 0, value);
        replaceBytes(92, 94, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of previousContractType.
	 * @return the value of previousContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPreviousContractType
     */
    public String getPreviousContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(94, 100)).trim();
    }
    	
    /**
     * Set the value of previousContractType.
	 * @param value the new value of previousContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPreviousContractType
     */
    public void setPreviousContractType(String value)
        throws CopyObjectException
    {
        validateString("previousContractType", 6, value);
        replaceBytes(94, 100, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of serviceFeeVestingCode.
	 * @return the value of serviceFeeVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServiceFeeVestingCode
     */
    public String getServiceFeeVestingCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(100, 101)).trim();
    }
    	
    /**
     * Set the value of serviceFeeVestingCode.
	 * @param value the new value of serviceFeeVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServiceFeeVestingCode
     */
    public void setServiceFeeVestingCode(String value)
        throws CopyObjectException
    {
        validateString("serviceFeeVestingCode", 1, value);
        replaceBytes(100, 101, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of serviceFeeVestingDuration.
	 * @return the value of serviceFeeVestingDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServiceFeeVestingDuration
     */
    public Long getServiceFeeVestingDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(101, 103)));
    }
    	
    /**
     * Set the value of serviceFeeVestingDuration.
	 * @param value the new value of serviceFeeVestingDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServiceFeeVestingDuration
     */
    public void setServiceFeeVestingDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("serviceFeeVestingDuration", 2, 0, value);
        replaceBytes(101, 103, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of expAllowanceVestingCode.
	 * @return the value of expAllowanceVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpAllowanceVestingCode
     */
    public String getExpAllowanceVestingCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(103, 104)).trim();
    }
    	
    /**
     * Set the value of expAllowanceVestingCode.
	 * @param value the new value of expAllowanceVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExpAllowanceVestingCode
     */
    public void setExpAllowanceVestingCode(String value)
        throws CopyObjectException
    {
        validateString("expAllowanceVestingCode", 1, value);
        replaceBytes(103, 104, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of expAllowanceVestingDuration.
	 * @return the value of expAllowanceVestingDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpAllowanceVestingDuration
     */
    public Long getExpAllowanceVestingDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(104, 106)));
    }
    	
    /**
     * Set the value of expAllowanceVestingDuration.
	 * @param value the new value of expAllowanceVestingDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExpAllowanceVestingDuration
     */
    public void setExpAllowanceVestingDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("expAllowanceVestingDuration", 2, 0, value);
        replaceBytes(104, 106, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of abcVestingCode.
	 * @return the value of abcVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcVestingCode
     */
    public String getAbcVestingCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(106, 107)).trim();
    }
    	
    /**
     * Set the value of abcVestingCode.
	 * @param value the new value of abcVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcVestingCode
     */
    public void setAbcVestingCode(String value)
        throws CopyObjectException
    {
        validateString("abcVestingCode", 1, value);
        replaceBytes(106, 107, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of abcVestingDuration.
	 * @return the value of abcVestingDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcVestingDuration
     */
    public Long getAbcVestingDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(107, 109)));
    }
    	
    /**
     * Set the value of abcVestingDuration.
	 * @param value the new value of abcVestingDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcVestingDuration
     */
    public void setAbcVestingDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("abcVestingDuration", 2, 0, value);
        replaceBytes(107, 109, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(109, 135)).trim();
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
        replaceBytes(109, 135, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of templateInd.
	 * @return the value of templateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateInd
     */
    public String getTemplateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(135, 136)).trim();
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
        replaceBytes(135, 136, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of vestingRule.
	 * @return the value of vestingRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setVestingRule
     */
    public String getVestingRule()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(136, 137)).trim();
    }
    	
    /**
     * Set the value of vestingRule.
	 * @param value the new value of vestingRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getVestingRule
     */
    public void setVestingRule(String value)
        throws CopyObjectException
    {
        validateString("vestingRule", 1, value);
        replaceBytes(136, 137, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of durationCalcRule.
	 * @return the value of durationCalcRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDurationCalcRule
     */
    public String getDurationCalcRule()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(137, 138)).trim();
    }
    	
    /**
     * Set the value of durationCalcRule.
	 * @param value the new value of durationCalcRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDurationCalcRule
     */
    public void setDurationCalcRule(String value)
        throws CopyObjectException
    {
        validateString("durationCalcRule", 1, value);
        replaceBytes(137, 138, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("contractType", getContractType(), e);
		validateField("statusCode", getStatusCode(), e);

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
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "SegmentId", detailList);
        addDetail(prefix, "ContractType", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "TemplateId", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "StatusCode", detailList);
        addDetail(prefix, "ReplacementContractType", detailList);
        addDetail(prefix, "CommissionVestingCode", detailList);
        addDetail(prefix, "CommissionVestingDuration", detailList);
        addDetail(prefix, "AbcQualifier", detailList);
        addDetail(prefix, "AbcFactor", detailList);
        addDetail(prefix, "PreviousContractType", detailList);
        addDetail(prefix, "ServiceFeeVestingCode", detailList);
        addDetail(prefix, "ServiceFeeVestingDuration", detailList);
        addDetail(prefix, "ExpAllowanceVestingCode", detailList);
        addDetail(prefix, "ExpAllowanceVestingDuration", detailList);
        addDetail(prefix, "AbcVestingCode", detailList);
        addDetail(prefix, "AbcVestingDuration", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "TemplateInd", detailList);
        addDetail(prefix, "VestingRule", detailList);
        addDetail(prefix, "DurationCalcRule", detailList);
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
        builder.append("AgentId", getAgentId());
        builder.append("SegmentId", getSegmentId());
        builder.append("ContractType", getContractType());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("TemplateId", getTemplateId());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("StatusCode", getStatusCode());
        builder.append("ReplacementContractType", getReplacementContractType());
        builder.append("CommissionVestingCode", getCommissionVestingCode());
        builder.append("CommissionVestingDuration", getCommissionVestingDuration());
        builder.append("AbcQualifier", getAbcQualifier());
        builder.append("AbcFactor", getAbcFactor());
        builder.append("PreviousContractType", getPreviousContractType());
        builder.append("ServiceFeeVestingCode", getServiceFeeVestingCode());
        builder.append("ServiceFeeVestingDuration", getServiceFeeVestingDuration());
        builder.append("ExpAllowanceVestingCode", getExpAllowanceVestingCode());
        builder.append("ExpAllowanceVestingDuration", getExpAllowanceVestingDuration());
        builder.append("AbcVestingCode", getAbcVestingCode());
        builder.append("AbcVestingDuration", getAbcVestingDuration());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("TemplateInd", getTemplateInd());
        builder.append("VestingRule", getVestingRule());
        builder.append("DurationCalcRule", getDurationCalcRule());
        return builder.toString();
	}
}
