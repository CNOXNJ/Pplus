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
public interface ProducerEducation extends UserContextAware {
	
	/**
	 *  Set the value of producerEducation
	 */
	public void setProducerEducation(List<ProducerEducation> value);
	
	/**
	 *  Get the value of producerEducation
	 */
	public List<ProducerEducation> getProducerEducation();
	/**
	 *  Set the value of state
	 */
	public void setState(String value);
	
	/**
	 *  Get the value of state
	 */
    @MetaData (size=3, required=false, avref="StateCode")
	public String getState();
	/**
	 *  Set the value of productTraining
	 */
	public void setProductTraining(String value);
	
	/**
	 *  Get the value of productTraining
	 */
    @MetaData (size=6, required=false, avref="ProductTraining")
	public String getProductTraining();
	/**
	 *  Set the value of hours
	 */
	public void setHours(String value);
	
	/**
	 *  Get the value of hours
	 */
    @MetaData (size=3, required=false, avref="FINRASeriesCode")
	public String getHours();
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
// SHK
    @MetaData (size=20, required=false)
    public String getCourseNumber();
    public void setCourseNumber(String value);
// SHK
}