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

import com.csc.fsg.life.pplus.arch.bo.Vvsova1;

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
 *  Copy Object class that represents copybook CXGDOVA1.
 */
public class Vvsova1CopyObject
    extends CopyObject 
    implements Vvsova1 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default Vvsova1CopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public Vvsova1CopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[662];
        try {
            setInputCompanyCode("");
            setInputAgentId("");
            setInputTableId("");
            setInputTerminationDate(null);
            setReturnValidationStatusInd("");
            setReturnAuthRequiredInd("");
            setReturnErrorAreaLen(new Long(0));
            setReturnErrorAreaText("");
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
	 * Create a Vvsova1CopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public Vvsova1CopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 662)
            throw new CopyObjectException("Invalid length for Vvsova1 copybook, length must be less than 662 but length is " + copybookData.length);
               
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
		return "CXGDOVA1";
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
     * Get the value of inputCompanyCode.
	 * @return the value of inputCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInputCompanyCode
     */
    public String getInputCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of inputCompanyCode.
	 * @param value the new value of inputCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInputCompanyCode
     */
    public void setInputCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("inputCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of inputAgentId.
	 * @return the value of inputAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInputAgentId
     */
    public String getInputAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of inputAgentId.
	 * @param value the new value of inputAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInputAgentId
     */
    public void setInputAgentId(String value)
        throws CopyObjectException
    {
        validateString("inputAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of inputTableId.
	 * @return the value of inputTableId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInputTableId
     */
    public String getInputTableId()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of inputTableId.
	 * @param value the new value of inputTableId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInputTableId
     */
    public void setInputTableId(String value)
        throws CopyObjectException
    {
        validateString("inputTableId", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of inputTerminationDate.
	 * @return the value of inputTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInputTerminationDate
     */
    public Date getInputTerminationDate()
    {
        Date date = null;
        String date10 = convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(16, 26));
        if (date10.equals("0001/01/01"))
            return date;
            
        try {
            date = DateHelper.parseDate9s(date10, "yyyy/MM/dd");
        } catch(Exception e) {
            log.error(e);
        }
        return date;
    }
    	
    /**
     * Set the value of inputTerminationDate.
	 * @param value the new value of inputTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInputTerminationDate
     */
    public void setInputTerminationDate(Date value)
        throws CopyObjectException
    {
        String date10String = "0001/01/01";
        if (value != null) {
            validateDate("inputTerminationDate", 10, value);
            Calendar cal = Calendar.getInstance();
            cal.setTime(value);
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH) + 1;
            int day = cal.get(Calendar.DAY_OF_MONTH);
            String yearString = String.valueOf(year);
            if (year == 1)
                yearString = "000" + year;
            String monthString = String.valueOf(month);
            if (month < 10)
                monthString = "0" + month;
            String dayString = String.valueOf(day);
            if (day < 10)
                dayString = "0" + day;
            date10String = yearString + "/"
                        + monthString + "/"
                        + dayString;
        }
        replaceBytes(16, 26, convertToHost(Converter.ALPHANUM, 10, 0, date10String));
    }
    
    /**
     * Get the value of returnValidationStatusInd.
	 * @return the value of returnValidationStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnValidationStatusInd
     */
    public String getReturnValidationStatusInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(26, 27)).trim();
    }
    	
    /**
     * Set the value of returnValidationStatusInd.
	 * @param value the new value of returnValidationStatusInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReturnValidationStatusInd
     */
    public void setReturnValidationStatusInd(String value)
        throws CopyObjectException
    {
        validateString("returnValidationStatusInd", 1, value);
        replaceBytes(26, 27, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of returnAuthRequiredInd.
	 * @return the value of returnAuthRequiredInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnAuthRequiredInd
     */
    public String getReturnAuthRequiredInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(27, 28)).trim();
    }
    	
    /**
     * Set the value of returnAuthRequiredInd.
	 * @param value the new value of returnAuthRequiredInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReturnAuthRequiredInd
     */
    public void setReturnAuthRequiredInd(String value)
        throws CopyObjectException
    {
        validateString("returnAuthRequiredInd", 1, value);
        replaceBytes(27, 28, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of returnErrorAreaLen.
	 * @return the value of returnErrorAreaLen.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnErrorAreaLen
     */
    public Long getReturnErrorAreaLen()
    {
        return new Long(convertFromHost(Converter.SBINARY, 2, 0, getBytes(28, 30)));
    }
    	
    /**
     * Set the value of returnErrorAreaLen.
	 * @param value the new value of returnErrorAreaLen.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReturnErrorAreaLen
     */
    public void setReturnErrorAreaLen(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("returnErrorAreaLen", 2, 0, value);
        replaceBytes(28, 30, convertToHost(Converter.SBINARY, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of returnErrorAreaText.
	 * @return the value of returnErrorAreaText.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnErrorAreaText
     */
    public String getReturnErrorAreaText()
    {
        return convertFromHost(Converter.ALPHANUM, 632, 0, getBytes(30, 662)).trim();
    }
    	
    /**
     * Set the value of returnErrorAreaText.
	 * @param value the new value of returnErrorAreaText.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReturnErrorAreaText
     */
    public void setReturnErrorAreaText(String value)
        throws CopyObjectException
    {
        validateString("returnErrorAreaText", 632, value);
        replaceBytes(30, 662, convertToHost(Converter.ALPHANUM, 632, 0, value));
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
        addDetail(prefix, "InputCompanyCode", detailList);
        addDetail(prefix, "InputAgentId", detailList);
        addDetail(prefix, "InputTableId", detailList);
        addDetail(prefix, "InputTerminationDate", detailList);
        addDetail(prefix, "ReturnValidationStatusInd", detailList);
        addDetail(prefix, "ReturnAuthRequiredInd", detailList);
        addDetail(prefix, "ReturnErrorAreaLen", detailList);
        addDetail(prefix, "ReturnErrorAreaText", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("InputCompanyCode", getInputCompanyCode());
        builder.append("InputAgentId", getInputAgentId());
        builder.append("InputTableId", getInputTableId());
        builder.append("InputTerminationDate", getInputTerminationDate());
        builder.append("ReturnValidationStatusInd", getReturnValidationStatusInd());
        builder.append("ReturnAuthRequiredInd", getReturnAuthRequiredInd());
        builder.append("ReturnErrorAreaLen", getReturnErrorAreaLen());
        builder.append("ReturnErrorAreaText", getReturnErrorAreaText());
        return builder.toString();
	}
}
