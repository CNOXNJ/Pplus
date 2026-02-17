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

import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;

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
 *  Copy Object class that represents copybook CXGDOPY1.
 */
public class ProducerPaymentRecordsCopyObject
    extends CopyObject 
    implements ProducerPaymentRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support ProducerPaymentRecordsApayOccursData occurs. */
    private List<ProducerPaymentRecordsApayOccursData> producerPaymentRecordsApayOccursData;

    /**
	 * Default ProducerPaymentRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerPaymentRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[800448];
        try {
            setNumberOfOccurrences(new Long(0));
            setMoreOccursIndicator("");
            setNextKey("");
            setNetPendPayBal("");
            setAgntPriAcctBal("");
            setNextScheduledPayDate(null);
            producerPaymentRecordsApayOccursData = new FixedSizeArrayList<ProducerPaymentRecordsApayOccursData>(777);
            ProducerPaymentRecordsApayOccursDataCopyObject producerPaymentRecordsApayOccursDataCopyObject = new ProducerPaymentRecordsApayOccursDataCopyObject();
            for (int i=0; i<777; i++) {
                int start = 138 + (i * 1030);
                int end = start + 1030;
                replaceBytes(start, end, producerPaymentRecordsApayOccursDataCopyObject.toBytes());
            }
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
            //bypass occurs group producerPaymentRecordsApayOccursData
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ProducerPaymentRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerPaymentRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 800448)
            throw new CopyObjectException("Invalid length for ProducerPaymentRecords copybook, length must be less than 800448 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        producerPaymentRecordsApayOccursData = new FixedSizeArrayList<ProducerPaymentRecordsApayOccursData>(777);
        for (int i=0; i<777; i++) {
            int start = 138 + (i * 1030);
            int end = start + 1030;
            ProducerPaymentRecordsApayOccursDataCopyObject producerPaymentRecordsApayOccursDataCopyObject = new ProducerPaymentRecordsApayOccursDataCopyObject(userContext, getBytes(start, end));
            if (producerPaymentRecordsApayOccursDataCopyObject.isProducerPaymentRecordsApayOccursDataPopulated())
                producerPaymentRecordsApayOccursData.add(producerPaymentRecordsApayOccursDataCopyObject);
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
		return "CXGDOPY1";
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
        for (int i=0; i<producerPaymentRecordsApayOccursData.size(); i++) {
            int start = 138 + (i * 1030);
            int end = start + 1030;
            replaceBytes(start, end, ((ProducerPaymentRecordsApayOccursDataCopyObject)producerPaymentRecordsApayOccursData.get(i)).toBytes());
        }
        
        ProducerPaymentRecordsApayOccursDataCopyObject producerPaymentRecordsApayOccursDataCopyObject = new ProducerPaymentRecordsApayOccursDataCopyObject();
        for (int i=producerPaymentRecordsApayOccursData.size(); i<777; i++) {
            int start = 138 + (i * 1030);
            int end = start + 1030;
            replaceBytes(start, end, producerPaymentRecordsApayOccursDataCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of numberOfOccurrences.
	 * @return the value of numberOfOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfOccurrences
     */
    public Long getNumberOfOccurrences()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(0, 3)));
    }
    	
    /**
     * Set the value of numberOfOccurrences.
	 * @param value the new value of numberOfOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfOccurrences
     */
    public void setNumberOfOccurrences(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfOccurrences", 3, 0, value);
        replaceBytes(0, 3, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of moreOccursIndicator.
	 * @return the value of moreOccursIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMoreOccursIndicator
     */
    public String getMoreOccursIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3, 4)).trim();
    }
    	
    /**
     * Set the value of moreOccursIndicator.
	 * @param value the new value of moreOccursIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMoreOccursIndicator
     */
    public void setMoreOccursIndicator(String value)
        throws CopyObjectException
    {
        validateString("moreOccursIndicator", 1, value);
        replaceBytes(3, 4, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nextKey.
	 * @return the value of nextKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextKey
     */
    public String getNextKey()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(4, 104)).trim();
    }
    	
    /**
     * Set the value of nextKey.
	 * @param value the new value of nextKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextKey
     */
    public void setNextKey(String value)
        throws CopyObjectException
    {
        validateString("nextKey", 100, value);
        replaceBytes(4, 104, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of netPendPayBal.
	 * @return the value of netPendPayBal.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetPendPayBal
     */
    public String getNetPendPayBal()
    {
        return convertFromHost(Converter.ALPHANUM, 13, 0, getBytes(104, 117)).trim();
    }
    	
    /**
     * Set the value of netPendPayBal.
	 * @param value the new value of netPendPayBal.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetPendPayBal
     */
    public void setNetPendPayBal(String value)
        throws CopyObjectException
    {
        validateString("netPendPayBal", 13, value);
        replaceBytes(104, 117, convertToHost(Converter.ALPHANUM, 13, 0, value));
    }
    
    /**
     * Get the value of agntPriAcctBal.
	 * @return the value of agntPriAcctBal.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgntPriAcctBal
     */
    public String getAgntPriAcctBal()
    {
        return convertFromHost(Converter.ALPHANUM, 13, 0, getBytes(117, 130)).trim();
    }
    	
    /**
     * Set the value of agntPriAcctBal.
	 * @param value the new value of agntPriAcctBal.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgntPriAcctBal
     */
    public void setAgntPriAcctBal(String value)
        throws CopyObjectException
    {
        validateString("agntPriAcctBal", 13, value);
        replaceBytes(117, 130, convertToHost(Converter.ALPHANUM, 13, 0, value));
    }
    
    /**
     * Get the value of nextScheduledPayDate.
	 * @return the value of nextScheduledPayDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextScheduledPayDate
     */
    public Date getNextScheduledPayDate()
    {
        return getDate(130, 138);
    }
    	
    /**
     * Set the value of nextScheduledPayDate.
	 * @param value the new value of nextScheduledPayDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextScheduledPayDate
     */
    public void setNextScheduledPayDate(Date value)
        throws CopyObjectException
    {
        setDate("nextScheduledPayDate", 130, 138, value);
    }
    
    /**
     * Get List supporting producerPaymentRecordsApayOccursData occurs.
	 * @return the list supporting producerPaymentRecordsApayOccursData occurs.
	 */
    public List<ProducerPaymentRecordsApayOccursData> getProducerPaymentRecordsApayOccursData() {
        return producerPaymentRecordsApayOccursData;
    }
    
    /**
     * Create an new instance of ProducerPaymentRecordsApayOccursDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public ProducerPaymentRecordsApayOccursData createProducerPaymentRecordsApayOccursData() 
        throws CopyObjectException
    {
        ProducerPaymentRecordsApayOccursDataCopyObject obj = new ProducerPaymentRecordsApayOccursDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of ProducerPaymentRecordsApayOccursDataCopyObject from List supporting producerPaymentRecordsApayOccursData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeProducerPaymentRecordsApayOccursData(ProducerPaymentRecordsApayOccursData value) {
        return producerPaymentRecordsApayOccursData.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getProducerPaymentRecordsApayOccursData(), e);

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
        addDetail(prefix, "NumberOfOccurrences", detailList);
        addDetail(prefix, "MoreOccursIndicator", detailList);
        addDetail(prefix, "NextKey", detailList);
        addDetail(prefix, "NetPendPayBal", detailList);
        addDetail(prefix, "AgntPriAcctBal", detailList);
        addDetail(prefix, "NextScheduledPayDate", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "ProducerPaymentRecordsApayOccursData", getProducerPaymentRecordsApayOccursData()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("NumberOfOccurrences", getNumberOfOccurrences());
        builder.append("MoreOccursIndicator", getMoreOccursIndicator());
        builder.append("NextKey", getNextKey());
        builder.append("NetPendPayBal", getNetPendPayBal());
        builder.append("AgntPriAcctBal", getAgntPriAcctBal());
        builder.append("NextScheduledPayDate", getNextScheduledPayDate());
        builder.append("ProducerPaymentRecordsApayOccursData", getProducerPaymentRecordsApayOccursData());
        return builder.toString();
	}
}
