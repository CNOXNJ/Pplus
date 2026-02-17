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
 * Interface for PolicyAdvancesInqAdvanceArea object.
 */
public interface PolicyAdvancesInqAdvanceArea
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
     * Get the value of producerGroupCode.
     * @return the value of producerGroupCode.
	 * @see #setProducerGroupCode
     */
    @MetaData (size=2, scale=0, offset=18, required=false)
    public String getProducerGroupCode();
    	
    /**
     * Set the value of producerGroupCode.
	 * @param value the new value of producerGroupCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGroupCode
     */
    public void setProducerGroupCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentRoleCode.
     * @return the value of level1AgentRoleCode.
	 * @see #setLevel1AgentRoleCode
     */
    @MetaData (size=2, scale=0, offset=20, required=false)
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
    @MetaData (size=10, scale=0, offset=22, required=false)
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
    @MetaData (size=3, scale=0, offset=32, required=false)
    public String getLevel1AgentProfile();
    	
    /**
     * Set the value of level1AgentProfile.
	 * @param value the new value of level1AgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentProfile
     */
    public void setLevel1AgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=35, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=45, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageSequenceNo.
     * @return the value of coverageSequenceNo.
	 * @see #setCoverageSequenceNo
     */
    @MetaData (size=2, scale=0, offset=48, required=false)
    public String getCoverageSequenceNo();
    	
    /**
     * Set the value of coverageSequenceNo.
	 * @param value the new value of coverageSequenceNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageSequenceNo
     */
    public void setCoverageSequenceNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceEffectiveDate.
     * @return the value of advanceEffectiveDate.
	 * @see #setAdvanceEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=50, required=false)
    public Date getAdvanceEffectiveDate();
    	
    /**
     * Set the value of advanceEffectiveDate.
	 * @param value the new value of advanceEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceEffectiveDate
     */
    public void setAdvanceEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of initialAdvanceAmount.
     * @return the value of initialAdvanceAmount.
	 * @see #setInitialAdvanceAmount
     */
    @MetaData (size=11, scale=2, offset=58, required=false)
    public Double getInitialAdvanceAmount();
    	
    /**
     * Set the value of initialAdvanceAmount.
	 * @param value the new value of initialAdvanceAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInitialAdvanceAmount
     */
    public void setInitialAdvanceAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of offsetRecoupTotal.
     * @return the value of offsetRecoupTotal.
	 * @see #setOffsetRecoupTotal
     */
    @MetaData (size=11, scale=2, offset=64, required=false)
    public Double getOffsetRecoupTotal();
    	
    /**
     * Set the value of offsetRecoupTotal.
	 * @param value the new value of offsetRecoupTotal.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOffsetRecoupTotal
     */
    public void setOffsetRecoupTotal(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of scheduledRecoupmentDate.
     * @return the value of scheduledRecoupmentDate.
	 * @see #setScheduledRecoupmentDate
     */
    @MetaData (size=8, scale=0, offset=70, required=false)
    public Date getScheduledRecoupmentDate();
    	
    /**
     * Set the value of scheduledRecoupmentDate.
	 * @param value the new value of scheduledRecoupmentDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getScheduledRecoupmentDate
     */
    public void setScheduledRecoupmentDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceToDate.
     * @return the value of advanceToDate.
	 * @see #setAdvanceToDate
     */
    @MetaData (size=8, scale=0, offset=78, required=false)
    public Date getAdvanceToDate();
    	
    /**
     * Set the value of advanceToDate.
	 * @param value the new value of advanceToDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceToDate
     */
    public void setAdvanceToDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=86, required=false)
    public String getUserArea1();
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevel.
     * @return the value of hierarchyLevel.
	 * @see #setHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=205, required=false)
    public Long getHierarchyLevel();
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevelR.
     * @return the value of hierarchyLevelR.
	 * @see #setHierarchyLevelR
     */
    @MetaData (size=2, scale=0, offset=205, required=false)
    public String getHierarchyLevelR();
    	
    /**
     * Set the value of hierarchyLevelR.
	 * @param value the new value of hierarchyLevelR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevelR
     */
    public void setHierarchyLevelR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentName.
     * @return the value of agentName.
	 * @see #setAgentName
     */
    @MetaData (size=60, scale=0, offset=207, required=false)
    public String getAgentName();
    	
    /**
     * Set the value of agentName.
	 * @param value the new value of agentName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentName
     */
    public void setAgentName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of writingAgentName.
     * @return the value of writingAgentName.
	 * @see #setWritingAgentName
     */
    @MetaData (size=60, scale=0, offset=267, required=false)
    public String getWritingAgentName();
    	
    /**
     * Set the value of writingAgentName.
	 * @param value the new value of writingAgentName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWritingAgentName
     */
    public void setWritingAgentName(String value) throws BusinessObjectException;
}
