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
 * Interface for PolicyHierarchyRecordFirstYearCommissions object.
 */
public interface PolicyHierarchyRecordFirstYearCommissions
	extends UserContextAware
{
    
    /**
     * Get the value of category1Commissions.
     * @return the value of category1Commissions.
	 * @see #setCategory1Commissions
     */
    @MetaData (size=11, scale=2, offset=0, required=false)
    public Double getCategory1Commissions();
    	
    /**
     * Set the value of category1Commissions.
	 * @param value the new value of category1Commissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCategory1Commissions
     */
    public void setCategory1Commissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of category2Commissions.
     * @return the value of category2Commissions.
	 * @see #setCategory2Commissions
     */
    @MetaData (size=11, scale=2, offset=6, required=false)
    public Double getCategory2Commissions();
    	
    /**
     * Set the value of category2Commissions.
	 * @param value the new value of category2Commissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCategory2Commissions
     */
    public void setCategory2Commissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of category3Commissions.
     * @return the value of category3Commissions.
	 * @see #setCategory3Commissions
     */
    @MetaData (size=11, scale=2, offset=12, required=false)
    public Double getCategory3Commissions();
    	
    /**
     * Set the value of category3Commissions.
	 * @param value the new value of category3Commissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCategory3Commissions
     */
    public void setCategory3Commissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of dumpInCommissions.
     * @return the value of dumpInCommissions.
	 * @see #setDumpInCommissions
     */
    @MetaData (size=11, scale=2, offset=18, required=false)
    public Double getDumpInCommissions();
    	
    /**
     * Set the value of dumpInCommissions.
	 * @param value the new value of dumpInCommissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDumpInCommissions
     */
    public void setDumpInCommissions(Double value) throws BusinessObjectException;
}
