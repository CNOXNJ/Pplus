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
 * Interface for AgentPersonalPayInformation object.
 */
public interface AgentPersonalPayInformation
	extends UserContextAware
{
    
    /**
     * Get the value of frequencyCode.
     * @return the value of frequencyCode.
	 * @see #setFrequencyCode
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
    public String getFrequencyCode();
    	
    /**
     * Set the value of frequencyCode.
	 * @param value the new value of frequencyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCode
     */
    public void setFrequencyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextPayDate.
     * @return the value of nextPayDate.
	 * @see #setNextPayDate
     */
    @MetaData (size=8, scale=0, offset=2, required=false)
    public Date getNextPayDate();
    	
    /**
     * Set the value of nextPayDate.
	 * @param value the new value of nextPayDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextPayDate
     */
    public void setNextPayDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of paymentMethod.
     * @return the value of paymentMethod.
	 * @see #setPaymentMethod
     */
    @MetaData (size=1, scale=0, offset=10, required=true, avref="PaymentMethod")
    public String getPaymentMethod();
    	
    /**
     * Set the value of paymentMethod.
	 * @param value the new value of paymentMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaymentMethod
     */
    public void setPaymentMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productType.
     * @return the value of productType.
	 * @see #setProductType
     */
    @MetaData (size=10, scale=0, offset=11, required=false)
    public String getProductType();
    	
    /**
     * Set the value of productType.
	 * @param value the new value of productType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductType
     */
    public void setProductType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statementMethod.
     * @return the value of statementMethod.
	 * @see #setStatementMethod
     */
    @MetaData (size=1, scale=0, offset=21, required=true, avref="StatementMethod")
    public String getStatementMethod();
    	
    /**
     * Set the value of statementMethod.
	 * @param value the new value of statementMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatementMethod
     */
    public void setStatementMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastPaymentDate.
     * @return the value of lastPaymentDate.
	 * @see #setLastPaymentDate
     */
    @MetaData (size=8, scale=0, offset=22, required=false)
    public Date getLastPaymentDate();
    	
    /**
     * Set the value of lastPaymentDate.
	 * @param value the new value of lastPaymentDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastPaymentDate
     */
    public void setLastPaymentDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of primaryAccountBalance.
     * @return the value of primaryAccountBalance.
	 * @see #setPrimaryAccountBalance
     */
    @MetaData (size=11, scale=2, offset=30, required=false)
    public Double getPrimaryAccountBalance();
    	
    /**
     * Set the value of primaryAccountBalance.
	 * @param value the new value of primaryAccountBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrimaryAccountBalance
     */
    public void setPrimaryAccountBalance(Double value) throws BusinessObjectException;
}
