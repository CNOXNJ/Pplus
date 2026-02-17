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
 * Interface for PolicyAddTrxTransactionInformationBillingSkipInformation object.
 */
public interface PolicyAddTrxTransactionInformationBillingSkipInformation
	extends UserContextAware
{
    
    /**
     * Get the value of beginSkipDate.
     * @return the value of beginSkipDate.
	 * @see #setBeginSkipDate
     */
    @MetaData (size=4, scale=0, offset=0, required=false)
    public Long getBeginSkipDate();
    	
    /**
     * Set the value of beginSkipDate.
	 * @param value the new value of beginSkipDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBeginSkipDate
     */
    public void setBeginSkipDate(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfSkips.
     * @return the value of numberOfSkips.
	 * @see #setNumberOfSkips
     */
    @MetaData (size=2, scale=0, offset=4, required=false)
    public Long getNumberOfSkips();
    	
    /**
     * Set the value of numberOfSkips.
	 * @param value the new value of numberOfSkips.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfSkips
     */
    public void setNumberOfSkips(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of restartBillingDate.
     * @return the value of restartBillingDate.
	 * @see #setRestartBillingDate
     */
    @MetaData (size=4, scale=0, offset=6, required=false)
    public Long getRestartBillingDate();
    	
    /**
     * Set the value of restartBillingDate.
	 * @param value the new value of restartBillingDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRestartBillingDate
     */
    public void setRestartBillingDate(Long value) throws BusinessObjectException;
}
