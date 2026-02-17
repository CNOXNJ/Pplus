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
 * Interface for HierValidation object.
 */
public interface HierValidation
	extends UserContextAware
{
    
    /**
     * Get the value of chCompCode.
     * @return the value of chCompCode.
	 * @see #setChCompCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getChCompCode();
    	
    /**
     * Set the value of chCompCode.
	 * @param value the new value of chCompCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChCompCode
     */
    public void setChCompCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chAgentId.
     * @return the value of chAgentId.
	 * @see #setChAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getChAgentId();
    	
    /**
     * Set the value of chAgentId.
	 * @param value the new value of chAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChAgentId
     */
    public void setChAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chErrorInd.
     * @return the value of chErrorInd.
	 * @see #setChErrorInd
     */
    @MetaData (size=1, scale=0, offset=13, required=false)
    public String getChErrorInd();
    	
    /**
     * Set the value of chErrorInd.
	 * @param value the new value of chErrorInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChErrorInd
     */
    public void setChErrorInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chInpProfile.
     * @return the value of chInpProfile.
	 * @see #setChInpProfile
     */
    @MetaData (size=3, scale=0, offset=14, required=false)
    public String getChInpProfile();
    	
    /**
     * Set the value of chInpProfile.
	 * @param value the new value of chInpProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChInpProfile
     */
    public void setChInpProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of chInpEffectiveDate.
     * @return the value of chInpEffectiveDate.
	 * @see #setChInpEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=17, required=false)
    public Date getChInpEffectiveDate();
    	
    /**
     * Set the value of chInpEffectiveDate.
	 * @param value the new value of chInpEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChInpEffectiveDate
     */
    public void setChInpEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of HierValidationChErrorMsgArea.
	 * @return the value of HierValidationChErrorMsgArea
     */
    @MetaData (size=75, occurrenceCount=50, offset=25)
    public List<HierValidationChErrorMsgArea> getHierValidationChErrorMsgArea();
    
    /**
     * Create an new instance of HierValidationChErrorMsgAreaCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public HierValidationChErrorMsgArea createHierValidationChErrorMsgArea() throws BusinessObjectException;
    
    /**
	 * Remove an object from the HierValidationChErrorMsgArea list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeHierValidationChErrorMsgArea(HierValidationChErrorMsgArea value) throws BusinessObjectException;
    
}
