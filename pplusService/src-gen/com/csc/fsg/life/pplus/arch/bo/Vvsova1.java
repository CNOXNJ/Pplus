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
 * Interface for Vvsova1 object.
 */
public interface Vvsova1
	extends UserContextAware
{
    
    /**
     * Get the value of inputCompanyCode.
     * @return the value of inputCompanyCode.
	 * @see #setInputCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getInputCompanyCode();
    	
    /**
     * Set the value of inputCompanyCode.
	 * @param value the new value of inputCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInputCompanyCode
     */
    public void setInputCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inputAgentId.
     * @return the value of inputAgentId.
	 * @see #setInputAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getInputAgentId();
    	
    /**
     * Set the value of inputAgentId.
	 * @param value the new value of inputAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInputAgentId
     */
    public void setInputAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inputTableId.
     * @return the value of inputTableId.
	 * @see #setInputTableId
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getInputTableId();
    	
    /**
     * Set the value of inputTableId.
	 * @param value the new value of inputTableId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInputTableId
     */
    public void setInputTableId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inputTerminationDate.
     * @return the value of inputTerminationDate.
	 * @see #setInputTerminationDate
     */
    @MetaData (size=10, scale=0, offset=16, required=false)
    public Date getInputTerminationDate();
    	
    /**
     * Set the value of inputTerminationDate.
	 * @param value the new value of inputTerminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInputTerminationDate
     */
    public void setInputTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of returnValidationStatusInd.
     * @return the value of returnValidationStatusInd.
	 * @see #setReturnValidationStatusInd
     */
    @MetaData (size=1, scale=0, offset=26, required=false)
    public String getReturnValidationStatusInd();
    	
    /**
     * Set the value of returnValidationStatusInd.
	 * @param value the new value of returnValidationStatusInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnValidationStatusInd
     */
    public void setReturnValidationStatusInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of returnAuthRequiredInd.
     * @return the value of returnAuthRequiredInd.
	 * @see #setReturnAuthRequiredInd
     */
    @MetaData (size=1, scale=0, offset=27, required=false)
    public String getReturnAuthRequiredInd();
    	
    /**
     * Set the value of returnAuthRequiredInd.
	 * @param value the new value of returnAuthRequiredInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnAuthRequiredInd
     */
    public void setReturnAuthRequiredInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of returnErrorAreaLen.
     * @return the value of returnErrorAreaLen.
	 * @see #setReturnErrorAreaLen
     */
    @MetaData (size=4, scale=0, offset=28, required=false)
    public Long getReturnErrorAreaLen();
    	
    /**
     * Set the value of returnErrorAreaLen.
	 * @param value the new value of returnErrorAreaLen.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnErrorAreaLen
     */
    public void setReturnErrorAreaLen(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of returnErrorAreaText.
     * @return the value of returnErrorAreaText.
	 * @see #setReturnErrorAreaText
     */
    @MetaData (size=632, scale=0, offset=30, required=false)
    public String getReturnErrorAreaText();
    	
    /**
     * Set the value of returnErrorAreaText.
	 * @param value the new value of returnErrorAreaText.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReturnErrorAreaText
     */
    public void setReturnErrorAreaText(String value) throws BusinessObjectException;
}
