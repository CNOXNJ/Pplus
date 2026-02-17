package com.csc.fsg.life.pplus.producer.copyobject;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.common.util.ToStringBuilder;

import com.csc.fsg.life.pplus.producer.bo.ProducerSummaryRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerSummaryRecordFinancialAmounts;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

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
 *  Copy Object class that represents copybook CXGDOSUM.
 */
public class ProducerSummaryRecordCopyObject
    extends CopyObject 
    implements ProducerSummaryRecord 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support ProducerSummaryRecordFinancialAmounts occurs. */
    private List<ProducerSummaryRecordFinancialAmounts> producerSummaryRecordFinancialAmounts;

    /**
	 * Default ProducerSummaryRecordCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerSummaryRecordCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[183];
        setCompanyCode("");
        setAgentId("");
        producerSummaryRecordFinancialAmounts = new FixedSizeArrayList<ProducerSummaryRecordFinancialAmounts>(9);
        ProducerSummaryRecordFinancialAmountsCopyObject producerSummaryRecordFinancialAmountsCopyObject = new ProducerSummaryRecordFinancialAmountsCopyObject();
        for (int i=0; i<9; i++) {
            int start = 13 + (i * 18);
            int end = start + 18;
            replaceBytes(start, end, producerSummaryRecordFinancialAmountsCopyObject.toBytes());
        }
        setDebitBalanceEffDate(null);
    }
    
    /**
	 * Creates this object and initializes all fields and sub-objects 
	 * with default values.   In addition, initializes the user context.
	 * @param userContext the user context.
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);
        //bypass occurs group producerSummaryRecordFinancialAmounts

        initialized = true;
    }

    /**
	 * Create a ProducerSummaryRecordCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerSummaryRecordCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	 * Initialization method for this copy object.  This initializes the copy object 
	 * using the data contained in the given byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 183)
            throw new CopyObjectException("Invalid length for ProducerSummaryRecord copybook, length must be less than 183 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        producerSummaryRecordFinancialAmounts = new FixedSizeArrayList<ProducerSummaryRecordFinancialAmounts>(9);
        for (int i=0; i<9; i++) {
            int start = 13 + (i * 18);
            int end = start + 18;
            ProducerSummaryRecordFinancialAmountsCopyObject producerSummaryRecordFinancialAmountsCopyObject = new ProducerSummaryRecordFinancialAmountsCopyObject(userContext, getBytes(start, end));
            if (producerSummaryRecordFinancialAmountsCopyObject.isProducerSummaryRecordFinancialAmountsPopulated())
                producerSummaryRecordFinancialAmounts.add(producerSummaryRecordFinancialAmountsCopyObject);
            else
                break;
        }
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOSUM";
	}

	/**
	 * Returns a byte array that represents the copybook.  This byte array is
	 * already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	 * as defined by the converter.
	 * @return a byte array that represents the copybook. 
	 * @throws CopyObjectException If conversion fails.
	 */
    public byte[] toBytes()
        throws CopyObjectException
    {
        for (int i=0; i<producerSummaryRecordFinancialAmounts.size(); i++) {
            int start = 13 + (i * 18);
            int end = start + 18;
            replaceBytes(start, end, ((ProducerSummaryRecordFinancialAmountsCopyObject)producerSummaryRecordFinancialAmounts.get(i)).toBytes());
        }
        
        ProducerSummaryRecordFinancialAmountsCopyObject producerSummaryRecordFinancialAmountsCopyObject = new ProducerSummaryRecordFinancialAmountsCopyObject();
        for (int i=producerSummaryRecordFinancialAmounts.size(); i<9; i++) {
            int start = 13 + (i * 18);
            int end = start + 18;
            replaceBytes(start, end, producerSummaryRecordFinancialAmountsCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId
     */
    public void setAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("agentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get List supporting producerSummaryRecordFinancialAmounts occurs.
	 * @return the list supporting producerSummaryRecordFinancialAmounts occurs.
	 */
    public List<ProducerSummaryRecordFinancialAmounts> getProducerSummaryRecordFinancialAmounts() {
        return producerSummaryRecordFinancialAmounts;
    }
    
    /**
     * Create an new instance of ProducerSummaryRecordFinancialAmountsCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public ProducerSummaryRecordFinancialAmounts createProducerSummaryRecordFinancialAmounts() 
        throws CopyObjectException
    {
        ProducerSummaryRecordFinancialAmountsCopyObject obj = new ProducerSummaryRecordFinancialAmountsCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of ProducerSummaryRecordFinancialAmountsCopyObject from List supporting producerSummaryRecordFinancialAmounts occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeProducerSummaryRecordFinancialAmounts(ProducerSummaryRecordFinancialAmounts value) {
        return producerSummaryRecordFinancialAmounts.remove(value);
    }
    
    /**
     * Get the value of debitBalanceEffDate.
	 * @return the value of debitBalanceEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebitBalanceEffDate
     */
    public Date getDebitBalanceEffDate()
    {
        return getDate(175, 183);
    }
    	
    /**
     * Set the value of debitBalanceEffDate.
	 * @param value the new value of debitBalanceEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebitBalanceEffDate
     */
    public void setDebitBalanceEffDate(Date value)
        throws CopyObjectException
    {
        setDate("debitBalanceEffDate", 175, 183, value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getProducerSummaryRecordFinancialAmounts(), e);

		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	 * Returns a list of detail objects.  Each object in the list represents one field 
	 * in the copybook.
	 * @param prefix A string to prefix field names with.
	 * @return a list of detail objects.
	 */
    public List<HistoryDetailItem> toDetailList(String prefix)
    {
	    List<HistoryDetailItem> detailList = new ArrayList<HistoryDetailItem>();
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgentId", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "ProducerSummaryRecordFinancialAmounts", getProducerSummaryRecordFinancialAmounts()));
        addDetail(prefix, "DebitBalanceEffDate", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AgentId", getAgentId());
        builder.append("ProducerSummaryRecordFinancialAmounts", getProducerSummaryRecordFinancialAmounts());
        builder.append("DebitBalanceEffDate", getDebitBalanceEffDate());
        return builder.toString();
	}
}
