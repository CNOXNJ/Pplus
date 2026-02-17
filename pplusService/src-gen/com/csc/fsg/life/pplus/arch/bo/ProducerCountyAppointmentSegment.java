package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.MetaData;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.producer.bo.*;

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
public interface ProducerCountyAppointmentSegment extends UserContextAware {
	
	/**
	 *  Set the value of stateCode
	 */
	public void setStateCode(String value);
	
	/**
	 *  Get the value of stateCode
	 */
    @MetaData (size=3, required=true, avref="StateCode")
	public String getStateCode();
	/**
	 *  Set the value of statutoryCompanyCode
	 */
	public void setStatutoryCompanyCode(String value);
	
	/**
	 *  Get the value of statutoryCompanyCode
	 */
    @MetaData (size=2, required=false, avref="StatCompanyCode")
	public String getStatutoryCompanyCode();
	/**
	 *  Set the value of appointmentType
	 */
	public void setAppointmentType(String value);
	
	/**
	 *  Get the value of appointmentType
	 */
    @MetaData (size=3, required=true, avref="LicenseType")
	public String getAppointmentType();
	/**
	 *  Set the value of countyStatus
	 */
	public void setCountyStatus(String value);
	
	/**
	 *  Get the value of countyStatus
	 */
    @MetaData (size=2, required=true, avref="LicenseStatus")
	public String getCountyStatus();
	/**
	 *  Set the value of countyEffDate
	 */
	public void setCountyEffDate(Date value);
	
	/**
	 *  Get the value of countyEffDate
	 */
    @MetaData (size=8, required=false)
	public Date getCountyEffDate();
	/**
	 *  Set the value of countyCode
	 */
	public void setCountyCode(Date value);
	
	/**
	 *  Get the value of countyCode
	 */
    @MetaData (size=8, required=true, avref="IssueCounty")
	public Date getCountyCode();
	/**
	 *  Set the value of countyTermDate
	 */
	public void setCountyTermDate(Date value);
	
	/**
	 *  Get the value of countyTermDate
	 */
    @MetaData (size=8, required=false)
	public Date getCountyTermDate();
	/**
	 *  Set the value of countyTermReasonCode
	 */
	public void setCountyTermReasonCode(String value);
	
	/**
	 *  Get the value of countyTermReasonCode
	 */
    @MetaData (size=2, required=false, avref="TerminationReason")
	public String getCountyTermReasonCode();
	/**
	 *  Set the value of userArea
	 */
	public void setUserArea(String value);
	
	/**
	 *  Get the value of userArea
	 */
    @MetaData (size=60, required=false)
	public String getUserArea();
	/**
	 *  Set the value of lastChangeOperator
	 */
	public void setLastChangeOperator(String value);
	
	/**
	 *  Get the value of lastChangeOperator
	 */
    @MetaData (size=8, required=false)
	public String getLastChangeOperator();
	/**
	 *  Set the value of lastChangeDate
	 */
	public void setLastChangeDate(String value);
	
	/**
	 *  Get the value of lastChangeDate
	 */
    @MetaData (size=8, required=false)
	public String getLastChangeDate();
}