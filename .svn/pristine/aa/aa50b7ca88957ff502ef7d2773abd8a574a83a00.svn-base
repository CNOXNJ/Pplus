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
 * Interface for AgentProfileProducerInfo object.
 */
public interface AgentProfileProducerInfo
	extends UserContextAware
{
    
    /**
     * Get the value of producerProfile.
     * @return the value of producerProfile.
	 * @see #setProducerProfile
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getProducerProfile();
    	
    /**
     * Set the value of producerProfile.
	 * @param value the new value of producerProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerProfile
     */
    public void setProducerProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agreementDescription.
     * @return the value of agreementDescription.
	 * @see #setAgreementDescription
     */
    @MetaData (size=60, scale=0, offset=3, required=false)
    public String getAgreementDescription();
    	
    /**
     * Set the value of agreementDescription.
	 * @param value the new value of agreementDescription.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgreementDescription
     */
    public void setAgreementDescription(String value) throws BusinessObjectException;
}
