package com.csc.fsg.life.pplus.policy.bo;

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
 * Interface for RepositionTrxTransactionInformation object.
 */
public interface RepositionTrxTransactionInformation
	extends UserContextAware
{
    
    /**
     * Get the value of statutoryCompany.
     * @return the value of statutoryCompany.
	 * @see #setStatutoryCompany
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getStatutoryCompany();
    	
    /**
     * Set the value of statutoryCompany.
	 * @param value the new value of statutoryCompany.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatutoryCompany
     */
    public void setStatutoryCompany(String value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=3, required=true)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of restrictCode.
     * @return the value of restrictCode.
	 * @see #setRestrictCode
     */
    @MetaData (size=1, scale=0, offset=11, required=false)
    public String getRestrictCode();
    	
    /**
     * Set the value of restrictCode.
	 * @param value the new value of restrictCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRestrictCode
     */
    public void setRestrictCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reasonMsg.
     * @return the value of reasonMsg.
	 * @see #setReasonMsg
     */
    @MetaData (size=61, scale=0, offset=12, required=false)
    public String getReasonMsg();
    	
    /**
     * Set the value of reasonMsg.
	 * @param value the new value of reasonMsg.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReasonMsg
     */
    public void setReasonMsg(String value) throws BusinessObjectException;
}
