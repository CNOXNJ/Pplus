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
 * Interface for PolicyHistory object.
 */
public interface PolicyHistory
	extends UserContextAware
{
    
    /**
     * Get the value of numberOfOccurrences.
     * @return the value of numberOfOccurrences.
	 * @see #setNumberOfOccurrences
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public Long getNumberOfOccurrences();
    	
    /**
     * Set the value of numberOfOccurrences.
	 * @param value the new value of numberOfOccurrences.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfOccurrences
     */
    public void setNumberOfOccurrences(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of moreOccursIndicator.
     * @return the value of moreOccursIndicator.
	 * @see #setMoreOccursIndicator
     */
    @MetaData (size=1, scale=0, offset=3, required=false)
    public boolean getMoreOccursIndicator();
    	
    /**
     * Set the value of moreOccursIndicator.
	 * @param value the new value of moreOccursIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMoreOccursIndicator
     */
    public void setMoreOccursIndicator(boolean value) throws BusinessObjectException;
    
    /**
     * Get the value of nextKey.
     * @return the value of nextKey.
	 * @see #setNextKey
     */
    @MetaData (size=100, scale=0, offset=4, required=false)
    public byte[] getNextKey();
    	
    /**
     * Set the value of nextKey.
	 * @param value the new value of nextKey.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextKey
     */
    public void setNextKey(byte[] value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyHistoryPolhistIndexLine.
	 * @return the value of PolicyHistoryPolhistIndexLine
     */
    @MetaData (size=131, occurrenceCount=999, offset=104)
    public List<PolicyHistoryPolhistIndexLine> getPolicyHistoryPolhistIndexLine();
    
    /**
     * Create an new instance of PolicyHistoryPolhistIndexLineCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyHistoryPolhistIndexLine createPolicyHistoryPolhistIndexLine() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyHistoryPolhistIndexLine list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyHistoryPolhistIndexLine(PolicyHistoryPolhistIndexLine value) throws BusinessObjectException;
    
}
