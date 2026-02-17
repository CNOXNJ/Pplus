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
 * Interface for ProducerCountyAppointmentSegment object.
 */
public interface ProducerCountyAppointmentSegment
	extends UserContextAware
{
    
    /**
     * Get the value of oldMstrCompanyCode.
     * @return the value of oldMstrCompanyCode.
	 * @see #setOldMstrCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getOldMstrCompanyCode();
    	
    /**
     * Set the value of oldMstrCompanyCode.
	 * @param value the new value of oldMstrCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldMstrCompanyCode
     */
    public void setOldMstrCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldMstrAgentId.
     * @return the value of oldMstrAgentId.
	 * @see #setOldMstrAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getOldMstrAgentId();
    	
    /**
     * Set the value of oldMstrAgentId.
	 * @param value the new value of oldMstrAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldMstrAgentId
     */
    public void setOldMstrAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldStateCode.
     * @return the value of oldStateCode.
	 * @see #setOldStateCode
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getOldStateCode();
    	
    /**
     * Set the value of oldStateCode.
	 * @param value the new value of oldStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldStateCode
     */
    public void setOldStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldStatutoryCompanyCode.
     * @return the value of oldStatutoryCompanyCode.
	 * @see #setOldStatutoryCompanyCode
     */
    @MetaData (size=3, scale=0, offset=16, required=false)
    public String getOldStatutoryCompanyCode();
    	
    /**
     * Set the value of oldStatutoryCompanyCode.
	 * @param value the new value of oldStatutoryCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldStatutoryCompanyCode
     */
    public void setOldStatutoryCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldAppointmentType.
     * @return the value of oldAppointmentType.
	 * @see #setOldAppointmentType
     */
    @MetaData (size=1, scale=0, offset=19, required=false)
    public String getOldAppointmentType();
    	
    /**
     * Set the value of oldAppointmentType.
	 * @param value the new value of oldAppointmentType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldAppointmentType
     */
    public void setOldAppointmentType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCountyCode.
     * @return the value of oldCountyCode.
	 * @see #setOldCountyCode
     */
    @MetaData (size=6, scale=0, offset=20, required=false)
    public String getOldCountyCode();
    	
    /**
     * Set the value of oldCountyCode.
	 * @param value the new value of oldCountyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCountyCode
     */
    public void setOldCountyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCountyTermDate.
     * @return the value of oldCountyTermDate.
	 * @see #setOldCountyTermDate
     */
    @MetaData (size=8, scale=0, offset=26, required=false)
    public Date getOldCountyTermDate();
    	
    /**
     * Set the value of oldCountyTermDate.
	 * @param value the new value of oldCountyTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCountyTermDate
     */
    public void setOldCountyTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of mstrCompanyCode.
     * @return the value of mstrCompanyCode.
	 * @see #setMstrCompanyCode
     */
    @MetaData (size=3, scale=0, offset=34, required=false)
    public String getMstrCompanyCode();
    	
    /**
     * Set the value of mstrCompanyCode.
	 * @param value the new value of mstrCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMstrCompanyCode
     */
    public void setMstrCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mstrAgentId.
     * @return the value of mstrAgentId.
	 * @see #setMstrAgentId
     */
    @MetaData (size=10, scale=0, offset=37, required=false)
    public String getMstrAgentId();
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=47, required=true, avref="StateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statutoryCompanyCode.
     * @return the value of statutoryCompanyCode.
	 * @see #setStatutoryCompanyCode
     */
    @MetaData (size=3, scale=0, offset=50, required=false, avref="StatCompanyCode")
    public String getStatutoryCompanyCode();
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of appointmentType.
     * @return the value of appointmentType.
	 * @see #setAppointmentType
     */
    @MetaData (size=1, scale=0, offset=53, required=true, avref="LicenseType")
    public String getAppointmentType();
    	
    /**
     * Set the value of appointmentType.
	 * @param value the new value of appointmentType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAppointmentType
     */
    public void setAppointmentType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countyCode.
     * @return the value of countyCode.
	 * @see #setCountyCode
     */
    @MetaData (size=6, scale=0, offset=54, required=true, avref="IssueCounty")
    public String getCountyCode();
    	
    /**
     * Set the value of countyCode.
	 * @param value the new value of countyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyCode
     */
    public void setCountyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countyTermDate.
     * @return the value of countyTermDate.
	 * @see #setCountyTermDate
     */
    @MetaData (size=8, scale=0, offset=60, required=false)
    public Date getCountyTermDate();
    	
    /**
     * Set the value of countyTermDate.
	 * @param value the new value of countyTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyTermDate
     */
    public void setCountyTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of countyStatus.
     * @return the value of countyStatus.
	 * @see #setCountyStatus
     */
    @MetaData (size=1, scale=0, offset=68, required=true, avref="LicenseStatus")
    public String getCountyStatus();
    	
    /**
     * Set the value of countyStatus.
	 * @param value the new value of countyStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyStatus
     */
    public void setCountyStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countyEffDate.
     * @return the value of countyEffDate.
	 * @see #setCountyEffDate
     */
    @MetaData (size=8, scale=0, offset=69, required=false)
    public Date getCountyEffDate();
    	
    /**
     * Set the value of countyEffDate.
	 * @param value the new value of countyEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyEffDate
     */
    public void setCountyEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of countyTermReasonCode.
     * @return the value of countyTermReasonCode.
	 * @see #setCountyTermReasonCode
     */
    @MetaData (size=2, scale=0, offset=77, required=false, avref="TerminationReason")
    public String getCountyTermReasonCode();
    	
    /**
     * Set the value of countyTermReasonCode.
	 * @param value the new value of countyTermReasonCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyTermReasonCode
     */
    public void setCountyTermReasonCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=79, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=87, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea.
     * @return the value of userArea.
	 * @see #setUserArea
     */
    @MetaData (size=60, scale=0, offset=95, required=false)
    public String getUserArea();
    	
    /**
     * Set the value of userArea.
	 * @param value the new value of userArea.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea
     */
    public void setUserArea(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=155, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
}
