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
 * Interface for AgentTemplateAgentECommerceDataBrokerDealerData object.
 */
public interface AgentTemplateAgentECommerceDataBrokerDealerData
	extends UserContextAware
{
    
    /**
     * Get the value of clearinghouseName.
     * @return the value of clearinghouseName.
	 * @see #setClearinghouseName
     */
    @MetaData (size=30, scale=0, offset=0, required=false)
    public String getClearinghouseName();
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartnerIdNum.
     * @return the value of tradePartnerIdNum.
	 * @see #setTradePartnerIdNum
     */
    @MetaData (size=20, scale=0, offset=30, required=false)
    public String getTradePartnerIdNum();
    	
    /**
     * Set the value of tradePartnerIdNum.
	 * @param value the new value of tradePartnerIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePartnerIdNum
     */
    public void setTradePartnerIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of startDate.
     * @return the value of startDate.
	 * @see #setStartDate
     */
    @MetaData (size=8, scale=0, offset=50, required=false)
    public Date getStartDate();
    	
    /**
     * Set the value of startDate.
	 * @param value the new value of startDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStartDate
     */
    public void setStartDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of eendDate.
     * @return the value of eendDate.
	 * @see #setEendDate
     */
    @MetaData (size=8, scale=0, offset=58, required=false)
    public Date getEendDate();
    	
    /**
     * Set the value of eendDate.
	 * @param value the new value of eendDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEendDate
     */
    public void setEendDate(Date value) throws BusinessObjectException;
}
