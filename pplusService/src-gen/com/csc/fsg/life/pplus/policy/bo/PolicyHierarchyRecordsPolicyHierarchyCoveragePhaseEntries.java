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
 * Interface for PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries object.
 */
public interface PolicyHierarchyRecordsPolicyHierarchyCoveragePhaseEntries
	extends UserContextAware
{
    
    /**
     * Get the value of coveragePhase.
     * @return the value of coveragePhase.
	 * @see #setCoveragePhase
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
    public String getCoveragePhase();
    	
    /**
     * Set the value of coveragePhase.
	 * @param value the new value of coveragePhase.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePhase
     */
    public void setCoveragePhase(String value) throws BusinessObjectException;
    
    /**
     * Get the value of validationIndicator.
     * @return the value of validationIndicator.
	 * @see #setValidationIndicator
     */
    @MetaData (size=1, scale=0, offset=2, required=false)
    public String getValidationIndicator();
    	
    /**
     * Set the value of validationIndicator.
	 * @param value the new value of validationIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getValidationIndicator
     */
    public void setValidationIndicator(String value) throws BusinessObjectException;
}
