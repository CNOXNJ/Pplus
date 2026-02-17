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

import com.csc.fsg.life.pplus.producer.bo.LicenseCtyStrmData;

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
 *  Copy Object class that represents copybook CXGDOLI1.
 */
public class LicenseCtyStrmDataCopyObject
    extends CopyObject 
    implements LicenseCtyStrmData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default LicenseCtyStrmDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public LicenseCtyStrmDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[52];
        setActionCode("");
        setCountyCode("");
        setCountyLicnStatus("");
        setCountyLicnEffDate(null);
        setCountyLicnTermDate(null);
        setCountyLicnTermReason("");
        setCtyLicTimeStamp("");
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
        setCountyCode(getDefaultString("countyCode", LicenseCtyStrmData.class));
        setCountyLicnStatus(getDefaultString("countyLicnStatus", LicenseCtyStrmData.class));
        setCountyLicnTermReason(getDefaultString("countyLicnTermReason", LicenseCtyStrmData.class));

        initialized = true;
    }

    /**
	 * Create a LicenseCtyStrmDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public LicenseCtyStrmDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 52)
            throw new CopyObjectException("Invalid length for LicenseCtyStrmData copybook, length must be less than 52 but length is " + copybookData.length);
               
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
		return "CXGDOLI1";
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
    public boolean isLicenseCtyStrmDataPopulated()
        throws CopyObjectException
    {
        if (getActionCode().trim().length() != 0)
            return true;
        if (getCountyCode().trim().length() != 0)
            return true;
        if (getCountyLicnStatus().trim().length() != 0)
            return true;
        if (getCountyLicnEffDate() != null)
            return true;
        if (getCountyLicnTermDate() != null)
            return true;
        if (getCountyLicnTermReason().trim().length() != 0)
            return true;
        if (getCtyLicTimeStamp().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of actionCode.
	 * @return the value of actionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setActionCode
     */
    public String getActionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(0, 1)).trim();
    }
    	
    /**
     * Set the value of actionCode.
	 * @param value the new value of actionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getActionCode
     */
    public void setActionCode(String value)
        throws CopyObjectException
    {
        validateString("actionCode", 1, value);
        replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of countyCode.
	 * @return the value of countyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyCode
     */
    public String getCountyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(1, 7)).trim();
    }
    	
    /**
     * Set the value of countyCode.
	 * @param value the new value of countyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyCode
     */
    public void setCountyCode(String value)
        throws CopyObjectException
    {
        validateString("countyCode", 6, value);
        replaceBytes(1, 7, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of countyLicnStatus.
	 * @return the value of countyLicnStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyLicnStatus
     */
    public String getCountyLicnStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(7, 8)).trim();
    }
    	
    /**
     * Set the value of countyLicnStatus.
	 * @param value the new value of countyLicnStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyLicnStatus
     */
    public void setCountyLicnStatus(String value)
        throws CopyObjectException
    {
        validateString("countyLicnStatus", 1, value);
        replaceBytes(7, 8, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of countyLicnEffDate.
	 * @return the value of countyLicnEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyLicnEffDate
     */
    public Date getCountyLicnEffDate()
    {
        return getDate(8, 16);
    }
    	
    /**
     * Set the value of countyLicnEffDate.
	 * @param value the new value of countyLicnEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyLicnEffDate
     */
    public void setCountyLicnEffDate(Date value)
        throws CopyObjectException
    {
        setDate("countyLicnEffDate", 8, 16, value);
    }
    
    /**
     * Get the value of countyLicnTermDate.
	 * @return the value of countyLicnTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyLicnTermDate
     */
    public Date getCountyLicnTermDate()
    {
        return getDate(16, 24);
    }
    	
    /**
     * Set the value of countyLicnTermDate.
	 * @param value the new value of countyLicnTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyLicnTermDate
     */
    public void setCountyLicnTermDate(Date value)
        throws CopyObjectException
    {
        setDate("countyLicnTermDate", 16, 24, value);
    }
    
    /**
     * Get the value of countyLicnTermReason.
	 * @return the value of countyLicnTermReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyLicnTermReason
     */
    public String getCountyLicnTermReason()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(24, 26)).trim();
    }
    	
    /**
     * Set the value of countyLicnTermReason.
	 * @param value the new value of countyLicnTermReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyLicnTermReason
     */
    public void setCountyLicnTermReason(String value)
        throws CopyObjectException
    {
        validateString("countyLicnTermReason", 2, value);
        replaceBytes(24, 26, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of ctyLicTimeStamp.
	 * @return the value of ctyLicTimeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCtyLicTimeStamp
     */
    public String getCtyLicTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(26, 52)).trim();
    }
    	
    /**
     * Set the value of ctyLicTimeStamp.
	 * @param value the new value of ctyLicTimeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCtyLicTimeStamp
     */
    public void setCtyLicTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("ctyLicTimeStamp", 26, value);
        replaceBytes(26, 52, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("countyCode", getCountyCode(), e);
		validateField("countyLicnStatus", getCountyLicnStatus(), e);
		validateField("countyLicnTermReason", getCountyLicnTermReason(), e);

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
        addDetail(prefix, "ActionCode", detailList);
        addDetail(prefix, "CountyCode", detailList);
        addDetail(prefix, "CountyLicnStatus", detailList);
        addDetail(prefix, "CountyLicnEffDate", detailList);
        addDetail(prefix, "CountyLicnTermDate", detailList);
        addDetail(prefix, "CountyLicnTermReason", detailList);
        addDetail(prefix, "CtyLicTimeStamp", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ActionCode", getActionCode());
        builder.append("CountyCode", getCountyCode());
        builder.append("CountyLicnStatus", getCountyLicnStatus());
        builder.append("CountyLicnEffDate", getCountyLicnEffDate());
        builder.append("CountyLicnTermDate", getCountyLicnTermDate());
        builder.append("CountyLicnTermReason", getCountyLicnTermReason());
        builder.append("CtyLicTimeStamp", getCtyLicTimeStamp());
        return builder.toString();
	}
}
