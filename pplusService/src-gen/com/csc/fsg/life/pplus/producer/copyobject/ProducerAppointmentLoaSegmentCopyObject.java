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

import com.csc.fsg.life.pplus.producer.bo.ProducerAppointmentLoaSegment;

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
 *  Copy Object class that represents copybook CXGUOAOA.
 */
public class ProducerAppointmentLoaSegmentCopyObject
    extends CopyObject 
    implements ProducerAppointmentLoaSegment 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerAppointmentLoaSegmentCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerAppointmentLoaSegmentCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[193];
        setRecordType("");
        setOldMstrCompanyCode("");
        setOldMstrAgentId("");
        setOldStateCode("");
        setOldStatutoryCompanyCode("");
        setOldAppointmentType("");
        setOldAloaCode("");
        setOldAloaTerminationDate(null);
        setMstrCompanyCode("");
        setMstrAgentId("");
        setStateCode("");
        setStatutoryCompanyCode("");
        setAppointmentType("");
        setAloaCode("");
        setAloaTerminationDate(null);
        setAloaEffectiveDate(null);
        setAloaApptStatus("");
        setAloaTerminationReason("");
        setLastChangeOperator("");
        setLastChangeDate(null);
        setUserArea("");
        setTimeStamp("");
        setLoaRenewalDt(null);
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
        setStateCode(getDefaultString("stateCode", ProducerAppointmentLoaSegment.class));
        setStatutoryCompanyCode(getDefaultString("statutoryCompanyCode", ProducerAppointmentLoaSegment.class));
        setAppointmentType(getDefaultString("appointmentType", ProducerAppointmentLoaSegment.class));
        setAloaCode(getDefaultString("aloaCode", ProducerAppointmentLoaSegment.class));
        setAloaApptStatus(getDefaultString("aloaApptStatus", ProducerAppointmentLoaSegment.class));
        setAloaTerminationReason(getDefaultString("aloaTerminationReason", ProducerAppointmentLoaSegment.class));

        initialized = true;
    }

    /**
	 * Create a ProducerAppointmentLoaSegmentCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerAppointmentLoaSegmentCopyObject(UserContext userContext, byte[] copybookData) 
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
            throw new CopyObjectException("Invalid length for ProducerAppointmentLoaSegment copybook, length must be less than 193 but length is " + copybookData.length);
               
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
		return "CXGUOAOA";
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
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public String getRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(0, 8)).trim();
    }
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordType
     */
    public void setRecordType(String value)
        throws CopyObjectException
    {
        validateString("recordType", 8, value);
        replaceBytes(0, 8, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of oldMstrCompanyCode.
	 * @return the value of oldMstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldMstrCompanyCode
     */
    public String getOldMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(8, 11)).trim();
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
        replaceBytes(8, 11, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldMstrAgentId.
	 * @return the value of oldMstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldMstrAgentId
     */
    public String getOldMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(11, 21)).trim();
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
        replaceBytes(11, 21, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldStateCode.
	 * @return the value of oldStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldStateCode
     */
    public String getOldStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(21, 24)).trim();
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
        replaceBytes(21, 24, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldStatutoryCompanyCode.
	 * @return the value of oldStatutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldStatutoryCompanyCode
     */
    public String getOldStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(24, 27)).trim();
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
        replaceBytes(24, 27, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldAppointmentType.
	 * @return the value of oldAppointmentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAppointmentType
     */
    public String getOldAppointmentType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(27, 28)).trim();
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
        replaceBytes(27, 28, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of oldAloaCode.
	 * @return the value of oldAloaCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAloaCode
     */
    public String getOldAloaCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(28, 31)).trim();
    }
    	
    /**
     * Set the value of oldAloaCode.
	 * @param value the new value of oldAloaCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAloaCode
     */
    public void setOldAloaCode(String value)
        throws CopyObjectException
    {
        validateString("oldAloaCode", 3, value);
        replaceBytes(28, 31, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldAloaTerminationDate.
	 * @return the value of oldAloaTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAloaTerminationDate
     */
    public Date getOldAloaTerminationDate()
    {
        return getDate(31, 39);
    }
    	
    /**
     * Set the value of oldAloaTerminationDate.
	 * @param value the new value of oldAloaTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAloaTerminationDate
     */
    public void setOldAloaTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("oldAloaTerminationDate", 31, 39, value);
    }
    
    /**
     * Get the value of mstrCompanyCode.
	 * @return the value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrCompanyCode
     */
    public String getMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(39, 42)).trim();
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
        replaceBytes(39, 42, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of mstrAgentId.
	 * @return the value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(42, 52)).trim();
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
        replaceBytes(42, 52, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(52, 55)).trim();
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
        replaceBytes(52, 55, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of statutoryCompanyCode.
	 * @return the value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatutoryCompanyCode
     */
    public String getStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(55, 58)).trim();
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
        replaceBytes(55, 58, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of appointmentType.
	 * @return the value of appointmentType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAppointmentType
     */
    public String getAppointmentType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(58, 59)).trim();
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
        replaceBytes(58, 59, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of aloaCode.
	 * @return the value of aloaCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAloaCode
     */
    public String getAloaCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(59, 62)).trim();
    }
    	
    /**
     * Set the value of aloaCode.
	 * @param value the new value of aloaCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAloaCode
     */
    public void setAloaCode(String value)
        throws CopyObjectException
    {
        validateString("aloaCode", 3, value);
        replaceBytes(59, 62, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of aloaTerminationDate.
	 * @return the value of aloaTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAloaTerminationDate
     */
    public Date getAloaTerminationDate()
    {
        return getDate(62, 70);
    }
    	
    /**
     * Set the value of aloaTerminationDate.
	 * @param value the new value of aloaTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAloaTerminationDate
     */
    public void setAloaTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("aloaTerminationDate", 62, 70, value);
    }
    
    /**
     * Get the value of aloaEffectiveDate.
	 * @return the value of aloaEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAloaEffectiveDate
     */
    public Date getAloaEffectiveDate()
    {
        return getDate(70, 78);
    }
    	
    /**
     * Set the value of aloaEffectiveDate.
	 * @param value the new value of aloaEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAloaEffectiveDate
     */
    public void setAloaEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("aloaEffectiveDate", 70, 78, value);
    }
    
    /**
     * Get the value of aloaApptStatus.
	 * @return the value of aloaApptStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAloaApptStatus
     */
    public String getAloaApptStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(78, 79)).trim();
    }
    	
    /**
     * Set the value of aloaApptStatus.
	 * @param value the new value of aloaApptStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAloaApptStatus
     */
    public void setAloaApptStatus(String value)
        throws CopyObjectException
    {
        validateString("aloaApptStatus", 1, value);
        replaceBytes(78, 79, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of aloaTerminationReason.
	 * @return the value of aloaTerminationReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAloaTerminationReason
     */
    public String getAloaTerminationReason()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(79, 81)).trim();
    }
    	
    /**
     * Set the value of aloaTerminationReason.
	 * @param value the new value of aloaTerminationReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAloaTerminationReason
     */
    public void setAloaTerminationReason(String value)
        throws CopyObjectException
    {
        validateString("aloaTerminationReason", 2, value);
        replaceBytes(79, 81, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(81, 89)).trim();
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
        replaceBytes(81, 89, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(89, 97);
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
        setDate("lastChangeDate", 89, 97, value);
    }
    
    /**
     * Get the value of userArea.
	 * @return the value of userArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea
     */
    public String getUserArea()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(97, 157)).trim();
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
        replaceBytes(97, 157, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(157, 183)).trim();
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
        replaceBytes(157, 183, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of loaRenewalDt.
	 * @return the value of loaRenewalDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLoaRenewalDt
     */
    public Date getLoaRenewalDt()
    {
        Date date = null;
        String date10 = convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(183, 193));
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
     * Set the value of loaRenewalDt.
	 * @param value the new value of loaRenewalDt.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLoaRenewalDt
     */
    public void setLoaRenewalDt(Date value)
        throws CopyObjectException
    {
        String date10String = "0001/01/01";
        if (value != null) {
            validateDate("loaRenewalDt", 10, value);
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
        replaceBytes(183, 193, convertToHost(Converter.ALPHANUM, 10, 0, date10String));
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
		validateField("aloaCode", getAloaCode(), e);
		validateField("aloaApptStatus", getAloaApptStatus(), e);
		validateField("aloaTerminationReason", getAloaTerminationReason(), e);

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
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "OldMstrCompanyCode", detailList);
        addDetail(prefix, "OldMstrAgentId", detailList);
        addDetail(prefix, "OldStateCode", detailList);
        addDetail(prefix, "OldStatutoryCompanyCode", detailList);
        addDetail(prefix, "OldAppointmentType", detailList);
        addDetail(prefix, "OldAloaCode", detailList);
        addDetail(prefix, "OldAloaTerminationDate", detailList);
        addDetail(prefix, "MstrCompanyCode", detailList);
        addDetail(prefix, "MstrAgentId", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "StatutoryCompanyCode", detailList);
        addDetail(prefix, "AppointmentType", detailList);
        addDetail(prefix, "AloaCode", detailList);
        addDetail(prefix, "AloaTerminationDate", detailList);
        addDetail(prefix, "AloaEffectiveDate", detailList);
        addDetail(prefix, "AloaApptStatus", detailList);
        addDetail(prefix, "AloaTerminationReason", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "UserArea", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "LoaRenewalDt", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("RecordType", getRecordType());
        builder.append("OldMstrCompanyCode", getOldMstrCompanyCode());
        builder.append("OldMstrAgentId", getOldMstrAgentId());
        builder.append("OldStateCode", getOldStateCode());
        builder.append("OldStatutoryCompanyCode", getOldStatutoryCompanyCode());
        builder.append("OldAppointmentType", getOldAppointmentType());
        builder.append("OldAloaCode", getOldAloaCode());
        builder.append("OldAloaTerminationDate", getOldAloaTerminationDate());
        builder.append("MstrCompanyCode", getMstrCompanyCode());
        builder.append("MstrAgentId", getMstrAgentId());
        builder.append("StateCode", getStateCode());
        builder.append("StatutoryCompanyCode", getStatutoryCompanyCode());
        builder.append("AppointmentType", getAppointmentType());
        builder.append("AloaCode", getAloaCode());
        builder.append("AloaTerminationDate", getAloaTerminationDate());
        builder.append("AloaEffectiveDate", getAloaEffectiveDate());
        builder.append("AloaApptStatus", getAloaApptStatus());
        builder.append("AloaTerminationReason", getAloaTerminationReason());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("UserArea", getUserArea());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("LoaRenewalDt", getLoaRenewalDt());
        return builder.toString();
	}
}
