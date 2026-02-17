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

import com.csc.fsg.life.pplus.producer.bo.PayFrequencies;
import com.csc.fsg.life.pplus.producer.bo.PayFrequenciesMpayfreqInqReturnRec;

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
 *  Copy Object class that represents copybook CXGDOPFI.
 */
public class PayFrequenciesCopyObject
    extends CopyObject 
    implements PayFrequencies 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PayFrequenciesMpayfreqInqReturnRec occurs. */
    private List<PayFrequenciesMpayfreqInqReturnRec> payFrequenciesMpayfreqInqReturnRec;

    /**
	 * Default PayFrequenciesCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PayFrequenciesCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[92270];
        try {
            setNumberOfOccurrences(new Long(0));
            payFrequenciesMpayfreqInqReturnRec = new FixedSizeArrayList<PayFrequenciesMpayfreqInqReturnRec>(99);
            PayFrequenciesMpayfreqInqReturnRecCopyObject payFrequenciesMpayfreqInqReturnRecCopyObject = new PayFrequenciesMpayfreqInqReturnRecCopyObject();
            for (int i=0; i<99; i++) {
                int start = 2 + (i * 932);
                int end = start + 932;
                replaceBytes(start, end, payFrequenciesMpayfreqInqReturnRecCopyObject.toBytes());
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
            //bypass occurs group payFrequenciesMpayfreqInqReturnRec
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PayFrequenciesCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PayFrequenciesCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 92270)
            throw new CopyObjectException("Invalid length for PayFrequencies copybook, length must be less than 92270 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        payFrequenciesMpayfreqInqReturnRec = new FixedSizeArrayList<PayFrequenciesMpayfreqInqReturnRec>(99);
        for (int i=0; i<99; i++) {
            int start = 2 + (i * 932);
            int end = start + 932;
            PayFrequenciesMpayfreqInqReturnRecCopyObject payFrequenciesMpayfreqInqReturnRecCopyObject = new PayFrequenciesMpayfreqInqReturnRecCopyObject(userContext, getBytes(start, end));
            if (payFrequenciesMpayfreqInqReturnRecCopyObject.isPayFrequenciesMpayfreqInqReturnRecPopulated())
                payFrequenciesMpayfreqInqReturnRec.add(payFrequenciesMpayfreqInqReturnRecCopyObject);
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
		return "CXGDOPFI";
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
        for (int i=0; i<payFrequenciesMpayfreqInqReturnRec.size(); i++) {
            int start = 2 + (i * 932);
            int end = start + 932;
            replaceBytes(start, end, ((PayFrequenciesMpayfreqInqReturnRecCopyObject)payFrequenciesMpayfreqInqReturnRec.get(i)).toBytes());
        }
        
        PayFrequenciesMpayfreqInqReturnRecCopyObject payFrequenciesMpayfreqInqReturnRecCopyObject = new PayFrequenciesMpayfreqInqReturnRecCopyObject();
        for (int i=payFrequenciesMpayfreqInqReturnRec.size(); i<99; i++) {
            int start = 2 + (i * 932);
            int end = start + 932;
            replaceBytes(start, end, payFrequenciesMpayfreqInqReturnRecCopyObject.toBytes());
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
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(0, 2)));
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
            validateLong("numberOfOccurrences", 2, 0, value);
        replaceBytes(0, 2, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get List supporting payFrequenciesMpayfreqInqReturnRec occurs.
	 * @return the list supporting payFrequenciesMpayfreqInqReturnRec occurs.
	 */
    public List<PayFrequenciesMpayfreqInqReturnRec> getPayFrequenciesMpayfreqInqReturnRec() {
        return payFrequenciesMpayfreqInqReturnRec;
    }
    
    /**
     * Create an new instance of PayFrequenciesMpayfreqInqReturnRecCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PayFrequenciesMpayfreqInqReturnRec createPayFrequenciesMpayfreqInqReturnRec() 
        throws CopyObjectException
    {
        PayFrequenciesMpayfreqInqReturnRecCopyObject obj = new PayFrequenciesMpayfreqInqReturnRecCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PayFrequenciesMpayfreqInqReturnRecCopyObject from List supporting payFrequenciesMpayfreqInqReturnRec occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePayFrequenciesMpayfreqInqReturnRec(PayFrequenciesMpayfreqInqReturnRec value) {
        return payFrequenciesMpayfreqInqReturnRec.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getPayFrequenciesMpayfreqInqReturnRec(), e);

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
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PayFrequenciesMpayfreqInqReturnRec", getPayFrequenciesMpayfreqInqReturnRec()));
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
        builder.append("PayFrequenciesMpayfreqInqReturnRec", getPayFrequenciesMpayfreqInqReturnRec());
        return builder.toString();
	}
}
