package com.csc.fsg.life.pplus.policy.copyobject;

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

import com.csc.fsg.life.pplus.policy.bo.RepositionTrxTransactionInformation;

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
 *  Copy Object class that represents copybook CIUAORT1.
 */
public class RepositionTrxTransactionInformationCopyObject
    extends CopyObject 
    implements RepositionTrxTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default RepositionTrxTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public RepositionTrxTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[123];
        setStatutoryCompany("");
        setProcessDate(null);
        setRestrictCode("");
        setReasonMsg("");
        replaceBytes(73, 123, convertToHost(Converter.ALPHANUM, 50, 0, ""));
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

        initialized = true;
    }

    /**
	 * Create a RepositionTrxTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public RepositionTrxTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 123)
            throw new CopyObjectException("Invalid length for RepositionTrxTransactionInformation copybook, length must be less than 123 but length is " + copybookData.length);
               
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
		return "CIUAORT1";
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
     * Get the value of statutoryCompany.
	 * @return the value of statutoryCompany.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatutoryCompany
     */
    public String getStatutoryCompany()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of statutoryCompany.
	 * @param value the new value of statutoryCompany.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatutoryCompany
     */
    public void setStatutoryCompany(String value)
        throws CopyObjectException
    {
        validateString("statutoryCompany", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(3, 11);
    }
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value)
        throws CopyObjectException
    {
        setDate("processDate", 3, 11, value);
    }
    
    /**
     * Get the value of restrictCode.
	 * @return the value of restrictCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRestrictCode
     */
    public String getRestrictCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(11, 12)).trim();
    }
    	
    /**
     * Set the value of restrictCode.
	 * @param value the new value of restrictCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRestrictCode
     */
    public void setRestrictCode(String value)
        throws CopyObjectException
    {
        validateString("restrictCode", 1, value);
        replaceBytes(11, 12, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reasonMsg.
	 * @return the value of reasonMsg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReasonMsg
     */
    public String getReasonMsg()
    {
        return convertFromHost(Converter.ALPHANUM, 61, 0, getBytes(12, 73)).trim();
    }
    	
    /**
     * Set the value of reasonMsg.
	 * @param value the new value of reasonMsg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReasonMsg
     */
    public void setReasonMsg(String value)
        throws CopyObjectException
    {
        validateString("reasonMsg", 61, value);
        replaceBytes(12, 73, convertToHost(Converter.ALPHANUM, 61, 0, value));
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
        addDetail(prefix, "StatutoryCompany", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "RestrictCode", detailList);
        addDetail(prefix, "ReasonMsg", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("StatutoryCompany", getStatutoryCompany());
        builder.append("ProcessDate", getProcessDate());
        builder.append("RestrictCode", getRestrictCode());
        builder.append("ReasonMsg", getReasonMsg());
        return builder.toString();
	}
}
