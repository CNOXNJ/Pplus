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
 * Interface for AgentValidationLinkInputArea object.
 */
public interface AgentValidationLinkInputArea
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
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=3, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentRoleCode.
     * @return the value of level1AgentRoleCode.
	 * @see #setLevel1AgentRoleCode
     */
    @MetaData (size=2, scale=0, offset=18, required=false)
    public String getLevel1AgentRoleCode();
    	
    /**
     * Set the value of level1AgentRoleCode.
	 * @param value the new value of level1AgentRoleCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentRoleCode
     */
    public void setLevel1AgentRoleCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentId.
     * @return the value of level1AgentId.
	 * @see #setLevel1AgentId
     */
    @MetaData (size=10, scale=0, offset=20, required=false)
    public String getLevel1AgentId();
    	
    /**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentId
     */
    public void setLevel1AgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentProfile.
     * @return the value of level1AgentProfile.
	 * @see #setLevel1AgentProfile
     */
    @MetaData (size=3, scale=0, offset=30, required=false)
    public String getLevel1AgentProfile();
    	
    /**
     * Set the value of level1AgentProfile.
	 * @param value the new value of level1AgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentProfile
     */
    public void setLevel1AgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=33, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of policyEffectiveDate.
     * @return the value of policyEffectiveDate.
	 * @see #setPolicyEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=41, required=false)
    public Date getPolicyEffectiveDate();
    	
    /**
     * Set the value of policyEffectiveDate.
	 * @param value the new value of policyEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyEffectiveDate
     */
    public void setPolicyEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of applicationDate.
     * @return the value of applicationDate.
	 * @see #setApplicationDate
     */
    @MetaData (size=8, scale=0, offset=49, required=false)
    public Date getApplicationDate();
    	
    /**
     * Set the value of applicationDate.
	 * @param value the new value of applicationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApplicationDate
     */
    public void setApplicationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of coveragePlanCode.
     * @return the value of coveragePlanCode.
	 * @see #setCoveragePlanCode
     */
    @MetaData (size=6, scale=0, offset=57, required=false)
    public String getCoveragePlanCode();
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statutoryCompanyCode.
     * @return the value of statutoryCompanyCode.
	 * @see #setStatutoryCompanyCode
     */
    @MetaData (size=3, scale=0, offset=63, required=false)
    public String getStatutoryCompanyCode();
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productCode.
     * @return the value of productCode.
	 * @see #setProductCode
     */
    @MetaData (size=2, scale=0, offset=66, required=false)
    public String getProductCode();
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductCode
     */
    public void setProductCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=68, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGroupCode.
     * @return the value of producerGroupCode.
	 * @see #setProducerGroupCode
     */
    @MetaData (size=2, scale=0, offset=71, required=false)
    public String getProducerGroupCode();
    	
    /**
     * Set the value of producerGroupCode.
	 * @param value the new value of producerGroupCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGroupCode
     */
    public void setProducerGroupCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of bypassEditInd.
     * @return the value of bypassEditInd.
	 * @see #setBypassEditInd
     */
    @MetaData (size=1, scale=0, offset=73, required=false)
    public String getBypassEditInd();
    	
    /**
     * Set the value of bypassEditInd.
	 * @param value the new value of bypassEditInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBypassEditInd
     */
    public void setBypassEditInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of residentState.
     * @return the value of residentState.
	 * @see #setResidentState
     */
    @MetaData (size=3, scale=0, offset=74, required=false)
    public String getResidentState();
    	
    /**
     * Set the value of residentState.
	 * @param value the new value of residentState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getResidentState
     */
    public void setResidentState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentReplacementVerify.
     * @return the value of agentReplacementVerify.
	 * @see #setAgentReplacementVerify
     */
    @MetaData (size=1, scale=0, offset=77, required=false)
    public String getAgentReplacementVerify();
    	
    /**
     * Set the value of agentReplacementVerify.
	 * @param value the new value of agentReplacementVerify.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentReplacementVerify
     */
    public void setAgentReplacementVerify(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueCounty.
     * @return the value of issueCounty.
	 * @see #setIssueCounty
     */
    @MetaData (size=6, scale=0, offset=78, required=false)
    public String getIssueCounty();
    	
    /**
     * Set the value of issueCounty.
	 * @param value the new value of issueCounty.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueCounty
     */
    public void setIssueCounty(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commOption.
     * @return the value of commOption.
	 * @see #setCommOption
     */
    @MetaData (size=4, scale=0, offset=84, required=false)
    public String getCommOption();
    	
    /**
     * Set the value of commOption.
	 * @param value the new value of commOption.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommOption
     */
    public void setCommOption(String value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyOverrideSw.
     * @return the value of hierarchyOverrideSw.
	 * @see #setHierarchyOverrideSw
     */
    @MetaData (size=1, scale=0, offset=88, required=false)
    public String getHierarchyOverrideSw();
    	
    /**
     * Set the value of hierarchyOverrideSw.
	 * @param value the new value of hierarchyOverrideSw.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyOverrideSw
     */
    public void setHierarchyOverrideSw(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageAndSequenceAddedSw.
     * @return the value of coverageAndSequenceAddedSw.
	 * @see #setCoverageAndSequenceAddedSw
     */
    @MetaData (size=1, scale=0, offset=89, required=false)
    public String getCoverageAndSequenceAddedSw();
    	
    /**
     * Set the value of coverageAndSequenceAddedSw.
	 * @param value the new value of coverageAndSequenceAddedSw.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageAndSequenceAddedSw
     */
    public void setCoverageAndSequenceAddedSw(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trxCode.
     * @return the value of trxCode.
	 * @see #setTrxCode
     */
    @MetaData (size=4, scale=0, offset=90, required=false)
    public String getTrxCode();
    	
    /**
     * Set the value of trxCode.
	 * @param value the new value of trxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxCode
     */
    public void setTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumIndicator.
     * @return the value of premiumIndicator.
	 * @see #setPremiumIndicator
     */
    @MetaData (size=1, scale=0, offset=94, required=false)
    public String getPremiumIndicator();
    	
    /**
     * Set the value of premiumIndicator.
	 * @param value the new value of premiumIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumIndicator
     */
    public void setPremiumIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of initialPremInd.
     * @return the value of initialPremInd.
	 * @see #setInitialPremInd
     */
    @MetaData (size=1, scale=0, offset=95, required=false)
    public String getInitialPremInd();
    	
    /**
     * Set the value of initialPremInd.
	 * @param value the new value of initialPremInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInitialPremInd
     */
    public void setInitialPremInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eventIssueState.
     * @return the value of eventIssueState.
	 * @see #setEventIssueState
     */
    @MetaData (size=3, scale=0, offset=96, required=false)
    public String getEventIssueState();
    	
    /**
     * Set the value of eventIssueState.
	 * @param value the new value of eventIssueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEventIssueState
     */
    public void setEventIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pcrHoRecvdDate.
     * @return the value of pcrHoRecvdDate.
	 * @see #setPcrHoRecvdDate
     */
    @MetaData (size=8, scale=0, offset=99, required=false)
    public Date getPcrHoRecvdDate();
    	
    /**
     * Set the value of pcrHoRecvdDate.
	 * @param value the new value of pcrHoRecvdDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPcrHoRecvdDate
     */
    public void setPcrHoRecvdDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pcrApplnState.
     * @return the value of pcrApplnState.
	 * @see #setPcrApplnState
     */
    @MetaData (size=3, scale=0, offset=107, required=false)
    public String getPcrApplnState();
    	
    /**
     * Set the value of pcrApplnState.
	 * @param value the new value of pcrApplnState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPcrApplnState
     */
    public void setPcrApplnState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pcrDeliveryState.
     * @return the value of pcrDeliveryState.
	 * @see #setPcrDeliveryState
     */
    @MetaData (size=3, scale=0, offset=110, required=false)
    public String getPcrDeliveryState();
    	
    /**
     * Set the value of pcrDeliveryState.
	 * @param value the new value of pcrDeliveryState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPcrDeliveryState
     */
    public void setPcrDeliveryState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covHoRecvdDate.
     * @return the value of covHoRecvdDate.
	 * @see #setCovHoRecvdDate
     */
    @MetaData (size=8, scale=0, offset=113, required=false)
    public Date getCovHoRecvdDate();
    	
    /**
     * Set the value of covHoRecvdDate.
	 * @param value the new value of covHoRecvdDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovHoRecvdDate
     */
    public void setCovHoRecvdDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageEffectiveDate.
     * @return the value of coverageEffectiveDate.
	 * @see #setCoverageEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=121, required=false)
    public Date getCoverageEffectiveDate();
    	
    /**
     * Set the value of coverageEffectiveDate.
	 * @param value the new value of coverageEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageEffectiveDate
     */
    public void setCoverageEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of covIssueState.
     * @return the value of covIssueState.
	 * @see #setCovIssueState
     */
    @MetaData (size=3, scale=0, offset=129, required=false)
    public String getCovIssueState();
    	
    /**
     * Set the value of covIssueState.
	 * @param value the new value of covIssueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovIssueState
     */
    public void setCovIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covResidentState.
     * @return the value of covResidentState.
	 * @see #setCovResidentState
     */
    @MetaData (size=3, scale=0, offset=132, required=false)
    public String getCovResidentState();
    	
    /**
     * Set the value of covResidentState.
	 * @param value the new value of covResidentState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovResidentState
     */
    public void setCovResidentState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covApplnState.
     * @return the value of covApplnState.
	 * @see #setCovApplnState
     */
    @MetaData (size=3, scale=0, offset=135, required=false)
    public String getCovApplnState();
    	
    /**
     * Set the value of covApplnState.
	 * @param value the new value of covApplnState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovApplnState
     */
    public void setCovApplnState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covDeliveryState.
     * @return the value of covDeliveryState.
	 * @see #setCovDeliveryState
     */
    @MetaData (size=3, scale=0, offset=138, required=false)
    public String getCovDeliveryState();
    	
    /**
     * Set the value of covDeliveryState.
	 * @param value the new value of covDeliveryState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovDeliveryState
     */
    public void setCovDeliveryState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covIssueCounty.
     * @return the value of covIssueCounty.
	 * @see #setCovIssueCounty
     */
    @MetaData (size=6, scale=0, offset=141, required=false)
    public String getCovIssueCounty();
    	
    /**
     * Set the value of covIssueCounty.
	 * @param value the new value of covIssueCounty.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovIssueCounty
     */
    public void setCovIssueCounty(String value) throws BusinessObjectException;
    
    /**
     * Get the value of thirdPartyAgent.
     * @return the value of thirdPartyAgent.
	 * @see #setThirdPartyAgent
     */
    @MetaData (size=10, scale=0, offset=147, required=false)
    public String getThirdPartyAgent();
    	
    /**
     * Set the value of thirdPartyAgent.
	 * @param value the new value of thirdPartyAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getThirdPartyAgent
     */
    public void setThirdPartyAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of thirdPartyProfile.
     * @return the value of thirdPartyProfile.
	 * @see #setThirdPartyProfile
     */
    @MetaData (size=3, scale=0, offset=157, required=false)
    public String getThirdPartyProfile();
    	
    /**
     * Set the value of thirdPartyProfile.
	 * @param value the new value of thirdPartyProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getThirdPartyProfile
     */
    public void setThirdPartyProfile(String value) throws BusinessObjectException;
}
