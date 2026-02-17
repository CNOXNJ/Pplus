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
 * Interface for PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums object.
 */
public interface PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums
	extends UserContextAware
{
    
    /**
     * Get the value of firstYearPremiumsPaid.
     * @return the value of firstYearPremiumsPaid.
	 * @see #setFirstYearPremiumsPaid
     */
    @MetaData (size=11, scale=2, offset=0, required=false)
    public Double getFirstYearPremiumsPaid();
    	
    /**
     * Set the value of firstYearPremiumsPaid.
	 * @param value the new value of firstYearPremiumsPaid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirstYearPremiumsPaid
     */
    public void setFirstYearPremiumsPaid(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of renewalPremiumsPaid.
     * @return the value of renewalPremiumsPaid.
	 * @see #setRenewalPremiumsPaid
     */
    @MetaData (size=11, scale=2, offset=6, required=false)
    public Double getRenewalPremiumsPaid();
    	
    /**
     * Set the value of renewalPremiumsPaid.
	 * @param value the new value of renewalPremiumsPaid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRenewalPremiumsPaid
     */
    public void setRenewalPremiumsPaid(Double value) throws BusinessObjectException;
}
