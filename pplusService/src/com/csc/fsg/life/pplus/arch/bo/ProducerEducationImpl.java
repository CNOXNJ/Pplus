package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;


import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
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
public class ProducerEducationImpl extends BaseBusinessObject implements ProducerEducation {

	protected List<ProducerEducation> producerEducation = new ArrayList<ProducerEducation>();
	protected String state;
	protected String productTraining;
	protected String hours;
	protected Date effDate;
	protected Date termDate;
// SHK
	protected String courseNumber;
// SHK
	
    /**
     *  Set the value of producerEducation
     */
	public void setProducerEducation(List<ProducerEducation> value)
	{
		producerEducation = value;
	}
	
	/**
     *  Get the value of producerEducation
     */
	public List<ProducerEducation> getProducerEducation()
	{
		return producerEducation;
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
     *  Set the value of productTraining
     */
	public void setProductTraining(String value)
	{
		productTraining = value;
	}
	
	/**
	 *  Get the value of productTraining
 	 */
	public String getProductTraining()
	{
		return productTraining;
	}
    /**
     *  Set the value of hours
     */
	public void setHours(String value)
	{
		hours = value;
	}
	
	/**
	 *  Get the value of hours
 	 */
	public String getHours()
	{
		return hours;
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
// SHK
    public String getCourseNumber() {
    	return this.courseNumber;
    }
    public void setCourseNumber(String value) {
    	this.courseNumber = value;
    }
// SHK
}