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
 * Interface for LicenseNum object.
 */
public interface LicenseNum
	extends UserContextAware
{
    
    /**
     * Get the value of lkCompanyCode.
     * @return the value of lkCompanyCode.
	 * @see #setLkCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getLkCompanyCode();
    	
    /**
     * Set the value of lkCompanyCode.
	 * @param value the new value of lkCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLkCompanyCode
     */
    public void setLkCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lkAgentId.
     * @return the value of lkAgentId.
	 * @see #setLkAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getLkAgentId();
    	
    /**
     * Set the value of lkAgentId.
	 * @param value the new value of lkAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLkAgentId
     */
    public void setLkAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lkStateCode.
     * @return the value of lkStateCode.
	 * @see #setLkStateCode
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getLkStateCode();
    	
    /**
     * Set the value of lkStateCode.
	 * @param value the new value of lkStateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLkStateCode
     */
    public void setLkStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lkLicenseType.
     * @return the value of lkLicenseType.
	 * @see #setLkLicenseType
     */
    @MetaData (size=1, scale=0, offset=16, required=false)
    public String getLkLicenseType();
    	
    /**
     * Set the value of lkLicenseType.
	 * @param value the new value of lkLicenseType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLkLicenseType
     */
    public void setLkLicenseType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lkStatCompanyCode.
     * @return the value of lkStatCompanyCode.
	 * @see #setLkStatCompanyCode
     */
    @MetaData (size=3, scale=0, offset=17, required=false)
    public String getLkStatCompanyCode();
    	
    /**
     * Set the value of lkStatCompanyCode.
	 * @param value the new value of lkStatCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLkStatCompanyCode
     */
    public void setLkStatCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lkCurrentLicenseNumber.
     * @return the value of lkCurrentLicenseNumber.
	 * @see #setLkCurrentLicenseNumber
     */
    @MetaData (size=15, scale=0, offset=20, required=false)
    public String getLkCurrentLicenseNumber();
    	
    /**
     * Set the value of lkCurrentLicenseNumber.
	 * @param value the new value of lkCurrentLicenseNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLkCurrentLicenseNumber
     */
    public void setLkCurrentLicenseNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lkNewLicenseNumber.
     * @return the value of lkNewLicenseNumber.
	 * @see #setLkNewLicenseNumber
     */
    @MetaData (size=15, scale=0, offset=35, required=false)
    public String getLkNewLicenseNumber();
    	
    /**
     * Set the value of lkNewLicenseNumber.
	 * @param value the new value of lkNewLicenseNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLkNewLicenseNumber
     */
    public void setLkNewLicenseNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lkUserId.
     * @return the value of lkUserId.
	 * @see #setLkUserId
     */
    @MetaData (size=8, scale=0, offset=50, required=false)
    public String getLkUserId();
    	
    /**
     * Set the value of lkUserId.
	 * @param value the new value of lkUserId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLkUserId
     */
    public void setLkUserId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errorCount.
     * @return the value of errorCount.
	 * @see #setErrorCount
     */
    @MetaData (size=9, scale=0, offset=58, required=false)
    public Long getErrorCount();
    	
    /**
     * Set the value of errorCount.
	 * @param value the new value of errorCount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorCount
     */
    public void setErrorCount(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of successCount.
     * @return the value of successCount.
	 * @see #setSuccessCount
     */
    @MetaData (size=9, scale=0, offset=62, required=false)
    public Long getSuccessCount();
    	
    /**
     * Set the value of successCount.
	 * @param value the new value of successCount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuccessCount
     */
    public void setSuccessCount(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of returnStatus.
     * @return the value of returnStatus.
	 * @see #setReturnStatus
     */
    @MetaData (size=8, scale=0, offset=66, required=false)
    public String getReturnStatus();
    	
    /**
     * Set the value of returnStatus.
	 * @param value the new value of returnStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnStatus
     */
    public void setReturnStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of returnSqlcode.
     * @return the value of returnSqlcode.
	 * @see #setReturnSqlcode
     */
    @MetaData (size=9, scale=0, offset=74, required=false)
    public Long getReturnSqlcode();
    	
    /**
     * Set the value of returnSqlcode.
	 * @param value the new value of returnSqlcode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnSqlcode
     */
    public void setReturnSqlcode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of returnErrorCode.
     * @return the value of returnErrorCode.
	 * @see #setReturnErrorCode
     */
    @MetaData (size=4, scale=0, offset=78, required=false)
    public String getReturnErrorCode();
    	
    /**
     * Set the value of returnErrorCode.
	 * @param value the new value of returnErrorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnErrorCode
     */
    public void setReturnErrorCode(String value) throws BusinessObjectException;
}
