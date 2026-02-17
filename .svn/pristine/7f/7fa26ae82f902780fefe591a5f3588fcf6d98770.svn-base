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
 * Interface for ProducerFinraLicenseSegment object.
 */
public interface ProducerFinraLicenseSegment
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
     * Get the value of oldFinraSeriesCode.
     * @return the value of oldFinraSeriesCode.
	 * @see #setOldFinraSeriesCode
     */
    @MetaData (size=2, scale=0, offset=16, required=false)
    public Long getOldFinraSeriesCode();
    	
    /**
     * Set the value of oldFinraSeriesCode.
	 * @param value the new value of oldFinraSeriesCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldFinraSeriesCode
     */
    public void setOldFinraSeriesCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of oldFinraTermDate.
     * @return the value of oldFinraTermDate.
	 * @see #setOldFinraTermDate
     */
    @MetaData (size=8, scale=0, offset=18, required=false)
    public Date getOldFinraTermDate();
    	
    /**
     * Set the value of oldFinraTermDate.
	 * @param value the new value of oldFinraTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldFinraTermDate
     */
    public void setOldFinraTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of mstrCompanyCode.
     * @return the value of mstrCompanyCode.
	 * @see #setMstrCompanyCode
     */
    @MetaData (size=3, scale=0, offset=26, required=false)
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
    @MetaData (size=10, scale=0, offset=29, required=false)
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
    @MetaData (size=3, scale=0, offset=39, required=true, avref="FINRAStateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of finraSeriesCode.
     * @return the value of finraSeriesCode.
	 * @see #setFinraSeriesCode
     */
    @MetaData (size=2, scale=0, offset=42, required=true, avref="FINRASeriesCode")
    public Long getFinraSeriesCode();
    	
    /**
     * Set the value of finraSeriesCode.
	 * @param value the new value of finraSeriesCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFinraSeriesCode
     */
    public void setFinraSeriesCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of finraTermDate.
     * @return the value of finraTermDate.
	 * @see #setFinraTermDate
     */
    @MetaData (size=8, scale=0, offset=44, required=false)
    public Date getFinraTermDate();
    	
    /**
     * Set the value of finraTermDate.
	 * @param value the new value of finraTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFinraTermDate
     */
    public void setFinraTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseNumber.
     * @return the value of licenseNumber.
	 * @see #setLicenseNumber
     */
    @MetaData (size=20, scale=0, offset=52, required=true)
    public String getLicenseNumber();
    	
    /**
     * Set the value of licenseNumber.
	 * @param value the new value of licenseNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseNumber
     */
    public void setLicenseNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of finraEffDate.
     * @return the value of finraEffDate.
	 * @see #setFinraEffDate
     */
    @MetaData (size=8, scale=0, offset=72, required=true)
    public Date getFinraEffDate();
    	
    /**
     * Set the value of finraEffDate.
	 * @param value the new value of finraEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFinraEffDate
     */
    public void setFinraEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of finraTermReasonCode.
     * @return the value of finraTermReasonCode.
	 * @see #setFinraTermReasonCode
     */
    @MetaData (size=2, scale=0, offset=80, required=false, avref="TerminationReason")
    public String getFinraTermReasonCode();
    	
    /**
     * Set the value of finraTermReasonCode.
	 * @param value the new value of finraTermReasonCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFinraTermReasonCode
     */
    public void setFinraTermReasonCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=82, required=false)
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
    @MetaData (size=8, scale=0, offset=90, required=false)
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
    @MetaData (size=60, scale=0, offset=98, required=false)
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
    @MetaData (size=26, scale=0, offset=158, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
}
