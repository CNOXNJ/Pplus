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

import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadAreaNotepadData;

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
 *  Copy Object class that represents copybook CXGDONPI.
 */
public class NotepadMainNotepadAreaNotepadDataCopyObject
    extends CopyObject 
    implements NotepadMainNotepadAreaNotepadData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default NotepadMainNotepadAreaNotepadDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public NotepadMainNotepadAreaNotepadDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[952];
        try {
            setPageNumber(new Long(0));
            setTextArea("");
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
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a NotepadMainNotepadAreaNotepadDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public NotepadMainNotepadAreaNotepadDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 952)
            throw new CopyObjectException("Invalid length for NotepadMainNotepadAreaNotepadData copybook, length must be less than 952 but length is " + copybookData.length);
               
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
		return "CXGDONPI";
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
    public boolean isNotepadMainNotepadAreaNotepadDataPopulated()
        throws CopyObjectException
    {
        if (getPageNumber().longValue() != 0)
            return true;
        if (getTextArea().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of pageNumber.
	 * @return the value of pageNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPageNumber
     */
    public Long getPageNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(0, 2)));
    }
    	
    /**
     * Set the value of pageNumber.
	 * @param value the new value of pageNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPageNumber
     */
    public void setPageNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("pageNumber", 2, 0, value);
        replaceBytes(0, 2, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of textArea.
	 * @return the value of textArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTextArea
     */
    public String getTextArea()
    {
        return convertFromHost(Converter.ALPHANUM, 950, 0, getBytes(2, 952)).trim();
    }
    	
    /**
     * Set the value of textArea.
	 * @param value the new value of textArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTextArea
     */
    public void setTextArea(String value)
        throws CopyObjectException
    {
        validateString("textArea", 950, value);
        replaceBytes(2, 952, convertToHost(Converter.ALPHANUM, 950, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();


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
        addDetail(prefix, "PageNumber", detailList);
        addDetail(prefix, "TextArea", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("PageNumber", getPageNumber());
        builder.append("TextArea", getTextArea());
        return builder.toString();
	}
}
