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

import com.csc.fsg.life.pplus.producer.bo.PayFrequenciesMpayfreqInqReturnRec;
import com.csc.fsg.life.pplus.producer.bo.PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea;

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
 *  Copy Object class that represents copybook CXGDOPFI.
 */
public class PayFrequenciesMpayfreqInqReturnRecCopyObject
    extends CopyObject 
    implements PayFrequenciesMpayfreqInqReturnRec 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea occurs. */
    private List<PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea> payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea;

    /**
	 * Default PayFrequenciesMpayfreqInqReturnRecCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PayFrequenciesMpayfreqInqReturnRecCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[932];
        try {
            setCompanyCode("");
            setFrequencyCode("");
            setFrequencyCategory("");
            setFrequencyValue("");
            setFrequencyDayRange(new Long(0));
            setCalendarElectedDates(null);
            setNextPayDate(null);
            setUseCounter(new Long(0));
            setThisMakes50Bytes("");
            setTimeStamp("");
            payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea = new FixedSizeArrayList<PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea>(104);
            PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject payFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject = new PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject();
            for (int i=0; i<104; i++) {
                int start = 76 + (i * 8);
                int end = start + 8;
                replaceBytes(start, end, payFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject.toBytes());
            }
            replaceBytes(908, 932, convertToHost(Converter.ALPHANUM, 24, 0, ""));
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
            setFrequencyCode(getDefaultString("frequencyCode", PayFrequenciesMpayfreqInqReturnRec.class));
            setFrequencyValue(getDefaultString("frequencyValue", PayFrequenciesMpayfreqInqReturnRec.class));
            //bypass occurs group payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PayFrequenciesMpayfreqInqReturnRecCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PayFrequenciesMpayfreqInqReturnRecCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 932)
            throw new CopyObjectException("Invalid length for PayFrequenciesMpayfreqInqReturnRec copybook, length must be less than 932 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea = new FixedSizeArrayList<PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea>(104);
        for (int i=0; i<104; i++) {
            int start = 76 + (i * 8);
            int end = start + 8;
            PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject payFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject = new PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject(userContext, getBytes(start, end));
            if (payFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject.isPayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaPopulated())
                payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea.add(payFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject);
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
		return "CXGDOPFI";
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
        for (int i=0; i<payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea.size(); i++) {
            int start = 76 + (i * 8);
            int end = start + 8;
            replaceBytes(start, end, ((PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject)payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea.get(i)).toBytes());
        }
        
        PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject payFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject = new PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject();
        for (int i=payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea.size(); i<104; i++) {
            int start = 76 + (i * 8);
            int end = start + 8;
            replaceBytes(start, end, payFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject.toBytes());
        }
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isPayFrequenciesMpayfreqInqReturnRecPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getFrequencyCode().trim().length() != 0)
            return true;
        if (getFrequencyCategory().trim().length() != 0)
            return true;
        if (getFrequencyValue().trim().length() != 0)
            return true;
        if (getFrequencyDayRange().longValue() != 0)
            return true;
        if (getCalendarElectedDates() != null)
            return true;
        if (getNextPayDate() != null)
            return true;
        if (getUseCounter().longValue() != 0)
            return true;
        if (getThisMakes50Bytes().trim().length() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        for (int i=0; i<payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea.size(); i++) {
            PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject payFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject = (PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject)payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea.get(i); 
            if (payFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject.isPayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaPopulated())
                return true;
        }
        return false;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of frequencyCode.
	 * @return the value of frequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCode
     */
    public String getFrequencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(3, 5)).trim();
    }
    	
    /**
     * Set the value of frequencyCode.
	 * @param value the new value of frequencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyCode
     */
    public void setFrequencyCode(String value)
        throws CopyObjectException
    {
        validateString("frequencyCode", 2, value);
        replaceBytes(3, 5, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of frequencyCategory.
	 * @return the value of frequencyCategory.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyCategory
     */
    public String getFrequencyCategory()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(5, 6)).trim();
    }
    	
    /**
     * Set the value of frequencyCategory.
	 * @param value the new value of frequencyCategory.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyCategory
     */
    public void setFrequencyCategory(String value)
        throws CopyObjectException
    {
        validateString("frequencyCategory", 1, value);
        replaceBytes(5, 6, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of frequencyValue.
	 * @return the value of frequencyValue.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyValue
     */
    public String getFrequencyValue()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(6, 8)).trim();
    }
    	
    /**
     * Set the value of frequencyValue.
	 * @param value the new value of frequencyValue.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyValue
     */
    public void setFrequencyValue(String value)
        throws CopyObjectException
    {
        validateString("frequencyValue", 2, value);
        replaceBytes(6, 8, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of frequencyDayRange.
	 * @return the value of frequencyDayRange.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFrequencyDayRange
     */
    public Long getFrequencyDayRange()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(8, 10)));
    }
    	
    /**
     * Set the value of frequencyDayRange.
	 * @param value the new value of frequencyDayRange.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFrequencyDayRange
     */
    public void setFrequencyDayRange(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("frequencyDayRange", 2, 0, value);
        replaceBytes(8, 10, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of calendarElectedDates.
	 * @return the value of calendarElectedDates.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCalendarElectedDates
     */
    public Date getCalendarElectedDates()
    {
        Date date = null;
        String date10 = convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(10, 20));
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
     * Set the value of calendarElectedDates.
	 * @param value the new value of calendarElectedDates.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCalendarElectedDates
     */
    public void setCalendarElectedDates(Date value)
        throws CopyObjectException
    {
        String date10String = "0001/01/01";
        if (value != null) {
            validateDate("calendarElectedDates", 10, value);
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
        replaceBytes(10, 20, convertToHost(Converter.ALPHANUM, 10, 0, date10String));
    }
    
    /**
     * Get the value of nextPayDate.
	 * @return the value of nextPayDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextPayDate
     */
    public Date getNextPayDate()
    {
        return getDate(20, 28);
    }
    	
    /**
     * Set the value of nextPayDate.
	 * @param value the new value of nextPayDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextPayDate
     */
    public void setNextPayDate(Date value)
        throws CopyObjectException
    {
        setDate("nextPayDate", 20, 28, value);
    }
    
    /**
     * Get the value of useCounter.
	 * @return the value of useCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUseCounter
     */
    public Long getUseCounter()
    {
        return new Long(convertFromHost(Converter.SBINARY, 2, 0, getBytes(28, 30)));
    }
    	
    /**
     * Set the value of useCounter.
	 * @param value the new value of useCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUseCounter
     */
    public void setUseCounter(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("useCounter", 2, 0, value);
        replaceBytes(28, 30, convertToHost(Converter.SBINARY, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of thisMakes50Bytes.
	 * @return the value of thisMakes50Bytes.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setThisMakes50Bytes
     */
    public String getThisMakes50Bytes()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(30, 50)).trim();
    }
    	
    /**
     * Set the value of thisMakes50Bytes.
	 * @param value the new value of thisMakes50Bytes.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getThisMakes50Bytes
     */
    public void setThisMakes50Bytes(String value)
        throws CopyObjectException
    {
        validateString("thisMakes50Bytes", 20, value);
        replaceBytes(30, 50, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(50, 76)).trim();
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
        replaceBytes(50, 76, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get List supporting payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea occurs.
	 * @return the list supporting payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea occurs.
	 */
    public List<PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea> getPayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea() {
        return payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea;
    }
    
    /**
     * Create an new instance of PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea createPayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea() 
        throws CopyObjectException
    {
        PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject obj = new PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PayFrequenciesMpayfreqInqReturnRecCalendarAppointedAreaCopyObject from List supporting payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea(PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea value) {
        return payFrequenciesMpayfreqInqReturnRecCalendarAppointedArea.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("frequencyCode", getFrequencyCode(), e);
		validateField("frequencyValue", getFrequencyValue(), e);
        validate(getPayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea(), e);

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
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "FrequencyCode", detailList);
        addDetail(prefix, "FrequencyCategory", detailList);
        addDetail(prefix, "FrequencyValue", detailList);
        addDetail(prefix, "FrequencyDayRange", detailList);
        addDetail(prefix, "CalendarElectedDates", detailList);
        addDetail(prefix, "NextPayDate", detailList);
        addDetail(prefix, "UseCounter", detailList);
        addDetail(prefix, "ThisMakes50Bytes", detailList);
        addDetail(prefix, "TimeStamp", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea", getPayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("FrequencyCode", getFrequencyCode());
        builder.append("FrequencyCategory", getFrequencyCategory());
        builder.append("FrequencyValue", getFrequencyValue());
        builder.append("FrequencyDayRange", getFrequencyDayRange());
        builder.append("CalendarElectedDates", getCalendarElectedDates());
        builder.append("NextPayDate", getNextPayDate());
        builder.append("UseCounter", getUseCounter());
        builder.append("ThisMakes50Bytes", getThisMakes50Bytes());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("PayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea", getPayFrequenciesMpayfreqInqReturnRecCalendarAppointedArea());
        return builder.toString();
	}
}
