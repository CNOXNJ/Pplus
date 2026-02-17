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

import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.IdChangeErrorCode;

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
 *  Copy Object class that represents copybook CIUAOKC1.
 */
public class IdChangeCopyObject
    extends CopyObject 
    implements IdChange 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support IdChangeErrorCode occurs. */
    private List<IdChangeErrorCode> idChangeErrorCode;

    /**
	 * Default IdChangeCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public IdChangeCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[700];
        try {
            setRdwLength(new Long(0));
            replaceBytes(2, 4, convertToHost(Converter.ALPHANUM, 2, 0, ""));
            setCompanyCode("");
            setPolicyNumber("");
            setAgentId("");
            setAgentProfile("");
            setTrxCode("");
            setEffectiveDate(null);
            setDateProcessed(new Long(0));
            setTimeProcessed(new Long(0));
            setGroupProcessIndicator("");
            replaceBytes(56, 66, convertToHost(Converter.ALPHANUM, 10, 0, ""));
            setOperId("");
            setTermId("");
            setOriginatorCode("");
            setOnlineDeletedRevisedInd("");
            setSortClassCode(new Long(0));
            setSortSequence(new Long(0));
            setSortDate(null);
            setFileCode(new Long(0));
            setProcessDate(null);
            setSystemSourceCode("");
            setReversalCode("");
            setReversalDate(null);
            setReversalFileCode(new Long(0));
            setSourceOfTrxCode("");
            setTrxAmount(new Double(0.0));
            setAdminSequenceNo(new Long(0));
            setCoverageSequenceNo("");
            setExplodeIndicator("");
            setProductCode("");
            replaceBytes(138, 143, convertToHost(Converter.ALPHANUM, 5, 0, ""));
            setSystemYear(new Long(0));
            setSystemMonth(new Long(0));
            setSystemDay(new Long(0));
            setHourAndMinute(new Long(0));
            setInternExternInd("");
            setBatchCode("");
            setSequenceNo(new Long(0));
            setClientIdNumber("");
            setAdmnPostNumber("");
            setOrigEffectiveDate(null);
            setRecordType("");
            setActionInd("");
            setHistoryProcessDate(null);
            setPplusFutureUse("");
            idChangeErrorCode = new FixedSizeArrayList<IdChangeErrorCode>(10);
            IdChangeErrorCodeCopyObject idChangeErrorCodeCopyObject = new IdChangeErrorCodeCopyObject();
            for (int i=0; i<10; i++) {
                int start = 243 + (i * 4);
                int end = start + 4;
                replaceBytes(start, end, idChangeErrorCodeCopyObject.toBytes());
            }
            setFundNumber("");
            replaceBytes(286, 324, convertToHost(Converter.ALPHANUM, 38, 0, ""));
            setTradePartnerIdNum("");
            setClearinghouseName("");
            setTradePartnerCtlNum("");
            setClearinghouseCtlNum("");
            setDistribCustAcctNum("");
            setDistribTrxIdNum("");
            setApplicationCtlNum("");
            setFillerFutureUse("");
            setOldAgencyNumber("");
            setNewAgencyNumber("");
            setOldAgentId("");
            setOldAgentProfile("");
            setNewAgentId("");
            setNewAgentProfile("");
            setOldTaxIdNumber19("");
            setOldTaxIdSuffix("");
            setNewTaxIdNumber19("");
            setNewTaxIdSuffix("");
            setOldTerminationDate(null);
            setNewTerminationDate(null);
            replaceBytes(656, 700, convertToHost(Converter.ALPHANUM, 44, 0, ""));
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
            //bypass occurs group idChangeErrorCode
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a IdChangeCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public IdChangeCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 700)
            throw new CopyObjectException("Invalid length for IdChange copybook, length must be less than 700 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        idChangeErrorCode = new FixedSizeArrayList<IdChangeErrorCode>(10);
        for (int i=0; i<10; i++) {
            int start = 243 + (i * 4);
            int end = start + 4;
            IdChangeErrorCodeCopyObject idChangeErrorCodeCopyObject = new IdChangeErrorCodeCopyObject(userContext, getBytes(start, end));
            if (idChangeErrorCodeCopyObject.isIdChangeErrorCodePopulated())
                idChangeErrorCode.add(idChangeErrorCodeCopyObject);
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
		return "CIUAOKC1";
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
        for (int i=0; i<idChangeErrorCode.size(); i++) {
            int start = 243 + (i * 4);
            int end = start + 4;
            replaceBytes(start, end, ((IdChangeErrorCodeCopyObject)idChangeErrorCode.get(i)).toBytes());
        }
        
        IdChangeErrorCodeCopyObject idChangeErrorCodeCopyObject = new IdChangeErrorCodeCopyObject();
        for (int i=idChangeErrorCode.size(); i<10; i++) {
            int start = 243 + (i * 4);
            int end = start + 4;
            replaceBytes(start, end, idChangeErrorCodeCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of rdwLength.
	 * @return the value of rdwLength.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRdwLength
     */
    public Long getRdwLength()
    {
        return new Long(convertFromHost(Converter.SBINARY, 2, 0, getBytes(0, 2)));
    }
    	
    /**
     * Set the value of rdwLength.
	 * @param value the new value of rdwLength.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRdwLength
     */
    public void setRdwLength(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("rdwLength", 2, 0, value);
        replaceBytes(0, 2, convertToHost(Converter.SBINARY, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(4, 7)).trim();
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
        replaceBytes(4, 7, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(7, 22)).trim();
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
        replaceBytes(7, 22, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(22, 32)).trim();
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
        replaceBytes(22, 32, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(26, 32)).trim();
    }
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyNumber", 6, value);
        replaceBytes(26, 32, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(32, 35)).trim();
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
        replaceBytes(32, 35, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of distTableId.
	 * @return the value of distTableId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistTableId
     */
    public String getDistTableId()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(32, 35)).trim();
    }
    	
    /**
     * Set the value of distTableId.
	 * @param value the new value of distTableId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistTableId
     */
    public void setDistTableId(String value)
        throws CopyObjectException
    {
        validateString("distTableId", 3, value);
        replaceBytes(32, 35, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of trxCode.
	 * @return the value of trxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxCode
     */
    public String getTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(35, 39)).trim();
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
        replaceBytes(35, 39, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(39, 47);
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
        setDate("effectiveDate", 39, 47, value);
    }
    
    /**
     * Get the value of dateProcessed.
	 * @return the value of dateProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDateProcessed
     */
    public Long getDateProcessed()
    {
        return new Long(convertFromHost(Converter.PACKED, 4, 0, getBytes(47, 51)));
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
            validateLong("dateProcessed", 4, 0, value);
        replaceBytes(47, 51, convertToHost(Converter.PACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of timeProcessed.
	 * @return the value of timeProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeProcessed
     */
    public Long getTimeProcessed()
    {
        return new Long(convertFromHost(Converter.PACKED, 4, 0, getBytes(51, 55)));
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
            validateLong("timeProcessed", 4, 0, value);
        replaceBytes(51, 55, convertToHost(Converter.PACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of groupProcessIndicator.
	 * @return the value of groupProcessIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupProcessIndicator
     */
    public String getGroupProcessIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(55, 56)).trim();
    }
    	
    /**
     * Set the value of groupProcessIndicator.
	 * @param value the new value of groupProcessIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGroupProcessIndicator
     */
    public void setGroupProcessIndicator(String value)
        throws CopyObjectException
    {
        validateString("groupProcessIndicator", 1, value);
        replaceBytes(55, 56, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of operId.
	 * @return the value of operId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOperId
     */
    public String getOperId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(66, 70)).trim();
    }
    	
    /**
     * Set the value of operId.
	 * @param value the new value of operId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOperId
     */
    public void setOperId(String value)
        throws CopyObjectException
    {
        validateString("operId", 4, value);
        replaceBytes(66, 70, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of termId.
	 * @return the value of termId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermId
     */
    public String getTermId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(70, 74)).trim();
    }
    	
    /**
     * Set the value of termId.
	 * @param value the new value of termId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermId
     */
    public void setTermId(String value)
        throws CopyObjectException
    {
        validateString("termId", 4, value);
        replaceBytes(70, 74, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of originatorCode.
	 * @return the value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginatorCode
     */
    public String getOriginatorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(74, 82)).trim();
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
        replaceBytes(74, 82, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of onlineDeletedRevisedInd.
	 * @return the value of onlineDeletedRevisedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOnlineDeletedRevisedInd
     */
    public String getOnlineDeletedRevisedInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(82, 83)).trim();
    }
    	
    /**
     * Set the value of onlineDeletedRevisedInd.
	 * @param value the new value of onlineDeletedRevisedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOnlineDeletedRevisedInd
     */
    public void setOnlineDeletedRevisedInd(String value)
        throws CopyObjectException
    {
        validateString("onlineDeletedRevisedInd", 1, value);
        replaceBytes(82, 83, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of sortClassCode.
	 * @return the value of sortClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSortClassCode
     */
    public Long getSortClassCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 1, 0, getBytes(83, 84)));
    }
    	
    /**
     * Set the value of sortClassCode.
	 * @param value the new value of sortClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSortClassCode
     */
    public void setSortClassCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("sortClassCode", 1, 0, value);
        replaceBytes(83, 84, convertToHost(Converter.NUMERIC, 1, 0, value.toString()));
    }
    
    /**
     * Get the value of sortSequence.
	 * @return the value of sortSequence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSortSequence
     */
    public Long getSortSequence()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(84, 87)));
    }
    	
    /**
     * Set the value of sortSequence.
	 * @param value the new value of sortSequence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSortSequence
     */
    public void setSortSequence(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("sortSequence", 3, 0, value);
        replaceBytes(84, 87, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of sortDate.
	 * @return the value of sortDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSortDate
     */
    public Date getSortDate()
    {
        return getDate(87, 95);
    }
    	
    /**
     * Set the value of sortDate.
	 * @param value the new value of sortDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSortDate
     */
    public void setSortDate(Date value)
        throws CopyObjectException
    {
        setDate("sortDate", 87, 95, value);
    }
    
    /**
     * Get the value of fileCode.
	 * @return the value of fileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFileCode
     */
    public Long getFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(95, 98)));
    }
    	
    /**
     * Set the value of fileCode.
	 * @param value the new value of fileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFileCode
     */
    public void setFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("fileCode", 3, 0, value);
        replaceBytes(95, 98, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(98, 106);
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
        setDate("processDate", 98, 106, value);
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
     * Get the value of reversalCode.
	 * @return the value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalCode
     */
    public String getReversalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(108, 109)).trim();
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
        replaceBytes(108, 109, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reversalDate.
	 * @return the value of reversalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalDate
     */
    public Date getReversalDate()
    {
        return getDate(109, 117);
    }
    	
    /**
     * Set the value of reversalDate.
	 * @param value the new value of reversalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversalDate
     */
    public void setReversalDate(Date value)
        throws CopyObjectException
    {
        setDate("reversalDate", 109, 117, value);
    }
    
    /**
     * Get the value of reversalFileCode.
	 * @return the value of reversalFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalFileCode
     */
    public Long getReversalFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(117, 120)));
    }
    	
    /**
     * Set the value of reversalFileCode.
	 * @param value the new value of reversalFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversalFileCode
     */
    public void setReversalFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("reversalFileCode", 3, 0, value);
        replaceBytes(117, 120, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of sourceOfTrxCode.
	 * @return the value of sourceOfTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSourceOfTrxCode
     */
    public String getSourceOfTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(120, 121)).trim();
    }
    	
    /**
     * Set the value of sourceOfTrxCode.
	 * @param value the new value of sourceOfTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSourceOfTrxCode
     */
    public void setSourceOfTrxCode(String value)
        throws CopyObjectException
    {
        validateString("sourceOfTrxCode", 1, value);
        replaceBytes(120, 121, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of trxAmount.
	 * @return the value of trxAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxAmount
     */
    public Double getTrxAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(121, 127)));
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
        replaceBytes(121, 127, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of adminSequenceNo.
	 * @return the value of adminSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdminSequenceNo
     */
    public Long getAdminSequenceNo()
    {
        return new Long(convertFromHost(Converter.SPACKED, 6, 0, getBytes(127, 133)));
    }
    	
    /**
     * Set the value of adminSequenceNo.
	 * @param value the new value of adminSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdminSequenceNo
     */
    public void setAdminSequenceNo(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("adminSequenceNo", 6, 0, value);
        replaceBytes(127, 133, convertToHost(Converter.SPACKED, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of coverageSequenceNo.
	 * @return the value of coverageSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageSequenceNo
     */
    public String getCoverageSequenceNo()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(133, 135)).trim();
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
        replaceBytes(133, 135, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of explodeIndicator.
	 * @return the value of explodeIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExplodeIndicator
     */
    public String getExplodeIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(135, 136)).trim();
    }
    	
    /**
     * Set the value of explodeIndicator.
	 * @param value the new value of explodeIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExplodeIndicator
     */
    public void setExplodeIndicator(String value)
        throws CopyObjectException
    {
        validateString("explodeIndicator", 1, value);
        replaceBytes(135, 136, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of productCode.
	 * @return the value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductCode
     */
    public String getProductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(136, 138)).trim();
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
        replaceBytes(136, 138, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of systemYear.
	 * @return the value of systemYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemYear
     */
    public Long getSystemYear()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(143, 145)));
    }
    	
    /**
     * Set the value of systemYear.
	 * @param value the new value of systemYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSystemYear
     */
    public void setSystemYear(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("systemYear", 2, 0, value);
        replaceBytes(143, 145, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of systemMonth.
	 * @return the value of systemMonth.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemMonth
     */
    public Long getSystemMonth()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(145, 147)));
    }
    	
    /**
     * Set the value of systemMonth.
	 * @param value the new value of systemMonth.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSystemMonth
     */
    public void setSystemMonth(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("systemMonth", 2, 0, value);
        replaceBytes(145, 147, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of systemDay.
	 * @return the value of systemDay.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemDay
     */
    public Long getSystemDay()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(147, 149)));
    }
    	
    /**
     * Set the value of systemDay.
	 * @param value the new value of systemDay.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSystemDay
     */
    public void setSystemDay(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("systemDay", 2, 0, value);
        replaceBytes(147, 149, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of hourAndMinute.
	 * @return the value of hourAndMinute.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHourAndMinute
     */
    public Long getHourAndMinute()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(149, 153)));
    }
    	
    /**
     * Set the value of hourAndMinute.
	 * @param value the new value of hourAndMinute.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHourAndMinute
     */
    public void setHourAndMinute(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("hourAndMinute", 4, 0, value);
        replaceBytes(149, 153, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of internExternInd.
	 * @return the value of internExternInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInternExternInd
     */
    public String getInternExternInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(153, 154)).trim();
    }
    	
    /**
     * Set the value of internExternInd.
	 * @param value the new value of internExternInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInternExternInd
     */
    public void setInternExternInd(String value)
        throws CopyObjectException
    {
        validateString("internExternInd", 1, value);
        replaceBytes(153, 154, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of batchCode.
	 * @return the value of batchCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBatchCode
     */
    public String getBatchCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(154, 156)).trim();
    }
    	
    /**
     * Set the value of batchCode.
	 * @param value the new value of batchCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBatchCode
     */
    public void setBatchCode(String value)
        throws CopyObjectException
    {
        validateString("batchCode", 2, value);
        replaceBytes(154, 156, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of sequenceNo.
	 * @return the value of sequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSequenceNo
     */
    public Long getSequenceNo()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(156, 161)));
    }
    	
    /**
     * Set the value of sequenceNo.
	 * @param value the new value of sequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSequenceNo
     */
    public void setSequenceNo(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("sequenceNo", 5, 0, value);
        replaceBytes(156, 161, convertToHost(Converter.NUMERIC, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of clientIdNumber.
	 * @return the value of clientIdNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClientIdNumber
     */
    public String getClientIdNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(161, 176)).trim();
    }
    	
    /**
     * Set the value of clientIdNumber.
	 * @param value the new value of clientIdNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClientIdNumber
     */
    public void setClientIdNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("clientIdNumber", 15, value);
        replaceBytes(161, 176, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of admnPostNumber.
	 * @return the value of admnPostNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdmnPostNumber
     */
    public String getAdmnPostNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(176, 188)).trim();
    }
    	
    /**
     * Set the value of admnPostNumber.
	 * @param value the new value of admnPostNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdmnPostNumber
     */
    public void setAdmnPostNumber(String value)
        throws CopyObjectException
    {
        validateString("admnPostNumber", 12, value);
        replaceBytes(176, 188, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of origEffectiveDate.
	 * @return the value of origEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigEffectiveDate
     */
    public Date getOrigEffectiveDate()
    {
        return getDate(188, 196);
    }
    	
    /**
     * Set the value of origEffectiveDate.
	 * @param value the new value of origEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrigEffectiveDate
     */
    public void setOrigEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("origEffectiveDate", 188, 196, value);
    }
    
    /**
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public String getRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(196, 197)).trim();
    }
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordType
     */
    public void setRecordType(String value)
        throws CopyObjectException
    {
        validateString("recordType", 1, value);
        replaceBytes(196, 197, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of actionInd.
	 * @return the value of actionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setActionInd
     */
    public String getActionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(197, 198)).trim();
    }
    	
    /**
     * Set the value of actionInd.
	 * @param value the new value of actionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getActionInd
     */
    public void setActionInd(String value)
        throws CopyObjectException
    {
        validateString("actionInd", 1, value);
        replaceBytes(197, 198, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of historyProcessDate.
	 * @return the value of historyProcessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryProcessDate
     */
    public Date getHistoryProcessDate()
    {
        return getDate(198, 206);
    }
    	
    /**
     * Set the value of historyProcessDate.
	 * @param value the new value of historyProcessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryProcessDate
     */
    public void setHistoryProcessDate(Date value)
        throws CopyObjectException
    {
        setDate("historyProcessDate", 198, 206, value);
    }
    
    /**
     * Get the value of pplusFutureUse.
	 * @return the value of pplusFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusFutureUse
     */
    public String getPplusFutureUse()
    {
        return convertFromHost(Converter.ALPHANUM, 37, 0, getBytes(206, 243)).trim();
    }
    	
    /**
     * Set the value of pplusFutureUse.
	 * @param value the new value of pplusFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPplusFutureUse
     */
    public void setPplusFutureUse(String value)
        throws CopyObjectException
    {
        validateString("pplusFutureUse", 37, value);
        replaceBytes(206, 243, convertToHost(Converter.ALPHANUM, 37, 0, value));
    }
    
    /**
     * Get List supporting idChangeErrorCode occurs.
	 * @return the list supporting idChangeErrorCode occurs.
	 */
    public List<IdChangeErrorCode> getIdChangeErrorCode() {
        return idChangeErrorCode;
    }
    
    /**
     * Create an new instance of IdChangeErrorCodeCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public IdChangeErrorCode createIdChangeErrorCode() 
        throws CopyObjectException
    {
        IdChangeErrorCodeCopyObject obj = new IdChangeErrorCodeCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of IdChangeErrorCodeCopyObject from List supporting idChangeErrorCode occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeIdChangeErrorCode(IdChangeErrorCode value) {
        return idChangeErrorCode.remove(value);
    }
    
    /**
     * Get the value of fundNumber.
	 * @return the value of fundNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFundNumber
     */
    public String getFundNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(283, 286)).trim();
    }
    	
    /**
     * Set the value of fundNumber.
	 * @param value the new value of fundNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFundNumber
     */
    public void setFundNumber(String value)
        throws CopyObjectException
    {
        validateString("fundNumber", 3, value);
        replaceBytes(283, 286, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of tradePartnerIdNum.
	 * @return the value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartnerIdNum
     */
    public String getTradePartnerIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(324, 344)).trim();
    }
    	
    /**
     * Set the value of tradePartnerIdNum.
	 * @param value the new value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePartnerIdNum
     */
    public void setTradePartnerIdNum(String value)
        throws CopyObjectException
    {
        validateString("tradePartnerIdNum", 20, value);
        replaceBytes(324, 344, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of clearinghouseName.
	 * @return the value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseName
     */
    public String getClearinghouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(344, 374)).trim();
    }
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value)
        throws CopyObjectException
    {
        validateString("clearinghouseName", 30, value);
        replaceBytes(344, 374, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of tradePartnerCtlNum.
	 * @return the value of tradePartnerCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartnerCtlNum
     */
    public String getTradePartnerCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(374, 404)).trim();
    }
    	
    /**
     * Set the value of tradePartnerCtlNum.
	 * @param value the new value of tradePartnerCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePartnerCtlNum
     */
    public void setTradePartnerCtlNum(String value)
        throws CopyObjectException
    {
        validateString("tradePartnerCtlNum", 30, value);
        replaceBytes(374, 404, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of clearinghouseCtlNum.
	 * @return the value of clearinghouseCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseCtlNum
     */
    public String getClearinghouseCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(404, 434)).trim();
    }
    	
    /**
     * Set the value of clearinghouseCtlNum.
	 * @param value the new value of clearinghouseCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearinghouseCtlNum
     */
    public void setClearinghouseCtlNum(String value)
        throws CopyObjectException
    {
        validateString("clearinghouseCtlNum", 30, value);
        replaceBytes(404, 434, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distribCustAcctNum.
	 * @return the value of distribCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistribCustAcctNum
     */
    public String getDistribCustAcctNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(434, 464)).trim();
    }
    	
    /**
     * Set the value of distribCustAcctNum.
	 * @param value the new value of distribCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistribCustAcctNum
     */
    public void setDistribCustAcctNum(String value)
        throws CopyObjectException
    {
        validateString("distribCustAcctNum", 30, value);
        replaceBytes(434, 464, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distribTrxIdNum.
	 * @return the value of distribTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistribTrxIdNum
     */
    public String getDistribTrxIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(464, 494)).trim();
    }
    	
    /**
     * Set the value of distribTrxIdNum.
	 * @param value the new value of distribTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistribTrxIdNum
     */
    public void setDistribTrxIdNum(String value)
        throws CopyObjectException
    {
        validateString("distribTrxIdNum", 30, value);
        replaceBytes(464, 494, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of applicationCtlNum.
	 * @return the value of applicationCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplicationCtlNum
     */
    public String getApplicationCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(494, 514)).trim();
    }
    	
    /**
     * Set the value of applicationCtlNum.
	 * @param value the new value of applicationCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getApplicationCtlNum
     */
    public void setApplicationCtlNum(String value)
        throws CopyObjectException
    {
        validateString("applicationCtlNum", 20, value);
        replaceBytes(494, 514, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of fillerFutureUse.
	 * @return the value of fillerFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFillerFutureUse
     */
    public String getFillerFutureUse()
    {
        return convertFromHost(Converter.ALPHANUM, 68, 0, getBytes(514, 582)).trim();
    }
    	
    /**
     * Set the value of fillerFutureUse.
	 * @param value the new value of fillerFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFillerFutureUse
     */
    public void setFillerFutureUse(String value)
        throws CopyObjectException
    {
        validateString("fillerFutureUse", 68, value);
        replaceBytes(514, 582, convertToHost(Converter.ALPHANUM, 68, 0, value));
    }
    
    /**
     * Get the value of oldAgencyNumber.
	 * @return the value of oldAgencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgencyNumber
     */
    public String getOldAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(582, 588)).trim();
    }
    	
    /**
     * Set the value of oldAgencyNumber.
	 * @param value the new value of oldAgencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgencyNumber
     */
    public void setOldAgencyNumber(String value)
        throws CopyObjectException
    {
        validateString("oldAgencyNumber", 6, value);
        replaceBytes(582, 588, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of newAgencyNumber.
	 * @return the value of newAgencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgencyNumber
     */
    public String getNewAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(588, 594)).trim();
    }
    	
    /**
     * Set the value of newAgencyNumber.
	 * @param value the new value of newAgencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgencyNumber
     */
    public void setNewAgencyNumber(String value)
        throws CopyObjectException
    {
        validateString("newAgencyNumber", 6, value);
        replaceBytes(588, 594, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of oldAgentId.
	 * @return the value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentId
     */
    public String getOldAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(594, 604)).trim();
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
        replaceBytes(594, 604, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldAgentProfile.
	 * @return the value of oldAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentProfile
     */
    public String getOldAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(604, 607)).trim();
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
        replaceBytes(604, 607, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of newAgentId.
	 * @return the value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentId
     */
    public String getNewAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(607, 617)).trim();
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
        replaceBytes(607, 617, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newAgentProfile.
	 * @return the value of newAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentProfile
     */
    public String getNewAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(617, 620)).trim();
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
        replaceBytes(617, 620, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldTaxIdNumber19.
	 * @return the value of oldTaxIdNumber19.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldTaxIdNumber19
     */
    public String getOldTaxIdNumber19()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(620, 629)).trim();
    }
    	
    /**
     * Set the value of oldTaxIdNumber19.
	 * @param value the new value of oldTaxIdNumber19.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldTaxIdNumber19
     */
    public void setOldTaxIdNumber19(String value)
        throws CopyObjectException
    {
        validateString("oldTaxIdNumber19", 9, value);
        replaceBytes(620, 629, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of oldTaxIdSuffix.
	 * @return the value of oldTaxIdSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldTaxIdSuffix
     */
    public String getOldTaxIdSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(629, 630)).trim();
    }
    	
    /**
     * Set the value of oldTaxIdSuffix.
	 * @param value the new value of oldTaxIdSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldTaxIdSuffix
     */
    public void setOldTaxIdSuffix(String value)
        throws CopyObjectException
    {
        validateString("oldTaxIdSuffix", 1, value);
        replaceBytes(629, 630, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of newTaxIdNumber19.
	 * @return the value of newTaxIdNumber19.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewTaxIdNumber19
     */
    public String getNewTaxIdNumber19()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(630, 639)).trim();
    }
    	
    /**
     * Set the value of newTaxIdNumber19.
	 * @param value the new value of newTaxIdNumber19.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewTaxIdNumber19
     */
    public void setNewTaxIdNumber19(String value)
        throws CopyObjectException
    {
        validateString("newTaxIdNumber19", 9, value);
        replaceBytes(630, 639, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of newTaxIdSuffix.
	 * @return the value of newTaxIdSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewTaxIdSuffix
     */
    public String getNewTaxIdSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(639, 640)).trim();
    }
    	
    /**
     * Set the value of newTaxIdSuffix.
	 * @param value the new value of newTaxIdSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewTaxIdSuffix
     */
    public void setNewTaxIdSuffix(String value)
        throws CopyObjectException
    {
        validateString("newTaxIdSuffix", 1, value);
        replaceBytes(639, 640, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of oldTerminationDate.
	 * @return the value of oldTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldTerminationDate
     */
    public Date getOldTerminationDate()
    {
        return getDate(640, 648);
    }
    	
    /**
     * Set the value of oldTerminationDate.
	 * @param value the new value of oldTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldTerminationDate
     */
    public void setOldTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("oldTerminationDate", 640, 648, value);
    }
    
    /**
     * Get the value of newTerminationDate.
	 * @return the value of newTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewTerminationDate
     */
    public Date getNewTerminationDate()
    {
        return getDate(648, 656);
    }
    	
    /**
     * Set the value of newTerminationDate.
	 * @param value the new value of newTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewTerminationDate
     */
    public void setNewTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("newTerminationDate", 648, 656, value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getIdChangeErrorCode(), e);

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
        addDetail(prefix, "RdwLength", detailList);
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "TrxCode", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "DateProcessed", detailList);
        addDetail(prefix, "TimeProcessed", detailList);
        addDetail(prefix, "GroupProcessIndicator", detailList);
        addDetail(prefix, "OperId", detailList);
        addDetail(prefix, "TermId", detailList);
        addDetail(prefix, "OriginatorCode", detailList);
        addDetail(prefix, "OnlineDeletedRevisedInd", detailList);
        addDetail(prefix, "SortClassCode", detailList);
        addDetail(prefix, "SortSequence", detailList);
        addDetail(prefix, "SortDate", detailList);
        addDetail(prefix, "FileCode", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "SystemSourceCode", detailList);
        addDetail(prefix, "ReversalCode", detailList);
        addDetail(prefix, "ReversalDate", detailList);
        addDetail(prefix, "ReversalFileCode", detailList);
        addDetail(prefix, "SourceOfTrxCode", detailList);
        addDetail(prefix, "TrxAmount", detailList);
        addDetail(prefix, "AdminSequenceNo", detailList);
        addDetail(prefix, "CoverageSequenceNo", detailList);
        addDetail(prefix, "ExplodeIndicator", detailList);
        addDetail(prefix, "ProductCode", detailList);
        addDetail(prefix, "SystemYear", detailList);
        addDetail(prefix, "SystemMonth", detailList);
        addDetail(prefix, "SystemDay", detailList);
        addDetail(prefix, "HourAndMinute", detailList);
        addDetail(prefix, "InternExternInd", detailList);
        addDetail(prefix, "BatchCode", detailList);
        addDetail(prefix, "SequenceNo", detailList);
        addDetail(prefix, "ClientIdNumber", detailList);
        addDetail(prefix, "AdmnPostNumber", detailList);
        addDetail(prefix, "OrigEffectiveDate", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "ActionInd", detailList);
        addDetail(prefix, "HistoryProcessDate", detailList);
        addDetail(prefix, "PplusFutureUse", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "IdChangeErrorCode", getIdChangeErrorCode()));
        addDetail(prefix, "FundNumber", detailList);
        addDetail(prefix, "TradePartnerIdNum", detailList);
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "TradePartnerCtlNum", detailList);
        addDetail(prefix, "ClearinghouseCtlNum", detailList);
        addDetail(prefix, "DistribCustAcctNum", detailList);
        addDetail(prefix, "DistribTrxIdNum", detailList);
        addDetail(prefix, "ApplicationCtlNum", detailList);
        addDetail(prefix, "FillerFutureUse", detailList);
        addDetail(prefix, "OldAgencyNumber", detailList);
        addDetail(prefix, "NewAgencyNumber", detailList);
        addDetail(prefix, "OldAgentId", detailList);
        addDetail(prefix, "OldAgentProfile", detailList);
        addDetail(prefix, "NewAgentId", detailList);
        addDetail(prefix, "NewAgentProfile", detailList);
        addDetail(prefix, "OldTaxIdNumber19", detailList);
        addDetail(prefix, "OldTaxIdSuffix", detailList);
        addDetail(prefix, "NewTaxIdNumber19", detailList);
        addDetail(prefix, "NewTaxIdSuffix", detailList);
        addDetail(prefix, "OldTerminationDate", detailList);
        addDetail(prefix, "NewTerminationDate", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("RdwLength", getRdwLength());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("AgentId", getAgentId());
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("DistTableId", getDistTableId());
        builder.append("TrxCode", getTrxCode());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("DateProcessed", getDateProcessed());
        builder.append("TimeProcessed", getTimeProcessed());
        builder.append("GroupProcessIndicator", getGroupProcessIndicator());
        builder.append("OperId", getOperId());
        builder.append("TermId", getTermId());
        builder.append("OriginatorCode", getOriginatorCode());
        builder.append("OnlineDeletedRevisedInd", getOnlineDeletedRevisedInd());
        builder.append("SortClassCode", getSortClassCode());
        builder.append("SortSequence", getSortSequence());
        builder.append("SortDate", getSortDate());
        builder.append("FileCode", getFileCode());
        builder.append("ProcessDate", getProcessDate());
        builder.append("SystemSourceCode", getSystemSourceCode());
        builder.append("ReversalCode", getReversalCode());
        builder.append("ReversalDate", getReversalDate());
        builder.append("ReversalFileCode", getReversalFileCode());
        builder.append("SourceOfTrxCode", getSourceOfTrxCode());
        builder.append("TrxAmount", getTrxAmount());
        builder.append("AdminSequenceNo", getAdminSequenceNo());
        builder.append("CoverageSequenceNo", getCoverageSequenceNo());
        builder.append("ExplodeIndicator", getExplodeIndicator());
        builder.append("ProductCode", getProductCode());
        builder.append("SystemYear", getSystemYear());
        builder.append("SystemMonth", getSystemMonth());
        builder.append("SystemDay", getSystemDay());
        builder.append("HourAndMinute", getHourAndMinute());
        builder.append("InternExternInd", getInternExternInd());
        builder.append("BatchCode", getBatchCode());
        builder.append("SequenceNo", getSequenceNo());
        builder.append("ClientIdNumber", getClientIdNumber());
        builder.append("AdmnPostNumber", getAdmnPostNumber());
        builder.append("OrigEffectiveDate", getOrigEffectiveDate());
        builder.append("RecordType", getRecordType());
        builder.append("ActionInd", getActionInd());
        builder.append("HistoryProcessDate", getHistoryProcessDate());
        builder.append("PplusFutureUse", getPplusFutureUse());
        builder.append("IdChangeErrorCode", getIdChangeErrorCode());
        builder.append("FundNumber", getFundNumber());
        builder.append("TradePartnerIdNum", getTradePartnerIdNum());
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("TradePartnerCtlNum", getTradePartnerCtlNum());
        builder.append("ClearinghouseCtlNum", getClearinghouseCtlNum());
        builder.append("DistribCustAcctNum", getDistribCustAcctNum());
        builder.append("DistribTrxIdNum", getDistribTrxIdNum());
        builder.append("ApplicationCtlNum", getApplicationCtlNum());
        builder.append("FillerFutureUse", getFillerFutureUse());
        builder.append("OldAgencyNumber", getOldAgencyNumber());
        builder.append("NewAgencyNumber", getNewAgencyNumber());
        builder.append("OldAgentId", getOldAgentId());
        builder.append("OldAgentProfile", getOldAgentProfile());
        builder.append("NewAgentId", getNewAgentId());
        builder.append("NewAgentProfile", getNewAgentProfile());
        builder.append("OldTaxIdNumber19", getOldTaxIdNumber19());
        builder.append("OldTaxIdSuffix", getOldTaxIdSuffix());
        builder.append("NewTaxIdNumber19", getNewTaxIdNumber19());
        builder.append("NewTaxIdSuffix", getNewTaxIdSuffix());
        builder.append("OldTerminationDate", getOldTerminationDate());
        builder.append("NewTerminationDate", getNewTerminationDate());
        return builder.toString();
	}
}
