package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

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
 * Interface for PreCalculatedAdjustmentTransactionData object.
 */
public interface PreCalculatedAdjustmentTransactionData
	extends UserContextAware
{
    
    /**
     * Get the value of preCalculatedAmount.
     * @return the value of preCalculatedAmount.
	 * @see #setPreCalculatedAmount
     */
    @MetaData (size=11, scale=2, offset=0, required=true)
    public Double getPreCalculatedAmount();
    	
    /**
     * Set the value of preCalculatedAmount.
	 * @param value the new value of preCalculatedAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPreCalculatedAmount
     */
    public void setPreCalculatedAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of debitCreditCode.
     * @return the value of debitCreditCode.
	 * @see #setDebitCreditCode
     */
    @MetaData (size=1, scale=0, offset=6, required=true, avref="CreditDebitInd")
    public String getDebitCreditCode();
    	
    /**
     * Set the value of debitCreditCode.
	 * @param value the new value of debitCreditCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebitCreditCode
     */
    public void setDebitCreditCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of acctgGenerationInd.
     * @return the value of acctgGenerationInd.
	 * @see #setAcctgGenerationInd
     */
    @MetaData (size=1, scale=0, offset=7, required=false)
    public String getAcctgGenerationInd();
    	
    /**
     * Set the value of acctgGenerationInd.
	 * @param value the new value of acctgGenerationInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAcctgGenerationInd
     */
    public void setAcctgGenerationInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountNumber.
     * @return the value of accountNumber.
	 * @see #setAccountNumber
     */
    @MetaData (size=20, scale=0, offset=8, required=false)
    public String getAccountNumber();
    	
    /**
     * Set the value of accountNumber.
	 * @param value the new value of accountNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountNumber
     */
    public void setAccountNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of earningsSourceR.
     * @return the value of earningsSourceR.
	 * @see #setEarningsSourceR
     */
    @MetaData (size=2, scale=0, offset=28, required=true, avref="EarningsSource")
    public String getEarningsSourceR();
    	
    /**
     * Set the value of earningsSourceR.
	 * @param value the new value of earningsSourceR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEarningsSourceR
     */
    public void setEarningsSourceR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of earningsSource.
     * @return the value of earningsSource.
	 * @see #setEarningsSource
     */
    @MetaData (size=2, scale=0, offset=28, required=false)
    public Long getEarningsSource();
    	
    /**
     * Set the value of earningsSource.
	 * @param value the new value of earningsSource.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEarningsSource
     */
    public void setEarningsSource(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of businessCodeR.
     * @return the value of businessCodeR.
	 * @see #setBusinessCodeR
     */
    @MetaData (size=2, scale=0, offset=30, required=false, avref="BusinessCode")
    public String getBusinessCodeR();
    	
    /**
     * Set the value of businessCodeR.
	 * @param value the new value of businessCodeR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessCodeR
     */
    public void setBusinessCodeR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of businessCode.
     * @return the value of businessCode.
	 * @see #setBusinessCode
     */
    @MetaData (size=2, scale=0, offset=30, required=false)
    public Long getBusinessCode();
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentIndicator.
     * @return the value of paymentIndicator.
	 * @see #setPaymentIndicator
     */
    @MetaData (size=1, scale=0, offset=32, required=false)
    public String getPaymentIndicator();
    	
    /**
     * Set the value of paymentIndicator.
	 * @param value the new value of paymentIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentIndicator
     */
    public void setPaymentIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionType.
     * @return the value of commissionType.
	 * @see #setCommissionType
     */
    @MetaData (size=1, scale=0, offset=33, required=true, avref="CommissionType")
    public String getCommissionType();
    	
    /**
     * Set the value of commissionType.
	 * @param value the new value of commissionType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionType
     */
    public void setCommissionType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumAmount.
     * @return the value of premiumAmount.
	 * @see #setPremiumAmount
     */
    @MetaData (size=11, scale=2, offset=34, required=false)
    public Double getPremiumAmount();
    	
    /**
     * Set the value of premiumAmount.
	 * @param value the new value of premiumAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumAmount
     */
    public void setPremiumAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of writingAgentId.
     * @return the value of writingAgentId.
	 * @see #setWritingAgentId
     */
    @MetaData (size=10, scale=0, offset=40, required=false)
    public String getWritingAgentId();
    	
    /**
     * Set the value of writingAgentId.
	 * @param value the new value of writingAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWritingAgentId
     */
    public void setWritingAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of writingAgentProfile.
     * @return the value of writingAgentProfile.
	 * @see #setWritingAgentProfile
     */
    @MetaData (size=3, scale=0, offset=50, required=false)
    public String getWritingAgentProfile();
    	
    /**
     * Set the value of writingAgentProfile.
	 * @param value the new value of writingAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWritingAgentProfile
     */
    public void setWritingAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paidAgentLevelR.
     * @return the value of paidAgentLevelR.
	 * @see #setPaidAgentLevelR
     */
    @MetaData (size=2, scale=0, offset=53, required=false)
    public String getPaidAgentLevelR();
    	
    /**
     * Set the value of paidAgentLevelR.
	 * @param value the new value of paidAgentLevelR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidAgentLevelR
     */
    public void setPaidAgentLevelR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paidAgentLevel.
     * @return the value of paidAgentLevel.
	 * @see #setPaidAgentLevel
     */
    @MetaData (size=2, scale=0, offset=53, required=false)
    public Long getPaidAgentLevel();
    	
    /**
     * Set the value of paidAgentLevel.
	 * @param value the new value of paidAgentLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidAgentLevel
     */
    public void setPaidAgentLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredName.
     * @return the value of insuredName.
	 * @see #setInsuredName
     */
    @MetaData (size=15, scale=0, offset=55, required=false)
    public String getInsuredName();
    	
    /**
     * Set the value of insuredName.
	 * @param value the new value of insuredName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredName
     */
    public void setInsuredName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=70, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyDuration.
     * @return the value of policyDuration.
	 * @see #setPolicyDuration
     */
    @MetaData (size=2, scale=0, offset=85, required=true)
    public Long getPolicyDuration();
    	
    /**
     * Set the value of policyDuration.
	 * @param value the new value of policyDuration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyDuration
     */
    public void setPolicyDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of planCode.
     * @return the value of planCode.
	 * @see #setPlanCode
     */
    @MetaData (size=6, scale=0, offset=87, required=false)
    public String getPlanCode();
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commPercentSplit.
     * @return the value of commPercentSplit.
	 * @see #setCommPercentSplit
     */
    @MetaData (size=5, scale=2, offset=93, required=false)
    public Double getCommPercentSplit();
    	
    /**
     * Set the value of commPercentSplit.
	 * @param value the new value of commPercentSplit.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommPercentSplit
     */
    public void setCommPercentSplit(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionRate.
     * @return the value of commissionRate.
	 * @see #setCommissionRate
     */
    @MetaData (size=6, scale=3, offset=96, required=false)
    public Double getCommissionRate();
    	
    /**
     * Set the value of commissionRate.
	 * @param value the new value of commissionRate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionRate
     */
    public void setCommissionRate(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionRate2.
     * @return the value of commissionRate2.
	 * @see #setCommissionRate2
     */
    @MetaData (size=6, scale=2, offset=96, required=false)
    public Double getCommissionRate2();
    	
    /**
     * Set the value of commissionRate2.
	 * @param value the new value of commissionRate2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionRate2
     */
    public void setCommissionRate2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of statutoryCompanyCode.
     * @return the value of statutoryCompanyCode.
	 * @see #setStatutoryCompanyCode
     */
    @MetaData (size=3, scale=0, offset=100, required=false, avref="StatCompanyCode")
    public String getStatutoryCompanyCode();
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of description.
     * @return the value of description.
	 * @see #setDescription
     */
    @MetaData (size=20, scale=0, offset=103, required=false)
    public String getDescription();
    	
    /**
     * Set the value of description.
	 * @param value the new value of description.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDescription
     */
    public void setDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productType.
     * @return the value of productType.
	 * @see #setProductType
     */
    @MetaData (size=10, scale=0, offset=123, required=false)
    public String getProductType();
    	
    /**
     * Set the value of productType.
	 * @param value the new value of productType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductType
     */
    public void setProductType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=133, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentMode.
     * @return the value of paymentMode.
	 * @see #setPaymentMode
     */
    @MetaData (size=2, scale=0, offset=136, required=false)
    public String getPaymentMode();
    	
    /**
     * Set the value of paymentMode.
	 * @param value the new value of paymentMode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentMode
     */
    public void setPaymentMode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueDate.
     * @return the value of issueDate.
	 * @see #setIssueDate
     */
    @MetaData (size=8, scale=0, offset=138, required=false)
    public Date getIssueDate();
    	
    /**
     * Set the value of issueDate.
	 * @param value the new value of issueDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueDate
     */
    public void setIssueDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of paidToDate.
     * @return the value of paidToDate.
	 * @see #setPaidToDate
     */
    @MetaData (size=8, scale=0, offset=146, required=false)
    public Date getPaidToDate();
    	
    /**
     * Set the value of paidToDate.
	 * @param value the new value of paidToDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidToDate
     */
    public void setPaidToDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of longPlanCode.
     * @return the value of longPlanCode.
	 * @see #setLongPlanCode
     */
    @MetaData (size=8, scale=0, offset=154, required=false)
    public String getLongPlanCode();
    	
    /**
     * Set the value of longPlanCode.
	 * @param value the new value of longPlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLongPlanCode
     */
    public void setLongPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lineOfBusiness.
     * @return the value of lineOfBusiness.
	 * @see #setLineOfBusiness
     */
    @MetaData (size=3, scale=0, offset=162, required=false)
    public String getLineOfBusiness();
    	
    /**
     * Set the value of lineOfBusiness.
	 * @param value the new value of lineOfBusiness.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLineOfBusiness
     */
    public void setLineOfBusiness(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAccountId.
     * @return the value of agentAccountId.
	 * @see #setAgentAccountId
     */
    @MetaData (size=6, scale=0, offset=165, required=false)
    public String getAgentAccountId();
    	
    /**
     * Set the value of agentAccountId.
	 * @param value the new value of agentAccountId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAccountId
     */
    public void setAgentAccountId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of compElementOrGroup.
     * @return the value of compElementOrGroup.
	 * @see #setCompElementOrGroup
     */
    @MetaData (size=6, scale=0, offset=171, required=false, avref="CompensationElement")
    public String getCompElementOrGroup();
    	
    /**
     * Set the value of compElementOrGroup.
	 * @param value the new value of compElementOrGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompElementOrGroup
     */
    public void setCompElementOrGroup(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productGroup.
     * @return the value of productGroup.
	 * @see #setProductGroup
     */
    @MetaData (size=8, scale=0, offset=177, required=false, avref="PRHIS1Prod_Group")
    public String getProductGroup();
    	
    /**
     * Set the value of productGroup.
	 * @param value the new value of productGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductGroup
     */
    public void setProductGroup(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distMemoCode.
     * @return the value of distMemoCode.
	 * @see #setDistMemoCode
     */
    @MetaData (size=2, scale=0, offset=185, required=false, avref="DistribMemoCode")
    public String getDistMemoCode();
    	
    /**
     * Set the value of distMemoCode.
	 * @param value the new value of distMemoCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistMemoCode
     */
    public void setDistMemoCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of legacyId.
     * @return the value of legacyId.
	 * @see #setLegacyId
     */
    @MetaData (size=10, scale=0, offset=187, required=false)
    public String getLegacyId();
    	
    /**
     * Set the value of legacyId.
	 * @param value the new value of legacyId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLegacyId
     */
    public void setLegacyId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of batchControlNumber.
     * @return the value of batchControlNumber.
	 * @see #setBatchControlNumber
     */
    @MetaData (size=6, scale=0, offset=197, required=false)
    public Long getBatchControlNumber();
    	
    /**
     * Set the value of batchControlNumber.
	 * @param value the new value of batchControlNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBatchControlNumber
     */
    public void setBatchControlNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of statementIndicator.
     * @return the value of statementIndicator.
	 * @see #setStatementIndicator
     */
    @MetaData (size=1, scale=0, offset=203, required=false)
    public String getStatementIndicator();
    	
    /**
     * Set the value of statementIndicator.
	 * @param value the new value of statementIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatementIndicator
     */
    public void setStatementIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of updateCheckAmtInd.
     * @return the value of updateCheckAmtInd.
	 * @see #setUpdateCheckAmtInd
     */
    @MetaData (size=1, scale=0, offset=204, required=false)
    public String getUpdateCheckAmtInd();
    	
    /**
     * Set the value of updateCheckAmtInd.
	 * @param value the new value of updateCheckAmtInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUpdateCheckAmtInd
     */
    public void setUpdateCheckAmtInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of bwPlanId.
     * @return the value of bwPlanId.
	 * @see #setBwPlanId
     */
    @MetaData (size=8, scale=0, offset=205, required=false)
    public String getBwPlanId();
    	
    /**
     * Set the value of bwPlanId.
	 * @param value the new value of bwPlanId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBwPlanId
     */
    public void setBwPlanId(String value) throws BusinessObjectException;
}
