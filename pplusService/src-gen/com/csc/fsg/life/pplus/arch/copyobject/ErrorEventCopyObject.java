package com.csc.fsg.life.pplus.arch.copyobject;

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

import com.csc.fsg.life.pplus.arch.bo.ErrorEvent;
import com.csc.fsg.life.pplus.arch.bo.ErrorEventReverrIndexLine;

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
 *  Copy Object class that represents copybook CXGDOIRE.
 */
public class ErrorEventCopyObject
    extends CopyObject 
    implements ErrorEvent 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support ErrorEventReverrIndexLine occurs. */
    private List<ErrorEventReverrIndexLine> errorEventReverrIndexLine;

    /**
	 * Default ErrorEventCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ErrorEventCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[166039];
        try {
            setNumberOfOccurrences(new Long(0));
            setMoreOccursIndicator("");
            setPrevOccursIndicator("");
            setNextKey("");
            setPrevKey("");
            errorEventReverrIndexLine = new FixedSizeArrayList<ErrorEventReverrIndexLine>(999);
            ErrorEventReverrIndexLineCopyObject errorEventReverrIndexLineCopyObject = new ErrorEventReverrIndexLineCopyObject();
            for (int i=0; i<999; i++) {
                int start = 205 + (i * 166);
                int end = start + 166;
                replaceBytes(start, end, errorEventReverrIndexLineCopyObject.toBytes());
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
            //bypass occurs group errorEventReverrIndexLine
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ErrorEventCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ErrorEventCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 166039)
            throw new CopyObjectException("Invalid length for ErrorEvent copybook, length must be less than 166039 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        errorEventReverrIndexLine = new FixedSizeArrayList<ErrorEventReverrIndexLine>(999);
        for (int i=0; i<999; i++) {
            int start = 205 + (i * 166);
            int end = start + 166;
            ErrorEventReverrIndexLineCopyObject errorEventReverrIndexLineCopyObject = new ErrorEventReverrIndexLineCopyObject(userContext, getBytes(start, end));
            if (errorEventReverrIndexLineCopyObject.isErrorEventReverrIndexLinePopulated())
                errorEventReverrIndexLine.add(errorEventReverrIndexLineCopyObject);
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
		return "CXGDOIRE";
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
        for (int i=0; i<errorEventReverrIndexLine.size(); i++) {
            int start = 205 + (i * 166);
            int end = start + 166;
            replaceBytes(start, end, ((ErrorEventReverrIndexLineCopyObject)errorEventReverrIndexLine.get(i)).toBytes());
        }
        
        ErrorEventReverrIndexLineCopyObject errorEventReverrIndexLineCopyObject = new ErrorEventReverrIndexLineCopyObject();
        for (int i=errorEventReverrIndexLine.size(); i<999; i++) {
            int start = 205 + (i * 166);
            int end = start + 166;
            replaceBytes(start, end, errorEventReverrIndexLineCopyObject.toBytes());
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
     * Get the value of prevOccursIndicator.
	 * @return the value of prevOccursIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrevOccursIndicator
     */
    public String getPrevOccursIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(4, 5)).trim();
    }
    	
    /**
     * Set the value of prevOccursIndicator.
	 * @param value the new value of prevOccursIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrevOccursIndicator
     */
    public void setPrevOccursIndicator(String value)
        throws CopyObjectException
    {
        validateString("prevOccursIndicator", 1, value);
        replaceBytes(4, 5, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nextKey.
	 * @return the value of nextKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextKey
     */
    public String getNextKey()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(5, 105)).trim();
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
        replaceBytes(5, 105, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get the value of prevKey.
	 * @return the value of prevKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPrevKey
     */
    public String getPrevKey()
    {
        return convertFromHost(Converter.ALPHANUM, 100, 0, getBytes(105, 205)).trim();
    }
    	
    /**
     * Set the value of prevKey.
	 * @param value the new value of prevKey.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPrevKey
     */
    public void setPrevKey(String value)
        throws CopyObjectException
    {
        validateString("prevKey", 100, value);
        replaceBytes(105, 205, convertToHost(Converter.ALPHANUM, 100, 0, value));
    }
    
    /**
     * Get List supporting errorEventReverrIndexLine occurs.
	 * @return the list supporting errorEventReverrIndexLine occurs.
	 */
    public List<ErrorEventReverrIndexLine> getErrorEventReverrIndexLine() {
        return errorEventReverrIndexLine;
    }
    
    /**
     * Create an new instance of ErrorEventReverrIndexLineCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public ErrorEventReverrIndexLine createErrorEventReverrIndexLine() 
        throws CopyObjectException
    {
        ErrorEventReverrIndexLineCopyObject obj = new ErrorEventReverrIndexLineCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of ErrorEventReverrIndexLineCopyObject from List supporting errorEventReverrIndexLine occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeErrorEventReverrIndexLine(ErrorEventReverrIndexLine value) {
        return errorEventReverrIndexLine.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getErrorEventReverrIndexLine(), e);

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
        addDetail(prefix, "PrevOccursIndicator", detailList);
        addDetail(prefix, "NextKey", detailList);
        addDetail(prefix, "PrevKey", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "ErrorEventReverrIndexLine", getErrorEventReverrIndexLine()));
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
        builder.append("PrevOccursIndicator", getPrevOccursIndicator());
        builder.append("NextKey", getNextKey());
        builder.append("PrevKey", getPrevKey());
        builder.append("ErrorEventReverrIndexLine", getErrorEventReverrIndexLine());
        return builder.toString();
	}
}
