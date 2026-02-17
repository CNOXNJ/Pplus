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
 * Interface for ProducerLicenseSegment object.
 */
public interface ProducerLicenseSegment
	extends UserContextAware
{
    
    /**
     * Get the value of recordType.
     * @return the value of recordType.
	 * @see #setRecordType
     */
    @MetaData (size=8, scale=0, offset=0, required=false)
    public String getRecordType();
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecordType
     */
    public void setRecordType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of mstrCompanyCode.
     * @return the value of mstrCompanyCode.
	 * @see #setMstrCompanyCode
     */
    @MetaData (size=3, scale=0, offset=8, required=false)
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
    @MetaData (size=10, scale=0, offset=11, required=false)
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
    @MetaData (size=3, scale=0, offset=21, required=false, avref="LicenseStateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseType.
     * @return the value of licenseType.
	 * @see #setLicenseType
     */
    @MetaData (size=1, scale=0, offset=24, required=false, avref="LicenseType")
    public String getLicenseType();
    	
    /**
     * Set the value of licenseType.
	 * @param value the new value of licenseType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseType
     */
    public void setLicenseType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseNumber.
     * @return the value of licenseNumber.
	 * @see #setLicenseNumber
     */
    @MetaData (size=20, scale=0, offset=25, required=false)
    public String getLicenseNumber();
    	
    /**
     * Set the value of licenseNumber.
	 * @param value the new value of licenseNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseNumber
     */
    public void setLicenseNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corporateAgentId.
     * @return the value of corporateAgentId.
	 * @see #setCorporateAgentId
     */
    @MetaData (size=10, scale=0, offset=45, required=false)
    public String getCorporateAgentId();
    	
    /**
     * Set the value of corporateAgentId.
	 * @param value the new value of corporateAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorporateAgentId
     */
    public void setCorporateAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countryCode.
     * @return the value of countryCode.
	 * @see #setCountryCode
     */
    @MetaData (size=2, scale=0, offset=55, required=false, avref="CountryCode")
    public String getCountryCode();
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of residentInd.
     * @return the value of residentInd.
	 * @see #setResidentInd
     */
    @MetaData (size=1, scale=0, offset=57, required=false)
    public String getResidentInd();
    	
    /**
     * Set the value of residentInd.
	 * @param value the new value of residentInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getResidentInd
     */
    public void setResidentInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licExpirationDate.
     * @return the value of licExpirationDate.
	 * @see #setLicExpirationDate
     */
    @MetaData (size=8, scale=0, offset=58, required=false)
    public Date getLicExpirationDate();
    	
    /**
     * Set the value of licExpirationDate.
	 * @param value the new value of licExpirationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicExpirationDate
     */
    public void setLicExpirationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=66, required=false)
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
    @MetaData (size=8, scale=0, offset=74, required=false)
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
    @MetaData (size=60, scale=0, offset=82, required=false)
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
    @MetaData (size=26, scale=0, offset=142, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
}
