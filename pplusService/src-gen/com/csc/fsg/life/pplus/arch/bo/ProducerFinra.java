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
public interface ProducerFinra extends UserContextAware {
	
	/**
	 *  Set the value of producerFinra
	 */
	public void setProducerFinra(List<ProducerFinra> value);
	
	/**
	 *  Get the value of producerFinra
	 */
	public List<ProducerFinra> getProducerFinra();
	/**
	 *  Set the value of state
	 */
	public void setState(String value);
	
	/**
	 *  Get the value of state
	 */
    @MetaData (size=3, required=false, avref="FINRAStateCode")
	public String getState();
	/**
	 *  Set the value of series
	 */
	public void setSeries(String value);
	
	/**
	 *  Get the value of series
	 */
    @MetaData (size=2, required=false)
	public String getSeries();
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
}