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
 * Interface for ProducerSummaryRecord object.
 */
public interface ProducerSummaryRecord
	extends UserContextAware
{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ProducerSummaryRecordFinancialAmounts.
	 * @return the value of ProducerSummaryRecordFinancialAmounts
     */
    @MetaData (size=18, occurrenceCount=9, offset=13)
    public List<ProducerSummaryRecordFinancialAmounts> getProducerSummaryRecordFinancialAmounts();
    
    /**
     * Create an new instance of ProducerSummaryRecordFinancialAmountsCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public ProducerSummaryRecordFinancialAmounts createProducerSummaryRecordFinancialAmounts() throws BusinessObjectException;
    
    /**
	 * Remove an object from the ProducerSummaryRecordFinancialAmounts list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeProducerSummaryRecordFinancialAmounts(ProducerSummaryRecordFinancialAmounts value) throws BusinessObjectException;
    
    
    /**
     * Get the value of debitBalanceEffDate.
     * @return the value of debitBalanceEffDate.
	 * @see #setDebitBalanceEffDate
     */
    @MetaData (size=8, scale=0, offset=175, required=false)
    public Date getDebitBalanceEffDate();
    	
    /**
     * Set the value of debitBalanceEffDate.
	 * @param value the new value of debitBalanceEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebitBalanceEffDate
     */
    public void setDebitBalanceEffDate(Date value) throws BusinessObjectException;
}
