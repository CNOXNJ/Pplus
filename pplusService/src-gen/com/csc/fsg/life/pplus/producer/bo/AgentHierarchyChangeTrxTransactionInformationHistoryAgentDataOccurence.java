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
 * Interface for AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence object.
 */
public interface AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence
	extends UserContextAware
{
    
    /**
     * Get the value of historyAgentId.
     * @return the value of historyAgentId.
	 * @see #setHistoryAgentId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
    public String getHistoryAgentId();
    	
    /**
     * Set the value of historyAgentId.
	 * @param value the new value of historyAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryAgentId
     */
    public void setHistoryAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyAgentProfile.
     * @return the value of historyAgentProfile.
	 * @see #setHistoryAgentProfile
     */
    @MetaData (size=3, scale=0, offset=10, required=false)
    public String getHistoryAgentProfile();
    	
    /**
     * Set the value of historyAgentProfile.
	 * @param value the new value of historyAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryAgentProfile
     */
    public void setHistoryAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyHierarchyLevel.
     * @return the value of historyHierarchyLevel.
	 * @see #setHistoryHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=13, required=false)
    public Long getHistoryHierarchyLevel();
    	
    /**
     * Set the value of historyHierarchyLevel.
	 * @param value the new value of historyHierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryHierarchyLevel
     */
    public void setHistoryHierarchyLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of historyContractType.
     * @return the value of historyContractType.
	 * @see #setHistoryContractType
     */
    @MetaData (size=6, scale=0, offset=15, required=false)
    public String getHistoryContractType();
    	
    /**
     * Set the value of historyContractType.
	 * @param value the new value of historyContractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryContractType
     */
    public void setHistoryContractType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyCommRateOvride.
     * @return the value of historyCommRateOvride.
	 * @see #setHistoryCommRateOvride
     */
    @MetaData (size=9, scale=6, offset=21, required=false)
    public Double getHistoryCommRateOvride();
    	
    /**
     * Set the value of historyCommRateOvride.
	 * @param value the new value of historyCommRateOvride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryCommRateOvride
     */
    public void setHistoryCommRateOvride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of historyTableEntryOverride.
     * @return the value of historyTableEntryOverride.
	 * @see #setHistoryTableEntryOverride
     */
    @MetaData (size=3, scale=0, offset=26, required=false)
    public String getHistoryTableEntryOverride();
    	
    /**
     * Set the value of historyTableEntryOverride.
	 * @param value the new value of historyTableEntryOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryTableEntryOverride
     */
    public void setHistoryTableEntryOverride(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyOverrideIndicator.
     * @return the value of historyOverrideIndicator.
	 * @see #setHistoryOverrideIndicator
     */
    @MetaData (size=1, scale=0, offset=29, required=false)
    public String getHistoryOverrideIndicator();
    	
    /**
     * Set the value of historyOverrideIndicator.
	 * @param value the new value of historyOverrideIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryOverrideIndicator
     */
    public void setHistoryOverrideIndicator(String value) throws BusinessObjectException;
}
