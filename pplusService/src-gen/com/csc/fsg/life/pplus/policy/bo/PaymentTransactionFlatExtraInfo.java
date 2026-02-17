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
 * Interface for PaymentTransactionFlatExtraInfo object.
 */
public interface PaymentTransactionFlatExtraInfo
	extends UserContextAware
{
    
    /**
     * Get the value of flatExtraCommissionCode.
     * @return the value of flatExtraCommissionCode.
	 * @see #setFlatExtraCommissionCode
     */
    @MetaData (size=1, scale=0, offset=0, required=false)
    public String getFlatExtraCommissionCode();
    	
    /**
     * Set the value of flatExtraCommissionCode.
	 * @param value the new value of flatExtraCommissionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFlatExtraCommissionCode
     */
    public void setFlatExtraCommissionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of flatExtraCommissionInd.
     * @return the value of flatExtraCommissionInd.
	 * @see #setFlatExtraCommissionInd
     */
    @MetaData (size=1, scale=0, offset=1, required=false)
    public String getFlatExtraCommissionInd();
    	
    /**
     * Set the value of flatExtraCommissionInd.
	 * @param value the new value of flatExtraCommissionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFlatExtraCommissionInd
     */
    public void setFlatExtraCommissionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of flatExtraPremium.
     * @return the value of flatExtraPremium.
	 * @see #setFlatExtraPremium
     */
    @MetaData (size=11, scale=2, offset=2, required=false)
    public Double getFlatExtraPremium();
    	
    /**
     * Set the value of flatExtraPremium.
	 * @param value the new value of flatExtraPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFlatExtraPremium
     */
    public void setFlatExtraPremium(Double value) throws BusinessObjectException;
}
