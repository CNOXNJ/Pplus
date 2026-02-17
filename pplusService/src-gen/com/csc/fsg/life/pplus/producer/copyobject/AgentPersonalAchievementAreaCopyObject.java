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

import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAchievementArea;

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
public class AgentPersonalAchievementAreaCopyObject
    extends CopyObject 
    implements AgentPersonalAchievementArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentPersonalAchievementAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentPersonalAchievementAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[10];
        try {
            setAchievementCode("");
            setAchievementYears(new Long(0));
            //Start of redefined group, redefines are bypassed
            setAchievementYyyy(new Long(0));
            setAchievementMm(new Long(0));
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
	 * Create a AgentPersonalAchievementAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentPersonalAchievementAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 10)
            throw new CopyObjectException("Invalid length for AgentPersonalAchievementArea copybook, length must be less than 10 but length is " + copybookData.length);
               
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
    public boolean isAgentPersonalAchievementAreaPopulated()
        throws CopyObjectException
    {
        if (getAchievementCode().trim().length() != 0)
            return true;
        if (getAchievementYears().longValue() != 0)
            return true;
        if (getAchievementDate().trim().length() != 0)
            return true;
        if (getAchievementYyyy().longValue() != 0)
            return true;
        if (getAchievementMm().longValue() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of achievementCode.
	 * @return the value of achievementCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementCode
     */
    public String getAchievementCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of achievementCode.
	 * @param value the new value of achievementCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementCode
     */
    public void setAchievementCode(String value)
        throws CopyObjectException
    {
        validateString("achievementCode", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of achievementYears.
	 * @return the value of achievementYears.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementYears
     */
    public Long getAchievementYears()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(2, 4)));
    }
    	
    /**
     * Set the value of achievementYears.
	 * @param value the new value of achievementYears.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementYears
     */
    public void setAchievementYears(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("achievementYears", 2, 0, value);
        replaceBytes(2, 4, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of achievementDate.
	 * @return the value of achievementDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementDate
     */
    public String getAchievementDate()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(4, 10)).trim();
    }
    	
    /**
     * Set the value of achievementDate.
	 * @param value the new value of achievementDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementDate
     */
    public void setAchievementDate(String value)
        throws CopyObjectException
    {
        validateString("achievementDate", 6, value);
        replaceBytes(4, 10, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of achievementYyyy.
	 * @return the value of achievementYyyy.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementYyyy
     */
    public Long getAchievementYyyy()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(4, 8)));
    }
    	
    /**
     * Set the value of achievementYyyy.
	 * @param value the new value of achievementYyyy.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementYyyy
     */
    public void setAchievementYyyy(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("achievementYyyy", 4, 0, value);
        replaceBytes(4, 8, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of achievementMm.
	 * @return the value of achievementMm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementMm
     */
    public Long getAchievementMm()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(8, 10)));
    }
    	
    /**
     * Set the value of achievementMm.
	 * @param value the new value of achievementMm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementMm
     */
    public void setAchievementMm(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("achievementMm", 2, 0, value);
        replaceBytes(8, 10, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of achievementDateR.
	 * @return the value of achievementDateR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementDateR
     */
    public Long getAchievementDateR()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 6, 0, getBytes(4, 10)));
    }
    	
    /**
     * Set the value of achievementDateR.
	 * @param value the new value of achievementDateR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementDateR
     */
    public void setAchievementDateR(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("achievementDateR", 6, 0, value);
        replaceBytes(4, 10, convertToHost(Converter.NUMERIC, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of achievementYyyyR.
	 * @return the value of achievementYyyyR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementYyyyR
     */
    public String getAchievementYyyyR()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(4, 8)).trim();
    }
    	
    /**
     * Set the value of achievementYyyyR.
	 * @param value the new value of achievementYyyyR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementYyyyR
     */
    public void setAchievementYyyyR(String value)
        throws CopyObjectException
    {
        validateString("achievementYyyyR", 4, value);
        replaceBytes(4, 8, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of achievementMmR.
	 * @return the value of achievementMmR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementMmR
     */
    public String getAchievementMmR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(8, 10)).trim();
    }
    	
    /**
     * Set the value of achievementMmR.
	 * @param value the new value of achievementMmR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementMmR
     */
    public void setAchievementMmR(String value)
        throws CopyObjectException
    {
        validateString("achievementMmR", 2, value);
        replaceBytes(8, 10, convertToHost(Converter.ALPHANUM, 2, 0, value));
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
        addDetail(prefix, "AchievementCode", detailList);
        addDetail(prefix, "AchievementYears", detailList);
        addDetail(prefix, "AchievementYyyy", detailList);
        addDetail(prefix, "AchievementMm", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AchievementCode", getAchievementCode());
        builder.append("AchievementYears", getAchievementYears());
        builder.append("AchievementDate", getAchievementDate());
        builder.append("AchievementYyyy", getAchievementYyyy());
        builder.append("AchievementMm", getAchievementMm());
        builder.append("AchievementDateR", getAchievementDateR());
        builder.append("AchievementYyyyR", getAchievementYyyyR());
        builder.append("AchievementMmR", getAchievementMmR());
        return builder.toString();
	}
}
