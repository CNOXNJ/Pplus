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

import com.csc.fsg.life.pplus.producer.bo.ProducerContEducationSegment;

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
 *  Copy Object class that represents copybook CXGUOCEU.
 */
public class ProducerContEducationSegmentCopyObject
    extends CopyObject 
    implements ProducerContEducationSegment 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerContEducationSegmentCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerContEducationSegmentCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[193];
        try {
            setOldMstrCompanyCode("");
            setOldMstrAgentId("");
            setOldStateCode("");
            setOldProductTraining("");
            setOldCeuEffectiveDate(null);
            setMstrCompanyCode("");
            setMstrAgentId("");
            setStateCode("");
            setProductTraining("");
            setCeuEffectiveDate(null);
            setCeuExpirationDate(null);
            setCourseHours(new Long(0));
            setLastChangeOperator("");
            setLastChangeDate(null);
            setUserArea("");
            setTimeStamp("");
            setCourseNumber("");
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
            setStateCode(getDefaultString("stateCode", ProducerContEducationSegment.class));
            setProductTraining(getDefaultString("productTraining", ProducerContEducationSegment.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ProducerContEducationSegmentCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerContEducationSegmentCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 193)
            throw new CopyObjectException("Invalid length for ProducerContEducationSegment copybook, length must be less than 193 but length is " + copybookData.length);
               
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
		return "CXGUOCEU";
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
     * Get the value of oldMstrCompanyCode.
	 * @return the value of oldMstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldMstrCompanyCode
     */
    public String getOldMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of oldMstrCompanyCode.
	 * @param value the new value of oldMstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldMstrCompanyCode
     */
    public void setOldMstrCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("oldMstrCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldMstrAgentId.
	 * @return the value of oldMstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldMstrAgentId
     */
    public String getOldMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of oldMstrAgentId.
	 * @param value the new value of oldMstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldMstrAgentId
     */
    public void setOldMstrAgentId(String value)
        throws CopyObjectException
    {
        validateString("oldMstrAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldStateCode.
	 * @return the value of oldStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldStateCode
     */
    public String getOldStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of oldStateCode.
	 * @param value the new value of oldStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldStateCode
     */
    public void setOldStateCode(String value)
        throws CopyObjectException
    {
        validateString("oldStateCode", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldProductTraining.
	 * @return the value of oldProductTraining.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldProductTraining
     */
    public String getOldProductTraining()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(16, 22)).trim();
    }
    	
    /**
     * Set the value of oldProductTraining.
	 * @param value the new value of oldProductTraining.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldProductTraining
     */
    public void setOldProductTraining(String value)
        throws CopyObjectException
    {
        validateString("oldProductTraining", 6, value);
        replaceBytes(16, 22, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of oldCeuEffectiveDate.
	 * @return the value of oldCeuEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCeuEffectiveDate
     */
    public Date getOldCeuEffectiveDate()
    {
        return getDate(22, 30);
    }
    	
    /**
     * Set the value of oldCeuEffectiveDate.
	 * @param value the new value of oldCeuEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCeuEffectiveDate
     */
    public void setOldCeuEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("oldCeuEffectiveDate", 22, 30, value);
    }
    
    /**
     * Get the value of mstrCompanyCode.
	 * @return the value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrCompanyCode
     */
    public String getMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(30, 33)).trim();
    }
    	
    /**
     * Set the value of mstrCompanyCode.
	 * @param value the new value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrCompanyCode
     */
    public void setMstrCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("mstrCompanyCode", 3, value);
        replaceBytes(30, 33, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of mstrAgentId.
	 * @return the value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(33, 43)).trim();
    }
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("mstrAgentId", 10, value);
        replaceBytes(33, 43, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(43, 46)).trim();
    }
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCode
     */
    public void setStateCode(String value)
        throws CopyObjectException
    {
        validateString("stateCode", 3, value);
        replaceBytes(43, 46, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of productTraining.
	 * @return the value of productTraining.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductTraining
     */
    public String getProductTraining()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(46, 52)).trim();
    }
    	
    /**
     * Set the value of productTraining.
	 * @param value the new value of productTraining.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductTraining
     */
    public void setProductTraining(String value)
        throws CopyObjectException
    {
        validateString("productTraining", 6, value);
        replaceBytes(46, 52, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of ceuEffectiveDate.
	 * @return the value of ceuEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCeuEffectiveDate
     */
    public Date getCeuEffectiveDate()
    {
        return getDate(52, 60);
    }
    	
    /**
     * Set the value of ceuEffectiveDate.
	 * @param value the new value of ceuEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCeuEffectiveDate
     */
    public void setCeuEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("ceuEffectiveDate", 52, 60, value);
    }
    
    /**
     * Get the value of ceuExpirationDate.
	 * @return the value of ceuExpirationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCeuExpirationDate
     */
    public Date getCeuExpirationDate()
    {
        return getDate(60, 68);
    }
    	
    /**
     * Set the value of ceuExpirationDate.
	 * @param value the new value of ceuExpirationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCeuExpirationDate
     */
    public void setCeuExpirationDate(Date value)
        throws CopyObjectException
    {
        setDate("ceuExpirationDate", 60, 68, value);
    }
    
    /**
     * Get the value of courseHours.
	 * @return the value of courseHours.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCourseHours
     */
    public Long getCourseHours()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(68, 71)));
    }
    	
    /**
     * Set the value of courseHours.
	 * @param value the new value of courseHours.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCourseHours
     */
    public void setCourseHours(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("courseHours", 3, 0, value);
        replaceBytes(68, 71, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(71, 79)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(71, 79, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(79, 87);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 79, 87, value);
    }
    
    /**
     * Get the value of userArea.
	 * @return the value of userArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea
     */
    public String getUserArea()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(87, 147)).trim();
    }
    	
    /**
     * Set the value of userArea.
	 * @param value the new value of userArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea
     */
    public void setUserArea(String value)
        throws CopyObjectException
    {
        validateString("userArea", 60, value);
        replaceBytes(87, 147, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(147, 173)).trim();
    }
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("timeStamp", 26, value);
        replaceBytes(147, 173, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of courseNumber.
	 * @return the value of courseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCourseNumber
     */
    public String getCourseNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(173, 193)).trim();
    }
    	
    /**
     * Set the value of courseNumber.
	 * @param value the new value of courseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCourseNumber
     */
    public void setCourseNumber(String value)
        throws CopyObjectException
    {
        validateString("courseNumber", 20, value);
        replaceBytes(173, 193, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("stateCode", getStateCode(), e);
		validateField("productTraining", getProductTraining(), e);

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
        addDetail(prefix, "OldMstrCompanyCode", detailList);
        addDetail(prefix, "OldMstrAgentId", detailList);
        addDetail(prefix, "OldStateCode", detailList);
        addDetail(prefix, "OldProductTraining", detailList);
        addDetail(prefix, "OldCeuEffectiveDate", detailList);
        addDetail(prefix, "MstrCompanyCode", detailList);
        addDetail(prefix, "MstrAgentId", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "ProductTraining", detailList);
        addDetail(prefix, "CeuEffectiveDate", detailList);
        addDetail(prefix, "CeuExpirationDate", detailList);
        addDetail(prefix, "CourseHours", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "UserArea", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "CourseNumber", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("OldMstrCompanyCode", getOldMstrCompanyCode());
        builder.append("OldMstrAgentId", getOldMstrAgentId());
        builder.append("OldStateCode", getOldStateCode());
        builder.append("OldProductTraining", getOldProductTraining());
        builder.append("OldCeuEffectiveDate", getOldCeuEffectiveDate());
        builder.append("MstrCompanyCode", getMstrCompanyCode());
        builder.append("MstrAgentId", getMstrAgentId());
        builder.append("StateCode", getStateCode());
        builder.append("ProductTraining", getProductTraining());
        builder.append("CeuEffectiveDate", getCeuEffectiveDate());
        builder.append("CeuExpirationDate", getCeuExpirationDate());
        builder.append("CourseHours", getCourseHours());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("UserArea", getUserArea());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("CourseNumber", getCourseNumber());
        return builder.toString();
	}
}
