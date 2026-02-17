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

import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransactionErrorCode;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransactionFlatExtraInfo;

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
 *  Copy Object class that represents copybook CIUAOXP1.
 */
public class PaymentTransactionCopyObject
    extends CopyObject 
    implements PaymentTransaction 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PaymentTransactionErrorCode occurs. */
    private List<PaymentTransactionErrorCode> paymentTransactionErrorCode;
  
    /** List to support PaymentTransactionFlatExtraInfo occurs. */
    private List<PaymentTransactionFlatExtraInfo> paymentTransactionFlatExtraInfo;

    /**
	 * Default PaymentTransactionCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PaymentTransactionCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1306];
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
            setOrigProcessDate(null);
            setPplusFutureUse("");
            paymentTransactionErrorCode = new FixedSizeArrayList<PaymentTransactionErrorCode>(10);
            PaymentTransactionErrorCodeCopyObject paymentTransactionErrorCodeCopyObject = new PaymentTransactionErrorCodeCopyObject();
            for (int i=0; i<10; i++) {
                int start = 243 + (i * 4);
                int end = start + 4;
                replaceBytes(start, end, paymentTransactionErrorCodeCopyObject.toBytes());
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
            setInsuredLastName("");
            setPolicyStatus("");
            setCoverageQualifier("");
            setCvgType("");
            setCvgEffDte(null);
            setCvgAppSignDte(null);
            setCvgPlanCode("");
            setCvgPiece("");
            replaceBytes(683, 758, convertToHost(Converter.ALPHANUM, 75, 0, ""));
            setPremiumCategory("");
            setCommissionIndicator("");
            setMultiplePymtInd(new Long(0));
            set_1035Indicator("");
            setInitialPaymentIndicator("");
            setPercentOverride(new Double(0.0));
            setDurationOverride(new Long(0));
            setDurationAdjustment(new Long(0));
            setSurrenderedAmount(new Double(0.0));
            setSurrdByFileCode(new Long(0));
            setUserArea1("");
            setUserArea2("");
            setTrxDescription("");
            setPercentOverrideIndicator("");
            setSpecialClassCode("");
            setPremiumClassCode("");
            setSequenceCapIndicator("");
            setPlanFirstDepositDate(null);
            setPremiumRateFactor(new Double(0.0));
            setContraPremiumInd("");
            setCommRteVarCdeA("");
            setCommRteVarCdeB("");
            setCommRteVarCdeC("");
            setNsfIndicator("");
            setPlanCodeOverride("");
            setPlanOverrideIndicator("");
            replaceBytes(971, 1000, convertToHost(Converter.ALPHANUM, 29, 0, ""));
            setNonStandardIndicator("");
            setSpecialClassCommissionCode("");
            setSpecialClassCommissionInd("");
            setSpecialClassPremium(new Double(0.0));
            setRatingFactorCommissionCode("");
            setRatingFactorCommissionInd("");
            setRatingFactorPremium(new Double(0.0));
            paymentTransactionFlatExtraInfo = new FixedSizeArrayList<PaymentTransactionFlatExtraInfo>(6);
            PaymentTransactionFlatExtraInfoCopyObject paymentTransactionFlatExtraInfoCopyObject = new PaymentTransactionFlatExtraInfoCopyObject();
            for (int i=0; i<6; i++) {
                int start = 1017 + (i * 8);
                int end = start + 8;
                replaceBytes(start, end, paymentTransactionFlatExtraInfoCopyObject.toBytes());
            }
            setBasisAmount(new Double(0.0));
            setPriorPaidToDate(null);
            setPaidToDate(null);
            setTotalPolicyCommissions(new Double(0.0));
            setLastFinActivityDate(null);
            setPremiumDuration("");
            replaceBytes(1104, 1306, convertToHost(Converter.ALPHANUM, 202, 0, ""));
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
            //bypass occurs group paymentTransactionErrorCode
            setPremiumCategory(getDefaultString("premiumCategory", PaymentTransaction.class));
            //bypass occurs group paymentTransactionFlatExtraInfo
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PaymentTransactionCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PaymentTransactionCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1306)
            throw new CopyObjectException("Invalid length for PaymentTransaction copybook, length must be less than 1306 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        paymentTransactionErrorCode = new FixedSizeArrayList<PaymentTransactionErrorCode>(10);
        for (int i=0; i<10; i++) {
            int start = 243 + (i * 4);
            int end = start + 4;
            PaymentTransactionErrorCodeCopyObject paymentTransactionErrorCodeCopyObject = new PaymentTransactionErrorCodeCopyObject(userContext, getBytes(start, end));
            if (paymentTransactionErrorCodeCopyObject.isPaymentTransactionErrorCodePopulated())
                paymentTransactionErrorCode.add(paymentTransactionErrorCodeCopyObject);
            else
                break;
        }
        paymentTransactionFlatExtraInfo = new FixedSizeArrayList<PaymentTransactionFlatExtraInfo>(6);
        for (int i=0; i<6; i++) {
            int start = 1017 + (i * 8);
            int end = start + 8;
            PaymentTransactionFlatExtraInfoCopyObject paymentTransactionFlatExtraInfoCopyObject = new PaymentTransactionFlatExtraInfoCopyObject(userContext, getBytes(start, end));
            if (paymentTransactionFlatExtraInfoCopyObject.isPaymentTransactionFlatExtraInfoPopulated())
                paymentTransactionFlatExtraInfo.add(paymentTransactionFlatExtraInfoCopyObject);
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
		return "CIUAOXP1";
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
        for (int i=0; i<paymentTransactionErrorCode.size(); i++) {
            int start = 243 + (i * 4);
            int end = start + 4;
            replaceBytes(start, end, ((PaymentTransactionErrorCodeCopyObject)paymentTransactionErrorCode.get(i)).toBytes());
        }
        
        PaymentTransactionErrorCodeCopyObject paymentTransactionErrorCodeCopyObject = new PaymentTransactionErrorCodeCopyObject();
        for (int i=paymentTransactionErrorCode.size(); i<10; i++) {
            int start = 243 + (i * 4);
            int end = start + 4;
            replaceBytes(start, end, paymentTransactionErrorCodeCopyObject.toBytes());
        }
        for (int i=0; i<paymentTransactionFlatExtraInfo.size(); i++) {
            int start = 1017 + (i * 8);
            int end = start + 8;
            replaceBytes(start, end, ((PaymentTransactionFlatExtraInfoCopyObject)paymentTransactionFlatExtraInfo.get(i)).toBytes());
        }
        
        PaymentTransactionFlatExtraInfoCopyObject paymentTransactionFlatExtraInfoCopyObject = new PaymentTransactionFlatExtraInfoCopyObject();
        for (int i=paymentTransactionFlatExtraInfo.size(); i<6; i++) {
            int start = 1017 + (i * 8);
            int end = start + 8;
            replaceBytes(start, end, paymentTransactionFlatExtraInfoCopyObject.toBytes());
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
     * Get the value of origProcessDate.
	 * @return the value of origProcessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigProcessDate
     */
    public Date getOrigProcessDate()
    {
        return getDate(206, 214);
    }
    	
    /**
     * Set the value of origProcessDate.
	 * @param value the new value of origProcessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrigProcessDate
     */
    public void setOrigProcessDate(Date value)
        throws CopyObjectException
    {
        setDate("origProcessDate", 206, 214, value);
    }
    
    /**
     * Get the value of pplusFutureUse.
	 * @return the value of pplusFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusFutureUse
     */
    public String getPplusFutureUse()
    {
        return convertFromHost(Converter.ALPHANUM, 29, 0, getBytes(214, 243)).trim();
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
        validateString("pplusFutureUse", 29, value);
        replaceBytes(214, 243, convertToHost(Converter.ALPHANUM, 29, 0, value));
    }
    
    /**
     * Get List supporting paymentTransactionErrorCode occurs.
	 * @return the list supporting paymentTransactionErrorCode occurs.
	 */
    public List<PaymentTransactionErrorCode> getPaymentTransactionErrorCode() {
        return paymentTransactionErrorCode;
    }
    
    /**
     * Create an new instance of PaymentTransactionErrorCodeCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PaymentTransactionErrorCode createPaymentTransactionErrorCode() 
        throws CopyObjectException
    {
        PaymentTransactionErrorCodeCopyObject obj = new PaymentTransactionErrorCodeCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PaymentTransactionErrorCodeCopyObject from List supporting paymentTransactionErrorCode occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePaymentTransactionErrorCode(PaymentTransactionErrorCode value) {
        return paymentTransactionErrorCode.remove(value);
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
     * Get the value of insuredLastName.
	 * @return the value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredLastName
     */
    public String getInsuredLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(582, 617)).trim();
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
        replaceBytes(582, 617, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of policyStatus.
	 * @return the value of policyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyStatus
     */
    public String getPolicyStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(617, 618)).trim();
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
        replaceBytes(617, 618, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of coverageQualifier.
	 * @return the value of coverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageQualifier
     */
    public String getCoverageQualifier()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(618, 658)).trim();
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
        replaceBytes(618, 658, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of cqFormatMethod.
	 * @return the value of cqFormatMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCqFormatMethod
     */
    public String getCqFormatMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(657, 658)).trim();
    }
    	
    /**
     * Set the value of cqFormatMethod.
	 * @param value the new value of cqFormatMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCqFormatMethod
     */
    public void setCqFormatMethod(String value)
        throws CopyObjectException
    {
        validateString("cqFormatMethod", 1, value);
        replaceBytes(657, 658, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of cvgType.
	 * @return the value of cvgType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgType
     */
    public String getCvgType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(658, 660)).trim();
    }
    	
    /**
     * Set the value of cvgType.
	 * @param value the new value of cvgType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgType
     */
    public void setCvgType(String value)
        throws CopyObjectException
    {
        validateString("cvgType", 2, value);
        replaceBytes(658, 660, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of cvgEffDte.
	 * @return the value of cvgEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgEffDte
     */
    public Date getCvgEffDte()
    {
        return getDate(660, 668);
    }
    	
    /**
     * Set the value of cvgEffDte.
	 * @param value the new value of cvgEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgEffDte
     */
    public void setCvgEffDte(Date value)
        throws CopyObjectException
    {
        setDate("cvgEffDte", 660, 668, value);
    }
    
    /**
     * Get the value of cvgAppSignDte.
	 * @return the value of cvgAppSignDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgAppSignDte
     */
    public Date getCvgAppSignDte()
    {
        return getDate(668, 676);
    }
    	
    /**
     * Set the value of cvgAppSignDte.
	 * @param value the new value of cvgAppSignDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgAppSignDte
     */
    public void setCvgAppSignDte(Date value)
        throws CopyObjectException
    {
        setDate("cvgAppSignDte", 668, 676, value);
    }
    
    /**
     * Get the value of cvgPlanCode.
	 * @return the value of cvgPlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgPlanCode
     */
    public String getCvgPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(676, 682)).trim();
    }
    	
    /**
     * Set the value of cvgPlanCode.
	 * @param value the new value of cvgPlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgPlanCode
     */
    public void setCvgPlanCode(String value)
        throws CopyObjectException
    {
        validateString("cvgPlanCode", 6, value);
        replaceBytes(676, 682, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of cvgPiece.
	 * @return the value of cvgPiece.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgPiece
     */
    public String getCvgPiece()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(682, 683)).trim();
    }
    	
    /**
     * Set the value of cvgPiece.
	 * @param value the new value of cvgPiece.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgPiece
     */
    public void setCvgPiece(String value)
        throws CopyObjectException
    {
        validateString("cvgPiece", 1, value);
        replaceBytes(682, 683, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of premiumCategory.
	 * @return the value of premiumCategory.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumCategory
     */
    public String getPremiumCategory()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(758, 759)).trim();
    }
    	
    /**
     * Set the value of premiumCategory.
	 * @param value the new value of premiumCategory.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumCategory
     */
    public void setPremiumCategory(String value)
        throws CopyObjectException
    {
        validateString("premiumCategory", 1, value);
        replaceBytes(758, 759, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionIndicator.
	 * @return the value of commissionIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionIndicator
     */
    public String getCommissionIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(759, 760)).trim();
    }
    	
    /**
     * Set the value of commissionIndicator.
	 * @param value the new value of commissionIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionIndicator
     */
    public void setCommissionIndicator(String value)
        throws CopyObjectException
    {
        validateString("commissionIndicator", 1, value);
        replaceBytes(759, 760, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of multiplePymtInd.
	 * @return the value of multiplePymtInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMultiplePymtInd
     */
    public Long getMultiplePymtInd()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(760, 762)));
    }
    	
    /**
     * Set the value of multiplePymtInd.
	 * @param value the new value of multiplePymtInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMultiplePymtInd
     */
    public void setMultiplePymtInd(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("multiplePymtInd", 2, 0, value);
        replaceBytes(760, 762, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of _1035Indicator.
	 * @return the value of _1035Indicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #set_1035Indicator
     */
    public String get_1035Indicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(762, 763)).trim();
    }
    	
    /**
     * Set the value of _1035Indicator.
	 * @param value the new value of _1035Indicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #get_1035Indicator
     */
    public void set_1035Indicator(String value)
        throws CopyObjectException
    {
        validateString("_1035Indicator", 1, value);
        replaceBytes(762, 763, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of initialPaymentIndicator.
	 * @return the value of initialPaymentIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInitialPaymentIndicator
     */
    public String getInitialPaymentIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(763, 764)).trim();
    }
    	
    /**
     * Set the value of initialPaymentIndicator.
	 * @param value the new value of initialPaymentIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInitialPaymentIndicator
     */
    public void setInitialPaymentIndicator(String value)
        throws CopyObjectException
    {
        validateString("initialPaymentIndicator", 1, value);
        replaceBytes(763, 764, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of percentOverride.
	 * @return the value of percentOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPercentOverride
     */
    public Double getPercentOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(764, 767)));
    }
    	
    /**
     * Set the value of percentOverride.
	 * @param value the new value of percentOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPercentOverride
     */
    public void setPercentOverride(Double value)
        throws CopyObjectException
    {
        validateDouble("percentOverride", 3, 2, value);
        replaceBytes(764, 767, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of pctOverride.
	 * @return the value of pctOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPctOverride
     */
    public Double getPctOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(764, 767)));
    }
    	
    /**
     * Set the value of pctOverride.
	 * @param value the new value of pctOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPctOverride
     */
    public void setPctOverride(Double value)
        throws CopyObjectException
    {
        validateDouble("pctOverride", 3, 4, value);
        replaceBytes(764, 767, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of durationOverride.
	 * @return the value of durationOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDurationOverride
     */
    public Long getDurationOverride()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(767, 769)));
    }
    	
    /**
     * Set the value of durationOverride.
	 * @param value the new value of durationOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDurationOverride
     */
    public void setDurationOverride(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("durationOverride", 2, 0, value);
        replaceBytes(767, 769, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of durationAdjustment.
	 * @return the value of durationAdjustment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDurationAdjustment
     */
    public Long getDurationAdjustment()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(769, 771)));
    }
    	
    /**
     * Set the value of durationAdjustment.
	 * @param value the new value of durationAdjustment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDurationAdjustment
     */
    public void setDurationAdjustment(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("durationAdjustment", 2, 0, value);
        replaceBytes(769, 771, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of surrenderedAmount.
	 * @return the value of surrenderedAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSurrenderedAmount
     */
    public Double getSurrenderedAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(771, 777)));
    }
    	
    /**
     * Set the value of surrenderedAmount.
	 * @param value the new value of surrenderedAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSurrenderedAmount
     */
    public void setSurrenderedAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("surrenderedAmount", 6, 2, value);
        replaceBytes(771, 777, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of surrdByFileCode.
	 * @return the value of surrdByFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSurrdByFileCode
     */
    public Long getSurrdByFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(777, 780)));
    }
    	
    /**
     * Set the value of surrdByFileCode.
	 * @param value the new value of surrdByFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSurrdByFileCode
     */
    public void setSurrdByFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("surrdByFileCode", 3, 0, value);
        replaceBytes(777, 780, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(780, 840)).trim();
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
        replaceBytes(780, 840, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(840, 900)).trim();
    }
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value)
        throws CopyObjectException
    {
        validateString("userArea2", 60, value);
        replaceBytes(840, 900, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of trxDescription.
	 * @return the value of trxDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxDescription
     */
    public String getTrxDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(900, 940)).trim();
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
        replaceBytes(900, 940, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of percentOverrideIndicator.
	 * @return the value of percentOverrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPercentOverrideIndicator
     */
    public String getPercentOverrideIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(940, 941)).trim();
    }
    	
    /**
     * Set the value of percentOverrideIndicator.
	 * @param value the new value of percentOverrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPercentOverrideIndicator
     */
    public void setPercentOverrideIndicator(String value)
        throws CopyObjectException
    {
        validateString("percentOverrideIndicator", 1, value);
        replaceBytes(940, 941, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassCode.
	 * @return the value of specialClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCode
     */
    public String getSpecialClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(941, 943)).trim();
    }
    	
    /**
     * Set the value of specialClassCode.
	 * @param value the new value of specialClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpecialClassCode
     */
    public void setSpecialClassCode(String value)
        throws CopyObjectException
    {
        validateString("specialClassCode", 2, value);
        replaceBytes(941, 943, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of premiumClassCode.
	 * @return the value of premiumClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumClassCode
     */
    public String getPremiumClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(943, 944)).trim();
    }
    	
    /**
     * Set the value of premiumClassCode.
	 * @param value the new value of premiumClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumClassCode
     */
    public void setPremiumClassCode(String value)
        throws CopyObjectException
    {
        validateString("premiumClassCode", 1, value);
        replaceBytes(943, 944, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of sequenceCapIndicator.
	 * @return the value of sequenceCapIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSequenceCapIndicator
     */
    public String getSequenceCapIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(944, 945)).trim();
    }
    	
    /**
     * Set the value of sequenceCapIndicator.
	 * @param value the new value of sequenceCapIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSequenceCapIndicator
     */
    public void setSequenceCapIndicator(String value)
        throws CopyObjectException
    {
        validateString("sequenceCapIndicator", 1, value);
        replaceBytes(944, 945, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of planFirstDepositDate.
	 * @return the value of planFirstDepositDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanFirstDepositDate
     */
    public Date getPlanFirstDepositDate()
    {
        return getDate(945, 953);
    }
    	
    /**
     * Set the value of planFirstDepositDate.
	 * @param value the new value of planFirstDepositDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanFirstDepositDate
     */
    public void setPlanFirstDepositDate(Date value)
        throws CopyObjectException
    {
        setDate("planFirstDepositDate", 945, 953, value);
    }
    
    /**
     * Get the value of premiumRateFactor.
	 * @return the value of premiumRateFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumRateFactor
     */
    public Double getPremiumRateFactor()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 3, getBytes(953, 956)));
    }
    	
    /**
     * Set the value of premiumRateFactor.
	 * @param value the new value of premiumRateFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumRateFactor
     */
    public void setPremiumRateFactor(Double value)
        throws CopyObjectException
    {
        validateDouble("premiumRateFactor", 3, 3, value);
        replaceBytes(953, 956, convertToHost(Converter.SPACKED, 3, 3, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of contraPremiumInd.
	 * @return the value of contraPremiumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContraPremiumInd
     */
    public String getContraPremiumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(956, 957)).trim();
    }
    	
    /**
     * Set the value of contraPremiumInd.
	 * @param value the new value of contraPremiumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContraPremiumInd
     */
    public void setContraPremiumInd(String value)
        throws CopyObjectException
    {
        validateString("contraPremiumInd", 1, value);
        replaceBytes(956, 957, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commRteVarCdeA.
	 * @return the value of commRteVarCdeA.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRteVarCdeA
     */
    public String getCommRteVarCdeA()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(957, 959)).trim();
    }
    	
    /**
     * Set the value of commRteVarCdeA.
	 * @param value the new value of commRteVarCdeA.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommRteVarCdeA
     */
    public void setCommRteVarCdeA(String value)
        throws CopyObjectException
    {
        validateString("commRteVarCdeA", 2, value);
        replaceBytes(957, 959, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRteVarCdeB.
	 * @return the value of commRteVarCdeB.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRteVarCdeB
     */
    public String getCommRteVarCdeB()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(959, 961)).trim();
    }
    	
    /**
     * Set the value of commRteVarCdeB.
	 * @param value the new value of commRteVarCdeB.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommRteVarCdeB
     */
    public void setCommRteVarCdeB(String value)
        throws CopyObjectException
    {
        validateString("commRteVarCdeB", 2, value);
        replaceBytes(959, 961, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRteVarCdeC.
	 * @return the value of commRteVarCdeC.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRteVarCdeC
     */
    public String getCommRteVarCdeC()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(961, 963)).trim();
    }
    	
    /**
     * Set the value of commRteVarCdeC.
	 * @param value the new value of commRteVarCdeC.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommRteVarCdeC
     */
    public void setCommRteVarCdeC(String value)
        throws CopyObjectException
    {
        validateString("commRteVarCdeC", 2, value);
        replaceBytes(961, 963, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of nsfIndicator.
	 * @return the value of nsfIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNsfIndicator
     */
    public String getNsfIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(963, 964)).trim();
    }
    	
    /**
     * Set the value of nsfIndicator.
	 * @param value the new value of nsfIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNsfIndicator
     */
    public void setNsfIndicator(String value)
        throws CopyObjectException
    {
        validateString("nsfIndicator", 1, value);
        replaceBytes(963, 964, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of planCodeOverride.
	 * @return the value of planCodeOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanCodeOverride
     */
    public String getPlanCodeOverride()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(964, 970)).trim();
    }
    	
    /**
     * Set the value of planCodeOverride.
	 * @param value the new value of planCodeOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanCodeOverride
     */
    public void setPlanCodeOverride(String value)
        throws CopyObjectException
    {
        validateString("planCodeOverride", 6, value);
        replaceBytes(964, 970, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of planOverrideIndicator.
	 * @return the value of planOverrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanOverrideIndicator
     */
    public String getPlanOverrideIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(970, 971)).trim();
    }
    	
    /**
     * Set the value of planOverrideIndicator.
	 * @param value the new value of planOverrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanOverrideIndicator
     */
    public void setPlanOverrideIndicator(String value)
        throws CopyObjectException
    {
        validateString("planOverrideIndicator", 1, value);
        replaceBytes(970, 971, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nonStandardIndicator.
	 * @return the value of nonStandardIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonStandardIndicator
     */
    public String getNonStandardIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1000, 1001)).trim();
    }
    	
    /**
     * Set the value of nonStandardIndicator.
	 * @param value the new value of nonStandardIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNonStandardIndicator
     */
    public void setNonStandardIndicator(String value)
        throws CopyObjectException
    {
        validateString("nonStandardIndicator", 1, value);
        replaceBytes(1000, 1001, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassCommissionCode.
	 * @return the value of specialClassCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCommissionCode
     */
    public String getSpecialClassCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1001, 1002)).trim();
    }
    	
    /**
     * Set the value of specialClassCommissionCode.
	 * @param value the new value of specialClassCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpecialClassCommissionCode
     */
    public void setSpecialClassCommissionCode(String value)
        throws CopyObjectException
    {
        validateString("specialClassCommissionCode", 1, value);
        replaceBytes(1001, 1002, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassCommissionInd.
	 * @return the value of specialClassCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCommissionInd
     */
    public String getSpecialClassCommissionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1002, 1003)).trim();
    }
    	
    /**
     * Set the value of specialClassCommissionInd.
	 * @param value the new value of specialClassCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpecialClassCommissionInd
     */
    public void setSpecialClassCommissionInd(String value)
        throws CopyObjectException
    {
        validateString("specialClassCommissionInd", 1, value);
        replaceBytes(1002, 1003, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassPremium.
	 * @return the value of specialClassPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassPremium
     */
    public Double getSpecialClassPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1003, 1009)));
    }
    	
    /**
     * Set the value of specialClassPremium.
	 * @param value the new value of specialClassPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpecialClassPremium
     */
    public void setSpecialClassPremium(Double value)
        throws CopyObjectException
    {
        validateDouble("specialClassPremium", 6, 2, value);
        replaceBytes(1003, 1009, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of ratingFactorCommissionCode.
	 * @return the value of ratingFactorCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorCommissionCode
     */
    public String getRatingFactorCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1009, 1010)).trim();
    }
    	
    /**
     * Set the value of ratingFactorCommissionCode.
	 * @param value the new value of ratingFactorCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRatingFactorCommissionCode
     */
    public void setRatingFactorCommissionCode(String value)
        throws CopyObjectException
    {
        validateString("ratingFactorCommissionCode", 1, value);
        replaceBytes(1009, 1010, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ratingFactorCommissionInd.
	 * @return the value of ratingFactorCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorCommissionInd
     */
    public String getRatingFactorCommissionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1010, 1011)).trim();
    }
    	
    /**
     * Set the value of ratingFactorCommissionInd.
	 * @param value the new value of ratingFactorCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRatingFactorCommissionInd
     */
    public void setRatingFactorCommissionInd(String value)
        throws CopyObjectException
    {
        validateString("ratingFactorCommissionInd", 1, value);
        replaceBytes(1010, 1011, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ratingFactorPremium.
	 * @return the value of ratingFactorPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorPremium
     */
    public Double getRatingFactorPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1011, 1017)));
    }
    	
    /**
     * Set the value of ratingFactorPremium.
	 * @param value the new value of ratingFactorPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRatingFactorPremium
     */
    public void setRatingFactorPremium(Double value)
        throws CopyObjectException
    {
        validateDouble("ratingFactorPremium", 6, 2, value);
        replaceBytes(1011, 1017, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get List supporting paymentTransactionFlatExtraInfo occurs.
	 * @return the list supporting paymentTransactionFlatExtraInfo occurs.
	 */
    public List<PaymentTransactionFlatExtraInfo> getPaymentTransactionFlatExtraInfo() {
        return paymentTransactionFlatExtraInfo;
    }
    
    /**
     * Create an new instance of PaymentTransactionFlatExtraInfoCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PaymentTransactionFlatExtraInfo createPaymentTransactionFlatExtraInfo() 
        throws CopyObjectException
    {
        PaymentTransactionFlatExtraInfoCopyObject obj = new PaymentTransactionFlatExtraInfoCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PaymentTransactionFlatExtraInfoCopyObject from List supporting paymentTransactionFlatExtraInfo occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePaymentTransactionFlatExtraInfo(PaymentTransactionFlatExtraInfo value) {
        return paymentTransactionFlatExtraInfo.remove(value);
    }
    
    /**
     * Get the value of basisAmount.
	 * @return the value of basisAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBasisAmount
     */
    public Double getBasisAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1065, 1071)));
    }
    	
    /**
     * Set the value of basisAmount.
	 * @param value the new value of basisAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBasisAmount
     */
    public void setBasisAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("basisAmount", 6, 2, value);
        replaceBytes(1065, 1071, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of priorPaidToDate.
	 * @return the value of priorPaidToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPriorPaidToDate
     */
    public Date getPriorPaidToDate()
    {
        return getDate(1071, 1079);
    }
    	
    /**
     * Set the value of priorPaidToDate.
	 * @param value the new value of priorPaidToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPriorPaidToDate
     */
    public void setPriorPaidToDate(Date value)
        throws CopyObjectException
    {
        setDate("priorPaidToDate", 1071, 1079, value);
    }
    
    /**
     * Get the value of paidToDate.
	 * @return the value of paidToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidToDate
     */
    public Date getPaidToDate()
    {
        return getDate(1079, 1087);
    }
    	
    /**
     * Set the value of paidToDate.
	 * @param value the new value of paidToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidToDate
     */
    public void setPaidToDate(Date value)
        throws CopyObjectException
    {
        setDate("paidToDate", 1079, 1087, value);
    }
    
    /**
     * Get the value of totalPolicyCommissions.
	 * @return the value of totalPolicyCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalPolicyCommissions
     */
    public Double getTotalPolicyCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(1087, 1093)));
    }
    	
    /**
     * Set the value of totalPolicyCommissions.
	 * @param value the new value of totalPolicyCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalPolicyCommissions
     */
    public void setTotalPolicyCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("totalPolicyCommissions", 6, 2, value);
        replaceBytes(1087, 1093, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of lastFinActivityDate.
	 * @return the value of lastFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastFinActivityDate
     */
    public Date getLastFinActivityDate()
    {
        return getDate(1093, 1101);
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
        setDate("lastFinActivityDate", 1093, 1101, value);
    }
    
    /**
     * Get the value of premiumDuration.
	 * @return the value of premiumDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumDuration
     */
    public String getPremiumDuration()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(1101, 1104)).trim();
    }
    	
    /**
     * Set the value of premiumDuration.
	 * @param value the new value of premiumDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumDuration
     */
    public void setPremiumDuration(String value)
        throws CopyObjectException
    {
        validateString("premiumDuration", 3, value);
        replaceBytes(1101, 1104, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getPaymentTransactionErrorCode(), e);
		validateField("premiumCategory", getPremiumCategory(), e);
        validate(getPaymentTransactionFlatExtraInfo(), e);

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
        addDetail(prefix, "OrigProcessDate", detailList);
        addDetail(prefix, "PplusFutureUse", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PaymentTransactionErrorCode", getPaymentTransactionErrorCode()));
        addDetail(prefix, "FundNumber", detailList);
        addDetail(prefix, "TradePartnerIdNum", detailList);
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "TradePartnerCtlNum", detailList);
        addDetail(prefix, "ClearinghouseCtlNum", detailList);
        addDetail(prefix, "DistribCustAcctNum", detailList);
        addDetail(prefix, "DistribTrxIdNum", detailList);
        addDetail(prefix, "ApplicationCtlNum", detailList);
        addDetail(prefix, "FillerFutureUse", detailList);
        addDetail(prefix, "InsuredLastName", detailList);
        addDetail(prefix, "PolicyStatus", detailList);
        addDetail(prefix, "CoverageQualifier", detailList);
        addDetail(prefix, "CvgType", detailList);
        addDetail(prefix, "CvgEffDte", detailList);
        addDetail(prefix, "CvgAppSignDte", detailList);
        addDetail(prefix, "CvgPlanCode", detailList);
        addDetail(prefix, "CvgPiece", detailList);
        addDetail(prefix, "PremiumCategory", detailList);
        addDetail(prefix, "CommissionIndicator", detailList);
        addDetail(prefix, "MultiplePymtInd", detailList);
        addDetail(prefix, "_1035Indicator", detailList);
        addDetail(prefix, "InitialPaymentIndicator", detailList);
        addDetail(prefix, "PercentOverride", detailList);
        addDetail(prefix, "DurationOverride", detailList);
        addDetail(prefix, "DurationAdjustment", detailList);
        addDetail(prefix, "SurrenderedAmount", detailList);
        addDetail(prefix, "SurrdByFileCode", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "TrxDescription", detailList);
        addDetail(prefix, "PercentOverrideIndicator", detailList);
        addDetail(prefix, "SpecialClassCode", detailList);
        addDetail(prefix, "PremiumClassCode", detailList);
        addDetail(prefix, "SequenceCapIndicator", detailList);
        addDetail(prefix, "PlanFirstDepositDate", detailList);
        addDetail(prefix, "PremiumRateFactor", detailList);
        addDetail(prefix, "ContraPremiumInd", detailList);
        addDetail(prefix, "CommRteVarCdeA", detailList);
        addDetail(prefix, "CommRteVarCdeB", detailList);
        addDetail(prefix, "CommRteVarCdeC", detailList);
        addDetail(prefix, "NsfIndicator", detailList);
        addDetail(prefix, "PlanCodeOverride", detailList);
        addDetail(prefix, "PlanOverrideIndicator", detailList);
        addDetail(prefix, "NonStandardIndicator", detailList);
        addDetail(prefix, "SpecialClassCommissionCode", detailList);
        addDetail(prefix, "SpecialClassCommissionInd", detailList);
        addDetail(prefix, "SpecialClassPremium", detailList);
        addDetail(prefix, "RatingFactorCommissionCode", detailList);
        addDetail(prefix, "RatingFactorCommissionInd", detailList);
        addDetail(prefix, "RatingFactorPremium", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PaymentTransactionFlatExtraInfo", getPaymentTransactionFlatExtraInfo()));
        addDetail(prefix, "BasisAmount", detailList);
        addDetail(prefix, "PriorPaidToDate", detailList);
        addDetail(prefix, "PaidToDate", detailList);
        addDetail(prefix, "TotalPolicyCommissions", detailList);
        addDetail(prefix, "LastFinActivityDate", detailList);
        addDetail(prefix, "PremiumDuration", detailList);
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
        builder.append("AgentProfile", getAgentProfile());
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
        builder.append("OrigProcessDate", getOrigProcessDate());
        builder.append("PplusFutureUse", getPplusFutureUse());
        builder.append("PaymentTransactionErrorCode", getPaymentTransactionErrorCode());
        builder.append("FundNumber", getFundNumber());
        builder.append("TradePartnerIdNum", getTradePartnerIdNum());
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("TradePartnerCtlNum", getTradePartnerCtlNum());
        builder.append("ClearinghouseCtlNum", getClearinghouseCtlNum());
        builder.append("DistribCustAcctNum", getDistribCustAcctNum());
        builder.append("DistribTrxIdNum", getDistribTrxIdNum());
        builder.append("ApplicationCtlNum", getApplicationCtlNum());
        builder.append("FillerFutureUse", getFillerFutureUse());
        builder.append("InsuredLastName", getInsuredLastName());
        builder.append("PolicyStatus", getPolicyStatus());
        builder.append("CoverageQualifier", getCoverageQualifier());
        builder.append("CqFormatMethod", getCqFormatMethod());
        builder.append("CvgType", getCvgType());
        builder.append("CvgEffDte", getCvgEffDte());
        builder.append("CvgAppSignDte", getCvgAppSignDte());
        builder.append("CvgPlanCode", getCvgPlanCode());
        builder.append("CvgPiece", getCvgPiece());
        builder.append("PremiumCategory", getPremiumCategory());
        builder.append("CommissionIndicator", getCommissionIndicator());
        builder.append("MultiplePymtInd", getMultiplePymtInd());
        builder.append("_1035Indicator", get_1035Indicator());
        builder.append("InitialPaymentIndicator", getInitialPaymentIndicator());
        builder.append("PercentOverride", getPercentOverride());
        builder.append("PctOverride", getPctOverride());
        builder.append("DurationOverride", getDurationOverride());
        builder.append("DurationAdjustment", getDurationAdjustment());
        builder.append("SurrenderedAmount", getSurrenderedAmount());
        builder.append("SurrdByFileCode", getSurrdByFileCode());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("TrxDescription", getTrxDescription());
        builder.append("PercentOverrideIndicator", getPercentOverrideIndicator());
        builder.append("SpecialClassCode", getSpecialClassCode());
        builder.append("PremiumClassCode", getPremiumClassCode());
        builder.append("SequenceCapIndicator", getSequenceCapIndicator());
        builder.append("PlanFirstDepositDate", getPlanFirstDepositDate());
        builder.append("PremiumRateFactor", getPremiumRateFactor());
        builder.append("ContraPremiumInd", getContraPremiumInd());
        builder.append("CommRteVarCdeA", getCommRteVarCdeA());
        builder.append("CommRteVarCdeB", getCommRteVarCdeB());
        builder.append("CommRteVarCdeC", getCommRteVarCdeC());
        builder.append("NsfIndicator", getNsfIndicator());
        builder.append("PlanCodeOverride", getPlanCodeOverride());
        builder.append("PlanOverrideIndicator", getPlanOverrideIndicator());
        builder.append("NonStandardIndicator", getNonStandardIndicator());
        builder.append("SpecialClassCommissionCode", getSpecialClassCommissionCode());
        builder.append("SpecialClassCommissionInd", getSpecialClassCommissionInd());
        builder.append("SpecialClassPremium", getSpecialClassPremium());
        builder.append("RatingFactorCommissionCode", getRatingFactorCommissionCode());
        builder.append("RatingFactorCommissionInd", getRatingFactorCommissionInd());
        builder.append("RatingFactorPremium", getRatingFactorPremium());
        builder.append("PaymentTransactionFlatExtraInfo", getPaymentTransactionFlatExtraInfo());
        builder.append("BasisAmount", getBasisAmount());
        builder.append("PriorPaidToDate", getPriorPaidToDate());
        builder.append("PaidToDate", getPaidToDate());
        builder.append("TotalPolicyCommissions", getTotalPolicyCommissions());
        builder.append("LastFinActivityDate", getLastFinActivityDate());
        builder.append("PremiumDuration", getPremiumDuration());
        return builder.toString();
	}
}
