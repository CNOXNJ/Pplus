package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.MetaData;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.arch.bo.*;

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
public interface CountyIndex extends UserContextAware {
	
	/**
	 *  Set the value of countyIndex
	 */
	public void setCountyIndex(List<CountyIndex> value);
	
	/**
	 *  Get the value of countyIndex
	 */
	public List<CountyIndex> getCountyIndex();
	/**
	 *  Set the value of state
	 */
	public void setState(String value);
	
	/**
	 *  Get the value of state
	 */
    @MetaData (size=3, required=false)
	public String getState();
	/**
	 *  Set the value of statCompany
	 */
	public void setStatCompany(String value);
	
	/**
	 *  Get the value of statCompany
	 */
    @MetaData (size=3, required=false)
	public String getStatCompany();
	/**
	 *  Set the value of appointmentType
	 */
	public void setAppointmentType(String value);
	
	/**
	 *  Get the value of appointmentType
	 */
    @MetaData (size=1, required=false, avref="LicenseType")
	public String getAppointmentType();
	/**
	 *  Set the value of status
	 */
	public void setStatus(String value);
	
	/**
	 *  Get the value of status
	 */
    @MetaData (size=1, required=false)
	public String getStatus();
	/**
	 *  Set the value of county
	 */
	public void setCounty(String value);
	
	/**
	 *  Get the value of county
	 */
    @MetaData (size=6, required=false, avref="IssueCounty")
	public String getCounty();
	/**
	 *  Set the value of effDate
	 */
	public void setEffDate(Date value);
	
	/**
	 *  Get the value of effDate
	 */
    @MetaData (size=8, required=false)
	public Date getEffDate();
	/**
	 *  Set the value of termDate
	 */
	public void setTermDate(Date value);
	
	/**
	 *  Get the value of termDate
	 */
    @MetaData (size=8, required=false)
	public Date getTermDate();
	/**
	 *  Set the value of termReason
	 */
	public void setTermReason(String value);
	
	/**
	 *  Get the value of termReason
	 */
    @MetaData (size=60, required=false, avref="TerminationReason")
	public String getTermReason();
	/**
	 *  Set the value of lastChangeDate
	 */
	public void setLastChangeDate(Date value);
	
	/**
	 *  Get the value of lastChangeDate
	 */
    @MetaData (size=8, required=false)
	public Date getLastChangeDate();
	/**
	 *  Set the value of lastChangeOperator
	 */
	public void setLastChangeOperator(String value);
	
	/**
	 *  Get the value of lastChangeOperator
	 */
    @MetaData (size=15, required=false)
	public String getLastChangeOperator();
}