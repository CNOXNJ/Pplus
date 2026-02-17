package com.csc.fsg.life.pplus.arch.bo;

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
 * Interface for HierarchyManagementAction object.
 */
public interface HierarchyManagementAction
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
     * Get the value of taskKeyIn.
     * @return the value of taskKeyIn.
	 * @see #setTaskKeyIn
     */
    @MetaData (size=11, scale=0, offset=1, required=false)
    public Long getTaskKeyIn();
    	
    /**
     * Set the value of taskKeyIn.
	 * @param value the new value of taskKeyIn.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaskKeyIn
     */
    public void setTaskKeyIn(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of debugInd.
     * @return the value of debugInd.
	 * @see #setDebugInd
     */
    @MetaData (size=1, scale=0, offset=7, required=false)
    public String getDebugInd();
    	
    /**
     * Set the value of debugInd.
	 * @param value the new value of debugInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebugInd
     */
    public void setDebugInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errorCount.
     * @return the value of errorCount.
	 * @see #setErrorCount
     */
    @MetaData (size=9, scale=0, offset=8, required=false)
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
    @MetaData (size=9, scale=0, offset=12, required=false)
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
    @MetaData (size=4, scale=0, offset=16, required=false)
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
    @MetaData (size=9, scale=0, offset=20, required=false)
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
    @MetaData (size=4, scale=0, offset=24, required=false)
    public String getReturnErrorCode();
    	
    /**
     * Set the value of returnErrorCode.
	 * @param value the new value of returnErrorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnErrorCode
     */
    public void setReturnErrorCode(String value) throws BusinessObjectException;
}
