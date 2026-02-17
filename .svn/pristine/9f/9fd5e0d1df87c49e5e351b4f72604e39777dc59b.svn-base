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

import com.csc.fsg.life.pplus.producer.bo.PayeeMain;
import com.csc.fsg.life.pplus.producer.bo.PayeeMainPayeeArea;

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
 *  Copy Object class that represents copybook CXGDOPA1.
 */
public class PayeeMainCopyObject
    extends CopyObject 
    implements PayeeMain 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PayeeMainPayeeArea occurs. */
    private List<PayeeMainPayeeArea> payeeMainPayeeArea;

    /**
	 * Default PayeeMainCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PayeeMainCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[36303];
        try {
            setNumberOfOccurrences(new Long(0));
            payeeMainPayeeArea = new FixedSizeArrayList<PayeeMainPayeeArea>(50);
            PayeeMainPayeeAreaCopyObject payeeMainPayeeAreaCopyObject = new PayeeMainPayeeAreaCopyObject();
            for (int i=0; i<50; i++) {
                int start = 3 + (i * 726);
                int end = start + 726;
                replaceBytes(start, end, payeeMainPayeeAreaCopyObject.toBytes());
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
            //bypass occurs group payeeMainPayeeArea
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PayeeMainCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PayeeMainCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 36303)
            throw new CopyObjectException("Invalid length for PayeeMain copybook, length must be less than 36303 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        payeeMainPayeeArea = new FixedSizeArrayList<PayeeMainPayeeArea>(50);
        for (int i=0; i<50; i++) {
            int start = 3 + (i * 726);
            int end = start + 726;
            PayeeMainPayeeAreaCopyObject payeeMainPayeeAreaCopyObject = new PayeeMainPayeeAreaCopyObject(userContext, getBytes(start, end));
            if (payeeMainPayeeAreaCopyObject.isPayeeMainPayeeAreaPopulated())
                payeeMainPayeeArea.add(payeeMainPayeeAreaCopyObject);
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
		return "CXGDOPA1";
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
        for (int i=0; i<payeeMainPayeeArea.size(); i++) {
            int start = 3 + (i * 726);
            int end = start + 726;
            replaceBytes(start, end, ((PayeeMainPayeeAreaCopyObject)payeeMainPayeeArea.get(i)).toBytes());
        }
        
        PayeeMainPayeeAreaCopyObject payeeMainPayeeAreaCopyObject = new PayeeMainPayeeAreaCopyObject();
        for (int i=payeeMainPayeeArea.size(); i<50; i++) {
            int start = 3 + (i * 726);
            int end = start + 726;
            replaceBytes(start, end, payeeMainPayeeAreaCopyObject.toBytes());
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
     * Get List supporting payeeMainPayeeArea occurs.
	 * @return the list supporting payeeMainPayeeArea occurs.
	 */
    public List<PayeeMainPayeeArea> getPayeeMainPayeeArea() {
        return payeeMainPayeeArea;
    }
    
    /**
     * Create an new instance of PayeeMainPayeeAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PayeeMainPayeeArea createPayeeMainPayeeArea() 
        throws CopyObjectException
    {
        PayeeMainPayeeAreaCopyObject obj = new PayeeMainPayeeAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PayeeMainPayeeAreaCopyObject from List supporting payeeMainPayeeArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePayeeMainPayeeArea(PayeeMainPayeeArea value) {
        return payeeMainPayeeArea.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getPayeeMainPayeeArea(), e);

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
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PayeeMainPayeeArea", getPayeeMainPayeeArea()));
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
        builder.append("PayeeMainPayeeArea", getPayeeMainPayeeArea());
        return builder.toString();
	}
}
