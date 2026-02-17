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

import com.csc.fsg.life.pplus.producer.bo.ProducerCountyAppointmentSegment;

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
 *  Copy Object class that represents copybook CXGUOCA1.
 */
public class ProducerCountyAppointmentSegmentCopyObject
    extends CopyObject 
    implements ProducerCountyAppointmentSegment 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerCountyAppointmentSegmentCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerCountyAppointmentSegmentCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[181];
        setOldMstrCompanyCode("");
        setOldMstrAgentId("");
        setOldStateCode("");
        setOldStatutoryCompanyCode("");
        setOldAppointmentType("");
        setOldCountyCode("");
        setOldCountyTermDate(null);
        setMstrCompanyCode("");
        setMstrAgentId("");
        setStateCode("");
        setStatutoryCompanyCode("");
        setAppointmentType("");
        setCountyCode("");
        setCountyTermDate(null);
        setCountyStatus("");
        setCountyEffDate(null);
        setCountyTermReasonCode("");
        setLastChangeOperator("");
        setLastChangeDate(null);
        setUserArea("");
        setTimeStamp("");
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
        setStateCode(getDefaultString("stateCode", ProducerCountyAppointmentSegment.class));
        setStatutoryCompanyCode(getDefaultString("statutoryCompanyCode", ProducerCountyAppointmentSegment.class));
        setAppointmentType(getDefaultString("appointmentType", ProducerCountyAppointmentSegment.class));
        setCountyCode(getDefaultString("countyCode", ProducerCountyAppointmentSegment.class));
        setCountyStatus(getDefaultString("countyStatus", ProducerCountyAppointmentSegment.class));
        setCountyTermReasonCode(getDefaultString("countyTermReasonCode", ProducerCountyAppointmentSegment.class));

        initialized = true;
    }

    /**
	 * Create a ProducerCountyAppointmentSegmentCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerCountyAppointmentSegmentCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 181)
            throw new CopyObjectException("Invalid length for ProducerCountyAppointmentSegment copybook, length must be less than 181 but length is " + copybookData.length);
               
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
		return "CXGUOCA1";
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
     * Get the value of oldStatutoryCompanyCode.
	 * @return the value of oldStatutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldStatutoryCompanyCode
     */
    public String getOldStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(16, 19)).trim();
    }
    	
    /**
     * Set the value of oldStatutoryCompanyCode.
	 * @param value the new value of oldStatutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldStatutoryCompanyCode
     */
    public void setOldStatutoryCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("oldStatutoryCompanyCode", 3, value);
        replaceBytes(16, 19, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldAppointmentType.
	 * @return the value of oldAppointmentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAppointmentType
     */
    public String getOldAppointmentType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(19, 20)).trim();
    }
    	
    /**
     * Set the value of oldAppointmentType.
	 * @param value the new value of oldAppointmentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAppointmentType
     */
    public void setOldAppointmentType(String value)
        throws CopyObjectException
    {
        validateString("oldAppointmentType", 1, value);
        replaceBytes(19, 20, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of oldCountyCode.
	 * @return the value of oldCountyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCountyCode
     */
    public String getOldCountyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(20, 26)).trim();
    }
    	
    /**
     * Set the value of oldCountyCode.
	 * @param value the new value of oldCountyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCountyCode
     */
    public void setOldCountyCode(String value)
        throws CopyObjectException
    {
        validateString("oldCountyCode", 6, value);
        replaceBytes(20, 26, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of oldCountyTermDate.
	 * @return the value of oldCountyTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCountyTermDate
     */
    public Date getOldCountyTermDate()
    {
        return getDate(26, 34);
    }
    	
    /**
     * Set the value of oldCountyTermDate.
	 * @param value the new value of oldCountyTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCountyTermDate
     */
    public void setOldCountyTermDate(Date value)
        throws CopyObjectException
    {
        setDate("oldCountyTermDate", 26, 34, value);
    }
    
    /**
     * Get the value of mstrCompanyCode.
	 * @return the value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrCompanyCode
     */
    public String getMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(34, 37)).trim();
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
        replaceBytes(34, 37, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of mstrAgentId.
	 * @return the value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(37, 47)).trim();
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
        replaceBytes(37, 47, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(47, 50)).trim();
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
        replaceBytes(47, 50, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of statutoryCompanyCode.
	 * @return the value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatutoryCompanyCode
     */
    public String getStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(50, 53)).trim();
    }
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("statutoryCompanyCode", 3, value);
        replaceBytes(50, 53, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of appointmentType.
	 * @return the value of appointmentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAppointmentType
     */
    public String getAppointmentType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(53, 54)).trim();
    }
    	
    /**
     * Set the value of appointmentType.
	 * @param value the new value of appointmentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAppointmentType
     */
    public void setAppointmentType(String value)
        throws CopyObjectException
    {
        validateString("appointmentType", 1, value);
        replaceBytes(53, 54, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of countyCode.
	 * @return the value of countyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyCode
     */
    public String getCountyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(54, 60)).trim();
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
        replaceBytes(54, 60, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of countyTermDate.
	 * @return the value of countyTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyTermDate
     */
    public Date getCountyTermDate()
    {
        return getDate(60, 68);
    }
    	
    /**
     * Set the value of countyTermDate.
	 * @param value the new value of countyTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyTermDate
     */
    public void setCountyTermDate(Date value)
        throws CopyObjectException
    {
        setDate("countyTermDate", 60, 68, value);
    }
    
    /**
     * Get the value of countyStatus.
	 * @return the value of countyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyStatus
     */
    public String getCountyStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(68, 69)).trim();
    }
    	
    /**
     * Set the value of countyStatus.
	 * @param value the new value of countyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyStatus
     */
    public void setCountyStatus(String value)
        throws CopyObjectException
    {
        validateString("countyStatus", 1, value);
        replaceBytes(68, 69, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of countyEffDate.
	 * @return the value of countyEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyEffDate
     */
    public Date getCountyEffDate()
    {
        return getDate(69, 77);
    }
    	
    /**
     * Set the value of countyEffDate.
	 * @param value the new value of countyEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyEffDate
     */
    public void setCountyEffDate(Date value)
        throws CopyObjectException
    {
        setDate("countyEffDate", 69, 77, value);
    }
    
    /**
     * Get the value of countyTermReasonCode.
	 * @return the value of countyTermReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountyTermReasonCode
     */
    public String getCountyTermReasonCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(77, 79)).trim();
    }
    	
    /**
     * Set the value of countyTermReasonCode.
	 * @param value the new value of countyTermReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountyTermReasonCode
     */
    public void setCountyTermReasonCode(String value)
        throws CopyObjectException
    {
        validateString("countyTermReasonCode", 2, value);
        replaceBytes(77, 79, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(79, 87)).trim();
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
        replaceBytes(79, 87, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(87, 95);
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
        setDate("lastChangeDate", 87, 95, value);
    }
    
    /**
     * Get the value of userArea.
	 * @return the value of userArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea
     */
    public String getUserArea()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(95, 155)).trim();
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
        replaceBytes(95, 155, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(155, 181)).trim();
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
        replaceBytes(155, 181, convertToHost(Converter.ALPHANUM, 26, 0, value));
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
		validateField("statutoryCompanyCode", getStatutoryCompanyCode(), e);
		validateField("appointmentType", getAppointmentType(), e);
		validateField("countyCode", getCountyCode(), e);
		validateField("countyStatus", getCountyStatus(), e);
		validateField("countyTermReasonCode", getCountyTermReasonCode(), e);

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
        addDetail(prefix, "OldStatutoryCompanyCode", detailList);
        addDetail(prefix, "OldAppointmentType", detailList);
        addDetail(prefix, "OldCountyCode", detailList);
        addDetail(prefix, "OldCountyTermDate", detailList);
        addDetail(prefix, "MstrCompanyCode", detailList);
        addDetail(prefix, "MstrAgentId", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "StatutoryCompanyCode", detailList);
        addDetail(prefix, "AppointmentType", detailList);
        addDetail(prefix, "CountyCode", detailList);
        addDetail(prefix, "CountyTermDate", detailList);
        addDetail(prefix, "CountyStatus", detailList);
        addDetail(prefix, "CountyEffDate", detailList);
        addDetail(prefix, "CountyTermReasonCode", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "UserArea", detailList);
        addDetail(prefix, "TimeStamp", detailList);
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
        builder.append("OldStatutoryCompanyCode", getOldStatutoryCompanyCode());
        builder.append("OldAppointmentType", getOldAppointmentType());
        builder.append("OldCountyCode", getOldCountyCode());
        builder.append("OldCountyTermDate", getOldCountyTermDate());
        builder.append("MstrCompanyCode", getMstrCompanyCode());
        builder.append("MstrAgentId", getMstrAgentId());
        builder.append("StateCode", getStateCode());
        builder.append("StatutoryCompanyCode", getStatutoryCompanyCode());
        builder.append("AppointmentType", getAppointmentType());
        builder.append("CountyCode", getCountyCode());
        builder.append("CountyTermDate", getCountyTermDate());
        builder.append("CountyStatus", getCountyStatus());
        builder.append("CountyEffDate", getCountyEffDate());
        builder.append("CountyTermReasonCode", getCountyTermReasonCode());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("UserArea", getUserArea());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
