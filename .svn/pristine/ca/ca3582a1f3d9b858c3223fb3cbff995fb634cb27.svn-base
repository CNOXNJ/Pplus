package com.csc.fsg.life.pplus.arch.bo;

import java.util.List;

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
public interface Earnings extends UserContextAware {
	
	/**
	 *  Set the value of earnings
	 */
	public void setEarnings(List<Earnings> value);
	
	/**
	 *  Get the value of earnings
	 */
	public List<Earnings> getEarnings();
	/**
	 *  Set the value of earningCat
	 */
	public void setEarningCat(String value);
	
	/**
	 *  Get the value of earningCat
	 */
    @MetaData (size=8, required=false)
	public String getEarningCat();
	/**
	 *  Set the value of writing
	 */
	public void setWriting(Double value);
	
	/**
	 *  Get the value of writing
	 */
    @MetaData (size=8, required=false)
	public Double getWriting();
	/**
	 *  Set the value of overWriting
	 */
	public void setOverWriting(Double value);
	
	/**
	 *  Get the value of overWriting
	 */
    @MetaData (size=8, required=false)
	public Double getOverWriting();
}