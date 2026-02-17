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
 * Interface for AgentPersonalMiscellaneousDeductions object.
 */
public interface AgentPersonalMiscellaneousDeductions
	extends UserContextAware
{
    
    /**
     * Get the value of deductionType.
     * @return the value of deductionType.
	 * @see #setDeductionType
     */
    @MetaData (size=2, scale=0, offset=0, required=true, avref="DeductionType")
    public String getDeductionType();
    	
    /**
     * Set the value of deductionType.
	 * @param value the new value of deductionType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeductionType
     */
    public void setDeductionType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deductionDescription.
     * @return the value of deductionDescription.
	 * @see #setDeductionDescription
     */
    @MetaData (size=20, scale=0, offset=2, required=false)
    public String getDeductionDescription();
    	
    /**
     * Set the value of deductionDescription.
	 * @param value the new value of deductionDescription.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeductionDescription
     */
    public void setDeductionDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyCode.
     * @return the value of frequencyCode.
	 * @see #setFrequencyCode
     */
    @MetaData (size=2, scale=0, offset=22, required=true, avref="FrequencyCode")
    public String getFrequencyCode();
    	
    /**
     * Set the value of frequencyCode.
	 * @param value the new value of frequencyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCode
     */
    public void setFrequencyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deductionAmount.
     * @return the value of deductionAmount.
	 * @see #setDeductionAmount
     */
    @MetaData (size=11, scale=2, offset=24, required=true)
    public Double getDeductionAmount();
    	
    /**
     * Set the value of deductionAmount.
	 * @param value the new value of deductionAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeductionAmount
     */
    public void setDeductionAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of beginDeductionDate.
     * @return the value of beginDeductionDate.
	 * @see #setBeginDeductionDate
     */
    @MetaData (size=8, scale=0, offset=30, required=true)
    public Date getBeginDeductionDate();
    	
    /**
     * Set the value of beginDeductionDate.
	 * @param value the new value of beginDeductionDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBeginDeductionDate
     */
    public void setBeginDeductionDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of endDeductionDate.
     * @return the value of endDeductionDate.
	 * @see #setEndDeductionDate
     */
    @MetaData (size=8, scale=0, offset=38, required=true)
    public Date getEndDeductionDate();
    	
    /**
     * Set the value of endDeductionDate.
	 * @param value the new value of endDeductionDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEndDeductionDate
     */
    public void setEndDeductionDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of nextDeductionDate.
     * @return the value of nextDeductionDate.
	 * @see #setNextDeductionDate
     */
    @MetaData (size=8, scale=0, offset=46, required=false)
    public Date getNextDeductionDate();
    	
    /**
     * Set the value of nextDeductionDate.
	 * @param value the new value of nextDeductionDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextDeductionDate
     */
    public void setNextDeductionDate(Date value) throws BusinessObjectException;
}
