package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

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
 * Interface for PayFrequencyTrx object.
 */
public interface PayFrequencyTrx
	extends UserContextAware
{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyCode.
     * @return the value of frequencyCode.
	 * @see #setFrequencyCode
     */
    @MetaData (size=2, scale=0, offset=3, required=false, avref="FrequencyCode")
    public String getFrequencyCode();
    	
    /**
     * Set the value of frequencyCode.
	 * @param value the new value of frequencyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCode
     */
    public void setFrequencyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyCategory.
     * @return the value of frequencyCategory.
	 * @see #setFrequencyCategory
     */
    @MetaData (size=1, scale=0, offset=5, required=false)
    public String getFrequencyCategory();
    	
    /**
     * Set the value of frequencyCategory.
	 * @param value the new value of frequencyCategory.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCategory
     */
    public void setFrequencyCategory(String value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyValue.
     * @return the value of frequencyValue.
	 * @see #setFrequencyValue
     */
    @MetaData (size=2, scale=0, offset=6, required=false, avref="FrequencyValue")
    public String getFrequencyValue();
    	
    /**
     * Set the value of frequencyValue.
	 * @param value the new value of frequencyValue.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyValue
     */
    public void setFrequencyValue(String value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyDayRange.
     * @return the value of frequencyDayRange.
	 * @see #setFrequencyDayRange
     */
    @MetaData (size=2, scale=0, offset=8, required=false)
    public Long getFrequencyDayRange();
    	
    /**
     * Set the value of frequencyDayRange.
	 * @param value the new value of frequencyDayRange.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyDayRange
     */
    public void setFrequencyDayRange(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of calendarElectedDates.
     * @return the value of calendarElectedDates.
	 * @see #setCalendarElectedDates
     */
    @MetaData (size=10, scale=0, offset=10, required=false)
    public Date getCalendarElectedDates();
    	
    /**
     * Set the value of calendarElectedDates.
	 * @param value the new value of calendarElectedDates.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCalendarElectedDates
     */
    public void setCalendarElectedDates(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of nextPayDate.
     * @return the value of nextPayDate.
	 * @see #setNextPayDate
     */
    @MetaData (size=8, scale=0, offset=20, required=false)
    public Date getNextPayDate();
    	
    /**
     * Set the value of nextPayDate.
	 * @param value the new value of nextPayDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextPayDate
     */
    public void setNextPayDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of useCounter.
     * @return the value of useCounter.
	 * @see #setUseCounter
     */
    @MetaData (size=4, scale=0, offset=28, required=false)
    public Long getUseCounter();
    	
    /**
     * Set the value of useCounter.
	 * @param value the new value of useCounter.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUseCounter
     */
    public void setUseCounter(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of thisMakes50Bytes.
     * @return the value of thisMakes50Bytes.
	 * @see #setThisMakes50Bytes
     */
    @MetaData (size=20, scale=0, offset=30, required=false)
    public String getThisMakes50Bytes();
    	
    /**
     * Set the value of thisMakes50Bytes.
	 * @param value the new value of thisMakes50Bytes.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getThisMakes50Bytes
     */
    public void setThisMakes50Bytes(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=50, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of PayFrequencyTrxCalendarAppointedArea.
	 * @return the value of PayFrequencyTrxCalendarAppointedArea
     */
    @MetaData (size=8, occurrenceCount=104, offset=76)
    public List<PayFrequencyTrxCalendarAppointedArea> getPayFrequencyTrxCalendarAppointedArea();
    
    /**
     * Create an new instance of PayFrequencyTrxCalendarAppointedAreaCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PayFrequencyTrxCalendarAppointedArea createPayFrequencyTrxCalendarAppointedArea() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PayFrequencyTrxCalendarAppointedArea list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePayFrequencyTrxCalendarAppointedArea(PayFrequencyTrxCalendarAppointedArea value) throws BusinessObjectException;
    
    
    /**
     * Get the value of dateCtr.
     * @return the value of dateCtr.
	 * @see #setDateCtr
     */
    @MetaData (size=3, scale=0, offset=932, required=false)
    public Long getDateCtr();
    	
    /**
     * Set the value of dateCtr.
	 * @param value the new value of dateCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDateCtr
     */
    public void setDateCtr(Long value) throws BusinessObjectException;
}
