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
 * Interface for CngTrnAgentOccurrence object.
 */
public interface CngTrnAgentOccurrence
	extends UserContextAware
{
    
    /**
     * Get the value of editAgentId.
     * @return the value of editAgentId.
	 * @see #setEditAgentId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
    public String getEditAgentId();
    	
    /**
     * Set the value of editAgentId.
	 * @param value the new value of editAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEditAgentId
     */
    public void setEditAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of editAgentProfile.
     * @return the value of editAgentProfile.
	 * @see #setEditAgentProfile
     */
    @MetaData (size=3, scale=0, offset=10, required=false)
    public String getEditAgentProfile();
    	
    /**
     * Set the value of editAgentProfile.
	 * @param value the new value of editAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEditAgentProfile
     */
    public void setEditAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of editAgentLevel.
     * @return the value of editAgentLevel.
	 * @see #setEditAgentLevel
     */
    @MetaData (size=2, scale=0, offset=13, required=false)
    public Long getEditAgentLevel();
    	
    /**
     * Set the value of editAgentLevel.
	 * @param value the new value of editAgentLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEditAgentLevel
     */
    public void setEditAgentLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of editContractType.
     * @return the value of editContractType.
	 * @see #setEditContractType
     */
    @MetaData (size=6, scale=0, offset=15, required=false)
    public String getEditContractType();
    	
    /**
     * Set the value of editContractType.
	 * @param value the new value of editContractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEditContractType
     */
    public void setEditContractType(String value) throws BusinessObjectException;
}
