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
public interface ProducerFinraLicenseSegment extends UserContextAware {
	
	/**
	 *  Set the value of stateCode
	 */
	public void setStateCode(String value);
	
	/**
	 *  Get the value of stateCode
	 */
    @MetaData (size=3, required=true, avref="FINRAStateCode")
	public String getStateCode();
	/**
	 *  Set the value of finraSeriesCode
	 */
	public void setFinraSeriesCode(String value);
	
	/**
	 *  Get the value of finraSeriesCode
	 */
    @MetaData (size=2, required=true, avref="FINRASeriesCode")
	public String getFinraSeriesCode();
	/**
	 *  Set the value of finraEffDate
	 */
	public void setFinraEffDate(Date value);
	
	/**
	 *  Get the value of finraEffDate
	 */
    @MetaData (size=8, required=true)
	public Date getFinraEffDate();
	/**
	 *  Set the value of licenseNumber
	 */
	public void setLicenseNumber(String value);
	
	/**
	 *  Get the value of licenseNumber
	 */
    @MetaData (size=20, required=true)
	public String getLicenseNumber();
	/**
	 *  Set the value of finraTermDate
	 */
	public void setFinraTermDate(Date value);
	
	/**
	 *  Get the value of finraTermDate
	 */
    @MetaData (size=8, required=false)
	public Date getFinraTermDate();
	/**
	 *  Set the value of finraTermReasonCode
	 */
	public void setFinraTermReasonCode(String value);
	
	/**
	 *  Get the value of finraTermReasonCode
	 */
    @MetaData (size=2, required=false, avref="TerminationReason")
	public String getFinraTermReasonCode();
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