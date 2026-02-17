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

import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;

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
 *  Copy Object class that represents copybook CXGUOAP1.
 */
public class AgentPersonalPayInformationCopyObject
    extends CopyObject 
    implements AgentPersonalPayInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentPersonalPayInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentPersonalPayInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[36];
        try {
            setFrequencyCode("");
            setNextPayDate(null);
            setPaymentMethod("");
            setProductType("");
            setStatementMethod("");
            setLastPaymentDate(null);
            setPrimaryAccountBalance(new Double(0.0));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }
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
        try {
            setPaymentMethod(getDefaultString("paymentMethod", AgentPersonalPayInformation.class));
            setStatementMethod(getDefaultString("statementMethod", AgentPersonalPayInformation.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentPersonalPayInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentPersonalPayInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 36)
            throw new CopyObjectException("Invalid length for AgentPersonalPayInformation copybook, length must be less than 36 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGUOAP1";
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
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isAgentPersonalPayInformationPopulated()
        throws CopyObjectException
    {
        if (getFrequencyCode().trim().length() != 0)
            return true;
        if (getNextPayDate() != null)
            return true;
        if (getPaymentMethod().trim().length() != 0)
            return true;
        if (getProductType().trim().length() != 0)
            return true;
        if (getStatementMethod().trim().length() != 0)
            return true;
        if (getLastPaymentDate() != null)
            return true;
        if (getPrimaryAccountBalance().doubleValue() != 0.0)
            return true;
        return false;
    }
    
    /**
     * Get the value of frequencyCode.
	 * @return the value of frequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCode
     */
    public String getFrequencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of frequencyCode.
	 * @param value the new value of frequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyCode
     */
    public void setFrequencyCode(String value)
        throws CopyObjectException
    {
        validateString("frequencyCode", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of nextPayDate.
	 * @return the value of nextPayDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextPayDate
     */
    public Date getNextPayDate()
    {
        return getDate(2, 10);
    }
    	
    /**
     * Set the value of nextPayDate.
	 * @param value the new value of nextPayDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextPayDate
     */
    public void setNextPayDate(Date value)
        throws CopyObjectException
    {
        setDate("nextPayDate", 2, 10, value);
    }
    
    /**
     * Get the value of paymentMethod.
	 * @return the value of paymentMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaymentMethod
     */
    public String getPaymentMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(10, 11)).trim();
    }
    	
    /**
     * Set the value of paymentMethod.
	 * @param value the new value of paymentMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaymentMethod
     */
    public void setPaymentMethod(String value)
        throws CopyObjectException
    {
        validateString("paymentMethod", 1, value);
        replaceBytes(10, 11, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of productType.
	 * @return the value of productType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductType
     */
    public String getProductType()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(11, 21)).trim();
    }
    	
    /**
     * Set the value of productType.
	 * @param value the new value of productType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductType
     */
    public void setProductType(String value)
        throws CopyObjectException
    {
        validateString("productType", 10, value);
        replaceBytes(11, 21, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of statementMethod.
	 * @return the value of statementMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatementMethod
     */
    public String getStatementMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(21, 22)).trim();
    }
    	
    /**
     * Set the value of statementMethod.
	 * @param value the new value of statementMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatementMethod
     */
    public void setStatementMethod(String value)
        throws CopyObjectException
    {
        validateString("statementMethod", 1, value);
        replaceBytes(21, 22, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lastPaymentDate.
	 * @return the value of lastPaymentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastPaymentDate
     */
    public Date getLastPaymentDate()
    {
        return getDate(22, 30);
    }
    	
    /**
     * Set the value of lastPaymentDate.
	 * @param value the new value of lastPaymentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastPaymentDate
     */
    public void setLastPaymentDate(Date value)
        throws CopyObjectException
    {
        setDate("lastPaymentDate", 22, 30, value);
    }
    
    /**
     * Get the value of primaryAccountBalance.
	 * @return the value of primaryAccountBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrimaryAccountBalance
     */
    public Double getPrimaryAccountBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(30, 36)));
    }
    	
    /**
     * Set the value of primaryAccountBalance.
	 * @param value the new value of primaryAccountBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrimaryAccountBalance
     */
    public void setPrimaryAccountBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("primaryAccountBalance", 6, 2, value);
        replaceBytes(30, 36, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("paymentMethod", getPaymentMethod(), e);
		validateField("statementMethod", getStatementMethod(), e);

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
        addDetail(prefix, "FrequencyCode", detailList);
        addDetail(prefix, "NextPayDate", detailList);
        addDetail(prefix, "PaymentMethod", detailList);
        addDetail(prefix, "ProductType", detailList);
        addDetail(prefix, "StatementMethod", detailList);
        addDetail(prefix, "LastPaymentDate", detailList);
        addDetail(prefix, "PrimaryAccountBalance", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("FrequencyCode", getFrequencyCode());
        builder.append("NextPayDate", getNextPayDate());
        builder.append("PaymentMethod", getPaymentMethod());
        builder.append("ProductType", getProductType());
        builder.append("StatementMethod", getStatementMethod());
        builder.append("LastPaymentDate", getLastPaymentDate());
        builder.append("PrimaryAccountBalance", getPrimaryAccountBalance());
        return builder.toString();
	}
}
