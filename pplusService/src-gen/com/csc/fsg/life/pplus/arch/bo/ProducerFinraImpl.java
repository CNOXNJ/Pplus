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
public class ProducerFinraImpl extends BaseBusinessObject implements ProducerFinra {

	protected List<ProducerFinra> producerFinra = new ArrayList<ProducerFinra>();
	protected String state;
	protected String series;
	protected Date effDate;
	protected Date termDate;

    /**
     *  Set the value of producerFinra
     */
	public void setProducerFinra(List<ProducerFinra> value)
	{
		producerFinra = value;
	}
	
	/**
     *  Get the value of producerFinra
     */
	public List<ProducerFinra> getProducerFinra()
	{
		return producerFinra;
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
     *  Set the value of series
     */
	public void setSeries(String value)
	{
		series = value;
	}
	
	/**
	 *  Get the value of series
 	 */
	public String getSeries()
	{
		return series;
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

}