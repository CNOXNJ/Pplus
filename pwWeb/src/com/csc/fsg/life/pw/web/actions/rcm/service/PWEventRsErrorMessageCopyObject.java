package com.csc.fsg.life.pw.web.actions.rcm.service;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.convert.Converter;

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
 * Copyright (c) 1994 - 2006 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 *  Copy Object class that represents copybook CVVSXRCM-2.
 */
public class PWEventRsErrorMessageCopyObject
    extends CopyObject 
    implements PWEventRsErrorMessage 
{
	/** Statndard apache commons logger. **/
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	   Default PWEventRsErrorMessageCopyObject constructor.  Creates this object and initializes all fields
	   and sub-objects with default values.  
	   @throws CopyObjectException If there is an initialization problem.
	**/
    public PWEventRsErrorMessageCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[12];
        setRsErrorCode("");
        setRsPrgmName("");
    }
    
    /**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws CopyObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);

        initialized = true;
    }

    /**
	   Initialization method for this copy object.  Additional flag that can be used to 
	   force re-initialization.
	   @param userContext The user context.
	   @param isForced true to force re-initialization.
	   @throws BusinessObjectException If initialization fails.
	**/
    public void init(UserContext userContext, boolean isForced) 
    	throws BusinessObjectException
    {
    	if (isForced)
    		initialized = false;
    		
    	init(userContext);
    }

    /**
	   Create a PWEventRsErrorMessageCopyObject from the specified byte array.
	   @param userContext The user context.
	   @param copybookData The byte array to initialize to.
	   @throws CopyObjectException If initialization fails.
	**/
    public PWEventRsErrorMessageCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	   Initialization method for this copy object.  This initialzes the copy object 
	   off of the byte array.
	   @param userContext The user context.
	   @param copybookData The byte array to initialize to.
	   @throws CopyObjectException If initialization fails.
	**/
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 12)
            throw new CopyObjectException("Invalid length for PWEventRsErrorMessage copybook, length must be less than 12 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
    }

	/**
	   Returns the copybook name.
	   @return the copybook name.
	**/
	public String getCopybookName()
	{
		return "CVVSXRCM";
	}

	/**
	   Returns a bye array that represents the copybook.  This byte array is
	   already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	   as defined by the converter.
	   @return a bye array that represents the copybook. 
	   @throws CopyObjectException If conversion fails.
	**/
    public byte[] toBytes()
        throws CopyObjectException
    {
        return bytes;
    }

    /**
	   Returns true if this object is populated with data other than
	   default values.
	   @return true if this object is populated.
	   @throws CopyObjectException if there is a data access problem.
	**/
    public boolean isPWEventRsErrorMessagePopulated()
        throws CopyObjectException
    {
        if (getRsErrorCode().trim().length() != 0)
            return true;
        if (getRsPrgmName().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
       Get the value of rsErrorCode.
	   @return the value of rsErrorCode.
	   @throws CopyObjectException If conversion fails.
	   @see #setRsErrorCode
     */
    public String getRsErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(0, 4)).trim();
    }
    	
    /**
       Set the value of rsErrorCode.
	   @param value the new value of rsErrorCode.
	   @throws CopyObjectException If conversion fails.
	   @see #getRsErrorCode
     */
    public void setRsErrorCode(String value)
        throws CopyObjectException
    {
        validateString("rsErrorCode", 4, value);
        replaceBytes(0, 4, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
       Get the value of rsPrgmName.
	   @return the value of rsPrgmName.
	   @throws CopyObjectException If conversion fails.
	   @see #setRsPrgmName
     */
    public String getRsPrgmName()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(4, 12)).trim();
    }
    	
    /**
       Set the value of rsPrgmName.
	   @param value the new value of rsPrgmName.
	   @throws CopyObjectException If conversion fails.
	   @see #getRsPrgmName
     */
    public void setRsPrgmName(String value)
        throws CopyObjectException
    {
        validateString("rsPrgmName", 8, value);
        replaceBytes(4, 12, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }


    /**
	   Validate this copy object.
	   @throws ServiceValidationException If there is invalid data.
	 **/
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();


		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	   Returns a list of detail objects.  Each object in the list
	   represents one field in the copybook.
	   @param prefix A string to prefix field names with.
	   @return a list of detail objects.
	 */
    public List toDetailList(String prefix)
    {
	    List detailList = new ArrayList();
        return detailList;
	}

    /**
	 */
    public String toString()
    {
	    StringBuffer buf = new StringBuffer();
        buf.append("\nRsErrorCode = '");
        buf.append(getRsErrorCode());
        buf.append("'");
        buf.append("\nRsPrgmName = '");
        buf.append(getRsPrgmName());
        buf.append("'");
        return buf.toString();
	}
}
