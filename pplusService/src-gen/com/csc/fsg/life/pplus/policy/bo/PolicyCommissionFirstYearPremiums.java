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
 * Interface for PolicyCommissionFirstYearPremiums object.
 */
public interface PolicyCommissionFirstYearPremiums
	extends UserContextAware
{
    
    /**
     * Get the value of regularPremiums.
     * @return the value of regularPremiums.
	 * @see #setRegularPremiums
     */
    @MetaData (size=11, scale=2, offset=0, required=false)
    public Double getRegularPremiums();
    	
    /**
     * Set the value of regularPremiums.
	 * @param value the new value of regularPremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegularPremiums
     */
    public void setRegularPremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of dumpInPremiums.
     * @return the value of dumpInPremiums.
	 * @see #setDumpInPremiums
     */
    @MetaData (size=11, scale=2, offset=6, required=false)
    public Double getDumpInPremiums();
    	
    /**
     * Set the value of dumpInPremiums.
	 * @param value the new value of dumpInPremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDumpInPremiums
     */
    public void setDumpInPremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of category1Premiums.
     * @return the value of category1Premiums.
	 * @see #setCategory1Premiums
     */
    @MetaData (size=11, scale=2, offset=12, required=false)
    public Double getCategory1Premiums();
    	
    /**
     * Set the value of category1Premiums.
	 * @param value the new value of category1Premiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCategory1Premiums
     */
    public void setCategory1Premiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of category2Premiums.
     * @return the value of category2Premiums.
	 * @see #setCategory2Premiums
     */
    @MetaData (size=11, scale=2, offset=18, required=false)
    public Double getCategory2Premiums();
    	
    /**
     * Set the value of category2Premiums.
	 * @param value the new value of category2Premiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCategory2Premiums
     */
    public void setCategory2Premiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of category3Premiums.
     * @return the value of category3Premiums.
	 * @see #setCategory3Premiums
     */
    @MetaData (size=11, scale=2, offset=24, required=false)
    public Double getCategory3Premiums();
    	
    /**
     * Set the value of category3Premiums.
	 * @param value the new value of category3Premiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCategory3Premiums
     */
    public void setCategory3Premiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of surrenderedRegularPremiums.
     * @return the value of surrenderedRegularPremiums.
	 * @see #setSurrenderedRegularPremiums
     */
    @MetaData (size=11, scale=2, offset=30, required=false)
    public Double getSurrenderedRegularPremiums();
    	
    /**
     * Set the value of surrenderedRegularPremiums.
	 * @param value the new value of surrenderedRegularPremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSurrenderedRegularPremiums
     */
    public void setSurrenderedRegularPremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of surrenderedDumpInPremiums.
     * @return the value of surrenderedDumpInPremiums.
	 * @see #setSurrenderedDumpInPremiums
     */
    @MetaData (size=11, scale=2, offset=36, required=false)
    public Double getSurrenderedDumpInPremiums();
    	
    /**
     * Set the value of surrenderedDumpInPremiums.
	 * @param value the new value of surrenderedDumpInPremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSurrenderedDumpInPremiums
     */
    public void setSurrenderedDumpInPremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nonCommissionablePremiums.
     * @return the value of nonCommissionablePremiums.
	 * @see #setNonCommissionablePremiums
     */
    @MetaData (size=11, scale=2, offset=42, required=false)
    public Double getNonCommissionablePremiums();
    	
    /**
     * Set the value of nonCommissionablePremiums.
	 * @param value the new value of nonCommissionablePremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNonCommissionablePremiums
     */
    public void setNonCommissionablePremiums(Double value) throws BusinessObjectException;
}
