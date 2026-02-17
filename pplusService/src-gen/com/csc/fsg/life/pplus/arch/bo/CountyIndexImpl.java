package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;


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
public class CountyIndexImpl extends BaseBusinessObject implements CountyIndex {

	protected List<CountyIndex> countyIndex = new ArrayList<CountyIndex>();
	protected String state;
	protected String statCompany;
	protected String appointmentType;
	protected String status;
	protected String county;
	protected Date effDate;
	protected Date termDate;
	protected String termReason;
	protected Date lastChangeDate;
	protected String lastChangeOperator;

    /**
     *  Set the value of countyIndex
     */
	public void setCountyIndex(List<CountyIndex> value)
	{
		countyIndex = value;
	}
	
	/**
     *  Get the value of countyIndex
     */
	public List<CountyIndex> getCountyIndex()
	{
		return countyIndex;
	}
    /**
     *  Set the value of state
     */
	public void setState(String value)
	{
		state = value;
	}
	
	/**
	 *  Get the value of state
 	 */
	public String getState()
	{
		return state;
	}
    /**
     *  Set the value of statCompany
     */
	public void setStatCompany(String value)
	{
		statCompany = value;
	}
	
	/**
	 *  Get the value of statCompany
 	 */
	public String getStatCompany()
	{
		return statCompany;
	}
    /**
     *  Set the value of appointmentType
     */
	public void setAppointmentType(String value)
	{
		appointmentType = value;
	}
	
	/**
	 *  Get the value of appointmentType
 	 */
	public String getAppointmentType()
	{
		return appointmentType;
	}
    /**
     *  Set the value of status
     */
	public void setStatus(String value)
	{
		status = value;
	}
	
	/**
	 *  Get the value of status
 	 */
	public String getStatus()
	{
		return status;
	}
    /**
     *  Set the value of county
     */
	public void setCounty(String value)
	{
		county = value;
	}
	
	/**
	 *  Get the value of county
 	 */
	public String getCounty()
	{
		return county;
	}
    /**
     *  Set the value of effDate
     */
	public void setEffDate(Date value)
	{
		effDate = value;
	}
	
	/**
	 *  Get the value of effDate
 	 */
	public Date getEffDate()
	{
		return effDate;
	}
    /**
     *  Set the value of termDate
     */
	public void setTermDate(Date value)
	{
		termDate = value;
	}
	
	/**
	 *  Get the value of termDate
 	 */
	public Date getTermDate()
	{
		return termDate;
	}
    /**
     *  Set the value of termReason
     */
	public void setTermReason(String value)
	{
		termReason = value;
	}
	
	/**
	 *  Get the value of termReason
 	 */
	public String getTermReason()
	{
		return termReason;
	}
    /**
     *  Set the value of lastChangeDate
     */
	public void setLastChangeDate(Date value)
	{
		lastChangeDate = value;
	}
	
	/**
	 *  Get the value of lastChangeDate
 	 */
	public Date getLastChangeDate()
	{
		return lastChangeDate;
	}
    /**
     *  Set the value of lastChangeOperator
     */
	public void setLastChangeOperator(String value)
	{
		lastChangeOperator = value;
	}
	
	/**
	 *  Get the value of lastChangeOperator
 	 */
	public String getLastChangeOperator()
	{
		return lastChangeOperator;
	}

}