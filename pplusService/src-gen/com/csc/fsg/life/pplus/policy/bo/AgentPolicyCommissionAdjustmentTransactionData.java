package com.csc.fsg.life.pplus.policy.bo;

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
 * Interface for AgentPolicyCommissionAdjustmentTransactionData object.
 */
public interface AgentPolicyCommissionAdjustmentTransactionData
	extends UserContextAware
{
    
    /**
     * Get the value of statCompanyCode.
     * @return the value of statCompanyCode.
	 * @see #setStatCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getStatCompanyCode();
    	
    /**
     * Set the value of statCompanyCode.
	 * @param value the new value of statCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatCompanyCode
     */
    public void setStatCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredLastName.
     * @return the value of insuredLastName.
	 * @see #setInsuredLastName
     */
    @MetaData (size=35, scale=0, offset=3, required=false)
    public String getInsuredLastName();
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGroup.
     * @return the value of producerGroup.
	 * @see #setProducerGroup
     */
    @MetaData (size=2, scale=0, offset=38, required=false)
    public String getProducerGroup();
    	
    /**
     * Set the value of producerGroup.
	 * @param value the new value of producerGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGroup
     */
    public void setProducerGroup(String value) throws BusinessObjectException;
    
    /**
     * Get the value of writingAgentRoleCode.
     * @return the value of writingAgentRoleCode.
	 * @see #setWritingAgentRoleCode
     */
    @MetaData (size=2, scale=0, offset=40, required=false)
    public String getWritingAgentRoleCode();
    	
    /**
     * Set the value of writingAgentRoleCode.
	 * @param value the new value of writingAgentRoleCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWritingAgentRoleCode
     */
    public void setWritingAgentRoleCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of writingAgentId.
     * @return the value of writingAgentId.
	 * @see #setWritingAgentId
     */
    @MetaData (size=10, scale=0, offset=42, required=false)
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
    @MetaData (size=3, scale=0, offset=52, required=false)
    public String getWritingAgentProfile();
    	
    /**
     * Set the value of writingAgentProfile.
	 * @param value the new value of writingAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWritingAgentProfile
     */
    public void setWritingAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName.
     * @return the value of agentName.
	 * @see #setAgentName
     */
    @MetaData (size=42, scale=0, offset=55, required=false)
    public String getAgentName();
    	
    /**
     * Set the value of agentName.
	 * @param value the new value of agentName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName
     */
    public void setAgentName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commAdjAmt.
     * @return the value of commAdjAmt.
	 * @see #setCommAdjAmt
     */
    @MetaData (size=11, scale=2, offset=97, required=false)
    public Double getCommAdjAmt();
    	
    /**
     * Set the value of commAdjAmt.
	 * @param value the new value of commAdjAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommAdjAmt
     */
    public void setCommAdjAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commAdjAmtAlpha.
     * @return the value of commAdjAmtAlpha.
	 * @see #setCommAdjAmtAlpha
     */
    @MetaData (size=11, scale=0, offset=97, required=false)
    public String getCommAdjAmtAlpha();
    	
    /**
     * Set the value of commAdjAmtAlpha.
	 * @param value the new value of commAdjAmtAlpha.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommAdjAmtAlpha
     */
    public void setCommAdjAmtAlpha(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commCategoryInd.
     * @return the value of commCategoryInd.
	 * @see #setCommCategoryInd
     */
    @MetaData (size=1, scale=0, offset=108, required=false)
    public String getCommCategoryInd();
    	
    /**
     * Set the value of commCategoryInd.
	 * @param value the new value of commCategoryInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommCategoryInd
     */
    public void setCommCategoryInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dbCrInd.
     * @return the value of dbCrInd.
	 * @see #setDbCrInd
     */
    @MetaData (size=1, scale=0, offset=109, required=false, avref="CreditDebitInd")
    public String getDbCrInd();
    	
    /**
     * Set the value of dbCrInd.
	 * @param value the new value of dbCrInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDbCrInd
     */
    public void setDbCrInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eraServiceFeeCode.
     * @return the value of eraServiceFeeCode.
	 * @see #setEraServiceFeeCode
     */
    @MetaData (size=1, scale=0, offset=110, required=false)
    public String getEraServiceFeeCode();
    	
    /**
     * Set the value of eraServiceFeeCode.
	 * @param value the new value of eraServiceFeeCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEraServiceFeeCode
     */
    public void setEraServiceFeeCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of durationInd.
     * @return the value of durationInd.
	 * @see #setDurationInd
     */
    @MetaData (size=2, scale=0, offset=111, required=false)
    public Long getDurationInd();
    	
    /**
     * Set the value of durationInd.
	 * @param value the new value of durationInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDurationInd
     */
    public void setDurationInd(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of reasonCodeInd.
     * @return the value of reasonCodeInd.
	 * @see #setReasonCodeInd
     */
    @MetaData (size=2, scale=0, offset=113, required=false, avref="ReasonCodeInd")
    public String getReasonCodeInd();
    	
    /**
     * Set the value of reasonCodeInd.
	 * @param value the new value of reasonCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReasonCodeInd
     */
    public void setReasonCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of journalizationInd.
     * @return the value of journalizationInd.
	 * @see #setJournalizationInd
     */
    @MetaData (size=1, scale=0, offset=115, required=false)
    public String getJournalizationInd();
    	
    /**
     * Set the value of journalizationInd.
	 * @param value the new value of journalizationInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getJournalizationInd
     */
    public void setJournalizationInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sourceCodeInd.
     * @return the value of sourceCodeInd.
	 * @see #setSourceCodeInd
     */
    @MetaData (size=2, scale=0, offset=116, required=false, avref="SourceCodeInd")
    public String getSourceCodeInd();
    	
    /**
     * Set the value of sourceCodeInd.
	 * @param value the new value of sourceCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSourceCodeInd
     */
    public void setSourceCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of memoCodeInd.
     * @return the value of memoCodeInd.
	 * @see #setMemoCodeInd
     */
    @MetaData (size=2, scale=0, offset=118, required=false, avref="MemoCodeInd")
    public String getMemoCodeInd();
    	
    /**
     * Set the value of memoCodeInd.
	 * @param value the new value of memoCodeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMemoCodeInd
     */
    public void setMemoCodeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reportToStatementInd.
     * @return the value of reportToStatementInd.
	 * @see #setReportToStatementInd
     */
    @MetaData (size=1, scale=0, offset=120, required=false)
    public String getReportToStatementInd();
    	
    /**
     * Set the value of reportToStatementInd.
	 * @param value the new value of reportToStatementInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReportToStatementInd
     */
    public void setReportToStatementInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of adjEarningsInd.
     * @return the value of adjEarningsInd.
	 * @see #setAdjEarningsInd
     */
    @MetaData (size=1, scale=0, offset=121, required=false)
    public String getAdjEarningsInd();
    	
    /**
     * Set the value of adjEarningsInd.
	 * @param value the new value of adjEarningsInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdjEarningsInd
     */
    public void setAdjEarningsInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of adjDescription.
     * @return the value of adjDescription.
	 * @see #setAdjDescription
     */
    @MetaData (size=40, scale=0, offset=122, required=false)
    public String getAdjDescription();
    	
    /**
     * Set the value of adjDescription.
	 * @param value the new value of adjDescription.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdjDescription
     */
    public void setAdjDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of bwPlanId.
     * @return the value of bwPlanId.
	 * @see #setBwPlanId
     */
    @MetaData (size=8, scale=0, offset=162, required=false)
    public String getBwPlanId();
    	
    /**
     * Set the value of bwPlanId.
	 * @param value the new value of bwPlanId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBwPlanId
     */
    public void setBwPlanId(String value) throws BusinessObjectException;
}
