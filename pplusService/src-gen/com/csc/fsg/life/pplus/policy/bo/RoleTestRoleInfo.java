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
 * Interface for RoleTestRoleInfo object.
 */
public interface RoleTestRoleInfo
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
     * Get the value of planId.
     * @return the value of planId.
	 * @see #setPlanId
     */
    @MetaData (size=15, scale=0, offset=3, required=false)
    public String getPlanId();
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanId
     */
    public void setPlanId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of signingAgent.
     * @return the value of signingAgent.
	 * @see #setSigningAgent
     */
    @MetaData (size=10, scale=0, offset=18, required=true)
    public String getSigningAgent();
    	
    /**
     * Set the value of signingAgent.
	 * @param value the new value of signingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSigningAgent
     */
    public void setSigningAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of roleCode.
     * @return the value of roleCode.
	 * @see #setRoleCode
     */
    @MetaData (size=2, scale=0, offset=28, required=false, avref="RoleCode")
    public String getRoleCode();
    	
    /**
     * Set the value of roleCode.
	 * @param value the new value of roleCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRoleCode
     */
    public void setRoleCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of roleTermDte.
     * @return the value of roleTermDte.
	 * @see #setRoleTermDte
     */
    @MetaData (size=8, scale=0, offset=30, required=false)
    public Date getRoleTermDte();
    	
    /**
     * Set the value of roleTermDte.
	 * @param value the new value of roleTermDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRoleTermDte
     */
    public void setRoleTermDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of roleEffDte.
     * @return the value of roleEffDte.
	 * @see #setRoleEffDte
     */
    @MetaData (size=8, scale=0, offset=38, required=false)
    public Date getRoleEffDte();
    	
    /**
     * Set the value of roleEffDte.
	 * @param value the new value of roleEffDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRoleEffDte
     */
    public void setRoleEffDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of roleLastChgDte.
     * @return the value of roleLastChgDte.
	 * @see #setRoleLastChgDte
     */
    @MetaData (size=8, scale=0, offset=46, required=false)
    public Date getRoleLastChgDte();
    	
    /**
     * Set the value of roleLastChgDte.
	 * @param value the new value of roleLastChgDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRoleLastChgDte
     */
    public void setRoleLastChgDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of roleLastChgOperator.
     * @return the value of roleLastChgOperator.
	 * @see #setRoleLastChgOperator
     */
    @MetaData (size=8, scale=0, offset=54, required=false)
    public String getRoleLastChgOperator();
    	
    /**
     * Set the value of roleLastChgOperator.
	 * @param value the new value of roleLastChgOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRoleLastChgOperator
     */
    public void setRoleLastChgOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfAgentSplits.
     * @return the value of numberOfAgentSplits.
	 * @see #setNumberOfAgentSplits
     */
    @MetaData (size=2, scale=0, offset=62, required=false)
    public Long getNumberOfAgentSplits();
    	
    /**
     * Set the value of numberOfAgentSplits.
	 * @param value the new value of numberOfAgentSplits.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfAgentSplits
     */
    public void setNumberOfAgentSplits(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of termReasonCode.
     * @return the value of termReasonCode.
	 * @see #setTermReasonCode
     */
    @MetaData (size=2, scale=0, offset=64, required=false, avref="TerminationReason")
    public String getTermReasonCode();
    	
    /**
     * Set the value of termReasonCode.
	 * @param value the new value of termReasonCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermReasonCode
     */
    public void setTermReasonCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of roleUsedByPcr.
     * @return the value of roleUsedByPcr.
	 * @see #setRoleUsedByPcr
     */
    @MetaData (size=1, scale=0, offset=66, required=false)
    public String getRoleUsedByPcr();
    	
    /**
     * Set the value of roleUsedByPcr.
	 * @param value the new value of roleUsedByPcr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRoleUsedByPcr
     */
    public void setRoleUsedByPcr(String value) throws BusinessObjectException;
    
    /**
     * Get the value of roleTermNextInd.
     * @return the value of roleTermNextInd.
	 * @see #setRoleTermNextInd
     */
    @MetaData (size=1, scale=0, offset=67, required=false)
    public String getRoleTermNextInd();
    	
    /**
     * Set the value of roleTermNextInd.
	 * @param value the new value of roleTermNextInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRoleTermNextInd
     */
    public void setRoleTermNextInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of roleDelPrevInd.
     * @return the value of roleDelPrevInd.
	 * @see #setRoleDelPrevInd
     */
    @MetaData (size=1, scale=0, offset=68, required=false)
    public String getRoleDelPrevInd();
    	
    /**
     * Set the value of roleDelPrevInd.
	 * @param value the new value of roleDelPrevInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRoleDelPrevInd
     */
    public void setRoleDelPrevInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId1.
     * @return the value of agentId1.
	 * @see #setAgentId1
     */
    @MetaData (size=10, scale=0, offset=69, required=false)
    public String getAgentId1();
    	
    /**
     * Set the value of agentId1.
	 * @param value the new value of agentId1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId1
     */
    public void setAgentId1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile1.
     * @return the value of agentProfile1.
	 * @see #setAgentProfile1
     */
    @MetaData (size=3, scale=0, offset=79, required=false)
    public String getAgentProfile1();
    	
    /**
     * Set the value of agentProfile1.
	 * @param value the new value of agentProfile1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile1
     */
    public void setAgentProfile1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName1.
     * @return the value of agentName1.
	 * @see #setAgentName1
     */
    @MetaData (size=60, scale=0, offset=82, required=false)
    public String getAgentName1();
    	
    /**
     * Set the value of agentName1.
	 * @param value the new value of agentName1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName1
     */
    public void setAgentName1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st1.
     * @return the value of commissionPercentSplit1st1.
	 * @see #setCommissionPercentSplit1st1
     */
    @MetaData (size=5, scale=2, offset=142, required=false)
    public Double getCommissionPercentSplit1st1();
    	
    /**
     * Set the value of commissionPercentSplit1st1.
	 * @param value the new value of commissionPercentSplit1st1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st1
     */
    public void setCommissionPercentSplit1st1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl1.
     * @return the value of commissionPercentSplitRnl1.
	 * @see #setCommissionPercentSplitRnl1
     */
    @MetaData (size=5, scale=2, offset=147, required=false)
    public Double getCommissionPercentSplitRnl1();
    	
    /**
     * Set the value of commissionPercentSplitRnl1.
	 * @param value the new value of commissionPercentSplitRnl1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl1
     */
    public void setCommissionPercentSplitRnl1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st1.
     * @return the value of productionPercentSplit1st1.
	 * @see #setProductionPercentSplit1st1
     */
    @MetaData (size=5, scale=2, offset=152, required=false)
    public Double getProductionPercentSplit1st1();
    	
    /**
     * Set the value of productionPercentSplit1st1.
	 * @param value the new value of productionPercentSplit1st1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st1
     */
    public void setProductionPercentSplit1st1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl1.
     * @return the value of productionPercentSplitRnl1.
	 * @see #setProductionPercentSplitRnl1
     */
    @MetaData (size=5, scale=2, offset=157, required=false)
    public Double getProductionPercentSplitRnl1();
    	
    /**
     * Set the value of productionPercentSplitRnl1.
	 * @param value the new value of productionPercentSplitRnl1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl1
     */
    public void setProductionPercentSplitRnl1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId2.
     * @return the value of agentId2.
	 * @see #setAgentId2
     */
    @MetaData (size=10, scale=0, offset=162, required=false)
    public String getAgentId2();
    	
    /**
     * Set the value of agentId2.
	 * @param value the new value of agentId2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId2
     */
    public void setAgentId2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile2.
     * @return the value of agentProfile2.
	 * @see #setAgentProfile2
     */
    @MetaData (size=3, scale=0, offset=172, required=false)
    public String getAgentProfile2();
    	
    /**
     * Set the value of agentProfile2.
	 * @param value the new value of agentProfile2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile2
     */
    public void setAgentProfile2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName2.
     * @return the value of agentName2.
	 * @see #setAgentName2
     */
    @MetaData (size=60, scale=0, offset=175, required=false)
    public String getAgentName2();
    	
    /**
     * Set the value of agentName2.
	 * @param value the new value of agentName2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName2
     */
    public void setAgentName2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st2.
     * @return the value of commissionPercentSplit1st2.
	 * @see #setCommissionPercentSplit1st2
     */
    @MetaData (size=5, scale=2, offset=235, required=false)
    public Double getCommissionPercentSplit1st2();
    	
    /**
     * Set the value of commissionPercentSplit1st2.
	 * @param value the new value of commissionPercentSplit1st2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st2
     */
    public void setCommissionPercentSplit1st2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl2.
     * @return the value of commissionPercentSplitRnl2.
	 * @see #setCommissionPercentSplitRnl2
     */
    @MetaData (size=5, scale=2, offset=240, required=false)
    public Double getCommissionPercentSplitRnl2();
    	
    /**
     * Set the value of commissionPercentSplitRnl2.
	 * @param value the new value of commissionPercentSplitRnl2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl2
     */
    public void setCommissionPercentSplitRnl2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st2.
     * @return the value of productionPercentSplit1st2.
	 * @see #setProductionPercentSplit1st2
     */
    @MetaData (size=5, scale=2, offset=245, required=false)
    public Double getProductionPercentSplit1st2();
    	
    /**
     * Set the value of productionPercentSplit1st2.
	 * @param value the new value of productionPercentSplit1st2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st2
     */
    public void setProductionPercentSplit1st2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl2.
     * @return the value of productionPercentSplitRnl2.
	 * @see #setProductionPercentSplitRnl2
     */
    @MetaData (size=5, scale=2, offset=250, required=false)
    public Double getProductionPercentSplitRnl2();
    	
    /**
     * Set the value of productionPercentSplitRnl2.
	 * @param value the new value of productionPercentSplitRnl2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl2
     */
    public void setProductionPercentSplitRnl2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId3.
     * @return the value of agentId3.
	 * @see #setAgentId3
     */
    @MetaData (size=10, scale=0, offset=255, required=false)
    public String getAgentId3();
    	
    /**
     * Set the value of agentId3.
	 * @param value the new value of agentId3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId3
     */
    public void setAgentId3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile3.
     * @return the value of agentProfile3.
	 * @see #setAgentProfile3
     */
    @MetaData (size=3, scale=0, offset=265, required=false)
    public String getAgentProfile3();
    	
    /**
     * Set the value of agentProfile3.
	 * @param value the new value of agentProfile3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile3
     */
    public void setAgentProfile3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName3.
     * @return the value of agentName3.
	 * @see #setAgentName3
     */
    @MetaData (size=60, scale=0, offset=268, required=false)
    public String getAgentName3();
    	
    /**
     * Set the value of agentName3.
	 * @param value the new value of agentName3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName3
     */
    public void setAgentName3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st3.
     * @return the value of commissionPercentSplit1st3.
	 * @see #setCommissionPercentSplit1st3
     */
    @MetaData (size=5, scale=2, offset=328, required=false)
    public Double getCommissionPercentSplit1st3();
    	
    /**
     * Set the value of commissionPercentSplit1st3.
	 * @param value the new value of commissionPercentSplit1st3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st3
     */
    public void setCommissionPercentSplit1st3(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl3.
     * @return the value of commissionPercentSplitRnl3.
	 * @see #setCommissionPercentSplitRnl3
     */
    @MetaData (size=5, scale=2, offset=333, required=false)
    public Double getCommissionPercentSplitRnl3();
    	
    /**
     * Set the value of commissionPercentSplitRnl3.
	 * @param value the new value of commissionPercentSplitRnl3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl3
     */
    public void setCommissionPercentSplitRnl3(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st3.
     * @return the value of productionPercentSplit1st3.
	 * @see #setProductionPercentSplit1st3
     */
    @MetaData (size=5, scale=2, offset=338, required=false)
    public Double getProductionPercentSplit1st3();
    	
    /**
     * Set the value of productionPercentSplit1st3.
	 * @param value the new value of productionPercentSplit1st3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st3
     */
    public void setProductionPercentSplit1st3(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl3.
     * @return the value of productionPercentSplitRnl3.
	 * @see #setProductionPercentSplitRnl3
     */
    @MetaData (size=5, scale=2, offset=343, required=false)
    public Double getProductionPercentSplitRnl3();
    	
    /**
     * Set the value of productionPercentSplitRnl3.
	 * @param value the new value of productionPercentSplitRnl3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl3
     */
    public void setProductionPercentSplitRnl3(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId4.
     * @return the value of agentId4.
	 * @see #setAgentId4
     */
    @MetaData (size=10, scale=0, offset=348, required=false)
    public String getAgentId4();
    	
    /**
     * Set the value of agentId4.
	 * @param value the new value of agentId4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId4
     */
    public void setAgentId4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile4.
     * @return the value of agentProfile4.
	 * @see #setAgentProfile4
     */
    @MetaData (size=3, scale=0, offset=358, required=false)
    public String getAgentProfile4();
    	
    /**
     * Set the value of agentProfile4.
	 * @param value the new value of agentProfile4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile4
     */
    public void setAgentProfile4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName4.
     * @return the value of agentName4.
	 * @see #setAgentName4
     */
    @MetaData (size=60, scale=0, offset=361, required=false)
    public String getAgentName4();
    	
    /**
     * Set the value of agentName4.
	 * @param value the new value of agentName4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName4
     */
    public void setAgentName4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st4.
     * @return the value of commissionPercentSplit1st4.
	 * @see #setCommissionPercentSplit1st4
     */
    @MetaData (size=5, scale=2, offset=421, required=false)
    public Double getCommissionPercentSplit1st4();
    	
    /**
     * Set the value of commissionPercentSplit1st4.
	 * @param value the new value of commissionPercentSplit1st4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st4
     */
    public void setCommissionPercentSplit1st4(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl4.
     * @return the value of commissionPercentSplitRnl4.
	 * @see #setCommissionPercentSplitRnl4
     */
    @MetaData (size=5, scale=2, offset=426, required=false)
    public Double getCommissionPercentSplitRnl4();
    	
    /**
     * Set the value of commissionPercentSplitRnl4.
	 * @param value the new value of commissionPercentSplitRnl4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl4
     */
    public void setCommissionPercentSplitRnl4(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st4.
     * @return the value of productionPercentSplit1st4.
	 * @see #setProductionPercentSplit1st4
     */
    @MetaData (size=5, scale=2, offset=431, required=false)
    public Double getProductionPercentSplit1st4();
    	
    /**
     * Set the value of productionPercentSplit1st4.
	 * @param value the new value of productionPercentSplit1st4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st4
     */
    public void setProductionPercentSplit1st4(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl4.
     * @return the value of productionPercentSplitRnl4.
	 * @see #setProductionPercentSplitRnl4
     */
    @MetaData (size=5, scale=2, offset=436, required=false)
    public Double getProductionPercentSplitRnl4();
    	
    /**
     * Set the value of productionPercentSplitRnl4.
	 * @param value the new value of productionPercentSplitRnl4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl4
     */
    public void setProductionPercentSplitRnl4(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId5.
     * @return the value of agentId5.
	 * @see #setAgentId5
     */
    @MetaData (size=10, scale=0, offset=441, required=false)
    public String getAgentId5();
    	
    /**
     * Set the value of agentId5.
	 * @param value the new value of agentId5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId5
     */
    public void setAgentId5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile5.
     * @return the value of agentProfile5.
	 * @see #setAgentProfile5
     */
    @MetaData (size=3, scale=0, offset=451, required=false)
    public String getAgentProfile5();
    	
    /**
     * Set the value of agentProfile5.
	 * @param value the new value of agentProfile5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile5
     */
    public void setAgentProfile5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName5.
     * @return the value of agentName5.
	 * @see #setAgentName5
     */
    @MetaData (size=60, scale=0, offset=454, required=false)
    public String getAgentName5();
    	
    /**
     * Set the value of agentName5.
	 * @param value the new value of agentName5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName5
     */
    public void setAgentName5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st5.
     * @return the value of commissionPercentSplit1st5.
	 * @see #setCommissionPercentSplit1st5
     */
    @MetaData (size=5, scale=2, offset=514, required=false)
    public Double getCommissionPercentSplit1st5();
    	
    /**
     * Set the value of commissionPercentSplit1st5.
	 * @param value the new value of commissionPercentSplit1st5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st5
     */
    public void setCommissionPercentSplit1st5(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl5.
     * @return the value of commissionPercentSplitRnl5.
	 * @see #setCommissionPercentSplitRnl5
     */
    @MetaData (size=5, scale=2, offset=519, required=false)
    public Double getCommissionPercentSplitRnl5();
    	
    /**
     * Set the value of commissionPercentSplitRnl5.
	 * @param value the new value of commissionPercentSplitRnl5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl5
     */
    public void setCommissionPercentSplitRnl5(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st5.
     * @return the value of productionPercentSplit1st5.
	 * @see #setProductionPercentSplit1st5
     */
    @MetaData (size=5, scale=2, offset=524, required=false)
    public Double getProductionPercentSplit1st5();
    	
    /**
     * Set the value of productionPercentSplit1st5.
	 * @param value the new value of productionPercentSplit1st5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st5
     */
    public void setProductionPercentSplit1st5(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl5.
     * @return the value of productionPercentSplitRnl5.
	 * @see #setProductionPercentSplitRnl5
     */
    @MetaData (size=5, scale=2, offset=529, required=false)
    public Double getProductionPercentSplitRnl5();
    	
    /**
     * Set the value of productionPercentSplitRnl5.
	 * @param value the new value of productionPercentSplitRnl5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl5
     */
    public void setProductionPercentSplitRnl5(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId6.
     * @return the value of agentId6.
	 * @see #setAgentId6
     */
    @MetaData (size=10, scale=0, offset=534, required=false)
    public String getAgentId6();
    	
    /**
     * Set the value of agentId6.
	 * @param value the new value of agentId6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId6
     */
    public void setAgentId6(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile6.
     * @return the value of agentProfile6.
	 * @see #setAgentProfile6
     */
    @MetaData (size=3, scale=0, offset=544, required=false)
    public String getAgentProfile6();
    	
    /**
     * Set the value of agentProfile6.
	 * @param value the new value of agentProfile6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile6
     */
    public void setAgentProfile6(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName6.
     * @return the value of agentName6.
	 * @see #setAgentName6
     */
    @MetaData (size=60, scale=0, offset=547, required=false)
    public String getAgentName6();
    	
    /**
     * Set the value of agentName6.
	 * @param value the new value of agentName6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName6
     */
    public void setAgentName6(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st6.
     * @return the value of commissionPercentSplit1st6.
	 * @see #setCommissionPercentSplit1st6
     */
    @MetaData (size=5, scale=2, offset=607, required=false)
    public Double getCommissionPercentSplit1st6();
    	
    /**
     * Set the value of commissionPercentSplit1st6.
	 * @param value the new value of commissionPercentSplit1st6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st6
     */
    public void setCommissionPercentSplit1st6(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl6.
     * @return the value of commissionPercentSplitRnl6.
	 * @see #setCommissionPercentSplitRnl6
     */
    @MetaData (size=5, scale=2, offset=612, required=false)
    public Double getCommissionPercentSplitRnl6();
    	
    /**
     * Set the value of commissionPercentSplitRnl6.
	 * @param value the new value of commissionPercentSplitRnl6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl6
     */
    public void setCommissionPercentSplitRnl6(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st6.
     * @return the value of productionPercentSplit1st6.
	 * @see #setProductionPercentSplit1st6
     */
    @MetaData (size=5, scale=2, offset=617, required=false)
    public Double getProductionPercentSplit1st6();
    	
    /**
     * Set the value of productionPercentSplit1st6.
	 * @param value the new value of productionPercentSplit1st6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st6
     */
    public void setProductionPercentSplit1st6(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl6.
     * @return the value of productionPercentSplitRnl6.
	 * @see #setProductionPercentSplitRnl6
     */
    @MetaData (size=5, scale=2, offset=622, required=false)
    public Double getProductionPercentSplitRnl6();
    	
    /**
     * Set the value of productionPercentSplitRnl6.
	 * @param value the new value of productionPercentSplitRnl6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl6
     */
    public void setProductionPercentSplitRnl6(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId7.
     * @return the value of agentId7.
	 * @see #setAgentId7
     */
    @MetaData (size=10, scale=0, offset=627, required=false)
    public String getAgentId7();
    	
    /**
     * Set the value of agentId7.
	 * @param value the new value of agentId7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId7
     */
    public void setAgentId7(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile7.
     * @return the value of agentProfile7.
	 * @see #setAgentProfile7
     */
    @MetaData (size=3, scale=0, offset=637, required=false)
    public String getAgentProfile7();
    	
    /**
     * Set the value of agentProfile7.
	 * @param value the new value of agentProfile7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile7
     */
    public void setAgentProfile7(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName7.
     * @return the value of agentName7.
	 * @see #setAgentName7
     */
    @MetaData (size=60, scale=0, offset=640, required=false)
    public String getAgentName7();
    	
    /**
     * Set the value of agentName7.
	 * @param value the new value of agentName7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName7
     */
    public void setAgentName7(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st7.
     * @return the value of commissionPercentSplit1st7.
	 * @see #setCommissionPercentSplit1st7
     */
    @MetaData (size=5, scale=2, offset=700, required=false)
    public Double getCommissionPercentSplit1st7();
    	
    /**
     * Set the value of commissionPercentSplit1st7.
	 * @param value the new value of commissionPercentSplit1st7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st7
     */
    public void setCommissionPercentSplit1st7(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl7.
     * @return the value of commissionPercentSplitRnl7.
	 * @see #setCommissionPercentSplitRnl7
     */
    @MetaData (size=5, scale=2, offset=705, required=false)
    public Double getCommissionPercentSplitRnl7();
    	
    /**
     * Set the value of commissionPercentSplitRnl7.
	 * @param value the new value of commissionPercentSplitRnl7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl7
     */
    public void setCommissionPercentSplitRnl7(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st7.
     * @return the value of productionPercentSplit1st7.
	 * @see #setProductionPercentSplit1st7
     */
    @MetaData (size=5, scale=2, offset=710, required=false)
    public Double getProductionPercentSplit1st7();
    	
    /**
     * Set the value of productionPercentSplit1st7.
	 * @param value the new value of productionPercentSplit1st7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st7
     */
    public void setProductionPercentSplit1st7(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl7.
     * @return the value of productionPercentSplitRnl7.
	 * @see #setProductionPercentSplitRnl7
     */
    @MetaData (size=5, scale=2, offset=715, required=false)
    public Double getProductionPercentSplitRnl7();
    	
    /**
     * Set the value of productionPercentSplitRnl7.
	 * @param value the new value of productionPercentSplitRnl7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl7
     */
    public void setProductionPercentSplitRnl7(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId8.
     * @return the value of agentId8.
	 * @see #setAgentId8
     */
    @MetaData (size=10, scale=0, offset=720, required=false)
    public String getAgentId8();
    	
    /**
     * Set the value of agentId8.
	 * @param value the new value of agentId8.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId8
     */
    public void setAgentId8(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile8.
     * @return the value of agentProfile8.
	 * @see #setAgentProfile8
     */
    @MetaData (size=3, scale=0, offset=730, required=false)
    public String getAgentProfile8();
    	
    /**
     * Set the value of agentProfile8.
	 * @param value the new value of agentProfile8.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile8
     */
    public void setAgentProfile8(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName8.
     * @return the value of agentName8.
	 * @see #setAgentName8
     */
    @MetaData (size=60, scale=0, offset=733, required=false)
    public String getAgentName8();
    	
    /**
     * Set the value of agentName8.
	 * @param value the new value of agentName8.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName8
     */
    public void setAgentName8(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st8.
     * @return the value of commissionPercentSplit1st8.
	 * @see #setCommissionPercentSplit1st8
     */
    @MetaData (size=5, scale=2, offset=793, required=false)
    public Double getCommissionPercentSplit1st8();
    	
    /**
     * Set the value of commissionPercentSplit1st8.
	 * @param value the new value of commissionPercentSplit1st8.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st8
     */
    public void setCommissionPercentSplit1st8(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl8.
     * @return the value of commissionPercentSplitRnl8.
	 * @see #setCommissionPercentSplitRnl8
     */
    @MetaData (size=5, scale=2, offset=798, required=false)
    public Double getCommissionPercentSplitRnl8();
    	
    /**
     * Set the value of commissionPercentSplitRnl8.
	 * @param value the new value of commissionPercentSplitRnl8.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl8
     */
    public void setCommissionPercentSplitRnl8(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st8.
     * @return the value of productionPercentSplit1st8.
	 * @see #setProductionPercentSplit1st8
     */
    @MetaData (size=5, scale=2, offset=803, required=false)
    public Double getProductionPercentSplit1st8();
    	
    /**
     * Set the value of productionPercentSplit1st8.
	 * @param value the new value of productionPercentSplit1st8.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st8
     */
    public void setProductionPercentSplit1st8(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl8.
     * @return the value of productionPercentSplitRnl8.
	 * @see #setProductionPercentSplitRnl8
     */
    @MetaData (size=5, scale=2, offset=808, required=false)
    public Double getProductionPercentSplitRnl8();
    	
    /**
     * Set the value of productionPercentSplitRnl8.
	 * @param value the new value of productionPercentSplitRnl8.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl8
     */
    public void setProductionPercentSplitRnl8(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId9.
     * @return the value of agentId9.
	 * @see #setAgentId9
     */
    @MetaData (size=10, scale=0, offset=813, required=false)
    public String getAgentId9();
    	
    /**
     * Set the value of agentId9.
	 * @param value the new value of agentId9.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId9
     */
    public void setAgentId9(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile9.
     * @return the value of agentProfile9.
	 * @see #setAgentProfile9
     */
    @MetaData (size=3, scale=0, offset=823, required=false)
    public String getAgentProfile9();
    	
    /**
     * Set the value of agentProfile9.
	 * @param value the new value of agentProfile9.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile9
     */
    public void setAgentProfile9(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName9.
     * @return the value of agentName9.
	 * @see #setAgentName9
     */
    @MetaData (size=60, scale=0, offset=826, required=false)
    public String getAgentName9();
    	
    /**
     * Set the value of agentName9.
	 * @param value the new value of agentName9.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName9
     */
    public void setAgentName9(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st9.
     * @return the value of commissionPercentSplit1st9.
	 * @see #setCommissionPercentSplit1st9
     */
    @MetaData (size=5, scale=2, offset=886, required=false)
    public Double getCommissionPercentSplit1st9();
    	
    /**
     * Set the value of commissionPercentSplit1st9.
	 * @param value the new value of commissionPercentSplit1st9.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st9
     */
    public void setCommissionPercentSplit1st9(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl9.
     * @return the value of commissionPercentSplitRnl9.
	 * @see #setCommissionPercentSplitRnl9
     */
    @MetaData (size=5, scale=2, offset=891, required=false)
    public Double getCommissionPercentSplitRnl9();
    	
    /**
     * Set the value of commissionPercentSplitRnl9.
	 * @param value the new value of commissionPercentSplitRnl9.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl9
     */
    public void setCommissionPercentSplitRnl9(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st9.
     * @return the value of productionPercentSplit1st9.
	 * @see #setProductionPercentSplit1st9
     */
    @MetaData (size=5, scale=2, offset=896, required=false)
    public Double getProductionPercentSplit1st9();
    	
    /**
     * Set the value of productionPercentSplit1st9.
	 * @param value the new value of productionPercentSplit1st9.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st9
     */
    public void setProductionPercentSplit1st9(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl9.
     * @return the value of productionPercentSplitRnl9.
	 * @see #setProductionPercentSplitRnl9
     */
    @MetaData (size=5, scale=2, offset=901, required=false)
    public Double getProductionPercentSplitRnl9();
    	
    /**
     * Set the value of productionPercentSplitRnl9.
	 * @param value the new value of productionPercentSplitRnl9.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl9
     */
    public void setProductionPercentSplitRnl9(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId10.
     * @return the value of agentId10.
	 * @see #setAgentId10
     */
    @MetaData (size=10, scale=0, offset=906, required=false)
    public String getAgentId10();
    	
    /**
     * Set the value of agentId10.
	 * @param value the new value of agentId10.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId10
     */
    public void setAgentId10(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile10.
     * @return the value of agentProfile10.
	 * @see #setAgentProfile10
     */
    @MetaData (size=3, scale=0, offset=916, required=false)
    public String getAgentProfile10();
    	
    /**
     * Set the value of agentProfile10.
	 * @param value the new value of agentProfile10.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile10
     */
    public void setAgentProfile10(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName10.
     * @return the value of agentName10.
	 * @see #setAgentName10
     */
    @MetaData (size=60, scale=0, offset=919, required=false)
    public String getAgentName10();
    	
    /**
     * Set the value of agentName10.
	 * @param value the new value of agentName10.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName10
     */
    public void setAgentName10(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplit1st10.
     * @return the value of commissionPercentSplit1st10.
	 * @see #setCommissionPercentSplit1st10
     */
    @MetaData (size=5, scale=2, offset=979, required=false)
    public Double getCommissionPercentSplit1st10();
    	
    /**
     * Set the value of commissionPercentSplit1st10.
	 * @param value the new value of commissionPercentSplit1st10.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplit1st10
     */
    public void setCommissionPercentSplit1st10(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentSplitRnl10.
     * @return the value of commissionPercentSplitRnl10.
	 * @see #setCommissionPercentSplitRnl10
     */
    @MetaData (size=5, scale=2, offset=984, required=false)
    public Double getCommissionPercentSplitRnl10();
    	
    /**
     * Set the value of commissionPercentSplitRnl10.
	 * @param value the new value of commissionPercentSplitRnl10.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentSplitRnl10
     */
    public void setCommissionPercentSplitRnl10(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplit1st10.
     * @return the value of productionPercentSplit1st10.
	 * @see #setProductionPercentSplit1st10
     */
    @MetaData (size=5, scale=2, offset=989, required=false)
    public Double getProductionPercentSplit1st10();
    	
    /**
     * Set the value of productionPercentSplit1st10.
	 * @param value the new value of productionPercentSplit1st10.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplit1st10
     */
    public void setProductionPercentSplit1st10(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentSplitRnl10.
     * @return the value of productionPercentSplitRnl10.
	 * @see #setProductionPercentSplitRnl10
     */
    @MetaData (size=5, scale=2, offset=994, required=false)
    public Double getProductionPercentSplitRnl10();
    	
    /**
     * Set the value of productionPercentSplitRnl10.
	 * @param value the new value of productionPercentSplitRnl10.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentSplitRnl10
     */
    public void setProductionPercentSplitRnl10(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=999, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
}
