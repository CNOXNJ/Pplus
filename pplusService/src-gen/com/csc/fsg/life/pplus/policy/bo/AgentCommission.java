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
 * Interface for AgentCommission object.
 */
public interface AgentCommission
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
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=13, required=true)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of compEffDate.
     * @return the value of compEffDate.
	 * @see #setCompEffDate
     */
    @MetaData (size=8, scale=0, offset=16, required=false)
    public Date getCompEffDate();
    	
    /**
     * Set the value of compEffDate.
	 * @param value the new value of compEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompEffDate
     */
    public void setCompEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of superiorAgentId.
     * @return the value of superiorAgentId.
	 * @see #setSuperiorAgentId
     */
    @MetaData (size=10, scale=0, offset=24, required=false)
    public String getSuperiorAgentId();
    	
    /**
     * Set the value of superiorAgentId.
	 * @param value the new value of superiorAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuperiorAgentId
     */
    public void setSuperiorAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of superiorAgentProfile.
     * @return the value of superiorAgentProfile.
	 * @see #setSuperiorAgentProfile
     */
    @MetaData (size=3, scale=0, offset=34, required=false)
    public String getSuperiorAgentProfile();
    	
    /**
     * Set the value of superiorAgentProfile.
	 * @param value the new value of superiorAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuperiorAgentProfile
     */
    public void setSuperiorAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=37, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=45, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of replaceInd.
     * @return the value of replaceInd.
	 * @see #setReplaceInd
     */
    @MetaData (size=1, scale=0, offset=53, required=false)
    public String getReplaceInd();
    	
    /**
     * Set the value of replaceInd.
	 * @param value the new value of replaceInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReplaceInd
     */
    public void setReplaceInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentCommissionAgentCommissionData.
     * @return the value of AgentCommissionAgentCommissionData.
	 * @see #setAgentCommissionAgentCommissionData
     */
    @MetaData (size=368, offset=54)
    public AgentCommissionAgentCommissionData getAgentCommissionAgentCommissionData();

    /**
	 * Sets the value of AgentCommissionAgentCommissionData.
	 * @param value the new value of AgentCommissionAgentCommissionData.
	 * @see #getAgentCommissionAgentCommissionData
	 */
    public void setAgentCommissionAgentCommissionData(AgentCommissionAgentCommissionData value);
    
    /**
     * Get the value of AgentCommissionPlanTableOverrideData.
	 * @return the value of AgentCommissionPlanTableOverrideData
     */
    @MetaData (size=15, occurrenceCount=20, offset=422)
    public List<AgentCommissionPlanTableOverrideData> getAgentCommissionPlanTableOverrideData();
    
    /**
     * Create an new instance of AgentCommissionPlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionPlanTableOverrideData createAgentCommissionPlanTableOverrideData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionPlanTableOverrideData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionPlanTableOverrideData(AgentCommissionPlanTableOverrideData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of c763OverideInd.
     * @return the value of c763OverideInd.
	 * @see #setC763OverideInd
     */
    @MetaData (size=1, scale=0, offset=722, required=false)
    public String getC763OverideInd();
    	
    /**
     * Set the value of c763OverideInd.
	 * @param value the new value of c763OverideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getC763OverideInd
     */
    public void setC763OverideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newTerminationDate.
     * @return the value of newTerminationDate.
	 * @see #setNewTerminationDate
     */
    @MetaData (size=8, scale=0, offset=723, required=false)
    public Date getNewTerminationDate();
    	
    /**
     * Set the value of newTerminationDate.
	 * @param value the new value of newTerminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewTerminationDate
     */
    public void setNewTerminationDate(Date value) throws BusinessObjectException;
}
