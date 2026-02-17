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
 * Interface for LicenseCtyStrmData object.
 */
public interface LicenseCtyStrmData
	extends UserContextAware
{
    
    /**
     * Get the value of actionCode.
     * @return the value of actionCode.
	 * @see #setActionCode
     */
    @MetaData (size=1, scale=0, offset=0, required=false)
    public String getActionCode();
    	
    /**
     * Set the value of actionCode.
	 * @param value the new value of actionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getActionCode
     */
    public void setActionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countyCode.
     * @return the value of countyCode.
	 * @see #setCountyCode
     */
    @MetaData (size=6, scale=0, offset=1, required=false, avref="IssueCounty")
    public String getCountyCode();
    	
    /**
     * Set the value of countyCode.
	 * @param value the new value of countyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyCode
     */
    public void setCountyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countyLicnStatus.
     * @return the value of countyLicnStatus.
	 * @see #setCountyLicnStatus
     */
    @MetaData (size=1, scale=0, offset=7, required=false, avref="LicenseStatus")
    public String getCountyLicnStatus();
    	
    /**
     * Set the value of countyLicnStatus.
	 * @param value the new value of countyLicnStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyLicnStatus
     */
    public void setCountyLicnStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countyLicnEffDate.
     * @return the value of countyLicnEffDate.
	 * @see #setCountyLicnEffDate
     */
    @MetaData (size=8, scale=0, offset=8, required=false)
    public Date getCountyLicnEffDate();
    	
    /**
     * Set the value of countyLicnEffDate.
	 * @param value the new value of countyLicnEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyLicnEffDate
     */
    public void setCountyLicnEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of countyLicnTermDate.
     * @return the value of countyLicnTermDate.
	 * @see #setCountyLicnTermDate
     */
    @MetaData (size=8, scale=0, offset=16, required=false)
    public Date getCountyLicnTermDate();
    	
    /**
     * Set the value of countyLicnTermDate.
	 * @param value the new value of countyLicnTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyLicnTermDate
     */
    public void setCountyLicnTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of countyLicnTermReason.
     * @return the value of countyLicnTermReason.
	 * @see #setCountyLicnTermReason
     */
    @MetaData (size=2, scale=0, offset=24, required=false, avref="TerminationReason")
    public String getCountyLicnTermReason();
    	
    /**
     * Set the value of countyLicnTermReason.
	 * @param value the new value of countyLicnTermReason.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyLicnTermReason
     */
    public void setCountyLicnTermReason(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ctyLicTimeStamp.
     * @return the value of ctyLicTimeStamp.
	 * @see #setCtyLicTimeStamp
     */
    @MetaData (size=26, scale=0, offset=26, required=false)
    public String getCtyLicTimeStamp();
    	
    /**
     * Set the value of ctyLicTimeStamp.
	 * @param value the new value of ctyLicTimeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCtyLicTimeStamp
     */
    public void setCtyLicTimeStamp(String value) throws BusinessObjectException;
}
