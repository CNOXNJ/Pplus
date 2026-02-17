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
 * Interface for AgentCommissionTemplatePlanTableOverrideData object.
 */
public interface AgentCommissionTemplatePlanTableOverrideData
	extends UserContextAware
{
    
    /**
     * Get the value of coveragePlanCode.
     * @return the value of coveragePlanCode.
	 * @see #setCoveragePlanCode
     */
    @MetaData (size=6, scale=0, offset=0, required=false)
    public String getCoveragePlanCode();
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productCode.
     * @return the value of productCode.
	 * @see #setProductCode
     */
    @MetaData (size=2, scale=0, offset=6, required=false, avref="ProductCode")
    public String getProductCode();
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductCode
     */
    public void setProductCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionRateOverride.
     * @return the value of commissionRateOverride.
	 * @see #setCommissionRateOverride
     */
    @MetaData (size=5, scale=2, offset=8, required=false)
    public Double getCommissionRateOverride();
    	
    /**
     * Set the value of commissionRateOverride.
	 * @param value the new value of commissionRateOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionRateOverride
     */
    public void setCommissionRateOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of tableEntryOverride.
     * @return the value of tableEntryOverride.
	 * @see #setTableEntryOverride
     */
    @MetaData (size=3, scale=0, offset=11, required=false)
    public String getTableEntryOverride();
    	
    /**
     * Set the value of tableEntryOverride.
	 * @param value the new value of tableEntryOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTableEntryOverride
     */
    public void setTableEntryOverride(String value) throws BusinessObjectException;
    
    /**
     * Get the value of overrideIndicator.
     * @return the value of overrideIndicator.
	 * @see #setOverrideIndicator
     */
    @MetaData (size=1, scale=0, offset=14, required=false)
    public String getOverrideIndicator();
    	
    /**
     * Set the value of overrideIndicator.
	 * @param value the new value of overrideIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverrideIndicator
     */
    public void setOverrideIndicator(String value) throws BusinessObjectException;
}
