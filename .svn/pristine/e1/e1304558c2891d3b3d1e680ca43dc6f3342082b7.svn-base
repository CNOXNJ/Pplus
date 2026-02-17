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
 * Interface for AgentProfileKey object.
 */
public interface AgentProfileKey
	extends UserContextAware
{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of requestId.
     * @return the value of requestId.
	 * @see #setRequestId
     */
    @MetaData (size=15, scale=0, offset=3, required=false)
    public String getRequestId();
    	
    /**
     * Set the value of requestId.
	 * @param value the new value of requestId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRequestId
     */
    public void setRequestId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerId.
     * @return the value of producerId.
	 * @see #setProducerId
     */
    @MetaData (size=10, scale=0, offset=18, required=false)
    public String getProducerId();
    	
    /**
     * Set the value of producerId.
	 * @param value the new value of producerId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerId
     */
    public void setProducerId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=28, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
}
