package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.MetaData;

import com.csc.fsg.life.biz.bo.*;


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
public interface OfficeGoals extends UserContextAware {
	
	/**
	 *  Set the value of officeGoals
	 */
	public void setOfficeGoals(List<OfficeGoals> value);
	
	/**
	 *  Get the value of officeGoals
	 */
	public List<OfficeGoals> getOfficeGoals();
	/**
	 *  Set the value of goalType
	 */
	public void setGoalType(String value);
	
	/**
	 *  Get the value of goalType
	 */
    @MetaData (size=10, required=true, avref="GoalType")
	public String getGoalType();
	/**
	 *  Set the value of producerId
	 */
	public void setProducerId(String value);
	
	/**
	 *  Get the value of producerId
	 */
    @MetaData (size=10, required=false)
	public String getProducerId();
	/**
	 *  Set the value of producerProfile
	 */
	public void setProducerProfile(String value);
	
	/**
	 *  Get the value of producerProfile
	 */
    @MetaData (size=3, required=false)
	public String getProducerProfile();
	/**
	 *  Set the value of goalAmount
	 */
	public void setGoalAmount(Long value);
	
	/**
	 *  Get the value of goalAmount
	 */
    @MetaData (size=10, required=true)
	public Long getGoalAmount();
	/**
	 *  Set the value of actualAmount
	 */
	public void setActualAmount(Long value);
	
	/**
	 *  Get the value of actualAmount
	 */
    @MetaData (size=10, required=false)
	public Long getActualAmount();
	/**
	 *  Set the value of beginDate
	 */
	public void setBeginDate(Date value);
	
	/**
	 *  Get the value of beginDate
	 */
    @MetaData (size=8, required=true)
	public Date getBeginDate();
	/**
	 *  Set the value of targetDate
	 */
	public void setTargetDate(Date value);
	
	/**
	 *  Get the value of targetDate
	 */
    @MetaData (size=8, required=true)
	public Date getTargetDate();
	/**
	 *  Set the value of statusDate
	 */
	public void setStatusDate(Date value);
	
	/**
	 *  Get the value of statusDate
	 */
    @MetaData (size=8, required=false)
	public Date getStatusDate();
	/**
	 *  Set the value of achievementDate
	 */
	public void setAchievementDate(Date value);
	
	/**
	 *  Get the value of achievementDate
	 */
    @MetaData (size=8, required=false)
	public Date getAchievementDate();
}