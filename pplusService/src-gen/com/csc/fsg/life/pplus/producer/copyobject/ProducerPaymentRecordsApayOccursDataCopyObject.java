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

import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;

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
 *  Copy Object class that represents copybook CXGDOPY1.
 */
public class ProducerPaymentRecordsApayOccursDataCopyObject
    extends CopyObject 
    implements ProducerPaymentRecordsApayOccursData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerPaymentRecordsApayOccursDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerPaymentRecordsApayOccursDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1030];
        try {
            setCompanyCode("");
            setPaidAgentId("");
            setProcessDate(null);
            setEffectiveDate(null);
            setPolicyNumber("");
            setCoverageSeqNo("");
            setPaidAgentLevel(new Long(0));
            setTransId("");
            setDistribAgentId("");
            setDistribAcctId("");
            setDateProcessed(new Long(0));
            setTimeProcessed(new Long(0));
            setWritAgtRoleCd("");
            setWritingAgentId("");
            setWritingAgentProf("");
            setAgentNumberEarn("");
            setOrigTrxCode("");
            setPayDescription("");
            setOriginatorCode("");
            setIssueDate(null);
            setStatCompanyCode("");
            setDistributorNumber("");
            setAgencyNumber("");
            setAdvancePlanCode("");
            setRetainedAmtOff(new Double(0.0));
            setCommCalcRule("");
            setFileCode(new Long(0));
            setReversalCode("");
            setAgentFileCode(new Long(0));
            setProducerGrpCode("");
            setCommPercentSpl(new Double(0.0));
            setFundNumber("");
            setProductionPctSpl(new Double(0.0));
            setMiscRptData1("");
            setMiscRptData2("");
            setCovPlanCode("");
            setPolicyEffDate(null);
            setPremiumDueDate(null);
            setPctPaid(new Double(0.0));
            setNumMonthsPaid(new Long(0));
            setPctMonUseCode("");
            setPremiumAmount(new Double(0.0));
            setBasisAmount(new Double(0.0));
            setPaymentSource("");
            setBusinessCode("");
            setCommRate(new Double(0.0));
            setCommAmt(new Double(0.0));
            setMemoCode("");
            setSourceCode("");
            setRptToStatmInd("");
            setAdjEarningsInd("");
            setEntryDefCode("");
            setAmountPaid(new Double(0.0));
            setAdvanceBasis("");
            setPaymentFileCode(new Long(0));
            setPaymentEffDate(null);
            setRevertCode("");
            setPaymentAccount("");
            setDuration(new Long(0));
            setInsuredLastName("");
            setPaymentMode("");
            setAccountNumber("");
            setIssueState("");
            setPaidAgentNumber("");
            setPaySubordAgent("");
            setPaySubLevel(new Long(0));
            setDeductOccurrence(new Long(0));
            setPayoffOccurrence(new Long(0));
            setBillingClientNum("");
            setReferralFeeInd("");
            setExpAllCalcRule("");
            setPremiumCategory("");
            setCheckDate(null);
            setCheckNumber(new Long(0));
            setDebitCreditCode("");
            setAcctgGenInd("");
            setLineOfBusinessCode("");
            setHoldCode("");
            setCommissionMethod("");
            setMarketGroupCode("");
            setAgtPayRcCntInd("");
            setTradePartIdNum("");
            setClearinghouseName("");
            setTradePrtCtlNum("");
            setClearCtlNum("");
            setDistCustAcctNum("");
            setDistTrxIdNum("");
            setApplCtlNum("");
            setPlanEffDate(null);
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
            setFicaInd("");
            setTranslNumber("");
            setPlanId("");
            setPlanFirstPremDt(null);
            setTen35Ind("");
            setProductType("");
            setPositionTypeInd("");
            setPostingDate(null);
            setDistributionAmount(new Double(0.0));
            setTotalPostingAmount(new Double(0.0));
            setPostingAmountSign("");
            setDistributionSplit(new Long(0));
            setDistributionRoundedInd("");
            setDistTableId("");
            setDebitCreditInd("");
            setDistMemoCode("");
            setSourceSystemCode("");
            setDistributionAccessDate(null);
            setCompElementOrGroup("");
            setProductOrGroup("");
            setPostingControlNumber(new Long(0));
            setDetailCompensationElement("");
            setNonDistributionAccountId("");
            setPayProcessInd("");
            setPrimaryAccountInd("");
            setRecordType("");
            setVestingPercent(new Double(0.0));
            setNumberOfLives(new Long(0));
            setReceiverId("");
            setStatementAgent("");
            setPayRecordType("");
            setAssigneeTaxId("");
            setDecreaseTaxInc("");
            setEarningsDirectionInd("");
            setContraPremiumInd("");
            setCommRteVarCdeA("");
            setCommRteVarCdeB("");
            setCommRteVarCdeC("");
            setProductCode("");
            setUpdateCheckAmtInd("");
            setHeldIndicator("");
            setLicenseErrorCode("");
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
	 * Create a ProducerPaymentRecordsApayOccursDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerPaymentRecordsApayOccursDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1030)
            throw new CopyObjectException("Invalid length for ProducerPaymentRecordsApayOccursData copybook, length must be less than 1030 but length is " + copybookData.length);
               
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
		return "CXGDOPY1";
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
    public boolean isProducerPaymentRecordsApayOccursDataPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPaidAgentId().trim().length() != 0)
            return true;
        if (getProcessDate() != null)
            return true;
        if (getEffectiveDate() != null)
            return true;
        if (getPolicyNumber().trim().length() != 0)
            return true;
        if (getCoverageSeqNo().trim().length() != 0)
            return true;
        if (getPaidAgentLevel().longValue() != 0)
            return true;
        if (getTransId().trim().length() != 0)
            return true;
        if (getDistribAgentId().trim().length() != 0)
            return true;
        if (getDistribAcctId().trim().length() != 0)
            return true;
        if (getDateProcessed().longValue() != 0)
            return true;
        if (getTimeProcessed().longValue() != 0)
            return true;
        if (getWritAgtRoleCd().trim().length() != 0)
            return true;
        if (getWritingAgentId().trim().length() != 0)
            return true;
        if (getWritingAgentProf().trim().length() != 0)
            return true;
        if (getAgentNumberEarn().trim().length() != 0)
            return true;
        if (getOrigTrxCode().trim().length() != 0)
            return true;
        if (getPayDescription().trim().length() != 0)
            return true;
        if (getOriginatorCode().trim().length() != 0)
            return true;
        if (getIssueDate() != null)
            return true;
        if (getStatCompanyCode().trim().length() != 0)
            return true;
        if (getDistributorNumber().trim().length() != 0)
            return true;
        if (getAgencyNumber().trim().length() != 0)
            return true;
        if (getAdvancePlanCode().trim().length() != 0)
            return true;
        if (getRetainedAmtOff().doubleValue() != 0.0)
            return true;
        if (getCommCalcRule().trim().length() != 0)
            return true;
        if (getFileCode().longValue() != 0)
            return true;
        if (getReversalCode().trim().length() != 0)
            return true;
        if (getAgentFileCode().longValue() != 0)
            return true;
        if (getProducerGrpCode().trim().length() != 0)
            return true;
        if (getCommPercentSpl().doubleValue() != 0.0)
            return true;
        if (getFundNumber().trim().length() != 0)
            return true;
        if (getProductionPctSpl().doubleValue() != 0.0)
            return true;
        if (getMiscRptData1().trim().length() != 0)
            return true;
        if (getMiscRptData2().trim().length() != 0)
            return true;
        if (getCovPlanCode().trim().length() != 0)
            return true;
        if (getPolicyEffDate() != null)
            return true;
        if (getPremiumDueDate() != null)
            return true;
        if (getPctPaid().doubleValue() != 0.0)
            return true;
        if (getNumMonthsPaid().longValue() != 0)
            return true;
        if (getPctMonUseCode().trim().length() != 0)
            return true;
        if (getPremiumAmount().doubleValue() != 0.0)
            return true;
        if (getBasisAmount().doubleValue() != 0.0)
            return true;
        if (getPaymentSource().trim().length() != 0)
            return true;
        if (getBusinessCode().trim().length() != 0)
            return true;
        if (getCommRate().doubleValue() != 0.0)
            return true;
        if (getCommAmt().doubleValue() != 0.0)
            return true;
        if (getMemoCode().trim().length() != 0)
            return true;
        if (getSourceCode().trim().length() != 0)
            return true;
        if (getRptToStatmInd().trim().length() != 0)
            return true;
        if (getAdjEarningsInd().trim().length() != 0)
            return true;
        if (getEntryDefCode().trim().length() != 0)
            return true;
        if (getAmountPaid().doubleValue() != 0.0)
            return true;
        if (getAdvanceBasis().trim().length() != 0)
            return true;
        if (getPaymentFileCode().longValue() != 0)
            return true;
        if (getPaymentEffDate() != null)
            return true;
        if (getRevertCode().trim().length() != 0)
            return true;
        if (getPaymentAccount().trim().length() != 0)
            return true;
        if (getDuration().longValue() != 0)
            return true;
        if (getInsuredLastName().trim().length() != 0)
            return true;
        if (getPaymentMode().trim().length() != 0)
            return true;
        if (getAccountNumber().trim().length() != 0)
            return true;
        if (getIssueState().trim().length() != 0)
            return true;
        if (getPaidAgentNumber().trim().length() != 0)
            return true;
        if (getPaySubordAgent().trim().length() != 0)
            return true;
        if (getPaySubLevel().longValue() != 0)
            return true;
        if (getDeductOccurrence().longValue() != 0)
            return true;
        if (getPayoffOccurrence().longValue() != 0)
            return true;
        if (getBillingClientNum().trim().length() != 0)
            return true;
        if (getReferralFeeInd().trim().length() != 0)
            return true;
        if (getExpAllCalcRule().trim().length() != 0)
            return true;
        if (getPremiumCategory().trim().length() != 0)
            return true;
        if (getCheckDate() != null)
            return true;
        if (getCheckNumber().longValue() != 0)
            return true;
        if (getDebitCreditCode().trim().length() != 0)
            return true;
        if (getAcctgGenInd().trim().length() != 0)
            return true;
        if (getLineOfBusinessCode().trim().length() != 0)
            return true;
        if (getHoldCode().trim().length() != 0)
            return true;
        if (getCommissionMethod().trim().length() != 0)
            return true;
        if (getMarketGroupCode().trim().length() != 0)
            return true;
        if (getAgtPayRcCntInd().trim().length() != 0)
            return true;
        if (getTradePartIdNum().trim().length() != 0)
            return true;
        if (getClearinghouseName().trim().length() != 0)
            return true;
        if (getTradePrtCtlNum().trim().length() != 0)
            return true;
        if (getClearCtlNum().trim().length() != 0)
            return true;
        if (getDistCustAcctNum().trim().length() != 0)
            return true;
        if (getDistTrxIdNum().trim().length() != 0)
            return true;
        if (getApplCtlNum().trim().length() != 0)
            return true;
        if (getPlanEffDate() != null)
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
        if (getPostingDate() != null)
            return true;
        if (getDistributionAmount().doubleValue() != 0.0)
            return true;
        if (getTotalPostingAmount().doubleValue() != 0.0)
            return true;
        if (getPostingAmountSign().trim().length() != 0)
            return true;
        if (getDistributionSplit().longValue() != 0)
            return true;
        if (getDistributionRoundedInd().trim().length() != 0)
            return true;
        if (getDistTableId().trim().length() != 0)
            return true;
        if (getDebitCreditInd().trim().length() != 0)
            return true;
        if (getDistMemoCode().trim().length() != 0)
            return true;
        if (getSourceSystemCode().trim().length() != 0)
            return true;
        if (getDistributionAccessDate() != null)
            return true;
        if (getCompElementOrGroup().trim().length() != 0)
            return true;
        if (getProductOrGroup().trim().length() != 0)
            return true;
        if (getPostingControlNumber().longValue() != 0)
            return true;
        if (getDetailCompensationElement().trim().length() != 0)
            return true;
        if (getNonDistributionAccountId().trim().length() != 0)
            return true;
        if (getPayProcessInd().trim().length() != 0)
            return true;
        if (getPrimaryAccountInd().trim().length() != 0)
            return true;
        if (getRecordType().trim().length() != 0)
            return true;
        if (getVestingPercent().doubleValue() != 0.0)
            return true;
        if (getNumberOfLives().longValue() != 0)
            return true;
        if (getReceiverId().trim().length() != 0)
            return true;
        if (getStatementAgent().trim().length() != 0)
            return true;
        if (getPayRecordType().trim().length() != 0)
            return true;
        if (getAssigneeTaxId().trim().length() != 0)
            return true;
        if (getDecreaseTaxInc().trim().length() != 0)
            return true;
        if (getEarningsDirectionInd().trim().length() != 0)
            return true;
        if (getContraPremiumInd().trim().length() != 0)
            return true;
        if (getCommRteVarCdeA().trim().length() != 0)
            return true;
        if (getCommRteVarCdeB().trim().length() != 0)
            return true;
        if (getCommRteVarCdeC().trim().length() != 0)
            return true;
        if (getProductCode().trim().length() != 0)
            return true;
        if (getUpdateCheckAmtInd().trim().length() != 0)
            return true;
        if (getHeldIndicator().trim().length() != 0)
            return true;
        if (getLicenseErrorCode().trim().length() != 0)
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
     * Get the value of paidAgentId.
	 * @return the value of paidAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgentId
     */
    public String getPaidAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of paidAgentId.
	 * @param value the new value of paidAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgentId
     */
    public void setPaidAgentId(String value)
        throws CopyObjectException
    {
        validateString("paidAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(13, 21);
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
        setDate("processDate", 13, 21, value);
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(21, 29);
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
        setDate("effectiveDate", 21, 29, value);
    }
    
    /**
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(29, 44)).trim();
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
        replaceBytes(29, 44, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of coverageSeqNo.
	 * @return the value of coverageSeqNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageSeqNo
     */
    public String getCoverageSeqNo()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(44, 46)).trim();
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
        replaceBytes(44, 46, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of paidAgentLevel.
	 * @return the value of paidAgentLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgentLevel
     */
    public Long getPaidAgentLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(46, 48)));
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
        replaceBytes(46, 48, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of transId.
	 * @return the value of transId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTransId
     */
    public String getTransId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(48, 52)).trim();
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
        replaceBytes(48, 52, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of distribAgentId.
	 * @return the value of distribAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistribAgentId
     */
    public String getDistribAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(52, 62)).trim();
    }
    	
    /**
     * Set the value of distribAgentId.
	 * @param value the new value of distribAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistribAgentId
     */
    public void setDistribAgentId(String value)
        throws CopyObjectException
    {
        validateString("distribAgentId", 10, value);
        replaceBytes(52, 62, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of distribAcctId.
	 * @return the value of distribAcctId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistribAcctId
     */
    public String getDistribAcctId()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(62, 68)).trim();
    }
    	
    /**
     * Set the value of distribAcctId.
	 * @param value the new value of distribAcctId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistribAcctId
     */
    public void setDistribAcctId(String value)
        throws CopyObjectException
    {
        validateString("distribAcctId", 6, value);
        replaceBytes(62, 68, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of dateProcessed.
	 * @return the value of dateProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDateProcessed
     */
    public Long getDateProcessed()
    {
        return new Long(convertFromHost(Converter.SPACKED, 4, 0, getBytes(68, 72)));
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
        replaceBytes(68, 72, convertToHost(Converter.SPACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of timeProcessed.
	 * @return the value of timeProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeProcessed
     */
    public Long getTimeProcessed()
    {
        return new Long(convertFromHost(Converter.SPACKED, 4, 0, getBytes(72, 76)));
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
        replaceBytes(72, 76, convertToHost(Converter.SPACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of writAgtRoleCd.
	 * @return the value of writAgtRoleCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritAgtRoleCd
     */
    public String getWritAgtRoleCd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(76, 78)).trim();
    }
    	
    /**
     * Set the value of writAgtRoleCd.
	 * @param value the new value of writAgtRoleCd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWritAgtRoleCd
     */
    public void setWritAgtRoleCd(String value)
        throws CopyObjectException
    {
        validateString("writAgtRoleCd", 2, value);
        replaceBytes(76, 78, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of writingAgentId.
	 * @return the value of writingAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentId
     */
    public String getWritingAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(78, 88)).trim();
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
        replaceBytes(78, 88, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of writingAgentProf.
	 * @return the value of writingAgentProf.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWritingAgentProf
     */
    public String getWritingAgentProf()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(88, 91)).trim();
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
        replaceBytes(88, 91, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentNumberEarn.
	 * @return the value of agentNumberEarn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentNumberEarn
     */
    public String getAgentNumberEarn()
    {
        return convertFromHost(Converter.ALPHANUM, 13, 0, getBytes(91, 104)).trim();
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
        replaceBytes(91, 104, convertToHost(Converter.ALPHANUM, 13, 0, value));
    }
    
    /**
     * Get the value of origTrxCode.
	 * @return the value of origTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigTrxCode
     */
    public String getOrigTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(104, 108)).trim();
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
        replaceBytes(104, 108, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of payDescription.
	 * @return the value of payDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayDescription
     */
    public String getPayDescription()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(108, 208)).trim();
    }
    	
    /**
     * Set the value of payDescription.
	 * @param value the new value of payDescription.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayDescription
     */
    public void setPayDescription(String value)
        throws CopyObjectException
    {
        validateString("payDescription", 100, value);
        replaceBytes(108, 208, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of originatorCode.
	 * @return the value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginatorCode
     */
    public String getOriginatorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(208, 216)).trim();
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
        replaceBytes(208, 216, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of issueDate.
	 * @return the value of issueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueDate
     */
    public Date getIssueDate()
    {
        return getDate(216, 224);
    }
    	
    /**
     * Set the value of issueDate.
	 * @param value the new value of issueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueDate
     */
    public void setIssueDate(Date value)
        throws CopyObjectException
    {
        setDate("issueDate", 216, 224, value);
    }
    
    /**
     * Get the value of statCompanyCode.
	 * @return the value of statCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatCompanyCode
     */
    public String getStatCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(224, 227)).trim();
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
        replaceBytes(224, 227, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of distributorNumber.
	 * @return the value of distributorNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistributorNumber
     */
    public String getDistributorNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(227, 233)).trim();
    }
    	
    /**
     * Set the value of distributorNumber.
	 * @param value the new value of distributorNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistributorNumber
     */
    public void setDistributorNumber(String value)
        throws CopyObjectException
    {
        validateString("distributorNumber", 6, value);
        replaceBytes(227, 233, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(233, 239)).trim();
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
        replaceBytes(233, 239, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of advancePlanCode.
	 * @return the value of advancePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvancePlanCode
     */
    public String getAdvancePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(239, 245)).trim();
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
        replaceBytes(239, 245, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of retainedAmtOff.
	 * @return the value of retainedAmtOff.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRetainedAmtOff
     */
    public Double getRetainedAmtOff()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(245, 251)));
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
        replaceBytes(245, 251, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commCalcRule.
	 * @return the value of commCalcRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommCalcRule
     */
    public String getCommCalcRule()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(251, 252)).trim();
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
        replaceBytes(251, 252, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of fileCode.
	 * @return the value of fileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFileCode
     */
    public Long getFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(252, 255)));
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
        replaceBytes(252, 255, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of reversalCode.
	 * @return the value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalCode
     */
    public String getReversalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(255, 256)).trim();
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
        replaceBytes(255, 256, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentFileCode.
	 * @return the value of agentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentFileCode
     */
    public Long getAgentFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 5, 0, getBytes(256, 261)));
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
        replaceBytes(256, 261, convertToHost(Converter.SPACKED, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of producerGrpCode.
	 * @return the value of producerGrpCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGrpCode
     */
    public String getProducerGrpCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(261, 263)).trim();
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
        replaceBytes(261, 263, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commPercentSpl.
	 * @return the value of commPercentSpl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommPercentSpl
     */
    public Double getCommPercentSpl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(263, 266)));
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
        replaceBytes(263, 266, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of fundNumber.
	 * @return the value of fundNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFundNumber
     */
    public String getFundNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(266, 269)).trim();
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
        replaceBytes(266, 269, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of productionPctSpl.
	 * @return the value of productionPctSpl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPctSpl
     */
    public Double getProductionPctSpl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(269, 272)));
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
        replaceBytes(269, 272, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of miscRptData1.
	 * @return the value of miscRptData1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiscRptData1
     */
    public String getMiscRptData1()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(272, 282)).trim();
    }
    	
    /**
     * Set the value of miscRptData1.
	 * @param value the new value of miscRptData1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiscRptData1
     */
    public void setMiscRptData1(String value)
        throws CopyObjectException
    {
        validateString("miscRptData1", 10, value);
        replaceBytes(272, 282, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of miscRptData2.
	 * @return the value of miscRptData2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiscRptData2
     */
    public String getMiscRptData2()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(282, 292)).trim();
    }
    	
    /**
     * Set the value of miscRptData2.
	 * @param value the new value of miscRptData2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiscRptData2
     */
    public void setMiscRptData2(String value)
        throws CopyObjectException
    {
        validateString("miscRptData2", 10, value);
        replaceBytes(282, 292, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of covPlanCode.
	 * @return the value of covPlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovPlanCode
     */
    public String getCovPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(292, 298)).trim();
    }
    	
    /**
     * Set the value of covPlanCode.
	 * @param value the new value of covPlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovPlanCode
     */
    public void setCovPlanCode(String value)
        throws CopyObjectException
    {
        validateString("covPlanCode", 6, value);
        replaceBytes(292, 298, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of policyEffDate.
	 * @return the value of policyEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyEffDate
     */
    public Date getPolicyEffDate()
    {
        return getDate(298, 306);
    }
    	
    /**
     * Set the value of policyEffDate.
	 * @param value the new value of policyEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyEffDate
     */
    public void setPolicyEffDate(Date value)
        throws CopyObjectException
    {
        setDate("policyEffDate", 298, 306, value);
    }
    
    /**
     * Get the value of premiumDueDate.
	 * @return the value of premiumDueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumDueDate
     */
    public Date getPremiumDueDate()
    {
        return getDate(306, 314);
    }
    	
    /**
     * Set the value of premiumDueDate.
	 * @param value the new value of premiumDueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumDueDate
     */
    public void setPremiumDueDate(Date value)
        throws CopyObjectException
    {
        setDate("premiumDueDate", 306, 314, value);
    }
    
    /**
     * Get the value of pctPaid.
	 * @return the value of pctPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPctPaid
     */
    public Double getPctPaid()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(314, 317)));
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
        replaceBytes(314, 317, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of numMonthsPaid.
	 * @return the value of numMonthsPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumMonthsPaid
     */
    public Long getNumMonthsPaid()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(317, 320)));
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
        replaceBytes(317, 320, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of pctMonUseCode.
	 * @return the value of pctMonUseCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPctMonUseCode
     */
    public String getPctMonUseCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(320, 321)).trim();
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
        replaceBytes(320, 321, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of premiumAmount.
	 * @return the value of premiumAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumAmount
     */
    public Double getPremiumAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(321, 327)));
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
        replaceBytes(321, 327, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of basisAmount.
	 * @return the value of basisAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBasisAmount
     */
    public Double getBasisAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(327, 333)));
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
        replaceBytes(327, 333, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of paymentSource.
	 * @return the value of paymentSource.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentSource
     */
    public String getPaymentSource()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(333, 335)).trim();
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
        replaceBytes(333, 335, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of businessCode.
	 * @return the value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessCode
     */
    public String getBusinessCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(335, 337)).trim();
    }
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(String value)
        throws CopyObjectException
    {
        validateString("businessCode", 2, value);
        replaceBytes(335, 337, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRate.
	 * @return the value of commRate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRate
     */
    public Double getCommRate()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 5, getBytes(337, 343)));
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
        replaceBytes(337, 343, convertToHost(Converter.SPACKED, 6, 5, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commAmt.
	 * @return the value of commAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommAmt
     */
    public Double getCommAmt()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 3, getBytes(343, 349)));
    }
    	
    /**
     * Set the value of commAmt.
	 * @param value the new value of commAmt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommAmt
     */
    public void setCommAmt(Double value)
        throws CopyObjectException
    {
        validateDouble("commAmt", 6, 3, value);
        replaceBytes(343, 349, convertToHost(Converter.SPACKED, 6, 3, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of memoCode.
	 * @return the value of memoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMemoCode
     */
    public String getMemoCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(349, 351)).trim();
    }
    	
    /**
     * Set the value of memoCode.
	 * @param value the new value of memoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMemoCode
     */
    public void setMemoCode(String value)
        throws CopyObjectException
    {
        validateString("memoCode", 2, value);
        replaceBytes(349, 351, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of sourceCode.
	 * @return the value of sourceCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSourceCode
     */
    public String getSourceCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(351, 353)).trim();
    }
    	
    /**
     * Set the value of sourceCode.
	 * @param value the new value of sourceCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSourceCode
     */
    public void setSourceCode(String value)
        throws CopyObjectException
    {
        validateString("sourceCode", 2, value);
        replaceBytes(351, 353, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of rptToStatmInd.
	 * @return the value of rptToStatmInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRptToStatmInd
     */
    public String getRptToStatmInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(353, 354)).trim();
    }
    	
    /**
     * Set the value of rptToStatmInd.
	 * @param value the new value of rptToStatmInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRptToStatmInd
     */
    public void setRptToStatmInd(String value)
        throws CopyObjectException
    {
        validateString("rptToStatmInd", 1, value);
        replaceBytes(353, 354, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of adjEarningsInd.
	 * @return the value of adjEarningsInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdjEarningsInd
     */
    public String getAdjEarningsInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(354, 355)).trim();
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
        replaceBytes(354, 355, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of entryDefCode.
	 * @return the value of entryDefCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEntryDefCode
     */
    public String getEntryDefCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(355, 356)).trim();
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
        replaceBytes(355, 356, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of amountPaid.
	 * @return the value of amountPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmountPaid
     */
    public Double getAmountPaid()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(356, 362)));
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
        replaceBytes(356, 362, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advanceBasis.
	 * @return the value of advanceBasis.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceBasis
     */
    public String getAdvanceBasis()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(362, 363)).trim();
    }
    	
    /**
     * Set the value of advanceBasis.
	 * @param value the new value of advanceBasis.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceBasis
     */
    public void setAdvanceBasis(String value)
        throws CopyObjectException
    {
        validateString("advanceBasis", 1, value);
        replaceBytes(362, 363, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of paymentFileCode.
	 * @return the value of paymentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentFileCode
     */
    public Long getPaymentFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(363, 366)));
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
        replaceBytes(363, 366, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of paymentEffDate.
	 * @return the value of paymentEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentEffDate
     */
    public Date getPaymentEffDate()
    {
        return getDate(366, 374);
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
        setDate("paymentEffDate", 366, 374, value);
    }
    
    /**
     * Get the value of revertCode.
	 * @return the value of revertCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertCode
     */
    public String getRevertCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(374, 375)).trim();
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
        replaceBytes(374, 375, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of paymentAccount.
	 * @return the value of paymentAccount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentAccount
     */
    public String getPaymentAccount()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(375, 377)).trim();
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
        replaceBytes(375, 377, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of duration.
	 * @return the value of duration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDuration
     */
    public Long getDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(377, 379)));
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
        replaceBytes(377, 379, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of insuredLastName.
	 * @return the value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredLastName
     */
    public String getInsuredLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(379, 414)).trim();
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
        replaceBytes(379, 414, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of paymentMode.
	 * @return the value of paymentMode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentMode
     */
    public String getPaymentMode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(414, 416)).trim();
    }
    	
    /**
     * Set the value of paymentMode.
	 * @param value the new value of paymentMode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentMode
     */
    public void setPaymentMode(String value)
        throws CopyObjectException
    {
        validateString("paymentMode", 2, value);
        replaceBytes(414, 416, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of accountNumber.
	 * @return the value of accountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountNumber
     */
    public String getAccountNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(416, 436)).trim();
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
        replaceBytes(416, 436, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of issueState.
	 * @return the value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueState
     */
    public String getIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(436, 439)).trim();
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
        replaceBytes(436, 439, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of paidAgentNumber.
	 * @return the value of paidAgentNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgentNumber
     */
    public String getPaidAgentNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 13, 0, getBytes(439, 452)).trim();
    }
    	
    /**
     * Set the value of paidAgentNumber.
	 * @param value the new value of paidAgentNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgentNumber
     */
    public void setPaidAgentNumber(String value)
        throws CopyObjectException
    {
        validateString("paidAgentNumber", 13, value);
        replaceBytes(439, 452, convertToHost(Converter.ALPHANUM, 13, 0, value));
    }
    
    /**
     * Get the value of paySubordAgent.
	 * @return the value of paySubordAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaySubordAgent
     */
    public String getPaySubordAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 13, 0, getBytes(452, 465)).trim();
    }
    	
    /**
     * Set the value of paySubordAgent.
	 * @param value the new value of paySubordAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaySubordAgent
     */
    public void setPaySubordAgent(String value)
        throws CopyObjectException
    {
        validateString("paySubordAgent", 13, value);
        replaceBytes(452, 465, convertToHost(Converter.ALPHANUM, 13, 0, value));
    }
    
    /**
     * Get the value of paySubLevel.
	 * @return the value of paySubLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaySubLevel
     */
    public Long getPaySubLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(465, 467)));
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
        replaceBytes(465, 467, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of deductOccurrence.
	 * @return the value of deductOccurrence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeductOccurrence
     */
    public Long getDeductOccurrence()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(467, 469)));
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
        replaceBytes(467, 469, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of payoffOccurrence.
	 * @return the value of payoffOccurrence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayoffOccurrence
     */
    public Long getPayoffOccurrence()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(469, 471)));
    }
    	
    /**
     * Set the value of payoffOccurrence.
	 * @param value the new value of payoffOccurrence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayoffOccurrence
     */
    public void setPayoffOccurrence(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("payoffOccurrence", 2, 0, value);
        replaceBytes(469, 471, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of billingClientNum.
	 * @return the value of billingClientNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingClientNum
     */
    public String getBillingClientNum()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(471, 486)).trim();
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
        replaceBytes(471, 486, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of referralFeeInd.
	 * @return the value of referralFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferralFeeInd
     */
    public String getReferralFeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(486, 487)).trim();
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
        replaceBytes(486, 487, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of expAllCalcRule.
	 * @return the value of expAllCalcRule.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpAllCalcRule
     */
    public String getExpAllCalcRule()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(487, 488)).trim();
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
        replaceBytes(487, 488, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of premiumCategory.
	 * @return the value of premiumCategory.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumCategory
     */
    public String getPremiumCategory()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(488, 489)).trim();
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
        replaceBytes(488, 489, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of checkDate.
	 * @return the value of checkDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCheckDate
     */
    public Date getCheckDate()
    {
        return getDate(489, 497);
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
        setDate("checkDate", 489, 497, value);
    }
    
    /**
     * Get the value of checkNumber.
	 * @return the value of checkNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCheckNumber
     */
    public Long getCheckNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 6, 0, getBytes(497, 503)));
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
        replaceBytes(497, 503, convertToHost(Converter.NUMERIC, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of debitCreditCode.
	 * @return the value of debitCreditCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebitCreditCode
     */
    public String getDebitCreditCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(503, 504)).trim();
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
        replaceBytes(503, 504, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of acctgGenInd.
	 * @return the value of acctgGenInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAcctgGenInd
     */
    public String getAcctgGenInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(504, 505)).trim();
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
        replaceBytes(504, 505, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lineOfBusinessCode.
	 * @return the value of lineOfBusinessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLineOfBusinessCode
     */
    public String getLineOfBusinessCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(505, 508)).trim();
    }
    	
    /**
     * Set the value of lineOfBusinessCode.
	 * @param value the new value of lineOfBusinessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLineOfBusinessCode
     */
    public void setLineOfBusinessCode(String value)
        throws CopyObjectException
    {
        validateString("lineOfBusinessCode", 3, value);
        replaceBytes(505, 508, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of holdCode.
	 * @return the value of holdCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHoldCode
     */
    public String getHoldCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(508, 509)).trim();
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
        replaceBytes(508, 509, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionMethod.
	 * @return the value of commissionMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionMethod
     */
    public String getCommissionMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(509, 510)).trim();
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
        replaceBytes(509, 510, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of marketGroupCode.
	 * @return the value of marketGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMarketGroupCode
     */
    public String getMarketGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(510, 515)).trim();
    }
    	
    /**
     * Set the value of marketGroupCode.
	 * @param value the new value of marketGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMarketGroupCode
     */
    public void setMarketGroupCode(String value)
        throws CopyObjectException
    {
        validateString("marketGroupCode", 5, value);
        replaceBytes(510, 515, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of agtPayRcCntInd.
	 * @return the value of agtPayRcCntInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgtPayRcCntInd
     */
    public String getAgtPayRcCntInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(515, 516)).trim();
    }
    	
    /**
     * Set the value of agtPayRcCntInd.
	 * @param value the new value of agtPayRcCntInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgtPayRcCntInd
     */
    public void setAgtPayRcCntInd(String value)
        throws CopyObjectException
    {
        validateString("agtPayRcCntInd", 1, value);
        replaceBytes(515, 516, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of tradePartIdNum.
	 * @return the value of tradePartIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartIdNum
     */
    public String getTradePartIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(516, 536)).trim();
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
        replaceBytes(516, 536, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of clearinghouseName.
	 * @return the value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseName
     */
    public String getClearinghouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(536, 566)).trim();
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
        replaceBytes(536, 566, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of tradePrtCtlNum.
	 * @return the value of tradePrtCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePrtCtlNum
     */
    public String getTradePrtCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(566, 596)).trim();
    }
    	
    /**
     * Set the value of tradePrtCtlNum.
	 * @param value the new value of tradePrtCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePrtCtlNum
     */
    public void setTradePrtCtlNum(String value)
        throws CopyObjectException
    {
        validateString("tradePrtCtlNum", 30, value);
        replaceBytes(566, 596, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of clearCtlNum.
	 * @return the value of clearCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearCtlNum
     */
    public String getClearCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(596, 626)).trim();
    }
    	
    /**
     * Set the value of clearCtlNum.
	 * @param value the new value of clearCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearCtlNum
     */
    public void setClearCtlNum(String value)
        throws CopyObjectException
    {
        validateString("clearCtlNum", 30, value);
        replaceBytes(596, 626, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distCustAcctNum.
	 * @return the value of distCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistCustAcctNum
     */
    public String getDistCustAcctNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(626, 656)).trim();
    }
    	
    /**
     * Set the value of distCustAcctNum.
	 * @param value the new value of distCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistCustAcctNum
     */
    public void setDistCustAcctNum(String value)
        throws CopyObjectException
    {
        validateString("distCustAcctNum", 30, value);
        replaceBytes(626, 656, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distTrxIdNum.
	 * @return the value of distTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistTrxIdNum
     */
    public String getDistTrxIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(656, 686)).trim();
    }
    	
    /**
     * Set the value of distTrxIdNum.
	 * @param value the new value of distTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistTrxIdNum
     */
    public void setDistTrxIdNum(String value)
        throws CopyObjectException
    {
        validateString("distTrxIdNum", 30, value);
        replaceBytes(656, 686, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of applCtlNum.
	 * @return the value of applCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplCtlNum
     */
    public String getApplCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(686, 706)).trim();
    }
    	
    /**
     * Set the value of applCtlNum.
	 * @param value the new value of applCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getApplCtlNum
     */
    public void setApplCtlNum(String value)
        throws CopyObjectException
    {
        validateString("applCtlNum", 20, value);
        replaceBytes(686, 706, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of planEffDate.
	 * @return the value of planEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanEffDate
     */
    public Date getPlanEffDate()
    {
        return getDate(706, 714);
    }
    	
    /**
     * Set the value of planEffDate.
	 * @param value the new value of planEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanEffDate
     */
    public void setPlanEffDate(Date value)
        throws CopyObjectException
    {
        setDate("planEffDate", 706, 714, value);
    }
    
    /**
     * Get the value of underAcceptDate.
	 * @return the value of underAcceptDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUnderAcceptDate
     */
    public Date getUnderAcceptDate()
    {
        return getDate(714, 722);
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
        setDate("underAcceptDate", 714, 722, value);
    }
    
    /**
     * Get the value of planName.
	 * @return the value of planName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanName
     */
    public String getPlanName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(722, 802)).trim();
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
        replaceBytes(722, 802, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of planStateCode.
	 * @return the value of planStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanStateCode
     */
    public String getPlanStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(802, 805)).trim();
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
        replaceBytes(802, 805, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of commOptionCode.
	 * @return the value of commOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOptionCode
     */
    public String getCommOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(805, 809)).trim();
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
        replaceBytes(805, 809, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of bandedTotPrem.
	 * @return the value of bandedTotPrem.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBandedTotPrem
     */
    public Double getBandedTotPrem()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(809, 815)));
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
        replaceBytes(809, 815, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of admnClassCode.
	 * @return the value of admnClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdmnClassCode
     */
    public String getAdmnClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(815, 817)).trim();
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
        replaceBytes(815, 817, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of admnPostNumber.
	 * @return the value of admnPostNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdmnPostNumber
     */
    public String getAdmnPostNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(817, 829)).trim();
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
        replaceBytes(817, 829, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of regionNumber.
	 * @return the value of regionNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionNumber
     */
    public String getRegionNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(829, 834)).trim();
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
        replaceBytes(829, 834, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of waccIndicator.
	 * @return the value of waccIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWaccIndicator
     */
    public String getWaccIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(834, 835)).trim();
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
        replaceBytes(834, 835, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of contractType.
	 * @return the value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractType
     */
    public String getContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(835, 841)).trim();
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
        replaceBytes(835, 841, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of billingIndicator.
	 * @return the value of billingIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingIndicator
     */
    public String getBillingIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(841, 842)).trim();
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
        replaceBytes(841, 842, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ficaInd.
	 * @return the value of ficaInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFicaInd
     */
    public String getFicaInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(842, 843)).trim();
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
        replaceBytes(842, 843, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of translNumber.
	 * @return the value of translNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTranslNumber
     */
    public String getTranslNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(843, 853)).trim();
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
        replaceBytes(843, 853, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of planId.
	 * @return the value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanId
     */
    public String getPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(853, 868)).trim();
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
        replaceBytes(853, 868, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of planFirstPremDt.
	 * @return the value of planFirstPremDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanFirstPremDt
     */
    public Date getPlanFirstPremDt()
    {
        return getDate(868, 876);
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
        setDate("planFirstPremDt", 868, 876, value);
    }
    
    /**
     * Get the value of ten35Ind.
	 * @return the value of ten35Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTen35Ind
     */
    public String getTen35Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(876, 877)).trim();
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
        replaceBytes(876, 877, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of productType.
	 * @return the value of productType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductType
     */
    public String getProductType()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(877, 887)).trim();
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
        replaceBytes(877, 887, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of positionTypeInd.
	 * @return the value of positionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeInd
     */
    public String getPositionTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(887, 889)).trim();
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
        replaceBytes(887, 889, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of postingDate.
	 * @return the value of postingDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPostingDate
     */
    public Date getPostingDate()
    {
        return getDate(889, 897);
    }
    	
    /**
     * Set the value of postingDate.
	 * @param value the new value of postingDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPostingDate
     */
    public void setPostingDate(Date value)
        throws CopyObjectException
    {
        setDate("postingDate", 889, 897, value);
    }
    
    /**
     * Get the value of distributionAmount.
	 * @return the value of distributionAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistributionAmount
     */
    public Double getDistributionAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(897, 903)));
    }
    	
    /**
     * Set the value of distributionAmount.
	 * @param value the new value of distributionAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistributionAmount
     */
    public void setDistributionAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("distributionAmount", 6, 2, value);
        replaceBytes(897, 903, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of totalPostingAmount.
	 * @return the value of totalPostingAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalPostingAmount
     */
    public Double getTotalPostingAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(903, 909)));
    }
    	
    /**
     * Set the value of totalPostingAmount.
	 * @param value the new value of totalPostingAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalPostingAmount
     */
    public void setTotalPostingAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("totalPostingAmount", 6, 2, value);
        replaceBytes(903, 909, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of postingAmountSign.
	 * @return the value of postingAmountSign.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPostingAmountSign
     */
    public String getPostingAmountSign()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(909, 910)).trim();
    }
    	
    /**
     * Set the value of postingAmountSign.
	 * @param value the new value of postingAmountSign.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPostingAmountSign
     */
    public void setPostingAmountSign(String value)
        throws CopyObjectException
    {
        validateString("postingAmountSign", 1, value);
        replaceBytes(909, 910, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of distributionSplit.
	 * @return the value of distributionSplit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistributionSplit
     */
    public Long getDistributionSplit()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(910, 913)));
    }
    	
    /**
     * Set the value of distributionSplit.
	 * @param value the new value of distributionSplit.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistributionSplit
     */
    public void setDistributionSplit(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("distributionSplit", 3, 0, value);
        replaceBytes(910, 913, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of distributionRoundedInd.
	 * @return the value of distributionRoundedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistributionRoundedInd
     */
    public String getDistributionRoundedInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(913, 914)).trim();
    }
    	
    /**
     * Set the value of distributionRoundedInd.
	 * @param value the new value of distributionRoundedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistributionRoundedInd
     */
    public void setDistributionRoundedInd(String value)
        throws CopyObjectException
    {
        validateString("distributionRoundedInd", 1, value);
        replaceBytes(913, 914, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of distTableId.
	 * @return the value of distTableId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistTableId
     */
    public String getDistTableId()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(914, 917)).trim();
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
        replaceBytes(914, 917, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of debitCreditInd.
	 * @return the value of debitCreditInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebitCreditInd
     */
    public String getDebitCreditInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(917, 918)).trim();
    }
    	
    /**
     * Set the value of debitCreditInd.
	 * @param value the new value of debitCreditInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebitCreditInd
     */
    public void setDebitCreditInd(String value)
        throws CopyObjectException
    {
        validateString("debitCreditInd", 1, value);
        replaceBytes(917, 918, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of distMemoCode.
	 * @return the value of distMemoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistMemoCode
     */
    public String getDistMemoCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(918, 920)).trim();
    }
    	
    /**
     * Set the value of distMemoCode.
	 * @param value the new value of distMemoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistMemoCode
     */
    public void setDistMemoCode(String value)
        throws CopyObjectException
    {
        validateString("distMemoCode", 2, value);
        replaceBytes(918, 920, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of sourceSystemCode.
	 * @return the value of sourceSystemCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSourceSystemCode
     */
    public String getSourceSystemCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(920, 922)).trim();
    }
    	
    /**
     * Set the value of sourceSystemCode.
	 * @param value the new value of sourceSystemCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSourceSystemCode
     */
    public void setSourceSystemCode(String value)
        throws CopyObjectException
    {
        validateString("sourceSystemCode", 2, value);
        replaceBytes(920, 922, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of distributionAccessDate.
	 * @return the value of distributionAccessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistributionAccessDate
     */
    public Date getDistributionAccessDate()
    {
        return getDate(922, 930);
    }
    	
    /**
     * Set the value of distributionAccessDate.
	 * @param value the new value of distributionAccessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistributionAccessDate
     */
    public void setDistributionAccessDate(Date value)
        throws CopyObjectException
    {
        setDate("distributionAccessDate", 922, 930, value);
    }
    
    /**
     * Get the value of compElementOrGroup.
	 * @return the value of compElementOrGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompElementOrGroup
     */
    public String getCompElementOrGroup()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(930, 936)).trim();
    }
    	
    /**
     * Set the value of compElementOrGroup.
	 * @param value the new value of compElementOrGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompElementOrGroup
     */
    public void setCompElementOrGroup(String value)
        throws CopyObjectException
    {
        validateString("compElementOrGroup", 6, value);
        replaceBytes(930, 936, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of productOrGroup.
	 * @return the value of productOrGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductOrGroup
     */
    public String getProductOrGroup()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(936, 944)).trim();
    }
    	
    /**
     * Set the value of productOrGroup.
	 * @param value the new value of productOrGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductOrGroup
     */
    public void setProductOrGroup(String value)
        throws CopyObjectException
    {
        validateString("productOrGroup", 8, value);
        replaceBytes(936, 944, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of postingControlNumber.
	 * @return the value of postingControlNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPostingControlNumber
     */
    public Long getPostingControlNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 6, 0, getBytes(944, 950)));
    }
    	
    /**
     * Set the value of postingControlNumber.
	 * @param value the new value of postingControlNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPostingControlNumber
     */
    public void setPostingControlNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("postingControlNumber", 6, 0, value);
        replaceBytes(944, 950, convertToHost(Converter.NUMERIC, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of detailCompensationElement.
	 * @return the value of detailCompensationElement.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDetailCompensationElement
     */
    public String getDetailCompensationElement()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(950, 956)).trim();
    }
    	
    /**
     * Set the value of detailCompensationElement.
	 * @param value the new value of detailCompensationElement.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDetailCompensationElement
     */
    public void setDetailCompensationElement(String value)
        throws CopyObjectException
    {
        validateString("detailCompensationElement", 6, value);
        replaceBytes(950, 956, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of nonDistributionAccountId.
	 * @return the value of nonDistributionAccountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonDistributionAccountId
     */
    public String getNonDistributionAccountId()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(956, 962)).trim();
    }
    	
    /**
     * Set the value of nonDistributionAccountId.
	 * @param value the new value of nonDistributionAccountId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNonDistributionAccountId
     */
    public void setNonDistributionAccountId(String value)
        throws CopyObjectException
    {
        validateString("nonDistributionAccountId", 6, value);
        replaceBytes(956, 962, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of payProcessInd.
	 * @return the value of payProcessInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayProcessInd
     */
    public String getPayProcessInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(962, 963)).trim();
    }
    	
    /**
     * Set the value of payProcessInd.
	 * @param value the new value of payProcessInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayProcessInd
     */
    public void setPayProcessInd(String value)
        throws CopyObjectException
    {
        validateString("payProcessInd", 1, value);
        replaceBytes(962, 963, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of primaryAccountInd.
	 * @return the value of primaryAccountInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrimaryAccountInd
     */
    public String getPrimaryAccountInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(963, 964)).trim();
    }
    	
    /**
     * Set the value of primaryAccountInd.
	 * @param value the new value of primaryAccountInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrimaryAccountInd
     */
    public void setPrimaryAccountInd(String value)
        throws CopyObjectException
    {
        validateString("primaryAccountInd", 1, value);
        replaceBytes(963, 964, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public String getRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(964, 965)).trim();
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
        replaceBytes(964, 965, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of vestingPercent.
	 * @return the value of vestingPercent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setVestingPercent
     */
    public Double getVestingPercent()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 3, getBytes(965, 971)));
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
        replaceBytes(965, 971, convertToHost(Converter.SPACKED, 6, 3, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of numberOfLives.
	 * @return the value of numberOfLives.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfLives
     */
    public Long getNumberOfLives()
    {
        return new Long(convertFromHost(Converter.SPACKED, 4, 0, getBytes(971, 975)));
    }
    	
    /**
     * Set the value of numberOfLives.
	 * @param value the new value of numberOfLives.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfLives
     */
    public void setNumberOfLives(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfLives", 4, 0, value);
        replaceBytes(971, 975, convertToHost(Converter.SPACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of receiverId.
	 * @return the value of receiverId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReceiverId
     */
    public String getReceiverId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(975, 985)).trim();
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
        replaceBytes(975, 985, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of statementAgent.
	 * @return the value of statementAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatementAgent
     */
    public String getStatementAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(985, 995)).trim();
    }
    	
    /**
     * Set the value of statementAgent.
	 * @param value the new value of statementAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatementAgent
     */
    public void setStatementAgent(String value)
        throws CopyObjectException
    {
        validateString("statementAgent", 10, value);
        replaceBytes(985, 995, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of payRecordType.
	 * @return the value of payRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayRecordType
     */
    public String getPayRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(995, 996)).trim();
    }
    	
    /**
     * Set the value of payRecordType.
	 * @param value the new value of payRecordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayRecordType
     */
    public void setPayRecordType(String value)
        throws CopyObjectException
    {
        validateString("payRecordType", 1, value);
        replaceBytes(995, 996, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of assigneeTaxId.
	 * @return the value of assigneeTaxId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssigneeTaxId
     */
    public String getAssigneeTaxId()
    {
        return convertFromHost(Converter.ALPHANUM, 16, 0, getBytes(996, 1012)).trim();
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
        replaceBytes(996, 1012, convertToHost(Converter.ALPHANUM, 16, 0, value));
    }
    
    /**
     * Get the value of decreaseTaxInc.
	 * @return the value of decreaseTaxInc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDecreaseTaxInc
     */
    public String getDecreaseTaxInc()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1012, 1013)).trim();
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
        replaceBytes(1012, 1013, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of earningsDirectionInd.
	 * @return the value of earningsDirectionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEarningsDirectionInd
     */
    public String getEarningsDirectionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1013, 1014)).trim();
    }
    	
    /**
     * Set the value of earningsDirectionInd.
	 * @param value the new value of earningsDirectionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEarningsDirectionInd
     */
    public void setEarningsDirectionInd(String value)
        throws CopyObjectException
    {
        validateString("earningsDirectionInd", 1, value);
        replaceBytes(1013, 1014, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of contraPremiumInd.
	 * @return the value of contraPremiumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContraPremiumInd
     */
    public String getContraPremiumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1014, 1015)).trim();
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
        replaceBytes(1014, 1015, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commRteVarCdeA.
	 * @return the value of commRteVarCdeA.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRteVarCdeA
     */
    public String getCommRteVarCdeA()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1015, 1017)).trim();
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
        replaceBytes(1015, 1017, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRteVarCdeB.
	 * @return the value of commRteVarCdeB.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRteVarCdeB
     */
    public String getCommRteVarCdeB()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1017, 1019)).trim();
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
        replaceBytes(1017, 1019, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRteVarCdeC.
	 * @return the value of commRteVarCdeC.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRteVarCdeC
     */
    public String getCommRteVarCdeC()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1019, 1021)).trim();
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
        replaceBytes(1019, 1021, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of productCode.
	 * @return the value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductCode
     */
    public String getProductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(1021, 1023)).trim();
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
        replaceBytes(1021, 1023, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of updateCheckAmtInd.
	 * @return the value of updateCheckAmtInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUpdateCheckAmtInd
     */
    public String getUpdateCheckAmtInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1023, 1024)).trim();
    }
    	
    /**
     * Set the value of updateCheckAmtInd.
	 * @param value the new value of updateCheckAmtInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUpdateCheckAmtInd
     */
    public void setUpdateCheckAmtInd(String value)
        throws CopyObjectException
    {
        validateString("updateCheckAmtInd", 1, value);
        replaceBytes(1023, 1024, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of heldIndicator.
	 * @return the value of heldIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHeldIndicator
     */
    public String getHeldIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1024, 1025)).trim();
    }
    	
    /**
     * Set the value of heldIndicator.
	 * @param value the new value of heldIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHeldIndicator
     */
    public void setHeldIndicator(String value)
        throws CopyObjectException
    {
        validateString("heldIndicator", 1, value);
        replaceBytes(1024, 1025, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licenseErrorCode.
	 * @return the value of licenseErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseErrorCode
     */
    public String getLicenseErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(1025, 1029)).trim();
    }
    	
    /**
     * Set the value of licenseErrorCode.
	 * @param value the new value of licenseErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseErrorCode
     */
    public void setLicenseErrorCode(String value)
        throws CopyObjectException
    {
        validateString("licenseErrorCode", 4, value);
        replaceBytes(1025, 1029, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of nsfIndicator.
	 * @return the value of nsfIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNsfIndicator
     */
    public String getNsfIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(1029, 1030)).trim();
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
        replaceBytes(1029, 1030, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "PaidAgentId", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "CoverageSeqNo", detailList);
        addDetail(prefix, "PaidAgentLevel", detailList);
        addDetail(prefix, "TransId", detailList);
        addDetail(prefix, "DistribAgentId", detailList);
        addDetail(prefix, "DistribAcctId", detailList);
        addDetail(prefix, "DateProcessed", detailList);
        addDetail(prefix, "TimeProcessed", detailList);
        addDetail(prefix, "WritAgtRoleCd", detailList);
        addDetail(prefix, "WritingAgentId", detailList);
        addDetail(prefix, "WritingAgentProf", detailList);
        addDetail(prefix, "AgentNumberEarn", detailList);
        addDetail(prefix, "OrigTrxCode", detailList);
        addDetail(prefix, "PayDescription", detailList);
        addDetail(prefix, "OriginatorCode", detailList);
        addDetail(prefix, "IssueDate", detailList);
        addDetail(prefix, "StatCompanyCode", detailList);
        addDetail(prefix, "DistributorNumber", detailList);
        addDetail(prefix, "AgencyNumber", detailList);
        addDetail(prefix, "AdvancePlanCode", detailList);
        addDetail(prefix, "RetainedAmtOff", detailList);
        addDetail(prefix, "CommCalcRule", detailList);
        addDetail(prefix, "FileCode", detailList);
        addDetail(prefix, "ReversalCode", detailList);
        addDetail(prefix, "AgentFileCode", detailList);
        addDetail(prefix, "ProducerGrpCode", detailList);
        addDetail(prefix, "CommPercentSpl", detailList);
        addDetail(prefix, "FundNumber", detailList);
        addDetail(prefix, "ProductionPctSpl", detailList);
        addDetail(prefix, "MiscRptData1", detailList);
        addDetail(prefix, "MiscRptData2", detailList);
        addDetail(prefix, "CovPlanCode", detailList);
        addDetail(prefix, "PolicyEffDate", detailList);
        addDetail(prefix, "PremiumDueDate", detailList);
        addDetail(prefix, "PctPaid", detailList);
        addDetail(prefix, "NumMonthsPaid", detailList);
        addDetail(prefix, "PctMonUseCode", detailList);
        addDetail(prefix, "PremiumAmount", detailList);
        addDetail(prefix, "BasisAmount", detailList);
        addDetail(prefix, "PaymentSource", detailList);
        addDetail(prefix, "BusinessCode", detailList);
        addDetail(prefix, "CommRate", detailList);
        addDetail(prefix, "CommAmt", detailList);
        addDetail(prefix, "MemoCode", detailList);
        addDetail(prefix, "SourceCode", detailList);
        addDetail(prefix, "RptToStatmInd", detailList);
        addDetail(prefix, "AdjEarningsInd", detailList);
        addDetail(prefix, "EntryDefCode", detailList);
        addDetail(prefix, "AmountPaid", detailList);
        addDetail(prefix, "AdvanceBasis", detailList);
        addDetail(prefix, "PaymentFileCode", detailList);
        addDetail(prefix, "PaymentEffDate", detailList);
        addDetail(prefix, "RevertCode", detailList);
        addDetail(prefix, "PaymentAccount", detailList);
        addDetail(prefix, "Duration", detailList);
        addDetail(prefix, "InsuredLastName", detailList);
        addDetail(prefix, "PaymentMode", detailList);
        addDetail(prefix, "AccountNumber", detailList);
        addDetail(prefix, "IssueState", detailList);
        addDetail(prefix, "PaidAgentNumber", detailList);
        addDetail(prefix, "PaySubordAgent", detailList);
        addDetail(prefix, "PaySubLevel", detailList);
        addDetail(prefix, "DeductOccurrence", detailList);
        addDetail(prefix, "PayoffOccurrence", detailList);
        addDetail(prefix, "BillingClientNum", detailList);
        addDetail(prefix, "ReferralFeeInd", detailList);
        addDetail(prefix, "ExpAllCalcRule", detailList);
        addDetail(prefix, "PremiumCategory", detailList);
        addDetail(prefix, "CheckDate", detailList);
        addDetail(prefix, "CheckNumber", detailList);
        addDetail(prefix, "DebitCreditCode", detailList);
        addDetail(prefix, "AcctgGenInd", detailList);
        addDetail(prefix, "LineOfBusinessCode", detailList);
        addDetail(prefix, "HoldCode", detailList);
        addDetail(prefix, "CommissionMethod", detailList);
        addDetail(prefix, "MarketGroupCode", detailList);
        addDetail(prefix, "AgtPayRcCntInd", detailList);
        addDetail(prefix, "TradePartIdNum", detailList);
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "TradePrtCtlNum", detailList);
        addDetail(prefix, "ClearCtlNum", detailList);
        addDetail(prefix, "DistCustAcctNum", detailList);
        addDetail(prefix, "DistTrxIdNum", detailList);
        addDetail(prefix, "ApplCtlNum", detailList);
        addDetail(prefix, "PlanEffDate", detailList);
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
        addDetail(prefix, "FicaInd", detailList);
        addDetail(prefix, "TranslNumber", detailList);
        addDetail(prefix, "PlanId", detailList);
        addDetail(prefix, "PlanFirstPremDt", detailList);
        addDetail(prefix, "Ten35Ind", detailList);
        addDetail(prefix, "ProductType", detailList);
        addDetail(prefix, "PositionTypeInd", detailList);
        addDetail(prefix, "PostingDate", detailList);
        addDetail(prefix, "DistributionAmount", detailList);
        addDetail(prefix, "TotalPostingAmount", detailList);
        addDetail(prefix, "PostingAmountSign", detailList);
        addDetail(prefix, "DistributionSplit", detailList);
        addDetail(prefix, "DistributionRoundedInd", detailList);
        addDetail(prefix, "DistTableId", detailList);
        addDetail(prefix, "DebitCreditInd", detailList);
        addDetail(prefix, "DistMemoCode", detailList);
        addDetail(prefix, "SourceSystemCode", detailList);
        addDetail(prefix, "DistributionAccessDate", detailList);
        addDetail(prefix, "CompElementOrGroup", detailList);
        addDetail(prefix, "ProductOrGroup", detailList);
        addDetail(prefix, "PostingControlNumber", detailList);
        addDetail(prefix, "DetailCompensationElement", detailList);
        addDetail(prefix, "NonDistributionAccountId", detailList);
        addDetail(prefix, "PayProcessInd", detailList);
        addDetail(prefix, "PrimaryAccountInd", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "VestingPercent", detailList);
        addDetail(prefix, "NumberOfLives", detailList);
        addDetail(prefix, "ReceiverId", detailList);
        addDetail(prefix, "StatementAgent", detailList);
        addDetail(prefix, "PayRecordType", detailList);
        addDetail(prefix, "AssigneeTaxId", detailList);
        addDetail(prefix, "DecreaseTaxInc", detailList);
        addDetail(prefix, "EarningsDirectionInd", detailList);
        addDetail(prefix, "ContraPremiumInd", detailList);
        addDetail(prefix, "CommRteVarCdeA", detailList);
        addDetail(prefix, "CommRteVarCdeB", detailList);
        addDetail(prefix, "CommRteVarCdeC", detailList);
        addDetail(prefix, "ProductCode", detailList);
        addDetail(prefix, "UpdateCheckAmtInd", detailList);
        addDetail(prefix, "HeldIndicator", detailList);
        addDetail(prefix, "LicenseErrorCode", detailList);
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
        builder.append("PaidAgentId", getPaidAgentId());
        builder.append("ProcessDate", getProcessDate());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("CoverageSeqNo", getCoverageSeqNo());
        builder.append("PaidAgentLevel", getPaidAgentLevel());
        builder.append("TransId", getTransId());
        builder.append("DistribAgentId", getDistribAgentId());
        builder.append("DistribAcctId", getDistribAcctId());
        builder.append("DateProcessed", getDateProcessed());
        builder.append("TimeProcessed", getTimeProcessed());
        builder.append("WritAgtRoleCd", getWritAgtRoleCd());
        builder.append("WritingAgentId", getWritingAgentId());
        builder.append("WritingAgentProf", getWritingAgentProf());
        builder.append("AgentNumberEarn", getAgentNumberEarn());
        builder.append("OrigTrxCode", getOrigTrxCode());
        builder.append("PayDescription", getPayDescription());
        builder.append("OriginatorCode", getOriginatorCode());
        builder.append("IssueDate", getIssueDate());
        builder.append("StatCompanyCode", getStatCompanyCode());
        builder.append("DistributorNumber", getDistributorNumber());
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("AdvancePlanCode", getAdvancePlanCode());
        builder.append("RetainedAmtOff", getRetainedAmtOff());
        builder.append("CommCalcRule", getCommCalcRule());
        builder.append("FileCode", getFileCode());
        builder.append("ReversalCode", getReversalCode());
        builder.append("AgentFileCode", getAgentFileCode());
        builder.append("ProducerGrpCode", getProducerGrpCode());
        builder.append("CommPercentSpl", getCommPercentSpl());
        builder.append("FundNumber", getFundNumber());
        builder.append("ProductionPctSpl", getProductionPctSpl());
        builder.append("MiscRptData1", getMiscRptData1());
        builder.append("MiscRptData2", getMiscRptData2());
        builder.append("CovPlanCode", getCovPlanCode());
        builder.append("PolicyEffDate", getPolicyEffDate());
        builder.append("PremiumDueDate", getPremiumDueDate());
        builder.append("PctPaid", getPctPaid());
        builder.append("NumMonthsPaid", getNumMonthsPaid());
        builder.append("PctMonUseCode", getPctMonUseCode());
        builder.append("PremiumAmount", getPremiumAmount());
        builder.append("BasisAmount", getBasisAmount());
        builder.append("PaymentSource", getPaymentSource());
        builder.append("BusinessCode", getBusinessCode());
        builder.append("CommRate", getCommRate());
        builder.append("CommAmt", getCommAmt());
        builder.append("MemoCode", getMemoCode());
        builder.append("SourceCode", getSourceCode());
        builder.append("RptToStatmInd", getRptToStatmInd());
        builder.append("AdjEarningsInd", getAdjEarningsInd());
        builder.append("EntryDefCode", getEntryDefCode());
        builder.append("AmountPaid", getAmountPaid());
        builder.append("AdvanceBasis", getAdvanceBasis());
        builder.append("PaymentFileCode", getPaymentFileCode());
        builder.append("PaymentEffDate", getPaymentEffDate());
        builder.append("RevertCode", getRevertCode());
        builder.append("PaymentAccount", getPaymentAccount());
        builder.append("Duration", getDuration());
        builder.append("InsuredLastName", getInsuredLastName());
        builder.append("PaymentMode", getPaymentMode());
        builder.append("AccountNumber", getAccountNumber());
        builder.append("IssueState", getIssueState());
        builder.append("PaidAgentNumber", getPaidAgentNumber());
        builder.append("PaySubordAgent", getPaySubordAgent());
        builder.append("PaySubLevel", getPaySubLevel());
        builder.append("DeductOccurrence", getDeductOccurrence());
        builder.append("PayoffOccurrence", getPayoffOccurrence());
        builder.append("BillingClientNum", getBillingClientNum());
        builder.append("ReferralFeeInd", getReferralFeeInd());
        builder.append("ExpAllCalcRule", getExpAllCalcRule());
        builder.append("PremiumCategory", getPremiumCategory());
        builder.append("CheckDate", getCheckDate());
        builder.append("CheckNumber", getCheckNumber());
        builder.append("DebitCreditCode", getDebitCreditCode());
        builder.append("AcctgGenInd", getAcctgGenInd());
        builder.append("LineOfBusinessCode", getLineOfBusinessCode());
        builder.append("HoldCode", getHoldCode());
        builder.append("CommissionMethod", getCommissionMethod());
        builder.append("MarketGroupCode", getMarketGroupCode());
        builder.append("AgtPayRcCntInd", getAgtPayRcCntInd());
        builder.append("TradePartIdNum", getTradePartIdNum());
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("TradePrtCtlNum", getTradePrtCtlNum());
        builder.append("ClearCtlNum", getClearCtlNum());
        builder.append("DistCustAcctNum", getDistCustAcctNum());
        builder.append("DistTrxIdNum", getDistTrxIdNum());
        builder.append("ApplCtlNum", getApplCtlNum());
        builder.append("PlanEffDate", getPlanEffDate());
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
        builder.append("FicaInd", getFicaInd());
        builder.append("TranslNumber", getTranslNumber());
        builder.append("PlanId", getPlanId());
        builder.append("PlanFirstPremDt", getPlanFirstPremDt());
        builder.append("Ten35Ind", getTen35Ind());
        builder.append("ProductType", getProductType());
        builder.append("PositionTypeInd", getPositionTypeInd());
        builder.append("PostingDate", getPostingDate());
        builder.append("DistributionAmount", getDistributionAmount());
        builder.append("TotalPostingAmount", getTotalPostingAmount());
        builder.append("PostingAmountSign", getPostingAmountSign());
        builder.append("DistributionSplit", getDistributionSplit());
        builder.append("DistributionRoundedInd", getDistributionRoundedInd());
        builder.append("DistTableId", getDistTableId());
        builder.append("DebitCreditInd", getDebitCreditInd());
        builder.append("DistMemoCode", getDistMemoCode());
        builder.append("SourceSystemCode", getSourceSystemCode());
        builder.append("DistributionAccessDate", getDistributionAccessDate());
        builder.append("CompElementOrGroup", getCompElementOrGroup());
        builder.append("ProductOrGroup", getProductOrGroup());
        builder.append("PostingControlNumber", getPostingControlNumber());
        builder.append("DetailCompensationElement", getDetailCompensationElement());
        builder.append("NonDistributionAccountId", getNonDistributionAccountId());
        builder.append("PayProcessInd", getPayProcessInd());
        builder.append("PrimaryAccountInd", getPrimaryAccountInd());
        builder.append("RecordType", getRecordType());
        builder.append("VestingPercent", getVestingPercent());
        builder.append("NumberOfLives", getNumberOfLives());
        builder.append("ReceiverId", getReceiverId());
        builder.append("StatementAgent", getStatementAgent());
        builder.append("PayRecordType", getPayRecordType());
        builder.append("AssigneeTaxId", getAssigneeTaxId());
        builder.append("DecreaseTaxInc", getDecreaseTaxInc());
        builder.append("EarningsDirectionInd", getEarningsDirectionInd());
        builder.append("ContraPremiumInd", getContraPremiumInd());
        builder.append("CommRteVarCdeA", getCommRteVarCdeA());
        builder.append("CommRteVarCdeB", getCommRteVarCdeB());
        builder.append("CommRteVarCdeC", getCommRteVarCdeC());
        builder.append("ProductCode", getProductCode());
        builder.append("UpdateCheckAmtInd", getUpdateCheckAmtInd());
        builder.append("HeldIndicator", getHeldIndicator());
        builder.append("LicenseErrorCode", getLicenseErrorCode());
        builder.append("NsfIndicator", getNsfIndicator());
        return builder.toString();
	}
}
