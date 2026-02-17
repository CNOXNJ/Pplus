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

import com.csc.fsg.life.pplus.producer.bo.ProducerHistoryCBAhfOccursData;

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
 *  Copy Object class that represents copybook CXGDOHA1.
 */
public class ProducerHistoryCBAhfOccursDataCopyObject
    extends CopyObject 
    implements ProducerHistoryCBAhfOccursData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerHistoryCBAhfOccursDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerHistoryCBAhfOccursDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[806];
        try {
            setCompanyCode("");
            setAgentId("");
            setPolicyNumber("");
            setPolicyFileCode(new Long(0));
            setAgentFileCode(new Long(0));
            setTransId("");
            setReversalCode("");
            setReversalDate(null);
            setEffectiveDate(null);
            setProcessDate(null);
            setPaidAgentLevel(new Long(0));
            setCoverageSeqNo("");
            setRegionCode("");
            setProducerGrpCode("");
            setPayIndicator("");
            setUndoRedoInd("");
            setWritingAgentId("");
            setWritingAgentProf("");
            setAgentNumberEarn("");
            setPayDescCode("");
            setAdvancePlanCode("");
            setAgencyNumber("");
            setCoveragePlanCode("");
            setBasisAmount(new Double(0.0));
            setOrigTrxCode("");
            setDuration(new Long(0));
            setRetainedAmtOff(new Double(0.0));
            setCommCalcRule("");
            setCommPercentSpl(new Double(0.0));
            setProfileSelect("");
            setCommissionSource("");
            setCommissionMethod("");
            setPctPaid(new Double(0.0));
            setNumMonthsPaid(new Long(0));
            setPctMonUseCode("");
            setPremiumAmount(new Double(0.0));
            setPaymentSource("");
            setCommRate(new Double(0.0));
            setEntryDefCode("");
            setAmountPaid(new Double(0.0));
            setRevertCode("");
            setPaymentAccount("");
            setPaidAgtRoleCode("");
            setPaidAgentProfile("");
            setPaySubAgent("");
            setOldAgentId("");
            setOldAgentProfile("");
            setPaySubLevel(new Long(0));
            setReferralFeeInd("");
            setHoldCode("");
            setRecoupmentDate(null);
            setSurrCommissions(new Double(0.0));
            setAcctgGenInd("");
            setDeductOccurrence(new Long(0));
            setMiscDescription("");
            setAccountNumber("");
            setCheckDate(null);
            setCheckNumber(new Long(0));
            setDebitCreditCode("");
            setInitialAdvanceAmt(new Double(0.0));
            setOffsetRecoupTotal(new Double(0.0));
            setSchedRecoupDate(null);
            setAdvanceToDate(null);
            setAdvanceEffDate(null);
            setExpAllCalcRule("");
            setFundNumber("");
            setProductionPctSpl(new Double(0.0));
            setAbcValuationMthod("");
            setPaymentFileCode(new Long(0));
            setPaymentEffDate(null);
            setTradePartIdNum("");
            setClearinghouseName("");
            setTradePartCtlNum("");
            setClearinghseCtlNum("");
            setDistrCustAcctNum("");
            setDistrTrxIdNum("");
            setApplicationCtlNum("");
            setPlanEffectiveDate(null);
            setUnderAcceptDate(null);
            setPlanName("");
            setPlanStateCode("");
            setCommOptionCode("");
            setBandedTotPrem(new Double(0.0));
            setAdmnClassCode("");
            setAdmnPostNumber("");
            setRegionNumber("");
            setWaccIndicator("");
            setContractType("");
            setBillingIndicator("");
            setBillingClientNum("");
            setFicaInd("");
            setTranslNumber("");
            setPlanId("");
            setPlanFirstPremDt(null);
            setTen35Ind("");
            setProductType("");
            setPositionTypeInd("");
            setRecordType("");
            setDetailCompElement("");
            setDetailCompElementShrtDesc("");
            setVestingPercent(new Double(0.0));
            setReceiverId("");
            setAssigneeTaxId("");
            setDecreaseTaxInc("");
            setContraPremiumInd("");
            setCommRteVarCdeA("");
            setCommRteVarCdeB("");
            setCommRteVarCdeC("");
            setIssueState("");
            setNsfIndicator("");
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
	 * Create a ProducerHistoryCBAhfOccursDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerHistoryCBAhfOccursDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 806)
            throw new CopyObjectException("Invalid length for ProducerHistoryCBAhfOccursData copybook, length must be less than 806 but length is " + copybookData.length);
               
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
		return "CXGDOHA1";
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
    public boolean isProducerHistoryCBAhfOccursDataPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getPolicyNumber().trim().length() != 0)
            return true;
        if (getPolicyFileCode().longValue() != 0)
            return true;
        if (getAgentFileCode().longValue() != 0)
            return true;
        if (getTransId().trim().length() != 0)
            return true;
        if (getReversalCode().trim().length() != 0)
            return true;
        if (getReversalDate() != null)
            return true;
        if (getEffectiveDate() != null)
            return true;
        if (getProcessDate() != null)
            return true;
        if (getPaidAgentLevel().longValue() != 0)
            return true;
        if (getCoverageSeqNo().trim().length() != 0)
            return true;
        if (getRegionCode().trim().length() != 0)
            return true;
        if (getProducerGrpCode().trim().length() != 0)
            return true;
        if (getPayIndicator().trim().length() != 0)
            return true;
        if (getUndoRedoInd().trim().length() != 0)
            return true;
        if (getWritingAgentId().trim().length() != 0)
            return true;
        if (getWritingAgentProf().trim().length() != 0)
            return true;
        if (getAgentNumberEarn().trim().length() != 0)
            return true;
        if (getPayDescCode().trim().length() != 0)
            return true;
        if (getAdvancePlanCode().trim().length() != 0)
            return true;
        if (getAgencyNumber().trim().length() != 0)
            return true;
        if (getCoveragePlanCode().trim().length() != 0)
            return true;
        if (getBasisAmount().doubleValue() != 0.0)
            return true;
        if (getOrigTrxCode().trim().length() != 0)
            return true;
        if (getDuration().longValue() != 0)
            return true;
        if (getRetainedAmtOff().doubleValue() != 0.0)
            return true;
        if (getCommCalcRule().trim().length() != 0)
            return true;
        if (getCommPercentSpl().doubleValue() != 0.0)
            return true;
        if (getProfileSelect().trim().length() != 0)
            return true;
        if (getCommissionSource().trim().length() != 0)
            return true;
        if (getCommissionMethod().trim().length() != 0)
            return true;
        if (getPctPaid().doubleValue() != 0.0)
            return true;
        if (getNumMonthsPaid().longValue() != 0)
            return true;
        if (getPctMonUseCode().trim().length() != 0)
            return true;
        if (getPremiumAmount().doubleValue() != 0.0)
            return true;
        if (getPaymentSource().trim().length() != 0)
            return true;
        if (getCommRate().doubleValue() != 0.0)
            return true;
        if (getEntryDefCode().trim().length() != 0)
            return true;
        if (getAmountPaid().doubleValue() != 0.0)
            return true;
        if (getRevertCode().trim().length() != 0)
            return true;
        if (getPaymentAccount().trim().length() != 0)
            return true;
        if (getPaidAgtRoleCode().trim().length() != 0)
            return true;
        if (getPaidAgentProfile().trim().length() != 0)
            return true;
        if (getPaySubAgent().trim().length() != 0)
            return true;
        if (getOldAgentId().trim().length() != 0)
            return true;
        if (getOldAgentProfile().trim().length() != 0)
            return true;
        if (getPaySubLevel().longValue() != 0)
            return true;
        if (getReferralFeeInd().trim().length() != 0)
            return true;
        if (getHoldCode().trim().length() != 0)
            return true;
        if (getRecoupmentDate() != null)
            return true;
        if (getSurrCommissions().doubleValue() != 0.0)
            return true;
        if (getAcctgGenInd().trim().length() != 0)
            return true;
        if (getDeductOccurrence().longValue() != 0)
            return true;
        if (getMiscDescription().trim().length() != 0)
            return true;
        if (getAccountNumber().trim().length() != 0)
            return true;
        if (getCheckDate() != null)
            return true;
        if (getCheckNumber().longValue() != 0)
            return true;
        if (getDebitCreditCode().trim().length() != 0)
            return true;
        if (getInitialAdvanceAmt().doubleValue() != 0.0)
            return true;
        if (getOffsetRecoupTotal().doubleValue() != 0.0)
            return true;
        if (getSchedRecoupDate() != null)
            return true;
        if (getAdvanceToDate() != null)
            return true;
        if (getAdvanceEffDate() != null)
            return true;
        if (getExpAllCalcRule().trim().length() != 0)
            return true;
        if (getFundNumber().trim().length() != 0)
            return true;
        if (getProductionPctSpl().doubleValue() != 0.0)
            return true;
        if (getAbcValuationMthod().trim().length() != 0)
            return true;
        if (getPaymentFileCode().longValue() != 0)
            return true;
        if (getPaymentEffDate() != null)
            return true;
        if (getTradePartIdNum().trim().length() != 0)
            return true;
        if (getClearinghouseName().trim().length() != 0)
            return true;
        if (getTradePartCtlNum().trim().length() != 0)
            return true;
        if (getClearinghseCtlNum().trim().length() != 0)
            return true;
        if (getDistrCustAcctNum().trim().length() != 0)
            return true;
        if (getDistrTrxIdNum().trim().length() != 0)
            return true;
        if (getApplicationCtlNum().trim().length() != 0)
            return true;
        if (getPlanEffectiveDate() != null)
            return true;
        if (getUnderAcceptDate() != null)
            return true;
        if (getPlanName().trim().length() != 0)
            return true;
        if (getPlanStateCode().trim().length() != 0)
            return true;
        if (getCommOptionCode().trim().length() != 0)
            return true;
        if (getBandedTotPrem().doubleValue() != 0.0)
            return true;
        if (getAdmnClassCode().trim().length() != 0)
            return true;
        if (getAdmnPostNumber().trim().length() != 0)
            return true;
        if (getRegionNumber().trim().length() != 0)
            return true;
        if (getWaccIndicator().trim().length() != 0)
            return true;
        if (getContractType().trim().length() != 0)
            return true;
        if (getBillingIndicator().trim().length() != 0)
            return true;
        if (getBillingClientNum().trim().length() != 0)
            return true;
        if (getFicaInd().trim().length() != 0)
            return true;
        if (getTranslNumber().trim().length() != 0)
            return true;
        if (getPlanId().trim().length() != 0)
            return true;
        if (getPlanFirstPremDt() != null)
            return true;
        if (getTen35Ind().trim().length() != 0)
            return true;
        if (getProductType().trim().length() != 0)
            return true;
        if (getPositionTypeInd().trim().length() != 0)
            return true;
        if (getRecordType().trim().length() != 0)
            return true;
        if (getDetailCompElement().trim().length() != 0)
            return true;
        if (getDetailCompElementShrtDesc().trim().length() != 0)
            return true;
        if (getVestingPercent().doubleValue() != 0.0)
            return true;
        if (getReceiverId().trim().length() != 0)
            return true;
        if (getAssigneeTaxId().trim().length() != 0)
            return true;
        if (getDecreaseTaxInc().trim().length() != 0)
            return true;
        if (getContraPremiumInd().trim().length() != 0)
            return true;
        if (getCommRteVarCdeA().trim().length() != 0)
            return true;
        if (getCommRteVarCdeB().trim().length() != 0)
            return true;
        if (getCommRteVarCdeC().trim().length() != 0)
            return true;
        if (getIssueState().trim().length() != 0)
            return true;
        if (getNsfIndicator().trim().length() != 0)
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
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(13, 28)).trim();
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
        replaceBytes(13, 28, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of policyFileCode.
	 * @return the value of policyFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyFileCode
     */
    public Long getPolicyFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(28, 31)));
    }
    	
    /**
     * Set the value of policyFileCode.
	 * @param value the new value of policyFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyFileCode
     */
    public void setPolicyFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("policyFileCode", 3, 0, value);
        replaceBytes(28, 31, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of agentFileCode.
	 * @return the value of agentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentFileCode
     */
    public Long getAgentFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 5, 0, getBytes(31, 36)));
    }
    	
    /**
     * Set the value of agentFileCode.
	 * @param value the new value of agentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentFileCode
     */
    public void setAgentFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("agentFileCode", 5, 0, value);
        replaceBytes(31, 36, convertToHost(Converter.SPACKED, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of transId.
	 * @return the value of transId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTransId
     */
    public String getTransId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(36, 40)).trim();
    }
    	
    /**
     * Set the value of transId.
	 * @param value the new value of transId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTransId
     */
    public void setTransId(String value)
        throws CopyObjectException
    {
        validateString("transId", 4, value);
        replaceBytes(36, 40, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of reversalCode.
	 * @return the value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalCode
     */
    public String getReversalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(40, 41)).trim();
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
        replaceBytes(40, 41, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reversalDate.
	 * @return the value of reversalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalDate
     */
    public Date getReversalDate()
    {
        return getDate(41, 49);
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
        setDate("reversalDate", 41, 49, value);
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(49, 57);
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
        setDate("effectiveDate", 49, 57, value);
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(57, 65);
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
        setDate("processDate", 57, 65, value);
    }
    
    /**
     * Get the value of paidAgentLevel.
	 * @return the value of paidAgentLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgentLevel
     */
    public Long getPaidAgentLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(65, 67)));
    }
    	
    /**
     * Set the value of paidAgentLevel.
	 * @param value the new value of paidAgentLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgentLevel
     */
    public void setPaidAgentLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("paidAgentLevel", 2, 0, value);
        replaceBytes(65, 67, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of coverageSeqNo.
	 * @return the value of coverageSeqNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageSeqNo
     */
    public String getCoverageSeqNo()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(67, 69)).trim();
    }
    	
    /**
     * Set the value of coverageSeqNo.
	 * @param value the new value of coverageSeqNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageSeqNo
     */
    public void setCoverageSeqNo(String value)
        throws CopyObjectException
    {
        validateString("coverageSeqNo", 2, value);
        replaceBytes(67, 69, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of regionCode.
	 * @return the value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionCode
     */
    public String getRegionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(69, 71)).trim();
    }
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value)
        throws CopyObjectException
    {
        validateString("regionCode", 2, value);
        replaceBytes(69, 71, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of producerGrpCode.
	 * @return the value of producerGrpCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGrpCode
     */
    public String getProducerGrpCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(71, 73)).trim();
    }
    	
    /**
     * Set the value of producerGrpCode.
	 * @param value the new value of producerGrpCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerGrpCode
     */
    public void setProducerGrpCode(String value)
        throws CopyObjectException
    {
        validateString("producerGrpCode", 2, value);
        replaceBytes(71, 73, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of payIndicator.
	 * @return the value of payIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayIndicator
     */
    public String getPayIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(73, 74)).trim();
    }
    	
    /**
     * Set the value of payIndicator.
	 * @param value the new value of payIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayIndicator
     */
    public void setPayIndicator(String value)
        throws CopyObjectException
    {
        validateString("payIndicator", 1, value);
        replaceBytes(73, 74, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of undoRedoInd.
	 * @return the value of undoRedoInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUndoRedoInd
     */
    public String getUndoRedoInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(74, 75)).trim();
    }
    	
    /**
     * Set the value of undoRedoInd.
	 * @param value the new value of undoRedoInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUndoRedoInd
     */
    public void setUndoRedoInd(String value)
        throws CopyObjectException
    {
        validateString("undoRedoInd", 1, value);
        replaceBytes(74, 75, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of writingAgentId.
	 * @return the value of writingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentId
     */
    public String getWritingAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(75, 85)).trim();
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
        replaceBytes(75, 85, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of writingAgentProf.
	 * @return the value of writingAgentProf.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentProf
     */
    public String getWritingAgentProf()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(85, 88)).trim();
    }
    	
    /**
     * Set the value of writingAgentProf.
	 * @param value the new value of writingAgentProf.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWritingAgentProf
     */
    public void setWritingAgentProf(String value)
        throws CopyObjectException
    {
        validateString("writingAgentProf", 3, value);
        replaceBytes(85, 88, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentNumberEarn.
	 * @return the value of agentNumberEarn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentNumberEarn
     */
    public String getAgentNumberEarn()
    {
        return convertFromHost(Converter.ALPHANUM, 13, 0, getBytes(88, 101)).trim();
    }
    	
    /**
     * Set the value of agentNumberEarn.
	 * @param value the new value of agentNumberEarn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentNumberEarn
     */
    public void setAgentNumberEarn(String value)
        throws CopyObjectException
    {
        validateString("agentNumberEarn", 13, value);
        replaceBytes(88, 101, convertToHost(Converter.ALPHANUM, 13, 0, value));
    }
    
    /**
     * Get the value of payDescCode.
	 * @return the value of payDescCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayDescCode
     */
    public String getPayDescCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(101, 103)).trim();
    }
    	
    /**
     * Set the value of payDescCode.
	 * @param value the new value of payDescCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayDescCode
     */
    public void setPayDescCode(String value)
        throws CopyObjectException
    {
        validateString("payDescCode", 2, value);
        replaceBytes(101, 103, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of advancePlanCode.
	 * @return the value of advancePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvancePlanCode
     */
    public String getAdvancePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(103, 109)).trim();
    }
    	
    /**
     * Set the value of advancePlanCode.
	 * @param value the new value of advancePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvancePlanCode
     */
    public void setAdvancePlanCode(String value)
        throws CopyObjectException
    {
        validateString("advancePlanCode", 6, value);
        replaceBytes(103, 109, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(109, 115)).trim();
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
        replaceBytes(109, 115, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(115, 121)).trim();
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
        replaceBytes(115, 121, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of basisAmount.
	 * @return the value of basisAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBasisAmount
     */
    public Double getBasisAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(121, 127)));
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
        replaceBytes(121, 127, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of origTrxCode.
	 * @return the value of origTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigTrxCode
     */
    public String getOrigTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(127, 131)).trim();
    }
    	
    /**
     * Set the value of origTrxCode.
	 * @param value the new value of origTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrigTrxCode
     */
    public void setOrigTrxCode(String value)
        throws CopyObjectException
    {
        validateString("origTrxCode", 4, value);
        replaceBytes(127, 131, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of duration.
	 * @return the value of duration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDuration
     */
    public Long getDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(131, 133)));
    }
    	
    /**
     * Set the value of duration.
	 * @param value the new value of duration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDuration
     */
    public void setDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("duration", 2, 0, value);
        replaceBytes(131, 133, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of retainedAmtOff.
	 * @return the value of retainedAmtOff.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRetainedAmtOff
     */
    public Double getRetainedAmtOff()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(133, 139)));
    }
    	
    /**
     * Set the value of retainedAmtOff.
	 * @param value the new value of retainedAmtOff.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRetainedAmtOff
     */
    public void setRetainedAmtOff(Double value)
        throws CopyObjectException
    {
        validateDouble("retainedAmtOff", 6, 2, value);
        replaceBytes(133, 139, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commCalcRule.
	 * @return the value of commCalcRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommCalcRule
     */
    public String getCommCalcRule()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(139, 140)).trim();
    }
    	
    /**
     * Set the value of commCalcRule.
	 * @param value the new value of commCalcRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommCalcRule
     */
    public void setCommCalcRule(String value)
        throws CopyObjectException
    {
        validateString("commCalcRule", 1, value);
        replaceBytes(139, 140, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commPercentSpl.
	 * @return the value of commPercentSpl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommPercentSpl
     */
    public Double getCommPercentSpl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(140, 143)));
    }
    	
    /**
     * Set the value of commPercentSpl.
	 * @param value the new value of commPercentSpl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommPercentSpl
     */
    public void setCommPercentSpl(Double value)
        throws CopyObjectException
    {
        validateDouble("commPercentSpl", 3, 2, value);
        replaceBytes(140, 143, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of profileSelect.
	 * @return the value of profileSelect.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfileSelect
     */
    public String getProfileSelect()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(143, 146)).trim();
    }
    	
    /**
     * Set the value of profileSelect.
	 * @param value the new value of profileSelect.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfileSelect
     */
    public void setProfileSelect(String value)
        throws CopyObjectException
    {
        validateString("profileSelect", 3, value);
        replaceBytes(143, 146, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of commissionSource.
	 * @return the value of commissionSource.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionSource
     */
    public String getCommissionSource()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(146, 147)).trim();
    }
    	
    /**
     * Set the value of commissionSource.
	 * @param value the new value of commissionSource.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionSource
     */
    public void setCommissionSource(String value)
        throws CopyObjectException
    {
        validateString("commissionSource", 1, value);
        replaceBytes(146, 147, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionMethod.
	 * @return the value of commissionMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionMethod
     */
    public String getCommissionMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(147, 148)).trim();
    }
    	
    /**
     * Set the value of commissionMethod.
	 * @param value the new value of commissionMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionMethod
     */
    public void setCommissionMethod(String value)
        throws CopyObjectException
    {
        validateString("commissionMethod", 1, value);
        replaceBytes(147, 148, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of pctPaid.
	 * @return the value of pctPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPctPaid
     */
    public Double getPctPaid()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(148, 151)));
    }
    	
    /**
     * Set the value of pctPaid.
	 * @param value the new value of pctPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPctPaid
     */
    public void setPctPaid(Double value)
        throws CopyObjectException
    {
        validateDouble("pctPaid", 3, 2, value);
        replaceBytes(148, 151, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of numMonthsPaid.
	 * @return the value of numMonthsPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumMonthsPaid
     */
    public Long getNumMonthsPaid()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(151, 154)));
    }
    	
    /**
     * Set the value of numMonthsPaid.
	 * @param value the new value of numMonthsPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumMonthsPaid
     */
    public void setNumMonthsPaid(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numMonthsPaid", 3, 0, value);
        replaceBytes(151, 154, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of pctMonUseCode.
	 * @return the value of pctMonUseCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPctMonUseCode
     */
    public String getPctMonUseCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(154, 155)).trim();
    }
    	
    /**
     * Set the value of pctMonUseCode.
	 * @param value the new value of pctMonUseCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPctMonUseCode
     */
    public void setPctMonUseCode(String value)
        throws CopyObjectException
    {
        validateString("pctMonUseCode", 1, value);
        replaceBytes(154, 155, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of premiumAmount.
	 * @return the value of premiumAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumAmount
     */
    public Double getPremiumAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(155, 161)));
    }
    	
    /**
     * Set the value of premiumAmount.
	 * @param value the new value of premiumAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumAmount
     */
    public void setPremiumAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("premiumAmount", 6, 2, value);
        replaceBytes(155, 161, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of paymentSource.
	 * @return the value of paymentSource.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentSource
     */
    public String getPaymentSource()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(161, 163)).trim();
    }
    	
    /**
     * Set the value of paymentSource.
	 * @param value the new value of paymentSource.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentSource
     */
    public void setPaymentSource(String value)
        throws CopyObjectException
    {
        validateString("paymentSource", 2, value);
        replaceBytes(161, 163, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRate.
	 * @return the value of commRate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRate
     */
    public Double getCommRate()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 5, getBytes(163, 169)));
    }
    	
    /**
     * Set the value of commRate.
	 * @param value the new value of commRate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommRate
     */
    public void setCommRate(Double value)
        throws CopyObjectException
    {
        validateDouble("commRate", 6, 5, value);
        replaceBytes(163, 169, convertToHost(Converter.SPACKED, 6, 5, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of entryDefCode.
	 * @return the value of entryDefCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEntryDefCode
     */
    public String getEntryDefCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(169, 170)).trim();
    }
    	
    /**
     * Set the value of entryDefCode.
	 * @param value the new value of entryDefCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEntryDefCode
     */
    public void setEntryDefCode(String value)
        throws CopyObjectException
    {
        validateString("entryDefCode", 1, value);
        replaceBytes(169, 170, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amountPaid.
	 * @return the value of amountPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmountPaid
     */
    public Double getAmountPaid()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(170, 176)));
    }
    	
    /**
     * Set the value of amountPaid.
	 * @param value the new value of amountPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmountPaid
     */
    public void setAmountPaid(Double value)
        throws CopyObjectException
    {
        validateDouble("amountPaid", 6, 2, value);
        replaceBytes(170, 176, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of revertCode.
	 * @return the value of revertCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertCode
     */
    public String getRevertCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(176, 177)).trim();
    }
    	
    /**
     * Set the value of revertCode.
	 * @param value the new value of revertCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertCode
     */
    public void setRevertCode(String value)
        throws CopyObjectException
    {
        validateString("revertCode", 1, value);
        replaceBytes(176, 177, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of paymentAccount.
	 * @return the value of paymentAccount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentAccount
     */
    public String getPaymentAccount()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(177, 179)).trim();
    }
    	
    /**
     * Set the value of paymentAccount.
	 * @param value the new value of paymentAccount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentAccount
     */
    public void setPaymentAccount(String value)
        throws CopyObjectException
    {
        validateString("paymentAccount", 2, value);
        replaceBytes(177, 179, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of paidAgtRoleCode.
	 * @return the value of paidAgtRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgtRoleCode
     */
    public String getPaidAgtRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(179, 181)).trim();
    }
    	
    /**
     * Set the value of paidAgtRoleCode.
	 * @param value the new value of paidAgtRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgtRoleCode
     */
    public void setPaidAgtRoleCode(String value)
        throws CopyObjectException
    {
        validateString("paidAgtRoleCode", 2, value);
        replaceBytes(179, 181, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of paidAgentProfile.
	 * @return the value of paidAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgentProfile
     */
    public String getPaidAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(181, 184)).trim();
    }
    	
    /**
     * Set the value of paidAgentProfile.
	 * @param value the new value of paidAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgentProfile
     */
    public void setPaidAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("paidAgentProfile", 3, value);
        replaceBytes(181, 184, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of paySubAgent.
	 * @return the value of paySubAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaySubAgent
     */
    public String getPaySubAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 13, 0, getBytes(184, 197)).trim();
    }
    	
    /**
     * Set the value of paySubAgent.
	 * @param value the new value of paySubAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaySubAgent
     */
    public void setPaySubAgent(String value)
        throws CopyObjectException
    {
        validateString("paySubAgent", 13, value);
        replaceBytes(184, 197, convertToHost(Converter.ALPHANUM, 13, 0, value));
    }
    
    /**
     * Get the value of oldAgentId.
	 * @return the value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentId
     */
    public String getOldAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(197, 207)).trim();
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
        replaceBytes(197, 207, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldAgentProfile.
	 * @return the value of oldAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentProfile
     */
    public String getOldAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(207, 210)).trim();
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
        replaceBytes(207, 210, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of paySubLevel.
	 * @return the value of paySubLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaySubLevel
     */
    public Long getPaySubLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(210, 212)));
    }
    	
    /**
     * Set the value of paySubLevel.
	 * @param value the new value of paySubLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaySubLevel
     */
    public void setPaySubLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("paySubLevel", 2, 0, value);
        replaceBytes(210, 212, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of referralFeeInd.
	 * @return the value of referralFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferralFeeInd
     */
    public String getReferralFeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(212, 213)).trim();
    }
    	
    /**
     * Set the value of referralFeeInd.
	 * @param value the new value of referralFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferralFeeInd
     */
    public void setReferralFeeInd(String value)
        throws CopyObjectException
    {
        validateString("referralFeeInd", 1, value);
        replaceBytes(212, 213, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of holdCode.
	 * @return the value of holdCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHoldCode
     */
    public String getHoldCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(213, 214)).trim();
    }
    	
    /**
     * Set the value of holdCode.
	 * @param value the new value of holdCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHoldCode
     */
    public void setHoldCode(String value)
        throws CopyObjectException
    {
        validateString("holdCode", 1, value);
        replaceBytes(213, 214, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of recoupmentDate.
	 * @return the value of recoupmentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecoupmentDate
     */
    public Date getRecoupmentDate()
    {
        return getDate(214, 222);
    }
    	
    /**
     * Set the value of recoupmentDate.
	 * @param value the new value of recoupmentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecoupmentDate
     */
    public void setRecoupmentDate(Date value)
        throws CopyObjectException
    {
        setDate("recoupmentDate", 214, 222, value);
    }
    
    /**
     * Get the value of surrCommissions.
	 * @return the value of surrCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSurrCommissions
     */
    public Double getSurrCommissions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(222, 228)));
    }
    	
    /**
     * Set the value of surrCommissions.
	 * @param value the new value of surrCommissions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSurrCommissions
     */
    public void setSurrCommissions(Double value)
        throws CopyObjectException
    {
        validateDouble("surrCommissions", 6, 2, value);
        replaceBytes(222, 228, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of acctgGenInd.
	 * @return the value of acctgGenInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAcctgGenInd
     */
    public String getAcctgGenInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(228, 229)).trim();
    }
    	
    /**
     * Set the value of acctgGenInd.
	 * @param value the new value of acctgGenInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAcctgGenInd
     */
    public void setAcctgGenInd(String value)
        throws CopyObjectException
    {
        validateString("acctgGenInd", 1, value);
        replaceBytes(228, 229, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of deductOccurrence.
	 * @return the value of deductOccurrence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeductOccurrence
     */
    public Long getDeductOccurrence()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(229, 231)));
    }
    	
    /**
     * Set the value of deductOccurrence.
	 * @param value the new value of deductOccurrence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeductOccurrence
     */
    public void setDeductOccurrence(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("deductOccurrence", 2, 0, value);
        replaceBytes(229, 231, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of miscDescription.
	 * @return the value of miscDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiscDescription
     */
    public String getMiscDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(231, 271)).trim();
    }
    	
    /**
     * Set the value of miscDescription.
	 * @param value the new value of miscDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiscDescription
     */
    public void setMiscDescription(String value)
        throws CopyObjectException
    {
        validateString("miscDescription", 40, value);
        replaceBytes(231, 271, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of accountNumber.
	 * @return the value of accountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountNumber
     */
    public String getAccountNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(271, 291)).trim();
    }
    	
    /**
     * Set the value of accountNumber.
	 * @param value the new value of accountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountNumber
     */
    public void setAccountNumber(String value)
        throws CopyObjectException
    {
        validateString("accountNumber", 20, value);
        replaceBytes(271, 291, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of checkDate.
	 * @return the value of checkDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCheckDate
     */
    public Date getCheckDate()
    {
        return getDate(291, 299);
    }
    	
    /**
     * Set the value of checkDate.
	 * @param value the new value of checkDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCheckDate
     */
    public void setCheckDate(Date value)
        throws CopyObjectException
    {
        setDate("checkDate", 291, 299, value);
    }
    
    /**
     * Get the value of checkNumber.
	 * @return the value of checkNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCheckNumber
     */
    public Long getCheckNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 6, 0, getBytes(299, 305)));
    }
    	
    /**
     * Set the value of checkNumber.
	 * @param value the new value of checkNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCheckNumber
     */
    public void setCheckNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("checkNumber", 6, 0, value);
        replaceBytes(299, 305, convertToHost(Converter.NUMERIC, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of debitCreditCode.
	 * @return the value of debitCreditCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebitCreditCode
     */
    public String getDebitCreditCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(305, 306)).trim();
    }
    	
    /**
     * Set the value of debitCreditCode.
	 * @param value the new value of debitCreditCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebitCreditCode
     */
    public void setDebitCreditCode(String value)
        throws CopyObjectException
    {
        validateString("debitCreditCode", 1, value);
        replaceBytes(305, 306, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of initialAdvanceAmt.
	 * @return the value of initialAdvanceAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInitialAdvanceAmt
     */
    public Double getInitialAdvanceAmt()
    {
        return new Double(convertFromHost(Converter.PACKED, 6, 2, getBytes(306, 312)));
    }
    	
    /**
     * Set the value of initialAdvanceAmt.
	 * @param value the new value of initialAdvanceAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInitialAdvanceAmt
     */
    public void setInitialAdvanceAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("initialAdvanceAmt", 6, 2, value);
        replaceBytes(306, 312, convertToHost(Converter.PACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of offsetRecoupTotal.
	 * @return the value of offsetRecoupTotal.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOffsetRecoupTotal
     */
    public Double getOffsetRecoupTotal()
    {
        return new Double(convertFromHost(Converter.PACKED, 6, 2, getBytes(312, 318)));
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
        replaceBytes(312, 318, convertToHost(Converter.PACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of schedRecoupDate.
	 * @return the value of schedRecoupDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSchedRecoupDate
     */
    public Date getSchedRecoupDate()
    {
        return getDate(318, 326);
    }
    	
    /**
     * Set the value of schedRecoupDate.
	 * @param value the new value of schedRecoupDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSchedRecoupDate
     */
    public void setSchedRecoupDate(Date value)
        throws CopyObjectException
    {
        setDate("schedRecoupDate", 318, 326, value);
    }
    
    /**
     * Get the value of advanceToDate.
	 * @return the value of advanceToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceToDate
     */
    public Date getAdvanceToDate()
    {
        return getDate(326, 334);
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
        setDate("advanceToDate", 326, 334, value);
    }
    
    /**
     * Get the value of advanceEffDate.
	 * @return the value of advanceEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceEffDate
     */
    public Date getAdvanceEffDate()
    {
        return getDate(334, 342);
    }
    	
    /**
     * Set the value of advanceEffDate.
	 * @param value the new value of advanceEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceEffDate
     */
    public void setAdvanceEffDate(Date value)
        throws CopyObjectException
    {
        setDate("advanceEffDate", 334, 342, value);
    }
    
    /**
     * Get the value of expAllCalcRule.
	 * @return the value of expAllCalcRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpAllCalcRule
     */
    public String getExpAllCalcRule()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(342, 343)).trim();
    }
    	
    /**
     * Set the value of expAllCalcRule.
	 * @param value the new value of expAllCalcRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExpAllCalcRule
     */
    public void setExpAllCalcRule(String value)
        throws CopyObjectException
    {
        validateString("expAllCalcRule", 1, value);
        replaceBytes(342, 343, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of fundNumber.
	 * @return the value of fundNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFundNumber
     */
    public String getFundNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(343, 346)).trim();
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
        replaceBytes(343, 346, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of productionPctSpl.
	 * @return the value of productionPctSpl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPctSpl
     */
    public Double getProductionPctSpl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(346, 349)));
    }
    	
    /**
     * Set the value of productionPctSpl.
	 * @param value the new value of productionPctSpl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPctSpl
     */
    public void setProductionPctSpl(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPctSpl", 3, 2, value);
        replaceBytes(346, 349, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of abcValuationMthod.
	 * @return the value of abcValuationMthod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcValuationMthod
     */
    public String getAbcValuationMthod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(349, 350)).trim();
    }
    	
    /**
     * Set the value of abcValuationMthod.
	 * @param value the new value of abcValuationMthod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcValuationMthod
     */
    public void setAbcValuationMthod(String value)
        throws CopyObjectException
    {
        validateString("abcValuationMthod", 1, value);
        replaceBytes(349, 350, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of paymentFileCode.
	 * @return the value of paymentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentFileCode
     */
    public Long getPaymentFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(350, 353)));
    }
    	
    /**
     * Set the value of paymentFileCode.
	 * @param value the new value of paymentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentFileCode
     */
    public void setPaymentFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("paymentFileCode", 3, 0, value);
        replaceBytes(350, 353, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of paymentEffDate.
	 * @return the value of paymentEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentEffDate
     */
    public Date getPaymentEffDate()
    {
        return getDate(353, 361);
    }
    	
    /**
     * Set the value of paymentEffDate.
	 * @param value the new value of paymentEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentEffDate
     */
    public void setPaymentEffDate(Date value)
        throws CopyObjectException
    {
        setDate("paymentEffDate", 353, 361, value);
    }
    
    /**
     * Get the value of tradePartIdNum.
	 * @return the value of tradePartIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartIdNum
     */
    public String getTradePartIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(361, 381)).trim();
    }
    	
    /**
     * Set the value of tradePartIdNum.
	 * @param value the new value of tradePartIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePartIdNum
     */
    public void setTradePartIdNum(String value)
        throws CopyObjectException
    {
        validateString("tradePartIdNum", 20, value);
        replaceBytes(361, 381, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of clearinghouseName.
	 * @return the value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseName
     */
    public String getClearinghouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(381, 411)).trim();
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
        replaceBytes(381, 411, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of tradePartCtlNum.
	 * @return the value of tradePartCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartCtlNum
     */
    public String getTradePartCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(411, 441)).trim();
    }
    	
    /**
     * Set the value of tradePartCtlNum.
	 * @param value the new value of tradePartCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePartCtlNum
     */
    public void setTradePartCtlNum(String value)
        throws CopyObjectException
    {
        validateString("tradePartCtlNum", 30, value);
        replaceBytes(411, 441, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of clearinghseCtlNum.
	 * @return the value of clearinghseCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghseCtlNum
     */
    public String getClearinghseCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(441, 471)).trim();
    }
    	
    /**
     * Set the value of clearinghseCtlNum.
	 * @param value the new value of clearinghseCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearinghseCtlNum
     */
    public void setClearinghseCtlNum(String value)
        throws CopyObjectException
    {
        validateString("clearinghseCtlNum", 30, value);
        replaceBytes(441, 471, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distrCustAcctNum.
	 * @return the value of distrCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistrCustAcctNum
     */
    public String getDistrCustAcctNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(471, 501)).trim();
    }
    	
    /**
     * Set the value of distrCustAcctNum.
	 * @param value the new value of distrCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistrCustAcctNum
     */
    public void setDistrCustAcctNum(String value)
        throws CopyObjectException
    {
        validateString("distrCustAcctNum", 30, value);
        replaceBytes(471, 501, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distrTrxIdNum.
	 * @return the value of distrTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistrTrxIdNum
     */
    public String getDistrTrxIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(501, 531)).trim();
    }
    	
    /**
     * Set the value of distrTrxIdNum.
	 * @param value the new value of distrTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistrTrxIdNum
     */
    public void setDistrTrxIdNum(String value)
        throws CopyObjectException
    {
        validateString("distrTrxIdNum", 30, value);
        replaceBytes(501, 531, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of applicationCtlNum.
	 * @return the value of applicationCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplicationCtlNum
     */
    public String getApplicationCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(531, 551)).trim();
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
        replaceBytes(531, 551, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of planEffectiveDate.
	 * @return the value of planEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanEffectiveDate
     */
    public Date getPlanEffectiveDate()
    {
        return getDate(551, 559);
    }
    	
    /**
     * Set the value of planEffectiveDate.
	 * @param value the new value of planEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanEffectiveDate
     */
    public void setPlanEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("planEffectiveDate", 551, 559, value);
    }
    
    /**
     * Get the value of underAcceptDate.
	 * @return the value of underAcceptDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUnderAcceptDate
     */
    public Date getUnderAcceptDate()
    {
        return getDate(559, 567);
    }
    	
    /**
     * Set the value of underAcceptDate.
	 * @param value the new value of underAcceptDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUnderAcceptDate
     */
    public void setUnderAcceptDate(Date value)
        throws CopyObjectException
    {
        setDate("underAcceptDate", 559, 567, value);
    }
    
    /**
     * Get the value of planName.
	 * @return the value of planName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanName
     */
    public String getPlanName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(567, 647)).trim();
    }
    	
    /**
     * Set the value of planName.
	 * @param value the new value of planName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanName
     */
    public void setPlanName(String value)
        throws CopyObjectException
    {
        validateString("planName", 80, value);
        replaceBytes(567, 647, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of planStateCode.
	 * @return the value of planStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanStateCode
     */
    public String getPlanStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(647, 650)).trim();
    }
    	
    /**
     * Set the value of planStateCode.
	 * @param value the new value of planStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanStateCode
     */
    public void setPlanStateCode(String value)
        throws CopyObjectException
    {
        validateString("planStateCode", 3, value);
        replaceBytes(647, 650, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of commOptionCode.
	 * @return the value of commOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOptionCode
     */
    public String getCommOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(650, 654)).trim();
    }
    	
    /**
     * Set the value of commOptionCode.
	 * @param value the new value of commOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommOptionCode
     */
    public void setCommOptionCode(String value)
        throws CopyObjectException
    {
        validateString("commOptionCode", 4, value);
        replaceBytes(650, 654, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of bandedTotPrem.
	 * @return the value of bandedTotPrem.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBandedTotPrem
     */
    public Double getBandedTotPrem()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(654, 660)));
    }
    	
    /**
     * Set the value of bandedTotPrem.
	 * @param value the new value of bandedTotPrem.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBandedTotPrem
     */
    public void setBandedTotPrem(Double value)
        throws CopyObjectException
    {
        validateDouble("bandedTotPrem", 6, 2, value);
        replaceBytes(654, 660, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of admnClassCode.
	 * @return the value of admnClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdmnClassCode
     */
    public String getAdmnClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(660, 662)).trim();
    }
    	
    /**
     * Set the value of admnClassCode.
	 * @param value the new value of admnClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdmnClassCode
     */
    public void setAdmnClassCode(String value)
        throws CopyObjectException
    {
        validateString("admnClassCode", 2, value);
        replaceBytes(660, 662, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of admnPostNumber.
	 * @return the value of admnPostNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdmnPostNumber
     */
    public String getAdmnPostNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(662, 674)).trim();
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
        replaceBytes(662, 674, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of regionNumber.
	 * @return the value of regionNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionNumber
     */
    public String getRegionNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(674, 679)).trim();
    }
    	
    /**
     * Set the value of regionNumber.
	 * @param value the new value of regionNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegionNumber
     */
    public void setRegionNumber(String value)
        throws CopyObjectException
    {
        validateString("regionNumber", 5, value);
        replaceBytes(674, 679, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of waccIndicator.
	 * @return the value of waccIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWaccIndicator
     */
    public String getWaccIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(679, 680)).trim();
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
        replaceBytes(679, 680, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of contractType.
	 * @return the value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractType
     */
    public String getContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(680, 686)).trim();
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
        replaceBytes(680, 686, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of billingIndicator.
	 * @return the value of billingIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingIndicator
     */
    public String getBillingIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(686, 687)).trim();
    }
    	
    /**
     * Set the value of billingIndicator.
	 * @param value the new value of billingIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBillingIndicator
     */
    public void setBillingIndicator(String value)
        throws CopyObjectException
    {
        validateString("billingIndicator", 1, value);
        replaceBytes(686, 687, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of billingClientNum.
	 * @return the value of billingClientNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingClientNum
     */
    public String getBillingClientNum()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(687, 702)).trim();
    }
    	
    /**
     * Set the value of billingClientNum.
	 * @param value the new value of billingClientNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBillingClientNum
     */
    public void setBillingClientNum(String value)
        throws CopyObjectException
    {
        validateString("billingClientNum", 15, value);
        replaceBytes(687, 702, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of ficaInd.
	 * @return the value of ficaInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFicaInd
     */
    public String getFicaInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(702, 703)).trim();
    }
    	
    /**
     * Set the value of ficaInd.
	 * @param value the new value of ficaInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFicaInd
     */
    public void setFicaInd(String value)
        throws CopyObjectException
    {
        validateString("ficaInd", 1, value);
        replaceBytes(702, 703, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of translNumber.
	 * @return the value of translNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTranslNumber
     */
    public String getTranslNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(703, 713)).trim();
    }
    	
    /**
     * Set the value of translNumber.
	 * @param value the new value of translNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTranslNumber
     */
    public void setTranslNumber(String value)
        throws CopyObjectException
    {
        validateString("translNumber", 10, value);
        replaceBytes(703, 713, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of planId.
	 * @return the value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanId
     */
    public String getPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(713, 728)).trim();
    }
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanId
     */
    public void setPlanId(String value)
        throws CopyObjectException
    {
        validateString("planId", 15, value);
        replaceBytes(713, 728, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of planFirstPremDt.
	 * @return the value of planFirstPremDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanFirstPremDt
     */
    public Date getPlanFirstPremDt()
    {
        return getDate(728, 736);
    }
    	
    /**
     * Set the value of planFirstPremDt.
	 * @param value the new value of planFirstPremDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanFirstPremDt
     */
    public void setPlanFirstPremDt(Date value)
        throws CopyObjectException
    {
        setDate("planFirstPremDt", 728, 736, value);
    }
    
    /**
     * Get the value of ten35Ind.
	 * @return the value of ten35Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTen35Ind
     */
    public String getTen35Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(736, 737)).trim();
    }
    	
    /**
     * Set the value of ten35Ind.
	 * @param value the new value of ten35Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTen35Ind
     */
    public void setTen35Ind(String value)
        throws CopyObjectException
    {
        validateString("ten35Ind", 1, value);
        replaceBytes(736, 737, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of productType.
	 * @return the value of productType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductType
     */
    public String getProductType()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(737, 747)).trim();
    }
    	
    /**
     * Set the value of productType.
	 * @param value the new value of productType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductType
     */
    public void setProductType(String value)
        throws CopyObjectException
    {
        validateString("productType", 10, value);
        replaceBytes(737, 747, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of positionTypeInd.
	 * @return the value of positionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeInd
     */
    public String getPositionTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(747, 749)).trim();
    }
    	
    /**
     * Set the value of positionTypeInd.
	 * @param value the new value of positionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPositionTypeInd
     */
    public void setPositionTypeInd(String value)
        throws CopyObjectException
    {
        validateString("positionTypeInd", 2, value);
        replaceBytes(747, 749, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public String getRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(749, 750)).trim();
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
        replaceBytes(749, 750, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of detailCompElement.
	 * @return the value of detailCompElement.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDetailCompElement
     */
    public String getDetailCompElement()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(750, 756)).trim();
    }
    	
    /**
     * Set the value of detailCompElement.
	 * @param value the new value of detailCompElement.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDetailCompElement
     */
    public void setDetailCompElement(String value)
        throws CopyObjectException
    {
        validateString("detailCompElement", 6, value);
        replaceBytes(750, 756, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of detailCompElementShrtDesc.
	 * @return the value of detailCompElementShrtDesc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDetailCompElementShrtDesc
     */
    public String getDetailCompElementShrtDesc()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(756, 762)).trim();
    }
    	
    /**
     * Set the value of detailCompElementShrtDesc.
	 * @param value the new value of detailCompElementShrtDesc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDetailCompElementShrtDesc
     */
    public void setDetailCompElementShrtDesc(String value)
        throws CopyObjectException
    {
        validateString("detailCompElementShrtDesc", 6, value);
        replaceBytes(756, 762, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of vestingPercent.
	 * @return the value of vestingPercent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setVestingPercent
     */
    public Double getVestingPercent()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 3, getBytes(762, 768)));
    }
    	
    /**
     * Set the value of vestingPercent.
	 * @param value the new value of vestingPercent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getVestingPercent
     */
    public void setVestingPercent(Double value)
        throws CopyObjectException
    {
        validateDouble("vestingPercent", 6, 3, value);
        replaceBytes(762, 768, convertToHost(Converter.SPACKED, 6, 3, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of receiverId.
	 * @return the value of receiverId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReceiverId
     */
    public String getReceiverId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(768, 778)).trim();
    }
    	
    /**
     * Set the value of receiverId.
	 * @param value the new value of receiverId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReceiverId
     */
    public void setReceiverId(String value)
        throws CopyObjectException
    {
        validateString("receiverId", 10, value);
        replaceBytes(768, 778, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of assigneeTaxId.
	 * @return the value of assigneeTaxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssigneeTaxId
     */
    public String getAssigneeTaxId()
    {
        return convertFromHost(Converter.ALPHANUM, 16, 0, getBytes(778, 794)).trim();
    }
    	
    /**
     * Set the value of assigneeTaxId.
	 * @param value the new value of assigneeTaxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAssigneeTaxId
     */
    public void setAssigneeTaxId(String value)
        throws CopyObjectException
    {
        validateString("assigneeTaxId", 16, value);
        replaceBytes(778, 794, convertToHost(Converter.ALPHANUM, 16, 0, value));
    }
    
    /**
     * Get the value of decreaseTaxInc.
	 * @return the value of decreaseTaxInc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDecreaseTaxInc
     */
    public String getDecreaseTaxInc()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(794, 795)).trim();
    }
    	
    /**
     * Set the value of decreaseTaxInc.
	 * @param value the new value of decreaseTaxInc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDecreaseTaxInc
     */
    public void setDecreaseTaxInc(String value)
        throws CopyObjectException
    {
        validateString("decreaseTaxInc", 1, value);
        replaceBytes(794, 795, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of contraPremiumInd.
	 * @return the value of contraPremiumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContraPremiumInd
     */
    public String getContraPremiumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(795, 796)).trim();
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
        replaceBytes(795, 796, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commRteVarCdeA.
	 * @return the value of commRteVarCdeA.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRteVarCdeA
     */
    public String getCommRteVarCdeA()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(796, 798)).trim();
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
        replaceBytes(796, 798, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRteVarCdeB.
	 * @return the value of commRteVarCdeB.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRteVarCdeB
     */
    public String getCommRteVarCdeB()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(798, 800)).trim();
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
        replaceBytes(798, 800, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRteVarCdeC.
	 * @return the value of commRteVarCdeC.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRteVarCdeC
     */
    public String getCommRteVarCdeC()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(800, 802)).trim();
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
        replaceBytes(800, 802, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of issueState.
	 * @return the value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueState
     */
    public String getIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(802, 805)).trim();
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
        replaceBytes(802, 805, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of nsfIndicator.
	 * @return the value of nsfIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNsfIndicator
     */
    public String getNsfIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(805, 806)).trim();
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
        replaceBytes(805, 806, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "PolicyFileCode", detailList);
        addDetail(prefix, "AgentFileCode", detailList);
        addDetail(prefix, "TransId", detailList);
        addDetail(prefix, "ReversalCode", detailList);
        addDetail(prefix, "ReversalDate", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "PaidAgentLevel", detailList);
        addDetail(prefix, "CoverageSeqNo", detailList);
        addDetail(prefix, "RegionCode", detailList);
        addDetail(prefix, "ProducerGrpCode", detailList);
        addDetail(prefix, "PayIndicator", detailList);
        addDetail(prefix, "UndoRedoInd", detailList);
        addDetail(prefix, "WritingAgentId", detailList);
        addDetail(prefix, "WritingAgentProf", detailList);
        addDetail(prefix, "AgentNumberEarn", detailList);
        addDetail(prefix, "PayDescCode", detailList);
        addDetail(prefix, "AdvancePlanCode", detailList);
        addDetail(prefix, "AgencyNumber", detailList);
        addDetail(prefix, "CoveragePlanCode", detailList);
        addDetail(prefix, "BasisAmount", detailList);
        addDetail(prefix, "OrigTrxCode", detailList);
        addDetail(prefix, "Duration", detailList);
        addDetail(prefix, "RetainedAmtOff", detailList);
        addDetail(prefix, "CommCalcRule", detailList);
        addDetail(prefix, "CommPercentSpl", detailList);
        addDetail(prefix, "ProfileSelect", detailList);
        addDetail(prefix, "CommissionSource", detailList);
        addDetail(prefix, "CommissionMethod", detailList);
        addDetail(prefix, "PctPaid", detailList);
        addDetail(prefix, "NumMonthsPaid", detailList);
        addDetail(prefix, "PctMonUseCode", detailList);
        addDetail(prefix, "PremiumAmount", detailList);
        addDetail(prefix, "PaymentSource", detailList);
        addDetail(prefix, "CommRate", detailList);
        addDetail(prefix, "EntryDefCode", detailList);
        addDetail(prefix, "AmountPaid", detailList);
        addDetail(prefix, "RevertCode", detailList);
        addDetail(prefix, "PaymentAccount", detailList);
        addDetail(prefix, "PaidAgtRoleCode", detailList);
        addDetail(prefix, "PaidAgentProfile", detailList);
        addDetail(prefix, "PaySubAgent", detailList);
        addDetail(prefix, "OldAgentId", detailList);
        addDetail(prefix, "OldAgentProfile", detailList);
        addDetail(prefix, "PaySubLevel", detailList);
        addDetail(prefix, "ReferralFeeInd", detailList);
        addDetail(prefix, "HoldCode", detailList);
        addDetail(prefix, "RecoupmentDate", detailList);
        addDetail(prefix, "SurrCommissions", detailList);
        addDetail(prefix, "AcctgGenInd", detailList);
        addDetail(prefix, "DeductOccurrence", detailList);
        addDetail(prefix, "MiscDescription", detailList);
        addDetail(prefix, "AccountNumber", detailList);
        addDetail(prefix, "CheckDate", detailList);
        addDetail(prefix, "CheckNumber", detailList);
        addDetail(prefix, "DebitCreditCode", detailList);
        addDetail(prefix, "InitialAdvanceAmt", detailList);
        addDetail(prefix, "OffsetRecoupTotal", detailList);
        addDetail(prefix, "SchedRecoupDate", detailList);
        addDetail(prefix, "AdvanceToDate", detailList);
        addDetail(prefix, "AdvanceEffDate", detailList);
        addDetail(prefix, "ExpAllCalcRule", detailList);
        addDetail(prefix, "FundNumber", detailList);
        addDetail(prefix, "ProductionPctSpl", detailList);
        addDetail(prefix, "AbcValuationMthod", detailList);
        addDetail(prefix, "PaymentFileCode", detailList);
        addDetail(prefix, "PaymentEffDate", detailList);
        addDetail(prefix, "TradePartIdNum", detailList);
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "TradePartCtlNum", detailList);
        addDetail(prefix, "ClearinghseCtlNum", detailList);
        addDetail(prefix, "DistrCustAcctNum", detailList);
        addDetail(prefix, "DistrTrxIdNum", detailList);
        addDetail(prefix, "ApplicationCtlNum", detailList);
        addDetail(prefix, "PlanEffectiveDate", detailList);
        addDetail(prefix, "UnderAcceptDate", detailList);
        addDetail(prefix, "PlanName", detailList);
        addDetail(prefix, "PlanStateCode", detailList);
        addDetail(prefix, "CommOptionCode", detailList);
        addDetail(prefix, "BandedTotPrem", detailList);
        addDetail(prefix, "AdmnClassCode", detailList);
        addDetail(prefix, "AdmnPostNumber", detailList);
        addDetail(prefix, "RegionNumber", detailList);
        addDetail(prefix, "WaccIndicator", detailList);
        addDetail(prefix, "ContractType", detailList);
        addDetail(prefix, "BillingIndicator", detailList);
        addDetail(prefix, "BillingClientNum", detailList);
        addDetail(prefix, "FicaInd", detailList);
        addDetail(prefix, "TranslNumber", detailList);
        addDetail(prefix, "PlanId", detailList);
        addDetail(prefix, "PlanFirstPremDt", detailList);
        addDetail(prefix, "Ten35Ind", detailList);
        addDetail(prefix, "ProductType", detailList);
        addDetail(prefix, "PositionTypeInd", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "DetailCompElement", detailList);
        addDetail(prefix, "DetailCompElementShrtDesc", detailList);
        addDetail(prefix, "VestingPercent", detailList);
        addDetail(prefix, "ReceiverId", detailList);
        addDetail(prefix, "AssigneeTaxId", detailList);
        addDetail(prefix, "DecreaseTaxInc", detailList);
        addDetail(prefix, "ContraPremiumInd", detailList);
        addDetail(prefix, "CommRteVarCdeA", detailList);
        addDetail(prefix, "CommRteVarCdeB", detailList);
        addDetail(prefix, "CommRteVarCdeC", detailList);
        addDetail(prefix, "IssueState", detailList);
        addDetail(prefix, "NsfIndicator", detailList);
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
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("PolicyFileCode", getPolicyFileCode());
        builder.append("AgentFileCode", getAgentFileCode());
        builder.append("TransId", getTransId());
        builder.append("ReversalCode", getReversalCode());
        builder.append("ReversalDate", getReversalDate());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("ProcessDate", getProcessDate());
        builder.append("PaidAgentLevel", getPaidAgentLevel());
        builder.append("CoverageSeqNo", getCoverageSeqNo());
        builder.append("RegionCode", getRegionCode());
        builder.append("ProducerGrpCode", getProducerGrpCode());
        builder.append("PayIndicator", getPayIndicator());
        builder.append("UndoRedoInd", getUndoRedoInd());
        builder.append("WritingAgentId", getWritingAgentId());
        builder.append("WritingAgentProf", getWritingAgentProf());
        builder.append("AgentNumberEarn", getAgentNumberEarn());
        builder.append("PayDescCode", getPayDescCode());
        builder.append("AdvancePlanCode", getAdvancePlanCode());
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("BasisAmount", getBasisAmount());
        builder.append("OrigTrxCode", getOrigTrxCode());
        builder.append("Duration", getDuration());
        builder.append("RetainedAmtOff", getRetainedAmtOff());
        builder.append("CommCalcRule", getCommCalcRule());
        builder.append("CommPercentSpl", getCommPercentSpl());
        builder.append("ProfileSelect", getProfileSelect());
        builder.append("CommissionSource", getCommissionSource());
        builder.append("CommissionMethod", getCommissionMethod());
        builder.append("PctPaid", getPctPaid());
        builder.append("NumMonthsPaid", getNumMonthsPaid());
        builder.append("PctMonUseCode", getPctMonUseCode());
        builder.append("PremiumAmount", getPremiumAmount());
        builder.append("PaymentSource", getPaymentSource());
        builder.append("CommRate", getCommRate());
        builder.append("EntryDefCode", getEntryDefCode());
        builder.append("AmountPaid", getAmountPaid());
        builder.append("RevertCode", getRevertCode());
        builder.append("PaymentAccount", getPaymentAccount());
        builder.append("PaidAgtRoleCode", getPaidAgtRoleCode());
        builder.append("PaidAgentProfile", getPaidAgentProfile());
        builder.append("PaySubAgent", getPaySubAgent());
        builder.append("OldAgentId", getOldAgentId());
        builder.append("OldAgentProfile", getOldAgentProfile());
        builder.append("PaySubLevel", getPaySubLevel());
        builder.append("ReferralFeeInd", getReferralFeeInd());
        builder.append("HoldCode", getHoldCode());
        builder.append("RecoupmentDate", getRecoupmentDate());
        builder.append("SurrCommissions", getSurrCommissions());
        builder.append("AcctgGenInd", getAcctgGenInd());
        builder.append("DeductOccurrence", getDeductOccurrence());
        builder.append("MiscDescription", getMiscDescription());
        builder.append("AccountNumber", getAccountNumber());
        builder.append("CheckDate", getCheckDate());
        builder.append("CheckNumber", getCheckNumber());
        builder.append("DebitCreditCode", getDebitCreditCode());
        builder.append("InitialAdvanceAmt", getInitialAdvanceAmt());
        builder.append("OffsetRecoupTotal", getOffsetRecoupTotal());
        builder.append("SchedRecoupDate", getSchedRecoupDate());
        builder.append("AdvanceToDate", getAdvanceToDate());
        builder.append("AdvanceEffDate", getAdvanceEffDate());
        builder.append("ExpAllCalcRule", getExpAllCalcRule());
        builder.append("FundNumber", getFundNumber());
        builder.append("ProductionPctSpl", getProductionPctSpl());
        builder.append("AbcValuationMthod", getAbcValuationMthod());
        builder.append("PaymentFileCode", getPaymentFileCode());
        builder.append("PaymentEffDate", getPaymentEffDate());
        builder.append("TradePartIdNum", getTradePartIdNum());
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("TradePartCtlNum", getTradePartCtlNum());
        builder.append("ClearinghseCtlNum", getClearinghseCtlNum());
        builder.append("DistrCustAcctNum", getDistrCustAcctNum());
        builder.append("DistrTrxIdNum", getDistrTrxIdNum());
        builder.append("ApplicationCtlNum", getApplicationCtlNum());
        builder.append("PlanEffectiveDate", getPlanEffectiveDate());
        builder.append("UnderAcceptDate", getUnderAcceptDate());
        builder.append("PlanName", getPlanName());
        builder.append("PlanStateCode", getPlanStateCode());
        builder.append("CommOptionCode", getCommOptionCode());
        builder.append("BandedTotPrem", getBandedTotPrem());
        builder.append("AdmnClassCode", getAdmnClassCode());
        builder.append("AdmnPostNumber", getAdmnPostNumber());
        builder.append("RegionNumber", getRegionNumber());
        builder.append("WaccIndicator", getWaccIndicator());
        builder.append("ContractType", getContractType());
        builder.append("BillingIndicator", getBillingIndicator());
        builder.append("BillingClientNum", getBillingClientNum());
        builder.append("FicaInd", getFicaInd());
        builder.append("TranslNumber", getTranslNumber());
        builder.append("PlanId", getPlanId());
        builder.append("PlanFirstPremDt", getPlanFirstPremDt());
        builder.append("Ten35Ind", getTen35Ind());
        builder.append("ProductType", getProductType());
        builder.append("PositionTypeInd", getPositionTypeInd());
        builder.append("RecordType", getRecordType());
        builder.append("DetailCompElement", getDetailCompElement());
        builder.append("DetailCompElementShrtDesc", getDetailCompElementShrtDesc());
        builder.append("VestingPercent", getVestingPercent());
        builder.append("ReceiverId", getReceiverId());
        builder.append("AssigneeTaxId", getAssigneeTaxId());
        builder.append("DecreaseTaxInc", getDecreaseTaxInc());
        builder.append("ContraPremiumInd", getContraPremiumInd());
        builder.append("CommRteVarCdeA", getCommRteVarCdeA());
        builder.append("CommRteVarCdeB", getCommRteVarCdeB());
        builder.append("CommRteVarCdeC", getCommRteVarCdeC());
        builder.append("IssueState", getIssueState());
        builder.append("NsfIndicator", getNsfIndicator());
        return builder.toString();
	}
}
