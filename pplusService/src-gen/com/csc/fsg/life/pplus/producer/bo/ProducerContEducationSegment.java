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
 * Interface for ProducerContEducationSegment object.
 */
public interface ProducerContEducationSegment
	extends UserContextAware
{
    
    /**
     * Get the value of oldMstrCompanyCode.
     * @return the value of oldMstrCompanyCode.
	 * @see #setOldMstrCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getOldMstrCompanyCode();
    	
    /**
     * Set the value of oldMstrCompanyCode.
	 * @param value the new value of oldMstrCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldMstrCompanyCode
     */
    public void setOldMstrCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldMstrAgentId.
     * @return the value of oldMstrAgentId.
	 * @see #setOldMstrAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getOldMstrAgentId();
    	
    /**
     * Set the value of oldMstrAgentId.
	 * @param value the new value of oldMstrAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldMstrAgentId
     */
    public void setOldMstrAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldStateCode.
     * @return the value of oldStateCode.
	 * @see #setOldStateCode
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getOldStateCode();
    	
    /**
     * Set the value of oldStateCode.
	 * @param value the new value of oldStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldStateCode
     */
    public void setOldStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldProductTraining.
     * @return the value of oldProductTraining.
	 * @see #setOldProductTraining
     */
    @MetaData (size=6, scale=0, offset=16, required=false)
    public String getOldProductTraining();
    	
    /**
     * Set the value of oldProductTraining.
	 * @param value the new value of oldProductTraining.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldProductTraining
     */
    public void setOldProductTraining(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCeuEffectiveDate.
     * @return the value of oldCeuEffectiveDate.
	 * @see #setOldCeuEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=22, required=false)
    public Date getOldCeuEffectiveDate();
    	
    /**
     * Set the value of oldCeuEffectiveDate.
	 * @param value the new value of oldCeuEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCeuEffectiveDate
     */
    public void setOldCeuEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of mstrCompanyCode.
     * @return the value of mstrCompanyCode.
	 * @see #setMstrCompanyCode
     */
    @MetaData (size=3, scale=0, offset=30, required=false)
    public String getMstrCompanyCode();
    	
    /**
     * Set the value of mstrCompanyCode.
	 * @param value the new value of mstrCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMstrCompanyCode
     */
    public void setMstrCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mstrAgentId.
     * @return the value of mstrAgentId.
	 * @see #setMstrAgentId
     */
    @MetaData (size=10, scale=0, offset=33, required=false)
    public String getMstrAgentId();
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=43, required=true, avref="StateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productTraining.
     * @return the value of productTraining.
	 * @see #setProductTraining
     */
    @MetaData (size=6, scale=0, offset=46, required=true, avref="ProductTraining")
    public String getProductTraining();
    	
    /**
     * Set the value of productTraining.
	 * @param value the new value of productTraining.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductTraining
     */
    public void setProductTraining(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ceuEffectiveDate.
     * @return the value of ceuEffectiveDate.
	 * @see #setCeuEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=52, required=true)
    public Date getCeuEffectiveDate();
    	
    /**
     * Set the value of ceuEffectiveDate.
	 * @param value the new value of ceuEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCeuEffectiveDate
     */
    public void setCeuEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of ceuExpirationDate.
     * @return the value of ceuExpirationDate.
	 * @see #setCeuExpirationDate
     */
    @MetaData (size=8, scale=0, offset=60, required=false)
    public Date getCeuExpirationDate();
    	
    /**
     * Set the value of ceuExpirationDate.
	 * @param value the new value of ceuExpirationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCeuExpirationDate
     */
    public void setCeuExpirationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of courseHours.
     * @return the value of courseHours.
	 * @see #setCourseHours
     */
    @MetaData (size=3, scale=0, offset=68, required=true)
    public Long getCourseHours();
    	
    /**
     * Set the value of courseHours.
	 * @param value the new value of courseHours.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCourseHours
     */
    public void setCourseHours(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=71, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=79, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea.
     * @return the value of userArea.
	 * @see #setUserArea
     */
    @MetaData (size=60, scale=0, offset=87, required=false)
    public String getUserArea();
    	
    /**
     * Set the value of userArea.
	 * @param value the new value of userArea.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea
     */
    public void setUserArea(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=147, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of courseNumber.
     * @return the value of courseNumber.
	 * @see #setCourseNumber
     */
    @MetaData (size=20, scale=0, offset=173, required=false)
    public String getCourseNumber();
    	
    /**
     * Set the value of courseNumber.
	 * @param value the new value of courseNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCourseNumber
     */
    public void setCourseNumber(String value) throws BusinessObjectException;
}
