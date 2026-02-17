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
 * Interface for ProducerHistoryCBAhfOccursData object.
 */
public interface ProducerHistoryCBAhfOccursData
	extends UserContextAware
{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=13, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyFileCode.
     * @return the value of policyFileCode.
	 * @see #setPolicyFileCode
     */
    @MetaData (size=5, scale=0, offset=28, required=false)
    public Long getPolicyFileCode();
    	
    /**
     * Set the value of policyFileCode.
	 * @param value the new value of policyFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyFileCode
     */
    public void setPolicyFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of agentFileCode.
     * @return the value of agentFileCode.
	 * @see #setAgentFileCode
     */
    @MetaData (size=9, scale=0, offset=31, required=false)
    public Long getAgentFileCode();
    	
    /**
     * Set the value of agentFileCode.
	 * @param value the new value of agentFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentFileCode
     */
    public void setAgentFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of transId.
     * @return the value of transId.
	 * @see #setTransId
     */
    @MetaData (size=4, scale=0, offset=36, required=false)
    public String getTransId();
    	
    /**
     * Set the value of transId.
	 * @param value the new value of transId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTransId
     */
    public void setTransId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalCode.
     * @return the value of reversalCode.
	 * @see #setReversalCode
     */
    @MetaData (size=1, scale=0, offset=40, required=false)
    public String getReversalCode();
    	
    /**
     * Set the value of reversalCode.
	 * @param value the new value of reversalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalCode
     */
    public void setReversalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalDate.
     * @return the value of reversalDate.
	 * @see #setReversalDate
     */
    @MetaData (size=8, scale=0, offset=41, required=false)
    public Date getReversalDate();
    	
    /**
     * Set the value of reversalDate.
	 * @param value the new value of reversalDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalDate
     */
    public void setReversalDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=49, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=57, required=false)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of paidAgentLevel.
     * @return the value of paidAgentLevel.
	 * @see #setPaidAgentLevel
     */
    @MetaData (size=2, scale=0, offset=65, required=false)
    public Long getPaidAgentLevel();
    	
    /**
     * Set the value of paidAgentLevel.
	 * @param value the new value of paidAgentLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidAgentLevel
     */
    public void setPaidAgentLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageSeqNo.
     * @return the value of coverageSeqNo.
	 * @see #setCoverageSeqNo
     */
    @MetaData (size=2, scale=0, offset=67, required=false)
    public String getCoverageSeqNo();
    	
    /**
     * Set the value of coverageSeqNo.
	 * @param value the new value of coverageSeqNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageSeqNo
     */
    public void setCoverageSeqNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of regionCode.
     * @return the value of regionCode.
	 * @see #setRegionCode
     */
    @MetaData (size=2, scale=0, offset=69, required=false)
    public String getRegionCode();
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGrpCode.
     * @return the value of producerGrpCode.
	 * @see #setProducerGrpCode
     */
    @MetaData (size=2, scale=0, offset=71, required=false)
    public String getProducerGrpCode();
    	
    /**
     * Set the value of producerGrpCode.
	 * @param value the new value of producerGrpCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGrpCode
     */
    public void setProducerGrpCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payIndicator.
     * @return the value of payIndicator.
	 * @see #setPayIndicator
     */
    @MetaData (size=1, scale=0, offset=73, required=false)
    public String getPayIndicator();
    	
    /**
     * Set the value of payIndicator.
	 * @param value the new value of payIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayIndicator
     */
    public void setPayIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of undoRedoInd.
     * @return the value of undoRedoInd.
	 * @see #setUndoRedoInd
     */
    @MetaData (size=1, scale=0, offset=74, required=false)
    public String getUndoRedoInd();
    	
    /**
     * Set the value of undoRedoInd.
	 * @param value the new value of undoRedoInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUndoRedoInd
     */
    public void setUndoRedoInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of writingAgentId.
     * @return the value of writingAgentId.
	 * @see #setWritingAgentId
     */
    @MetaData (size=10, scale=0, offset=75, required=false)
    public String getWritingAgentId();
    	
    /**
     * Set the value of writingAgentId.
	 * @param value the new value of writingAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWritingAgentId
     */
    public void setWritingAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of writingAgentProf.
     * @return the value of writingAgentProf.
	 * @see #setWritingAgentProf
     */
    @MetaData (size=3, scale=0, offset=85, required=false)
    public String getWritingAgentProf();
    	
    /**
     * Set the value of writingAgentProf.
	 * @param value the new value of writingAgentProf.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWritingAgentProf
     */
    public void setWritingAgentProf(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentNumberEarn.
     * @return the value of agentNumberEarn.
	 * @see #setAgentNumberEarn
     */
    @MetaData (size=13, scale=0, offset=88, required=false)
    public String getAgentNumberEarn();
    	
    /**
     * Set the value of agentNumberEarn.
	 * @param value the new value of agentNumberEarn.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentNumberEarn
     */
    public void setAgentNumberEarn(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payDescCode.
     * @return the value of payDescCode.
	 * @see #setPayDescCode
     */
    @MetaData (size=2, scale=0, offset=101, required=false)
    public String getPayDescCode();
    	
    /**
     * Set the value of payDescCode.
	 * @param value the new value of payDescCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayDescCode
     */
    public void setPayDescCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advancePlanCode.
     * @return the value of advancePlanCode.
	 * @see #setAdvancePlanCode
     */
    @MetaData (size=6, scale=0, offset=103, required=false)
    public String getAdvancePlanCode();
    	
    /**
     * Set the value of advancePlanCode.
	 * @param value the new value of advancePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvancePlanCode
     */
    public void setAdvancePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=109, required=false)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coveragePlanCode.
     * @return the value of coveragePlanCode.
	 * @see #setCoveragePlanCode
     */
    @MetaData (size=6, scale=0, offset=115, required=false)
    public String getCoveragePlanCode();
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of basisAmount.
     * @return the value of basisAmount.
	 * @see #setBasisAmount
     */
    @MetaData (size=11, scale=2, offset=121, required=false)
    public Double getBasisAmount();
    	
    /**
     * Set the value of basisAmount.
	 * @param value the new value of basisAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBasisAmount
     */
    public void setBasisAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of origTrxCode.
     * @return the value of origTrxCode.
	 * @see #setOrigTrxCode
     */
    @MetaData (size=4, scale=0, offset=127, required=false)
    public String getOrigTrxCode();
    	
    /**
     * Set the value of origTrxCode.
	 * @param value the new value of origTrxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrigTrxCode
     */
    public void setOrigTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of duration.
     * @return the value of duration.
	 * @see #setDuration
     */
    @MetaData (size=2, scale=0, offset=131, required=false)
    public Long getDuration();
    	
    /**
     * Set the value of duration.
	 * @param value the new value of duration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDuration
     */
    public void setDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of retainedAmtOff.
     * @return the value of retainedAmtOff.
	 * @see #setRetainedAmtOff
     */
    @MetaData (size=11, scale=2, offset=133, required=false)
    public Double getRetainedAmtOff();
    	
    /**
     * Set the value of retainedAmtOff.
	 * @param value the new value of retainedAmtOff.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRetainedAmtOff
     */
    public void setRetainedAmtOff(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commCalcRule.
     * @return the value of commCalcRule.
	 * @see #setCommCalcRule
     */
    @MetaData (size=1, scale=0, offset=139, required=false)
    public String getCommCalcRule();
    	
    /**
     * Set the value of commCalcRule.
	 * @param value the new value of commCalcRule.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommCalcRule
     */
    public void setCommCalcRule(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commPercentSpl.
     * @return the value of commPercentSpl.
	 * @see #setCommPercentSpl
     */
    @MetaData (size=5, scale=2, offset=140, required=false)
    public Double getCommPercentSpl();
    	
    /**
     * Set the value of commPercentSpl.
	 * @param value the new value of commPercentSpl.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommPercentSpl
     */
    public void setCommPercentSpl(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of profileSelect.
     * @return the value of profileSelect.
	 * @see #setProfileSelect
     */
    @MetaData (size=3, scale=0, offset=143, required=false)
    public String getProfileSelect();
    	
    /**
     * Set the value of profileSelect.
	 * @param value the new value of profileSelect.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfileSelect
     */
    public void setProfileSelect(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionSource.
     * @return the value of commissionSource.
	 * @see #setCommissionSource
     */
    @MetaData (size=1, scale=0, offset=146, required=false)
    public String getCommissionSource();
    	
    /**
     * Set the value of commissionSource.
	 * @param value the new value of commissionSource.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionSource
     */
    public void setCommissionSource(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionMethod.
     * @return the value of commissionMethod.
	 * @see #setCommissionMethod
     */
    @MetaData (size=1, scale=0, offset=147, required=false)
    public String getCommissionMethod();
    	
    /**
     * Set the value of commissionMethod.
	 * @param value the new value of commissionMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionMethod
     */
    public void setCommissionMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pctPaid.
     * @return the value of pctPaid.
	 * @see #setPctPaid
     */
    @MetaData (size=5, scale=2, offset=148, required=false)
    public Double getPctPaid();
    	
    /**
     * Set the value of pctPaid.
	 * @param value the new value of pctPaid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPctPaid
     */
    public void setPctPaid(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of numMonthsPaid.
     * @return the value of numMonthsPaid.
	 * @see #setNumMonthsPaid
     */
    @MetaData (size=3, scale=0, offset=151, required=false)
    public Long getNumMonthsPaid();
    	
    /**
     * Set the value of numMonthsPaid.
	 * @param value the new value of numMonthsPaid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumMonthsPaid
     */
    public void setNumMonthsPaid(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of pctMonUseCode.
     * @return the value of pctMonUseCode.
	 * @see #setPctMonUseCode
     */
    @MetaData (size=1, scale=0, offset=154, required=false)
    public String getPctMonUseCode();
    	
    /**
     * Set the value of pctMonUseCode.
	 * @param value the new value of pctMonUseCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPctMonUseCode
     */
    public void setPctMonUseCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumAmount.
     * @return the value of premiumAmount.
	 * @see #setPremiumAmount
     */
    @MetaData (size=11, scale=2, offset=155, required=false)
    public Double getPremiumAmount();
    	
    /**
     * Set the value of premiumAmount.
	 * @param value the new value of premiumAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumAmount
     */
    public void setPremiumAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentSource.
     * @return the value of paymentSource.
	 * @see #setPaymentSource
     */
    @MetaData (size=2, scale=0, offset=161, required=false)
    public String getPaymentSource();
    	
    /**
     * Set the value of paymentSource.
	 * @param value the new value of paymentSource.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentSource
     */
    public void setPaymentSource(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRate.
     * @return the value of commRate.
	 * @see #setCommRate
     */
    @MetaData (size=11, scale=5, offset=163, required=false)
    public Double getCommRate();
    	
    /**
     * Set the value of commRate.
	 * @param value the new value of commRate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRate
     */
    public void setCommRate(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of entryDefCode.
     * @return the value of entryDefCode.
	 * @see #setEntryDefCode
     */
    @MetaData (size=1, scale=0, offset=169, required=false)
    public String getEntryDefCode();
    	
    /**
     * Set the value of entryDefCode.
	 * @param value the new value of entryDefCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEntryDefCode
     */
    public void setEntryDefCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of amountPaid.
     * @return the value of amountPaid.
	 * @see #setAmountPaid
     */
    @MetaData (size=11, scale=2, offset=170, required=false)
    public Double getAmountPaid();
    	
    /**
     * Set the value of amountPaid.
	 * @param value the new value of amountPaid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmountPaid
     */
    public void setAmountPaid(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of revertCode.
     * @return the value of revertCode.
	 * @see #setRevertCode
     */
    @MetaData (size=1, scale=0, offset=176, required=false)
    public String getRevertCode();
    	
    /**
     * Set the value of revertCode.
	 * @param value the new value of revertCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertCode
     */
    public void setRevertCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentAccount.
     * @return the value of paymentAccount.
	 * @see #setPaymentAccount
     */
    @MetaData (size=2, scale=0, offset=177, required=false)
    public String getPaymentAccount();
    	
    /**
     * Set the value of paymentAccount.
	 * @param value the new value of paymentAccount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentAccount
     */
    public void setPaymentAccount(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paidAgtRoleCode.
     * @return the value of paidAgtRoleCode.
	 * @see #setPaidAgtRoleCode
     */
    @MetaData (size=2, scale=0, offset=179, required=false)
    public String getPaidAgtRoleCode();
    	
    /**
     * Set the value of paidAgtRoleCode.
	 * @param value the new value of paidAgtRoleCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidAgtRoleCode
     */
    public void setPaidAgtRoleCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paidAgentProfile.
     * @return the value of paidAgentProfile.
	 * @see #setPaidAgentProfile
     */
    @MetaData (size=3, scale=0, offset=181, required=false)
    public String getPaidAgentProfile();
    	
    /**
     * Set the value of paidAgentProfile.
	 * @param value the new value of paidAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidAgentProfile
     */
    public void setPaidAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paySubAgent.
     * @return the value of paySubAgent.
	 * @see #setPaySubAgent
     */
    @MetaData (size=13, scale=0, offset=184, required=false)
    public String getPaySubAgent();
    	
    /**
     * Set the value of paySubAgent.
	 * @param value the new value of paySubAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaySubAgent
     */
    public void setPaySubAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldAgentId.
     * @return the value of oldAgentId.
	 * @see #setOldAgentId
     */
    @MetaData (size=10, scale=0, offset=197, required=false)
    public String getOldAgentId();
    	
    /**
     * Set the value of oldAgentId.
	 * @param value the new value of oldAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldAgentId
     */
    public void setOldAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldAgentProfile.
     * @return the value of oldAgentProfile.
	 * @see #setOldAgentProfile
     */
    @MetaData (size=3, scale=0, offset=207, required=false)
    public String getOldAgentProfile();
    	
    /**
     * Set the value of oldAgentProfile.
	 * @param value the new value of oldAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldAgentProfile
     */
    public void setOldAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paySubLevel.
     * @return the value of paySubLevel.
	 * @see #setPaySubLevel
     */
    @MetaData (size=2, scale=0, offset=210, required=false)
    public Long getPaySubLevel();
    	
    /**
     * Set the value of paySubLevel.
	 * @param value the new value of paySubLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaySubLevel
     */
    public void setPaySubLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of referralFeeInd.
     * @return the value of referralFeeInd.
	 * @see #setReferralFeeInd
     */
    @MetaData (size=1, scale=0, offset=212, required=false)
    public String getReferralFeeInd();
    	
    /**
     * Set the value of referralFeeInd.
	 * @param value the new value of referralFeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferralFeeInd
     */
    public void setReferralFeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of holdCode.
     * @return the value of holdCode.
	 * @see #setHoldCode
     */
    @MetaData (size=1, scale=0, offset=213, required=false)
    public String getHoldCode();
    	
    /**
     * Set the value of holdCode.
	 * @param value the new value of holdCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHoldCode
     */
    public void setHoldCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of recoupmentDate.
     * @return the value of recoupmentDate.
	 * @see #setRecoupmentDate
     */
    @MetaData (size=8, scale=0, offset=214, required=false)
    public Date getRecoupmentDate();
    	
    /**
     * Set the value of recoupmentDate.
	 * @param value the new value of recoupmentDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecoupmentDate
     */
    public void setRecoupmentDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of surrCommissions.
     * @return the value of surrCommissions.
	 * @see #setSurrCommissions
     */
    @MetaData (size=11, scale=2, offset=222, required=false)
    public Double getSurrCommissions();
    	
    /**
     * Set the value of surrCommissions.
	 * @param value the new value of surrCommissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSurrCommissions
     */
    public void setSurrCommissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of acctgGenInd.
     * @return the value of acctgGenInd.
	 * @see #setAcctgGenInd
     */
    @MetaData (size=1, scale=0, offset=228, required=false)
    public String getAcctgGenInd();
    	
    /**
     * Set the value of acctgGenInd.
	 * @param value the new value of acctgGenInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAcctgGenInd
     */
    public void setAcctgGenInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deductOccurrence.
     * @return the value of deductOccurrence.
	 * @see #setDeductOccurrence
     */
    @MetaData (size=2, scale=0, offset=229, required=false)
    public Long getDeductOccurrence();
    	
    /**
     * Set the value of deductOccurrence.
	 * @param value the new value of deductOccurrence.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeductOccurrence
     */
    public void setDeductOccurrence(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of miscDescription.
     * @return the value of miscDescription.
	 * @see #setMiscDescription
     */
    @MetaData (size=40, scale=0, offset=231, required=false)
    public String getMiscDescription();
    	
    /**
     * Set the value of miscDescription.
	 * @param value the new value of miscDescription.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiscDescription
     */
    public void setMiscDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountNumber.
     * @return the value of accountNumber.
	 * @see #setAccountNumber
     */
    @MetaData (size=20, scale=0, offset=271, required=false)
    public String getAccountNumber();
    	
    /**
     * Set the value of accountNumber.
	 * @param value the new value of accountNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountNumber
     */
    public void setAccountNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of checkDate.
     * @return the value of checkDate.
	 * @see #setCheckDate
     */
    @MetaData (size=8, scale=0, offset=291, required=false)
    public Date getCheckDate();
    	
    /**
     * Set the value of checkDate.
	 * @param value the new value of checkDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCheckDate
     */
    public void setCheckDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of checkNumber.
     * @return the value of checkNumber.
	 * @see #setCheckNumber
     */
    @MetaData (size=6, scale=0, offset=299, required=false)
    public Long getCheckNumber();
    	
    /**
     * Set the value of checkNumber.
	 * @param value the new value of checkNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCheckNumber
     */
    public void setCheckNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of debitCreditCode.
     * @return the value of debitCreditCode.
	 * @see #setDebitCreditCode
     */
    @MetaData (size=1, scale=0, offset=305, required=false)
    public String getDebitCreditCode();
    	
    /**
     * Set the value of debitCreditCode.
	 * @param value the new value of debitCreditCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebitCreditCode
     */
    public void setDebitCreditCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of initialAdvanceAmt.
     * @return the value of initialAdvanceAmt.
	 * @see #setInitialAdvanceAmt
     */
    @MetaData (size=11, scale=2, offset=306, required=false)
    public Double getInitialAdvanceAmt();
    	
    /**
     * Set the value of initialAdvanceAmt.
	 * @param value the new value of initialAdvanceAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInitialAdvanceAmt
     */
    public void setInitialAdvanceAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of offsetRecoupTotal.
     * @return the value of offsetRecoupTotal.
	 * @see #setOffsetRecoupTotal
     */
    @MetaData (size=11, scale=2, offset=312, required=false)
    public Double getOffsetRecoupTotal();
    	
    /**
     * Set the value of offsetRecoupTotal.
	 * @param value the new value of offsetRecoupTotal.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOffsetRecoupTotal
     */
    public void setOffsetRecoupTotal(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of schedRecoupDate.
     * @return the value of schedRecoupDate.
	 * @see #setSchedRecoupDate
     */
    @MetaData (size=8, scale=0, offset=318, required=false)
    public Date getSchedRecoupDate();
    	
    /**
     * Set the value of schedRecoupDate.
	 * @param value the new value of schedRecoupDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSchedRecoupDate
     */
    public void setSchedRecoupDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceToDate.
     * @return the value of advanceToDate.
	 * @see #setAdvanceToDate
     */
    @MetaData (size=8, scale=0, offset=326, required=false)
    public Date getAdvanceToDate();
    	
    /**
     * Set the value of advanceToDate.
	 * @param value the new value of advanceToDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceToDate
     */
    public void setAdvanceToDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceEffDate.
     * @return the value of advanceEffDate.
	 * @see #setAdvanceEffDate
     */
    @MetaData (size=8, scale=0, offset=334, required=false)
    public Date getAdvanceEffDate();
    	
    /**
     * Set the value of advanceEffDate.
	 * @param value the new value of advanceEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceEffDate
     */
    public void setAdvanceEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of expAllCalcRule.
     * @return the value of expAllCalcRule.
	 * @see #setExpAllCalcRule
     */
    @MetaData (size=1, scale=0, offset=342, required=false)
    public String getExpAllCalcRule();
    	
    /**
     * Set the value of expAllCalcRule.
	 * @param value the new value of expAllCalcRule.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExpAllCalcRule
     */
    public void setExpAllCalcRule(String value) throws BusinessObjectException;
    
    /**
     * Get the value of fundNumber.
     * @return the value of fundNumber.
	 * @see #setFundNumber
     */
    @MetaData (size=3, scale=0, offset=343, required=false)
    public String getFundNumber();
    	
    /**
     * Set the value of fundNumber.
	 * @param value the new value of fundNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFundNumber
     */
    public void setFundNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPctSpl.
     * @return the value of productionPctSpl.
	 * @see #setProductionPctSpl
     */
    @MetaData (size=5, scale=2, offset=346, required=false)
    public Double getProductionPctSpl();
    	
    /**
     * Set the value of productionPctSpl.
	 * @param value the new value of productionPctSpl.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPctSpl
     */
    public void setProductionPctSpl(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of abcValuationMthod.
     * @return the value of abcValuationMthod.
	 * @see #setAbcValuationMthod
     */
    @MetaData (size=1, scale=0, offset=349, required=false)
    public String getAbcValuationMthod();
    	
    /**
     * Set the value of abcValuationMthod.
	 * @param value the new value of abcValuationMthod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAbcValuationMthod
     */
    public void setAbcValuationMthod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentFileCode.
     * @return the value of paymentFileCode.
	 * @see #setPaymentFileCode
     */
    @MetaData (size=5, scale=0, offset=350, required=false)
    public Long getPaymentFileCode();
    	
    /**
     * Set the value of paymentFileCode.
	 * @param value the new value of paymentFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentFileCode
     */
    public void setPaymentFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentEffDate.
     * @return the value of paymentEffDate.
	 * @see #setPaymentEffDate
     */
    @MetaData (size=8, scale=0, offset=353, required=false)
    public Date getPaymentEffDate();
    	
    /**
     * Set the value of paymentEffDate.
	 * @param value the new value of paymentEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentEffDate
     */
    public void setPaymentEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartIdNum.
     * @return the value of tradePartIdNum.
	 * @see #setTradePartIdNum
     */
    @MetaData (size=20, scale=0, offset=361, required=false)
    public String getTradePartIdNum();
    	
    /**
     * Set the value of tradePartIdNum.
	 * @param value the new value of tradePartIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePartIdNum
     */
    public void setTradePartIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clearinghouseName.
     * @return the value of clearinghouseName.
	 * @see #setClearinghouseName
     */
    @MetaData (size=30, scale=0, offset=381, required=false)
    public String getClearinghouseName();
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartCtlNum.
     * @return the value of tradePartCtlNum.
	 * @see #setTradePartCtlNum
     */
    @MetaData (size=30, scale=0, offset=411, required=false)
    public String getTradePartCtlNum();
    	
    /**
     * Set the value of tradePartCtlNum.
	 * @param value the new value of tradePartCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePartCtlNum
     */
    public void setTradePartCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clearinghseCtlNum.
     * @return the value of clearinghseCtlNum.
	 * @see #setClearinghseCtlNum
     */
    @MetaData (size=30, scale=0, offset=441, required=false)
    public String getClearinghseCtlNum();
    	
    /**
     * Set the value of clearinghseCtlNum.
	 * @param value the new value of clearinghseCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghseCtlNum
     */
    public void setClearinghseCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distrCustAcctNum.
     * @return the value of distrCustAcctNum.
	 * @see #setDistrCustAcctNum
     */
    @MetaData (size=30, scale=0, offset=471, required=false)
    public String getDistrCustAcctNum();
    	
    /**
     * Set the value of distrCustAcctNum.
	 * @param value the new value of distrCustAcctNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistrCustAcctNum
     */
    public void setDistrCustAcctNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distrTrxIdNum.
     * @return the value of distrTrxIdNum.
	 * @see #setDistrTrxIdNum
     */
    @MetaData (size=30, scale=0, offset=501, required=false)
    public String getDistrTrxIdNum();
    	
    /**
     * Set the value of distrTrxIdNum.
	 * @param value the new value of distrTrxIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistrTrxIdNum
     */
    public void setDistrTrxIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of applicationCtlNum.
     * @return the value of applicationCtlNum.
	 * @see #setApplicationCtlNum
     */
    @MetaData (size=20, scale=0, offset=531, required=false)
    public String getApplicationCtlNum();
    	
    /**
     * Set the value of applicationCtlNum.
	 * @param value the new value of applicationCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApplicationCtlNum
     */
    public void setApplicationCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planEffectiveDate.
     * @return the value of planEffectiveDate.
	 * @see #setPlanEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=551, required=false)
    public Date getPlanEffectiveDate();
    	
    /**
     * Set the value of planEffectiveDate.
	 * @param value the new value of planEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanEffectiveDate
     */
    public void setPlanEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of underAcceptDate.
     * @return the value of underAcceptDate.
	 * @see #setUnderAcceptDate
     */
    @MetaData (size=8, scale=0, offset=559, required=false)
    public Date getUnderAcceptDate();
    	
    /**
     * Set the value of underAcceptDate.
	 * @param value the new value of underAcceptDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUnderAcceptDate
     */
    public void setUnderAcceptDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of planName.
     * @return the value of planName.
	 * @see #setPlanName
     */
    @MetaData (size=80, scale=0, offset=567, required=false)
    public String getPlanName();
    	
    /**
     * Set the value of planName.
	 * @param value the new value of planName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanName
     */
    public void setPlanName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planStateCode.
     * @return the value of planStateCode.
	 * @see #setPlanStateCode
     */
    @MetaData (size=3, scale=0, offset=647, required=false)
    public String getPlanStateCode();
    	
    /**
     * Set the value of planStateCode.
	 * @param value the new value of planStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanStateCode
     */
    public void setPlanStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commOptionCode.
     * @return the value of commOptionCode.
	 * @see #setCommOptionCode
     */
    @MetaData (size=4, scale=0, offset=650, required=false)
    public String getCommOptionCode();
    	
    /**
     * Set the value of commOptionCode.
	 * @param value the new value of commOptionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommOptionCode
     */
    public void setCommOptionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of bandedTotPrem.
     * @return the value of bandedTotPrem.
	 * @see #setBandedTotPrem
     */
    @MetaData (size=11, scale=2, offset=654, required=false)
    public Double getBandedTotPrem();
    	
    /**
     * Set the value of bandedTotPrem.
	 * @param value the new value of bandedTotPrem.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBandedTotPrem
     */
    public void setBandedTotPrem(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of admnClassCode.
     * @return the value of admnClassCode.
	 * @see #setAdmnClassCode
     */
    @MetaData (size=2, scale=0, offset=660, required=false)
    public String getAdmnClassCode();
    	
    /**
     * Set the value of admnClassCode.
	 * @param value the new value of admnClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdmnClassCode
     */
    public void setAdmnClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of admnPostNumber.
     * @return the value of admnPostNumber.
	 * @see #setAdmnPostNumber
     */
    @MetaData (size=12, scale=0, offset=662, required=false)
    public String getAdmnPostNumber();
    	
    /**
     * Set the value of admnPostNumber.
	 * @param value the new value of admnPostNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdmnPostNumber
     */
    public void setAdmnPostNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of regionNumber.
     * @return the value of regionNumber.
	 * @see #setRegionNumber
     */
    @MetaData (size=5, scale=0, offset=674, required=false)
    public String getRegionNumber();
    	
    /**
     * Set the value of regionNumber.
	 * @param value the new value of regionNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegionNumber
     */
    public void setRegionNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of waccIndicator.
     * @return the value of waccIndicator.
	 * @see #setWaccIndicator
     */
    @MetaData (size=1, scale=0, offset=679, required=false)
    public String getWaccIndicator();
    	
    /**
     * Set the value of waccIndicator.
	 * @param value the new value of waccIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWaccIndicator
     */
    public void setWaccIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contractType.
     * @return the value of contractType.
	 * @see #setContractType
     */
    @MetaData (size=6, scale=0, offset=680, required=false)
    public String getContractType();
    	
    /**
     * Set the value of contractType.
	 * @param value the new value of contractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractType
     */
    public void setContractType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billingIndicator.
     * @return the value of billingIndicator.
	 * @see #setBillingIndicator
     */
    @MetaData (size=1, scale=0, offset=686, required=false)
    public String getBillingIndicator();
    	
    /**
     * Set the value of billingIndicator.
	 * @param value the new value of billingIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingIndicator
     */
    public void setBillingIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billingClientNum.
     * @return the value of billingClientNum.
	 * @see #setBillingClientNum
     */
    @MetaData (size=15, scale=0, offset=687, required=false)
    public String getBillingClientNum();
    	
    /**
     * Set the value of billingClientNum.
	 * @param value the new value of billingClientNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingClientNum
     */
    public void setBillingClientNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ficaInd.
     * @return the value of ficaInd.
	 * @see #setFicaInd
     */
    @MetaData (size=1, scale=0, offset=702, required=false)
    public String getFicaInd();
    	
    /**
     * Set the value of ficaInd.
	 * @param value the new value of ficaInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFicaInd
     */
    public void setFicaInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of translNumber.
     * @return the value of translNumber.
	 * @see #setTranslNumber
     */
    @MetaData (size=10, scale=0, offset=703, required=false)
    public String getTranslNumber();
    	
    /**
     * Set the value of translNumber.
	 * @param value the new value of translNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTranslNumber
     */
    public void setTranslNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planId.
     * @return the value of planId.
	 * @see #setPlanId
     */
    @MetaData (size=15, scale=0, offset=713, required=false)
    public String getPlanId();
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanId
     */
    public void setPlanId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planFirstPremDt.
     * @return the value of planFirstPremDt.
	 * @see #setPlanFirstPremDt
     */
    @MetaData (size=8, scale=0, offset=728, required=false)
    public Date getPlanFirstPremDt();
    	
    /**
     * Set the value of planFirstPremDt.
	 * @param value the new value of planFirstPremDt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanFirstPremDt
     */
    public void setPlanFirstPremDt(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of ten35Ind.
     * @return the value of ten35Ind.
	 * @see #setTen35Ind
     */
    @MetaData (size=1, scale=0, offset=736, required=false)
    public String getTen35Ind();
    	
    /**
     * Set the value of ten35Ind.
	 * @param value the new value of ten35Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTen35Ind
     */
    public void setTen35Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productType.
     * @return the value of productType.
	 * @see #setProductType
     */
    @MetaData (size=10, scale=0, offset=737, required=false)
    public String getProductType();
    	
    /**
     * Set the value of productType.
	 * @param value the new value of productType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductType
     */
    public void setProductType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of positionTypeInd.
     * @return the value of positionTypeInd.
	 * @see #setPositionTypeInd
     */
    @MetaData (size=2, scale=0, offset=747, required=false)
    public String getPositionTypeInd();
    	
    /**
     * Set the value of positionTypeInd.
	 * @param value the new value of positionTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPositionTypeInd
     */
    public void setPositionTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of recordType.
     * @return the value of recordType.
	 * @see #setRecordType
     */
    @MetaData (size=1, scale=0, offset=749, required=false)
    public String getRecordType();
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecordType
     */
    public void setRecordType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of detailCompElement.
     * @return the value of detailCompElement.
	 * @see #setDetailCompElement
     */
    @MetaData (size=6, scale=0, offset=750, required=false)
    public String getDetailCompElement();
    	
    /**
     * Set the value of detailCompElement.
	 * @param value the new value of detailCompElement.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDetailCompElement
     */
    public void setDetailCompElement(String value) throws BusinessObjectException;
    
    /**
     * Get the value of detailCompElementShrtDesc.
     * @return the value of detailCompElementShrtDesc.
	 * @see #setDetailCompElementShrtDesc
     */
    @MetaData (size=6, scale=0, offset=756, required=false)
    public String getDetailCompElementShrtDesc();
    	
    /**
     * Set the value of detailCompElementShrtDesc.
	 * @param value the new value of detailCompElementShrtDesc.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDetailCompElementShrtDesc
     */
    public void setDetailCompElementShrtDesc(String value) throws BusinessObjectException;
    
    /**
     * Get the value of vestingPercent.
     * @return the value of vestingPercent.
	 * @see #setVestingPercent
     */
    @MetaData (size=11, scale=3, offset=762, required=false)
    public Double getVestingPercent();
    	
    /**
     * Set the value of vestingPercent.
	 * @param value the new value of vestingPercent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getVestingPercent
     */
    public void setVestingPercent(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of receiverId.
     * @return the value of receiverId.
	 * @see #setReceiverId
     */
    @MetaData (size=10, scale=0, offset=768, required=false)
    public String getReceiverId();
    	
    /**
     * Set the value of receiverId.
	 * @param value the new value of receiverId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReceiverId
     */
    public void setReceiverId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of assigneeTaxId.
     * @return the value of assigneeTaxId.
	 * @see #setAssigneeTaxId
     */
    @MetaData (size=16, scale=0, offset=778, required=false)
    public String getAssigneeTaxId();
    	
    /**
     * Set the value of assigneeTaxId.
	 * @param value the new value of assigneeTaxId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssigneeTaxId
     */
    public void setAssigneeTaxId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of decreaseTaxInc.
     * @return the value of decreaseTaxInc.
	 * @see #setDecreaseTaxInc
     */
    @MetaData (size=1, scale=0, offset=794, required=false)
    public String getDecreaseTaxInc();
    	
    /**
     * Set the value of decreaseTaxInc.
	 * @param value the new value of decreaseTaxInc.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDecreaseTaxInc
     */
    public void setDecreaseTaxInc(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contraPremiumInd.
     * @return the value of contraPremiumInd.
	 * @see #setContraPremiumInd
     */
    @MetaData (size=1, scale=0, offset=795, required=false)
    public String getContraPremiumInd();
    	
    /**
     * Set the value of contraPremiumInd.
	 * @param value the new value of contraPremiumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContraPremiumInd
     */
    public void setContraPremiumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRteVarCdeA.
     * @return the value of commRteVarCdeA.
	 * @see #setCommRteVarCdeA
     */
    @MetaData (size=2, scale=0, offset=796, required=false)
    public String getCommRteVarCdeA();
    	
    /**
     * Set the value of commRteVarCdeA.
	 * @param value the new value of commRteVarCdeA.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRteVarCdeA
     */
    public void setCommRteVarCdeA(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRteVarCdeB.
     * @return the value of commRteVarCdeB.
	 * @see #setCommRteVarCdeB
     */
    @MetaData (size=2, scale=0, offset=798, required=false)
    public String getCommRteVarCdeB();
    	
    /**
     * Set the value of commRteVarCdeB.
	 * @param value the new value of commRteVarCdeB.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRteVarCdeB
     */
    public void setCommRteVarCdeB(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRteVarCdeC.
     * @return the value of commRteVarCdeC.
	 * @see #setCommRteVarCdeC
     */
    @MetaData (size=2, scale=0, offset=800, required=false)
    public String getCommRteVarCdeC();
    	
    /**
     * Set the value of commRteVarCdeC.
	 * @param value the new value of commRteVarCdeC.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRteVarCdeC
     */
    public void setCommRteVarCdeC(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueState.
     * @return the value of issueState.
	 * @see #setIssueState
     */
    @MetaData (size=3, scale=0, offset=802, required=false)
    public String getIssueState();
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueState
     */
    public void setIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nsfIndicator.
     * @return the value of nsfIndicator.
	 * @see #setNsfIndicator
     */
    @MetaData (size=1, scale=0, offset=805, required=false)
    public String getNsfIndicator();
    	
    /**
     * Set the value of nsfIndicator.
	 * @param value the new value of nsfIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNsfIndicator
     */
    public void setNsfIndicator(String value) throws BusinessObjectException;
}
