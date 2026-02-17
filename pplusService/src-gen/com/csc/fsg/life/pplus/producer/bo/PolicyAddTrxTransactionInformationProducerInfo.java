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
 * Interface for PolicyAddTrxTransactionInformationProducerInfo object.
 */
public interface PolicyAddTrxTransactionInformationProducerInfo
	extends UserContextAware
{
    
    /**
     * Get the value of level1AgentId.
     * @return the value of level1AgentId.
	 * @see #setLevel1AgentId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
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
    @MetaData (size=3, scale=0, offset=10, required=false)
    public String getLevel1AgentProfile();
    	
    /**
     * Set the value of level1AgentProfile.
	 * @param value the new value of level1AgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentProfile
     */
    public void setLevel1AgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercent1st.
     * @return the value of commissionPercent1st.
	 * @see #setCommissionPercent1st
     */
    @MetaData (size=5, scale=2, offset=13, required=false)
    public Double getCommissionPercent1st();
    	
    /**
     * Set the value of commissionPercent1st.
	 * @param value the new value of commissionPercent1st.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercent1st
     */
    public void setCommissionPercent1st(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionPercentRnl.
     * @return the value of commissionPercentRnl.
	 * @see #setCommissionPercentRnl
     */
    @MetaData (size=5, scale=2, offset=16, required=false)
    public Double getCommissionPercentRnl();
    	
    /**
     * Set the value of commissionPercentRnl.
	 * @param value the new value of commissionPercentRnl.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionPercentRnl
     */
    public void setCommissionPercentRnl(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercent1st.
     * @return the value of productionPercent1st.
	 * @see #setProductionPercent1st
     */
    @MetaData (size=5, scale=2, offset=19, required=false)
    public Double getProductionPercent1st();
    	
    /**
     * Set the value of productionPercent1st.
	 * @param value the new value of productionPercent1st.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercent1st
     */
    public void setProductionPercent1st(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productionPercentRnl.
     * @return the value of productionPercentRnl.
	 * @see #setProductionPercentRnl
     */
    @MetaData (size=5, scale=2, offset=22, required=false)
    public Double getProductionPercentRnl();
    	
    /**
     * Set the value of productionPercentRnl.
	 * @param value the new value of productionPercentRnl.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductionPercentRnl
     */
    public void setProductionPercentRnl(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of salesGroup.
     * @return the value of salesGroup.
	 * @see #setSalesGroup
     */
    @MetaData (size=3, scale=0, offset=25, required=false)
    public String getSalesGroup();
    	
    /**
     * Set the value of salesGroup.
	 * @param value the new value of salesGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSalesGroup
     */
    public void setSalesGroup(String value) throws BusinessObjectException;
}
