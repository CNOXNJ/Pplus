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
 * Interface for ProducerPaymentRecordsApayOccursData object.
 */
public interface ProducerPaymentRecordsApayOccursData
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
     * Get the value of paidAgentId.
     * @return the value of paidAgentId.
	 * @see #setPaidAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getPaidAgentId();
    	
    /**
     * Set the value of paidAgentId.
	 * @param value the new value of paidAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidAgentId
     */
    public void setPaidAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=13, required=false)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=21, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=29, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageSeqNo.
     * @return the value of coverageSeqNo.
	 * @see #setCoverageSeqNo
     */
    @MetaData (size=2, scale=0, offset=44, required=false)
    public String getCoverageSeqNo();
    	
    /**
     * Set the value of coverageSeqNo.
	 * @param value the new value of coverageSeqNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageSeqNo
     */
    public void setCoverageSeqNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paidAgentLevel.
     * @return the value of paidAgentLevel.
	 * @see #setPaidAgentLevel
     */
    @MetaData (size=2, scale=0, offset=46, required=false)
    public Long getPaidAgentLevel();
    	
    /**
     * Set the value of paidAgentLevel.
	 * @param value the new value of paidAgentLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidAgentLevel
     */
    public void setPaidAgentLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of transId.
     * @return the value of transId.
	 * @see #setTransId
     */
    @MetaData (size=4, scale=0, offset=48, required=false)
    public String getTransId();
    	
    /**
     * Set the value of transId.
	 * @param value the new value of transId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTransId
     */
    public void setTransId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distribAgentId.
     * @return the value of distribAgentId.
	 * @see #setDistribAgentId
     */
    @MetaData (size=10, scale=0, offset=52, required=false)
    public String getDistribAgentId();
    	
    /**
     * Set the value of distribAgentId.
	 * @param value the new value of distribAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistribAgentId
     */
    public void setDistribAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distribAcctId.
     * @return the value of distribAcctId.
	 * @see #setDistribAcctId
     */
    @MetaData (size=6, scale=0, offset=62, required=false)
    public String getDistribAcctId();
    	
    /**
     * Set the value of distribAcctId.
	 * @param value the new value of distribAcctId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistribAcctId
     */
    public void setDistribAcctId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dateProcessed.
     * @return the value of dateProcessed.
	 * @see #setDateProcessed
     */
    @MetaData (size=7, scale=0, offset=68, required=false)
    public Long getDateProcessed();
    	
    /**
     * Set the value of dateProcessed.
	 * @param value the new value of dateProcessed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDateProcessed
     */
    public void setDateProcessed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of timeProcessed.
     * @return the value of timeProcessed.
	 * @see #setTimeProcessed
     */
    @MetaData (size=7, scale=0, offset=72, required=false)
    public Long getTimeProcessed();
    	
    /**
     * Set the value of timeProcessed.
	 * @param value the new value of timeProcessed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeProcessed
     */
    public void setTimeProcessed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of writAgtRoleCd.
     * @return the value of writAgtRoleCd.
	 * @see #setWritAgtRoleCd
     */
    @MetaData (size=2, scale=0, offset=76, required=false)
    public String getWritAgtRoleCd();
    	
    /**
     * Set the value of writAgtRoleCd.
	 * @param value the new value of writAgtRoleCd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWritAgtRoleCd
     */
    public void setWritAgtRoleCd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of writingAgentId.
     * @return the value of writingAgentId.
	 * @see #setWritingAgentId
     */
    @MetaData (size=10, scale=0, offset=78, required=false)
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
    @MetaData (size=3, scale=0, offset=88, required=false)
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
    @MetaData (size=13, scale=0, offset=91, required=false)
    public String getAgentNumberEarn();
    	
    /**
     * Set the value of agentNumberEarn.
	 * @param value the new value of agentNumberEarn.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentNumberEarn
     */
    public void setAgentNumberEarn(String value) throws BusinessObjectException;
    
    /**
     * Get the value of origTrxCode.
     * @return the value of origTrxCode.
	 * @see #setOrigTrxCode
     */
    @MetaData (size=4, scale=0, offset=104, required=false)
    public String getOrigTrxCode();
    	
    /**
     * Set the value of origTrxCode.
	 * @param value the new value of origTrxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrigTrxCode
     */
    public void setOrigTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payDescription.
     * @return the value of payDescription.
	 * @see #setPayDescription
     */
    @MetaData (size=100, scale=0, offset=108, required=false)
    public String getPayDescription();
    	
    /**
     * Set the value of payDescription.
	 * @param value the new value of payDescription.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayDescription
     */
    public void setPayDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originatorCode.
     * @return the value of originatorCode.
	 * @see #setOriginatorCode
     */
    @MetaData (size=8, scale=0, offset=208, required=false)
    public String getOriginatorCode();
    	
    /**
     * Set the value of originatorCode.
	 * @param value the new value of originatorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginatorCode
     */
    public void setOriginatorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueDate.
     * @return the value of issueDate.
	 * @see #setIssueDate
     */
    @MetaData (size=8, scale=0, offset=216, required=false)
    public Date getIssueDate();
    	
    /**
     * Set the value of issueDate.
	 * @param value the new value of issueDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueDate
     */
    public void setIssueDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of statCompanyCode.
     * @return the value of statCompanyCode.
	 * @see #setStatCompanyCode
     */
    @MetaData (size=3, scale=0, offset=224, required=false)
    public String getStatCompanyCode();
    	
    /**
     * Set the value of statCompanyCode.
	 * @param value the new value of statCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatCompanyCode
     */
    public void setStatCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distributorNumber.
     * @return the value of distributorNumber.
	 * @see #setDistributorNumber
     */
    @MetaData (size=6, scale=0, offset=227, required=false)
    public String getDistributorNumber();
    	
    /**
     * Set the value of distributorNumber.
	 * @param value the new value of distributorNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributorNumber
     */
    public void setDistributorNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=233, required=false)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advancePlanCode.
     * @return the value of advancePlanCode.
	 * @see #setAdvancePlanCode
     */
    @MetaData (size=6, scale=0, offset=239, required=false)
    public String getAdvancePlanCode();
    	
    /**
     * Set the value of advancePlanCode.
	 * @param value the new value of advancePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvancePlanCode
     */
    public void setAdvancePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of retainedAmtOff.
     * @return the value of retainedAmtOff.
	 * @see #setRetainedAmtOff
     */
    @MetaData (size=11, scale=2, offset=245, required=false)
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
    @MetaData (size=1, scale=0, offset=251, required=false)
    public String getCommCalcRule();
    	
    /**
     * Set the value of commCalcRule.
	 * @param value the new value of commCalcRule.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommCalcRule
     */
    public void setCommCalcRule(String value) throws BusinessObjectException;
    
    /**
     * Get the value of fileCode.
     * @return the value of fileCode.
	 * @see #setFileCode
     */
    @MetaData (size=5, scale=0, offset=252, required=false)
    public Long getFileCode();
    	
    /**
     * Set the value of fileCode.
	 * @param value the new value of fileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFileCode
     */
    public void setFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalCode.
     * @return the value of reversalCode.
	 * @see #setReversalCode
     */
    @MetaData (size=1, scale=0, offset=255, required=false)
    public String getReversalCode();
    	
    /**
     * Set the value of reversalCode.
	 * @param value the new value of reversalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalCode
     */
    public void setReversalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentFileCode.
     * @return the value of agentFileCode.
	 * @see #setAgentFileCode
     */
    @MetaData (size=9, scale=0, offset=256, required=false)
    public Long getAgentFileCode();
    	
    /**
     * Set the value of agentFileCode.
	 * @param value the new value of agentFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentFileCode
     */
    public void setAgentFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGrpCode.
     * @return the value of producerGrpCode.
	 * @see #setProducerGrpCode
     */
    @MetaData (size=2, scale=0, offset=261, required=false)
    public String getProducerGrpCode();
    	
    /**
     * Set the value of producerGrpCode.
	 * @param value the new value of producerGrpCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGrpCode
     */
    public void setProducerGrpCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commPercentSpl.
     * @return the value of commPercentSpl.
	 * @see #setCommPercentSpl
     */
    @MetaData (size=5, scale=2, offset=263, required=false)
    public Double getCommPercentSpl();
    	
    /**
     * Set the value of commPercentSpl.
	 * @param value the new value of commPercentSpl.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommPercentSpl
     */
    public void setCommPercentSpl(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of fundNumber.
     * @return the value of fundNumber.
	 * @see #setFundNumber
     */
    @MetaData (size=3, scale=0, offset=266, required=false)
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
    @MetaData (size=5, scale=2, offset=269, required=false)
    public Double getProductionPctSpl();
    	
    /**
     * Set the value of productionPctSpl.
	 * @param value the new value of productionPctSpl.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPctSpl
     */
    public void setProductionPctSpl(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of miscRptData1.
     * @return the value of miscRptData1.
	 * @see #setMiscRptData1
     */
    @MetaData (size=10, scale=0, offset=272, required=false)
    public String getMiscRptData1();
    	
    /**
     * Set the value of miscRptData1.
	 * @param value the new value of miscRptData1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiscRptData1
     */
    public void setMiscRptData1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of miscRptData2.
     * @return the value of miscRptData2.
	 * @see #setMiscRptData2
     */
    @MetaData (size=10, scale=0, offset=282, required=false)
    public String getMiscRptData2();
    	
    /**
     * Set the value of miscRptData2.
	 * @param value the new value of miscRptData2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiscRptData2
     */
    public void setMiscRptData2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covPlanCode.
     * @return the value of covPlanCode.
	 * @see #setCovPlanCode
     */
    @MetaData (size=6, scale=0, offset=292, required=false)
    public String getCovPlanCode();
    	
    /**
     * Set the value of covPlanCode.
	 * @param value the new value of covPlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovPlanCode
     */
    public void setCovPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyEffDate.
     * @return the value of policyEffDate.
	 * @see #setPolicyEffDate
     */
    @MetaData (size=8, scale=0, offset=298, required=false)
    public Date getPolicyEffDate();
    	
    /**
     * Set the value of policyEffDate.
	 * @param value the new value of policyEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyEffDate
     */
    public void setPolicyEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumDueDate.
     * @return the value of premiumDueDate.
	 * @see #setPremiumDueDate
     */
    @MetaData (size=8, scale=0, offset=306, required=false)
    public Date getPremiumDueDate();
    	
    /**
     * Set the value of premiumDueDate.
	 * @param value the new value of premiumDueDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumDueDate
     */
    public void setPremiumDueDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pctPaid.
     * @return the value of pctPaid.
	 * @see #setPctPaid
     */
    @MetaData (size=5, scale=2, offset=314, required=false)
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
    @MetaData (size=3, scale=0, offset=317, required=false)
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
    @MetaData (size=1, scale=0, offset=320, required=false)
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
    @MetaData (size=11, scale=2, offset=321, required=false)
    public Double getPremiumAmount();
    	
    /**
     * Set the value of premiumAmount.
	 * @param value the new value of premiumAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumAmount
     */
    public void setPremiumAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of basisAmount.
     * @return the value of basisAmount.
	 * @see #setBasisAmount
     */
    @MetaData (size=11, scale=2, offset=327, required=false)
    public Double getBasisAmount();
    	
    /**
     * Set the value of basisAmount.
	 * @param value the new value of basisAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBasisAmount
     */
    public void setBasisAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentSource.
     * @return the value of paymentSource.
	 * @see #setPaymentSource
     */
    @MetaData (size=2, scale=0, offset=333, required=false)
    public String getPaymentSource();
    	
    /**
     * Set the value of paymentSource.
	 * @param value the new value of paymentSource.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentSource
     */
    public void setPaymentSource(String value) throws BusinessObjectException;
    
    /**
     * Get the value of businessCode.
     * @return the value of businessCode.
	 * @see #setBusinessCode
     */
    @MetaData (size=2, scale=0, offset=335, required=false)
    public String getBusinessCode();
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRate.
     * @return the value of commRate.
	 * @see #setCommRate
     */
    @MetaData (size=11, scale=5, offset=337, required=false)
    public Double getCommRate();
    	
    /**
     * Set the value of commRate.
	 * @param value the new value of commRate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRate
     */
    public void setCommRate(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commAmt.
     * @return the value of commAmt.
	 * @see #setCommAmt
     */
    @MetaData (size=11, scale=3, offset=343, required=false)
    public Double getCommAmt();
    	
    /**
     * Set the value of commAmt.
	 * @param value the new value of commAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommAmt
     */
    public void setCommAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of memoCode.
     * @return the value of memoCode.
	 * @see #setMemoCode
     */
    @MetaData (size=2, scale=0, offset=349, required=false)
    public String getMemoCode();
    	
    /**
     * Set the value of memoCode.
	 * @param value the new value of memoCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMemoCode
     */
    public void setMemoCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sourceCode.
     * @return the value of sourceCode.
	 * @see #setSourceCode
     */
    @MetaData (size=2, scale=0, offset=351, required=false)
    public String getSourceCode();
    	
    /**
     * Set the value of sourceCode.
	 * @param value the new value of sourceCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSourceCode
     */
    public void setSourceCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of rptToStatmInd.
     * @return the value of rptToStatmInd.
	 * @see #setRptToStatmInd
     */
    @MetaData (size=1, scale=0, offset=353, required=false)
    public String getRptToStatmInd();
    	
    /**
     * Set the value of rptToStatmInd.
	 * @param value the new value of rptToStatmInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRptToStatmInd
     */
    public void setRptToStatmInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of adjEarningsInd.
     * @return the value of adjEarningsInd.
	 * @see #setAdjEarningsInd
     */
    @MetaData (size=1, scale=0, offset=354, required=false)
    public String getAdjEarningsInd();
    	
    /**
     * Set the value of adjEarningsInd.
	 * @param value the new value of adjEarningsInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdjEarningsInd
     */
    public void setAdjEarningsInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of entryDefCode.
     * @return the value of entryDefCode.
	 * @see #setEntryDefCode
     */
    @MetaData (size=1, scale=0, offset=355, required=false)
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
    @MetaData (size=11, scale=2, offset=356, required=false)
    public Double getAmountPaid();
    	
    /**
     * Set the value of amountPaid.
	 * @param value the new value of amountPaid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAmountPaid
     */
    public void setAmountPaid(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceBasis.
     * @return the value of advanceBasis.
	 * @see #setAdvanceBasis
     */
    @MetaData (size=1, scale=0, offset=362, required=false)
    public String getAdvanceBasis();
    	
    /**
     * Set the value of advanceBasis.
	 * @param value the new value of advanceBasis.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceBasis
     */
    public void setAdvanceBasis(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentFileCode.
     * @return the value of paymentFileCode.
	 * @see #setPaymentFileCode
     */
    @MetaData (size=5, scale=0, offset=363, required=false)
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
    @MetaData (size=8, scale=0, offset=366, required=false)
    public Date getPaymentEffDate();
    	
    /**
     * Set the value of paymentEffDate.
	 * @param value the new value of paymentEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentEffDate
     */
    public void setPaymentEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of revertCode.
     * @return the value of revertCode.
	 * @see #setRevertCode
     */
    @MetaData (size=1, scale=0, offset=374, required=false)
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
    @MetaData (size=2, scale=0, offset=375, required=false)
    public String getPaymentAccount();
    	
    /**
     * Set the value of paymentAccount.
	 * @param value the new value of paymentAccount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentAccount
     */
    public void setPaymentAccount(String value) throws BusinessObjectException;
    
    /**
     * Get the value of duration.
     * @return the value of duration.
	 * @see #setDuration
     */
    @MetaData (size=2, scale=0, offset=377, required=false)
    public Long getDuration();
    	
    /**
     * Set the value of duration.
	 * @param value the new value of duration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDuration
     */
    public void setDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredLastName.
     * @return the value of insuredLastName.
	 * @see #setInsuredLastName
     */
    @MetaData (size=35, scale=0, offset=379, required=false)
    public String getInsuredLastName();
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentMode.
     * @return the value of paymentMode.
	 * @see #setPaymentMode
     */
    @MetaData (size=2, scale=0, offset=414, required=false)
    public String getPaymentMode();
    	
    /**
     * Set the value of paymentMode.
	 * @param value the new value of paymentMode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentMode
     */
    public void setPaymentMode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountNumber.
     * @return the value of accountNumber.
	 * @see #setAccountNumber
     */
    @MetaData (size=20, scale=0, offset=416, required=false)
    public String getAccountNumber();
    	
    /**
     * Set the value of accountNumber.
	 * @param value the new value of accountNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountNumber
     */
    public void setAccountNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueState.
     * @return the value of issueState.
	 * @see #setIssueState
     */
    @MetaData (size=3, scale=0, offset=436, required=false)
    public String getIssueState();
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueState
     */
    public void setIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paidAgentNumber.
     * @return the value of paidAgentNumber.
	 * @see #setPaidAgentNumber
     */
    @MetaData (size=13, scale=0, offset=439, required=false)
    public String getPaidAgentNumber();
    	
    /**
     * Set the value of paidAgentNumber.
	 * @param value the new value of paidAgentNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidAgentNumber
     */
    public void setPaidAgentNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paySubordAgent.
     * @return the value of paySubordAgent.
	 * @see #setPaySubordAgent
     */
    @MetaData (size=13, scale=0, offset=452, required=false)
    public String getPaySubordAgent();
    	
    /**
     * Set the value of paySubordAgent.
	 * @param value the new value of paySubordAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaySubordAgent
     */
    public void setPaySubordAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paySubLevel.
     * @return the value of paySubLevel.
	 * @see #setPaySubLevel
     */
    @MetaData (size=2, scale=0, offset=465, required=false)
    public Long getPaySubLevel();
    	
    /**
     * Set the value of paySubLevel.
	 * @param value the new value of paySubLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaySubLevel
     */
    public void setPaySubLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of deductOccurrence.
     * @return the value of deductOccurrence.
	 * @see #setDeductOccurrence
     */
    @MetaData (size=2, scale=0, offset=467, required=false)
    public Long getDeductOccurrence();
    	
    /**
     * Set the value of deductOccurrence.
	 * @param value the new value of deductOccurrence.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeductOccurrence
     */
    public void setDeductOccurrence(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffOccurrence.
     * @return the value of payoffOccurrence.
	 * @see #setPayoffOccurrence
     */
    @MetaData (size=2, scale=0, offset=469, required=false)
    public Long getPayoffOccurrence();
    	
    /**
     * Set the value of payoffOccurrence.
	 * @param value the new value of payoffOccurrence.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffOccurrence
     */
    public void setPayoffOccurrence(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of billingClientNum.
     * @return the value of billingClientNum.
	 * @see #setBillingClientNum
     */
    @MetaData (size=15, scale=0, offset=471, required=false)
    public String getBillingClientNum();
    	
    /**
     * Set the value of billingClientNum.
	 * @param value the new value of billingClientNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingClientNum
     */
    public void setBillingClientNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of referralFeeInd.
     * @return the value of referralFeeInd.
	 * @see #setReferralFeeInd
     */
    @MetaData (size=1, scale=0, offset=486, required=false)
    public String getReferralFeeInd();
    	
    /**
     * Set the value of referralFeeInd.
	 * @param value the new value of referralFeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferralFeeInd
     */
    public void setReferralFeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of expAllCalcRule.
     * @return the value of expAllCalcRule.
	 * @see #setExpAllCalcRule
     */
    @MetaData (size=1, scale=0, offset=487, required=false)
    public String getExpAllCalcRule();
    	
    /**
     * Set the value of expAllCalcRule.
	 * @param value the new value of expAllCalcRule.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExpAllCalcRule
     */
    public void setExpAllCalcRule(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumCategory.
     * @return the value of premiumCategory.
	 * @see #setPremiumCategory
     */
    @MetaData (size=1, scale=0, offset=488, required=false)
    public String getPremiumCategory();
    	
    /**
     * Set the value of premiumCategory.
	 * @param value the new value of premiumCategory.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumCategory
     */
    public void setPremiumCategory(String value) throws BusinessObjectException;
    
    /**
     * Get the value of checkDate.
     * @return the value of checkDate.
	 * @see #setCheckDate
     */
    @MetaData (size=8, scale=0, offset=489, required=false)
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
    @MetaData (size=6, scale=0, offset=497, required=false)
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
    @MetaData (size=1, scale=0, offset=503, required=false)
    public String getDebitCreditCode();
    	
    /**
     * Set the value of debitCreditCode.
	 * @param value the new value of debitCreditCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebitCreditCode
     */
    public void setDebitCreditCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of acctgGenInd.
     * @return the value of acctgGenInd.
	 * @see #setAcctgGenInd
     */
    @MetaData (size=1, scale=0, offset=504, required=false)
    public String getAcctgGenInd();
    	
    /**
     * Set the value of acctgGenInd.
	 * @param value the new value of acctgGenInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAcctgGenInd
     */
    public void setAcctgGenInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lineOfBusinessCode.
     * @return the value of lineOfBusinessCode.
	 * @see #setLineOfBusinessCode
     */
    @MetaData (size=3, scale=0, offset=505, required=false)
    public String getLineOfBusinessCode();
    	
    /**
     * Set the value of lineOfBusinessCode.
	 * @param value the new value of lineOfBusinessCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLineOfBusinessCode
     */
    public void setLineOfBusinessCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of holdCode.
     * @return the value of holdCode.
	 * @see #setHoldCode
     */
    @MetaData (size=1, scale=0, offset=508, required=false)
    public String getHoldCode();
    	
    /**
     * Set the value of holdCode.
	 * @param value the new value of holdCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHoldCode
     */
    public void setHoldCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionMethod.
     * @return the value of commissionMethod.
	 * @see #setCommissionMethod
     */
    @MetaData (size=1, scale=0, offset=509, required=false)
    public String getCommissionMethod();
    	
    /**
     * Set the value of commissionMethod.
	 * @param value the new value of commissionMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionMethod
     */
    public void setCommissionMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of marketGroupCode.
     * @return the value of marketGroupCode.
	 * @see #setMarketGroupCode
     */
    @MetaData (size=5, scale=0, offset=510, required=false)
    public String getMarketGroupCode();
    	
    /**
     * Set the value of marketGroupCode.
	 * @param value the new value of marketGroupCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMarketGroupCode
     */
    public void setMarketGroupCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agtPayRcCntInd.
     * @return the value of agtPayRcCntInd.
	 * @see #setAgtPayRcCntInd
     */
    @MetaData (size=1, scale=0, offset=515, required=false)
    public String getAgtPayRcCntInd();
    	
    /**
     * Set the value of agtPayRcCntInd.
	 * @param value the new value of agtPayRcCntInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgtPayRcCntInd
     */
    public void setAgtPayRcCntInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartIdNum.
     * @return the value of tradePartIdNum.
	 * @see #setTradePartIdNum
     */
    @MetaData (size=20, scale=0, offset=516, required=false)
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
    @MetaData (size=30, scale=0, offset=536, required=false)
    public String getClearinghouseName();
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePrtCtlNum.
     * @return the value of tradePrtCtlNum.
	 * @see #setTradePrtCtlNum
     */
    @MetaData (size=30, scale=0, offset=566, required=false)
    public String getTradePrtCtlNum();
    	
    /**
     * Set the value of tradePrtCtlNum.
	 * @param value the new value of tradePrtCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePrtCtlNum
     */
    public void setTradePrtCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clearCtlNum.
     * @return the value of clearCtlNum.
	 * @see #setClearCtlNum
     */
    @MetaData (size=30, scale=0, offset=596, required=false)
    public String getClearCtlNum();
    	
    /**
     * Set the value of clearCtlNum.
	 * @param value the new value of clearCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearCtlNum
     */
    public void setClearCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distCustAcctNum.
     * @return the value of distCustAcctNum.
	 * @see #setDistCustAcctNum
     */
    @MetaData (size=30, scale=0, offset=626, required=false)
    public String getDistCustAcctNum();
    	
    /**
     * Set the value of distCustAcctNum.
	 * @param value the new value of distCustAcctNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistCustAcctNum
     */
    public void setDistCustAcctNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distTrxIdNum.
     * @return the value of distTrxIdNum.
	 * @see #setDistTrxIdNum
     */
    @MetaData (size=30, scale=0, offset=656, required=false)
    public String getDistTrxIdNum();
    	
    /**
     * Set the value of distTrxIdNum.
	 * @param value the new value of distTrxIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistTrxIdNum
     */
    public void setDistTrxIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of applCtlNum.
     * @return the value of applCtlNum.
	 * @see #setApplCtlNum
     */
    @MetaData (size=20, scale=0, offset=686, required=false)
    public String getApplCtlNum();
    	
    /**
     * Set the value of applCtlNum.
	 * @param value the new value of applCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApplCtlNum
     */
    public void setApplCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planEffDate.
     * @return the value of planEffDate.
	 * @see #setPlanEffDate
     */
    @MetaData (size=8, scale=0, offset=706, required=false)
    public Date getPlanEffDate();
    	
    /**
     * Set the value of planEffDate.
	 * @param value the new value of planEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanEffDate
     */
    public void setPlanEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of underAcceptDate.
     * @return the value of underAcceptDate.
	 * @see #setUnderAcceptDate
     */
    @MetaData (size=8, scale=0, offset=714, required=false)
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
    @MetaData (size=80, scale=0, offset=722, required=false)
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
    @MetaData (size=3, scale=0, offset=802, required=false)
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
    @MetaData (size=4, scale=0, offset=805, required=false)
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
    @MetaData (size=11, scale=2, offset=809, required=false)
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
    @MetaData (size=2, scale=0, offset=815, required=false)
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
    @MetaData (size=12, scale=0, offset=817, required=false)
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
    @MetaData (size=5, scale=0, offset=829, required=false)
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
    @MetaData (size=1, scale=0, offset=834, required=false)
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
    @MetaData (size=6, scale=0, offset=835, required=false)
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
    @MetaData (size=1, scale=0, offset=841, required=false)
    public String getBillingIndicator();
    	
    /**
     * Set the value of billingIndicator.
	 * @param value the new value of billingIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingIndicator
     */
    public void setBillingIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ficaInd.
     * @return the value of ficaInd.
	 * @see #setFicaInd
     */
    @MetaData (size=1, scale=0, offset=842, required=false)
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
    @MetaData (size=10, scale=0, offset=843, required=false)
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
    @MetaData (size=15, scale=0, offset=853, required=false)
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
    @MetaData (size=8, scale=0, offset=868, required=false)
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
    @MetaData (size=1, scale=0, offset=876, required=false)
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
    @MetaData (size=10, scale=0, offset=877, required=false)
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
    @MetaData (size=2, scale=0, offset=887, required=false)
    public String getPositionTypeInd();
    	
    /**
     * Set the value of positionTypeInd.
	 * @param value the new value of positionTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPositionTypeInd
     */
    public void setPositionTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of postingDate.
     * @return the value of postingDate.
	 * @see #setPostingDate
     */
    @MetaData (size=8, scale=0, offset=889, required=false)
    public Date getPostingDate();
    	
    /**
     * Set the value of postingDate.
	 * @param value the new value of postingDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPostingDate
     */
    public void setPostingDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of distributionAmount.
     * @return the value of distributionAmount.
	 * @see #setDistributionAmount
     */
    @MetaData (size=11, scale=2, offset=897, required=false)
    public Double getDistributionAmount();
    	
    /**
     * Set the value of distributionAmount.
	 * @param value the new value of distributionAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributionAmount
     */
    public void setDistributionAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of totalPostingAmount.
     * @return the value of totalPostingAmount.
	 * @see #setTotalPostingAmount
     */
    @MetaData (size=11, scale=2, offset=903, required=false)
    public Double getTotalPostingAmount();
    	
    /**
     * Set the value of totalPostingAmount.
	 * @param value the new value of totalPostingAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalPostingAmount
     */
    public void setTotalPostingAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of postingAmountSign.
     * @return the value of postingAmountSign.
	 * @see #setPostingAmountSign
     */
    @MetaData (size=1, scale=0, offset=909, required=false)
    public String getPostingAmountSign();
    	
    /**
     * Set the value of postingAmountSign.
	 * @param value the new value of postingAmountSign.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPostingAmountSign
     */
    public void setPostingAmountSign(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distributionSplit.
     * @return the value of distributionSplit.
	 * @see #setDistributionSplit
     */
    @MetaData (size=3, scale=0, offset=910, required=false)
    public Long getDistributionSplit();
    	
    /**
     * Set the value of distributionSplit.
	 * @param value the new value of distributionSplit.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributionSplit
     */
    public void setDistributionSplit(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of distributionRoundedInd.
     * @return the value of distributionRoundedInd.
	 * @see #setDistributionRoundedInd
     */
    @MetaData (size=1, scale=0, offset=913, required=false)
    public String getDistributionRoundedInd();
    	
    /**
     * Set the value of distributionRoundedInd.
	 * @param value the new value of distributionRoundedInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributionRoundedInd
     */
    public void setDistributionRoundedInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distTableId.
     * @return the value of distTableId.
	 * @see #setDistTableId
     */
    @MetaData (size=3, scale=0, offset=914, required=false)
    public String getDistTableId();
    	
    /**
     * Set the value of distTableId.
	 * @param value the new value of distTableId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistTableId
     */
    public void setDistTableId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of debitCreditInd.
     * @return the value of debitCreditInd.
	 * @see #setDebitCreditInd
     */
    @MetaData (size=1, scale=0, offset=917, required=false)
    public String getDebitCreditInd();
    	
    /**
     * Set the value of debitCreditInd.
	 * @param value the new value of debitCreditInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebitCreditInd
     */
    public void setDebitCreditInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distMemoCode.
     * @return the value of distMemoCode.
	 * @see #setDistMemoCode
     */
    @MetaData (size=2, scale=0, offset=918, required=false)
    public String getDistMemoCode();
    	
    /**
     * Set the value of distMemoCode.
	 * @param value the new value of distMemoCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistMemoCode
     */
    public void setDistMemoCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sourceSystemCode.
     * @return the value of sourceSystemCode.
	 * @see #setSourceSystemCode
     */
    @MetaData (size=2, scale=0, offset=920, required=false)
    public String getSourceSystemCode();
    	
    /**
     * Set the value of sourceSystemCode.
	 * @param value the new value of sourceSystemCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSourceSystemCode
     */
    public void setSourceSystemCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distributionAccessDate.
     * @return the value of distributionAccessDate.
	 * @see #setDistributionAccessDate
     */
    @MetaData (size=8, scale=0, offset=922, required=false)
    public Date getDistributionAccessDate();
    	
    /**
     * Set the value of distributionAccessDate.
	 * @param value the new value of distributionAccessDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributionAccessDate
     */
    public void setDistributionAccessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of compElementOrGroup.
     * @return the value of compElementOrGroup.
	 * @see #setCompElementOrGroup
     */
    @MetaData (size=6, scale=0, offset=930, required=false)
    public String getCompElementOrGroup();
    	
    /**
     * Set the value of compElementOrGroup.
	 * @param value the new value of compElementOrGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompElementOrGroup
     */
    public void setCompElementOrGroup(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productOrGroup.
     * @return the value of productOrGroup.
	 * @see #setProductOrGroup
     */
    @MetaData (size=8, scale=0, offset=936, required=false)
    public String getProductOrGroup();
    	
    /**
     * Set the value of productOrGroup.
	 * @param value the new value of productOrGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductOrGroup
     */
    public void setProductOrGroup(String value) throws BusinessObjectException;
    
    /**
     * Get the value of postingControlNumber.
     * @return the value of postingControlNumber.
	 * @see #setPostingControlNumber
     */
    @MetaData (size=6, scale=0, offset=944, required=false)
    public Long getPostingControlNumber();
    	
    /**
     * Set the value of postingControlNumber.
	 * @param value the new value of postingControlNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPostingControlNumber
     */
    public void setPostingControlNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of detailCompensationElement.
     * @return the value of detailCompensationElement.
	 * @see #setDetailCompensationElement
     */
    @MetaData (size=6, scale=0, offset=950, required=false)
    public String getDetailCompensationElement();
    	
    /**
     * Set the value of detailCompensationElement.
	 * @param value the new value of detailCompensationElement.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDetailCompensationElement
     */
    public void setDetailCompensationElement(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nonDistributionAccountId.
     * @return the value of nonDistributionAccountId.
	 * @see #setNonDistributionAccountId
     */
    @MetaData (size=6, scale=0, offset=956, required=false)
    public String getNonDistributionAccountId();
    	
    /**
     * Set the value of nonDistributionAccountId.
	 * @param value the new value of nonDistributionAccountId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNonDistributionAccountId
     */
    public void setNonDistributionAccountId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payProcessInd.
     * @return the value of payProcessInd.
	 * @see #setPayProcessInd
     */
    @MetaData (size=1, scale=0, offset=962, required=false)
    public String getPayProcessInd();
    	
    /**
     * Set the value of payProcessInd.
	 * @param value the new value of payProcessInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayProcessInd
     */
    public void setPayProcessInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of primaryAccountInd.
     * @return the value of primaryAccountInd.
	 * @see #setPrimaryAccountInd
     */
    @MetaData (size=1, scale=0, offset=963, required=false)
    public String getPrimaryAccountInd();
    	
    /**
     * Set the value of primaryAccountInd.
	 * @param value the new value of primaryAccountInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrimaryAccountInd
     */
    public void setPrimaryAccountInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of recordType.
     * @return the value of recordType.
	 * @see #setRecordType
     */
    @MetaData (size=1, scale=0, offset=964, required=false)
    public String getRecordType();
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecordType
     */
    public void setRecordType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of vestingPercent.
     * @return the value of vestingPercent.
	 * @see #setVestingPercent
     */
    @MetaData (size=11, scale=3, offset=965, required=false)
    public Double getVestingPercent();
    	
    /**
     * Set the value of vestingPercent.
	 * @param value the new value of vestingPercent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getVestingPercent
     */
    public void setVestingPercent(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfLives.
     * @return the value of numberOfLives.
	 * @see #setNumberOfLives
     */
    @MetaData (size=7, scale=0, offset=971, required=false)
    public Long getNumberOfLives();
    	
    /**
     * Set the value of numberOfLives.
	 * @param value the new value of numberOfLives.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfLives
     */
    public void setNumberOfLives(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of receiverId.
     * @return the value of receiverId.
	 * @see #setReceiverId
     */
    @MetaData (size=10, scale=0, offset=975, required=false)
    public String getReceiverId();
    	
    /**
     * Set the value of receiverId.
	 * @param value the new value of receiverId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReceiverId
     */
    public void setReceiverId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statementAgent.
     * @return the value of statementAgent.
	 * @see #setStatementAgent
     */
    @MetaData (size=10, scale=0, offset=985, required=false)
    public String getStatementAgent();
    	
    /**
     * Set the value of statementAgent.
	 * @param value the new value of statementAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatementAgent
     */
    public void setStatementAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payRecordType.
     * @return the value of payRecordType.
	 * @see #setPayRecordType
     */
    @MetaData (size=1, scale=0, offset=995, required=false)
    public String getPayRecordType();
    	
    /**
     * Set the value of payRecordType.
	 * @param value the new value of payRecordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayRecordType
     */
    public void setPayRecordType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of assigneeTaxId.
     * @return the value of assigneeTaxId.
	 * @see #setAssigneeTaxId
     */
    @MetaData (size=16, scale=0, offset=996, required=false)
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
    @MetaData (size=1, scale=0, offset=1012, required=false)
    public String getDecreaseTaxInc();
    	
    /**
     * Set the value of decreaseTaxInc.
	 * @param value the new value of decreaseTaxInc.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDecreaseTaxInc
     */
    public void setDecreaseTaxInc(String value) throws BusinessObjectException;
    
    /**
     * Get the value of earningsDirectionInd.
     * @return the value of earningsDirectionInd.
	 * @see #setEarningsDirectionInd
     */
    @MetaData (size=1, scale=0, offset=1013, required=false)
    public String getEarningsDirectionInd();
    	
    /**
     * Set the value of earningsDirectionInd.
	 * @param value the new value of earningsDirectionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEarningsDirectionInd
     */
    public void setEarningsDirectionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contraPremiumInd.
     * @return the value of contraPremiumInd.
	 * @see #setContraPremiumInd
     */
    @MetaData (size=1, scale=0, offset=1014, required=false)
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
    @MetaData (size=2, scale=0, offset=1015, required=false)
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
    @MetaData (size=2, scale=0, offset=1017, required=false)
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
    @MetaData (size=2, scale=0, offset=1019, required=false)
    public String getCommRteVarCdeC();
    	
    /**
     * Set the value of commRteVarCdeC.
	 * @param value the new value of commRteVarCdeC.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRteVarCdeC
     */
    public void setCommRteVarCdeC(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productCode.
     * @return the value of productCode.
	 * @see #setProductCode
     */
    @MetaData (size=2, scale=0, offset=1021, required=false)
    public String getProductCode();
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductCode
     */
    public void setProductCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of updateCheckAmtInd.
     * @return the value of updateCheckAmtInd.
	 * @see #setUpdateCheckAmtInd
     */
    @MetaData (size=1, scale=0, offset=1023, required=false)
    public String getUpdateCheckAmtInd();
    	
    /**
     * Set the value of updateCheckAmtInd.
	 * @param value the new value of updateCheckAmtInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUpdateCheckAmtInd
     */
    public void setUpdateCheckAmtInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of heldIndicator.
     * @return the value of heldIndicator.
	 * @see #setHeldIndicator
     */
    @MetaData (size=1, scale=0, offset=1024, required=false)
    public String getHeldIndicator();
    	
    /**
     * Set the value of heldIndicator.
	 * @param value the new value of heldIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHeldIndicator
     */
    public void setHeldIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseErrorCode.
     * @return the value of licenseErrorCode.
	 * @see #setLicenseErrorCode
     */
    @MetaData (size=4, scale=0, offset=1025, required=false)
    public String getLicenseErrorCode();
    	
    /**
     * Set the value of licenseErrorCode.
	 * @param value the new value of licenseErrorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseErrorCode
     */
    public void setLicenseErrorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nsfIndicator.
     * @return the value of nsfIndicator.
	 * @see #setNsfIndicator
     */
    @MetaData (size=1, scale=0, offset=1029, required=false)
    public String getNsfIndicator();
    	
    /**
     * Set the value of nsfIndicator.
	 * @param value the new value of nsfIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNsfIndicator
     */
    public void setNsfIndicator(String value) throws BusinessObjectException;
}
