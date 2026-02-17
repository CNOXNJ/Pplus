package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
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
 
/**
 * Interface for AgentPersonalAchievementArea object.
 */
public interface AgentPersonalAchievementArea
	extends UserContextAware
{
    
    /**
     * Get the value of achievementCode.
     * @return the value of achievementCode.
	 * @see #setAchievementCode
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
    public String getAchievementCode();
    	
    /**
     * Set the value of achievementCode.
	 * @param value the new value of achievementCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementCode
     */
    public void setAchievementCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementYears.
     * @return the value of achievementYears.
	 * @see #setAchievementYears
     */
    @MetaData (size=2, scale=0, offset=2, required=false)
    public Long getAchievementYears();
    	
    /**
     * Set the value of achievementYears.
	 * @param value the new value of achievementYears.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementYears
     */
    public void setAchievementYears(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementDate.
     * @return the value of achievementDate.
	 * @see #setAchievementDate
     */
    @MetaData (size=6, scale=0, offset=4, required=false)
    public String getAchievementDate();
    	
    /**
     * Set the value of achievementDate.
	 * @param value the new value of achievementDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementDate
     */
    public void setAchievementDate(String value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementYyyy.
     * @return the value of achievementYyyy.
	 * @see #setAchievementYyyy
     */
    @MetaData (size=4, scale=0, offset=4, required=false)
    public Long getAchievementYyyy();
    	
    /**
     * Set the value of achievementYyyy.
	 * @param value the new value of achievementYyyy.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementYyyy
     */
    public void setAchievementYyyy(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementMm.
     * @return the value of achievementMm.
	 * @see #setAchievementMm
     */
    @MetaData (size=2, scale=0, offset=8, required=false)
    public Long getAchievementMm();
    	
    /**
     * Set the value of achievementMm.
	 * @param value the new value of achievementMm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementMm
     */
    public void setAchievementMm(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementDateR.
     * @return the value of achievementDateR.
	 * @see #setAchievementDateR
     */
    @MetaData (size=6, scale=0, offset=4, required=false)
    public Long getAchievementDateR();
    	
    /**
     * Set the value of achievementDateR.
	 * @param value the new value of achievementDateR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementDateR
     */
    public void setAchievementDateR(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementYyyyR.
     * @return the value of achievementYyyyR.
	 * @see #setAchievementYyyyR
     */
    @MetaData (size=4, scale=0, offset=4, required=false)
    public String getAchievementYyyyR();
    	
    /**
     * Set the value of achievementYyyyR.
	 * @param value the new value of achievementYyyyR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementYyyyR
     */
    public void setAchievementYyyyR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementMmR.
     * @return the value of achievementMmR.
	 * @see #setAchievementMmR
     */
    @MetaData (size=2, scale=0, offset=8, required=false)
    public String getAchievementMmR();
    	
    /**
     * Set the value of achievementMmR.
	 * @param value the new value of achievementMmR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementMmR
     */
    public void setAchievementMmR(String value) throws BusinessObjectException;
}
