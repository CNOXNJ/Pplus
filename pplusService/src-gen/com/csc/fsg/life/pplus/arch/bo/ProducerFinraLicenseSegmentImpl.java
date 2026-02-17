package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;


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
public class ProducerFinraLicenseSegmentImpl extends BaseBusinessObject implements ProducerFinraLicenseSegment {

	protected String stateCode;
	protected String finraSeriesCode;
	protected Date finraEffDate;
	protected String licenseNumber;
	protected Date finraTermDate;
	protected String finraTermReasonCode;
	protected String lastChangeOperator;
	protected String lastChangeDate;

    /**
     *  Set the value of stateCode
     */
	public void setStateCode(String value)
	{
		stateCode = value;
	}
	
	/**
	 *  Get the value of stateCode
 	 */
	public String getStateCode()
	{
		return stateCode;
	}
    /**
     *  Set the value of finraSeriesCode
     */
	public void setFinraSeriesCode(String value)
	{
		finraSeriesCode = value;
	}
	
	/**
	 *  Get the value of finraSeriesCode
 	 */
	public String getFinraSeriesCode()
	{
		return finraSeriesCode;
	}
    /**
     *  Set the value of finraEffDate
     */
	public void setFinraEffDate(Date value)
	{
		finraEffDate = value;
	}
	
	/**
	 *  Get the value of finraEffDate
 	 */
	public Date getFinraEffDate()
	{
		return finraEffDate;
	}
    /**
     *  Set the value of licenseNumber
     */
	public void setLicenseNumber(String value)
	{
		licenseNumber = value;
	}
	
	/**
	 *  Get the value of licenseNumber
 	 */
	public String getLicenseNumber()
	{
		return licenseNumber;
	}
    /**
     *  Set the value of finraTermDate
     */
	public void setFinraTermDate(Date value)
	{
		finraTermDate = value;
	}
	
	/**
	 *  Get the value of finraTermDate
 	 */
	public Date getFinraTermDate()
	{
		return finraTermDate;
	}
    /**
     *  Set the value of finraTermReasonCode
     */
	public void setFinraTermReasonCode(String value)
	{
		finraTermReasonCode = value;
	}
	
	/**
	 *  Get the value of finraTermReasonCode
 	 */
	public String getFinraTermReasonCode()
	{
		return finraTermReasonCode;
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
    /**
     *  Set the value of lastChangeDate
     */
	public void setLastChangeDate(String value)
	{
		lastChangeDate = value;
	}
	
	/**
	 *  Get the value of lastChangeDate
 	 */
	public String getLastChangeDate()
	{
		return lastChangeDate;
	}

}