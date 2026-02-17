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
 * Interface for ProducerLicenseLoaSegment object.
 */
public interface ProducerLicenseLoaSegment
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
     * Get the value of oldMstrCompanyCode.
     * @return the value of oldMstrCompanyCode.
	 * @see #setOldMstrCompanyCode
     */
    @MetaData (size=3, scale=0, offset=8, required=false)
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
    @MetaData (size=10, scale=0, offset=11, required=false)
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
    @MetaData (size=3, scale=0, offset=21, required=false)
    public String getOldStateCode();
    	
    /**
     * Set the value of oldStateCode.
	 * @param value the new value of oldStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldStateCode
     */
    public void setOldStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldLicenseType.
     * @return the value of oldLicenseType.
	 * @see #setOldLicenseType
     */
    @MetaData (size=1, scale=0, offset=24, required=false)
    public String getOldLicenseType();
    	
    /**
     * Set the value of oldLicenseType.
	 * @param value the new value of oldLicenseType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldLicenseType
     */
    public void setOldLicenseType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldLicenseLoa.
     * @return the value of oldLicenseLoa.
	 * @see #setOldLicenseLoa
     */
    @MetaData (size=3, scale=0, offset=25, required=false)
    public String getOldLicenseLoa();
    	
    /**
     * Set the value of oldLicenseLoa.
	 * @param value the new value of oldLicenseLoa.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldLicenseLoa
     */
    public void setOldLicenseLoa(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldLicLoaTermDate.
     * @return the value of oldLicLoaTermDate.
	 * @see #setOldLicLoaTermDate
     */
    @MetaData (size=8, scale=0, offset=28, required=false)
    public Date getOldLicLoaTermDate();
    	
    /**
     * Set the value of oldLicLoaTermDate.
	 * @param value the new value of oldLicLoaTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldLicLoaTermDate
     */
    public void setOldLicLoaTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of mstrCompanyCode.
     * @return the value of mstrCompanyCode.
	 * @see #setMstrCompanyCode
     */
    @MetaData (size=3, scale=0, offset=36, required=false)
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
    @MetaData (size=10, scale=0, offset=39, required=false)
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
    @MetaData (size=3, scale=0, offset=49, required=false)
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
    @MetaData (size=1, scale=0, offset=52, required=false)
    public String getLicenseType();
    	
    /**
     * Set the value of licenseType.
	 * @param value the new value of licenseType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseType
     */
    public void setLicenseType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseLoa.
     * @return the value of licenseLoa.
	 * @see #setLicenseLoa
     */
    @MetaData (size=3, scale=0, offset=53, required=false, avref="Lineofbusiness")
    public String getLicenseLoa();
    	
    /**
     * Set the value of licenseLoa.
	 * @param value the new value of licenseLoa.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseLoa
     */
    public void setLicenseLoa(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licLoaTermDate.
     * @return the value of licLoaTermDate.
	 * @see #setLicLoaTermDate
     */
    @MetaData (size=8, scale=0, offset=56, required=false)
    public Date getLicLoaTermDate();
    	
    /**
     * Set the value of licLoaTermDate.
	 * @param value the new value of licLoaTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicLoaTermDate
     */
    public void setLicLoaTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of licLoaEffDate.
     * @return the value of licLoaEffDate.
	 * @see #setLicLoaEffDate
     */
    @MetaData (size=8, scale=0, offset=64, required=false)
    public Date getLicLoaEffDate();
    	
    /**
     * Set the value of licLoaEffDate.
	 * @param value the new value of licLoaEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicLoaEffDate
     */
    public void setLicLoaEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=72, required=false)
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
    @MetaData (size=8, scale=0, offset=80, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseLoaStatus.
     * @return the value of licenseLoaStatus.
	 * @see #setLicenseLoaStatus
     */
    @MetaData (size=1, scale=0, offset=88, required=false, avref="LicenseStatus")
    public String getLicenseLoaStatus();
    	
    /**
     * Set the value of licenseLoaStatus.
	 * @param value the new value of licenseLoaStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseLoaStatus
     */
    public void setLicenseLoaStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of loaTermReason.
     * @return the value of loaTermReason.
	 * @see #setLoaTermReason
     */
    @MetaData (size=2, scale=0, offset=89, required=false, avref="TerminationReason")
    public String getLoaTermReason();
    	
    /**
     * Set the value of loaTermReason.
	 * @param value the new value of loaTermReason.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLoaTermReason
     */
    public void setLoaTermReason(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea.
     * @return the value of userArea.
	 * @see #setUserArea
     */
    @MetaData (size=60, scale=0, offset=91, required=false)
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
    @MetaData (size=26, scale=0, offset=151, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
}
