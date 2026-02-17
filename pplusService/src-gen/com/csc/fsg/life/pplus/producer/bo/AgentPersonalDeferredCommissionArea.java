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
 * Interface for AgentPersonalDeferredCommissionArea object.
 */
public interface AgentPersonalDeferredCommissionArea
	extends UserContextAware
{
    
    /**
     * Get the value of accountBalance.
     * @return the value of accountBalance.
	 * @see #setAccountBalance
     */
    @MetaData (size=11, scale=2, offset=0, required=false)
    public Double getAccountBalance();
    	
    /**
     * Set the value of accountBalance.
	 * @param value the new value of accountBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountBalance
     */
    public void setAccountBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of deferralType.
     * @return the value of deferralType.
	 * @see #setDeferralType
     */
    @MetaData (size=1, scale=0, offset=6, required=false)
    public String getDeferralType();
    	
    /**
     * Set the value of deferralType.
	 * @param value the new value of deferralType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeferralType
     */
    public void setDeferralType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deferralDefinition.
     * @return the value of deferralDefinition.
	 * @see #setDeferralDefinition
     */
    @MetaData (size=1, scale=0, offset=7, required=false)
    public String getDeferralDefinition();
    	
    /**
     * Set the value of deferralDefinition.
	 * @param value the new value of deferralDefinition.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeferralDefinition
     */
    public void setDeferralDefinition(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deferralAmtPct.
     * @return the value of deferralAmtPct.
	 * @see #setDeferralAmtPct
     */
    @MetaData (size=7, scale=2, offset=8, required=false)
    public Double getDeferralAmtPct();
    	
    /**
     * Set the value of deferralAmtPct.
	 * @param value the new value of deferralAmtPct.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeferralAmtPct
     */
    public void setDeferralAmtPct(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyCode.
     * @return the value of frequencyCode.
	 * @see #setFrequencyCode
     */
    @MetaData (size=2, scale=0, offset=12, required=false)
    public String getFrequencyCode();
    	
    /**
     * Set the value of frequencyCode.
	 * @param value the new value of frequencyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCode
     */
    public void setFrequencyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastInterestCalcDate.
     * @return the value of lastInterestCalcDate.
	 * @see #setLastInterestCalcDate
     */
    @MetaData (size=8, scale=0, offset=14, required=false)
    public Date getLastInterestCalcDate();
    	
    /**
     * Set the value of lastInterestCalcDate.
	 * @param value the new value of lastInterestCalcDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastInterestCalcDate
     */
    public void setLastInterestCalcDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of interestRateCode.
     * @return the value of interestRateCode.
	 * @see #setInterestRateCode
     */
    @MetaData (size=2, scale=0, offset=22, required=false)
    public String getInterestRateCode();
    	
    /**
     * Set the value of interestRateCode.
	 * @param value the new value of interestRateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInterestRateCode
     */
    public void setInterestRateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextDeferralDate.
     * @return the value of nextDeferralDate.
	 * @see #setNextDeferralDate
     */
    @MetaData (size=8, scale=0, offset=24, required=false)
    public Date getNextDeferralDate();
    	
    /**
     * Set the value of nextDeferralDate.
	 * @param value the new value of nextDeferralDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextDeferralDate
     */
    public void setNextDeferralDate(Date value) throws BusinessObjectException;
}
