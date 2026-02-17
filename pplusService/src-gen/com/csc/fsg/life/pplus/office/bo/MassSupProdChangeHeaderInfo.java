package com.csc.fsg.life.pplus.office.bo;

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
 * Interface for MassSupProdChangeHeaderInfo object.
 */
public interface MassSupProdChangeHeaderInfo
	extends UserContextAware
{
    
    /**
     * Get the value of operId.
     * @return the value of operId.
	 * @see #setOperId
     */
    @MetaData (size=4, scale=0, offset=0, required=false)
    public String getOperId();
    	
    /**
     * Set the value of operId.
	 * @param value the new value of operId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOperId
     */
    public void setOperId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termId.
     * @return the value of termId.
	 * @see #setTermId
     */
    @MetaData (size=4, scale=0, offset=4, required=false)
    public String getTermId();
    	
    /**
     * Set the value of termId.
	 * @param value the new value of termId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermId
     */
    public void setTermId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originatorCode.
     * @return the value of originatorCode.
	 * @see #setOriginatorCode
     */
    @MetaData (size=8, scale=0, offset=8, required=false)
    public String getOriginatorCode();
    	
    /**
     * Set the value of originatorCode.
	 * @param value the new value of originatorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginatorCode
     */
    public void setOriginatorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of onlineDeletedRevisedInd.
     * @return the value of onlineDeletedRevisedInd.
	 * @see #setOnlineDeletedRevisedInd
     */
    @MetaData (size=1, scale=0, offset=16, required=false)
    public String getOnlineDeletedRevisedInd();
    	
    /**
     * Set the value of onlineDeletedRevisedInd.
	 * @param value the new value of onlineDeletedRevisedInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOnlineDeletedRevisedInd
     */
    public void setOnlineDeletedRevisedInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sortClassCode.
     * @return the value of sortClassCode.
	 * @see #setSortClassCode
     */
    @MetaData (size=1, scale=0, offset=17, required=false)
    public Long getSortClassCode();
    	
    /**
     * Set the value of sortClassCode.
	 * @param value the new value of sortClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSortClassCode
     */
    public void setSortClassCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of sortSequence.
     * @return the value of sortSequence.
	 * @see #setSortSequence
     */
    @MetaData (size=3, scale=0, offset=18, required=false)
    public Long getSortSequence();
    	
    /**
     * Set the value of sortSequence.
	 * @param value the new value of sortSequence.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSortSequence
     */
    public void setSortSequence(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of sortDate.
     * @return the value of sortDate.
	 * @see #setSortDate
     */
    @MetaData (size=8, scale=0, offset=21, required=false)
    public Date getSortDate();
    	
    /**
     * Set the value of sortDate.
	 * @param value the new value of sortDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSortDate
     */
    public void setSortDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of fileCode.
     * @return the value of fileCode.
	 * @see #setFileCode
     */
    @MetaData (size=5, scale=0, offset=29, required=false)
    public Long getFileCode();
    	
    /**
     * Set the value of fileCode.
	 * @param value the new value of fileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFileCode
     */
    public void setFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=32, required=false)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of systemSourceCode.
     * @return the value of systemSourceCode.
	 * @see #setSystemSourceCode
     */
    @MetaData (size=2, scale=0, offset=40, required=false)
    public String getSystemSourceCode();
    	
    /**
     * Set the value of systemSourceCode.
	 * @param value the new value of systemSourceCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemSourceCode
     */
    public void setSystemSourceCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalCode.
     * @return the value of reversalCode.
	 * @see #setReversalCode
     */
    @MetaData (size=1, scale=0, offset=42, required=false)
    public String getReversalCode();
    	
    /**
     * Set the value of reversalCode.
	 * @param value the new value of reversalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalCode
     */
    public void setReversalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalDate.
     * @return the value of reversalDate.
	 * @see #setReversalDate
     */
    @MetaData (size=8, scale=0, offset=43, required=false)
    public Date getReversalDate();
    	
    /**
     * Set the value of reversalDate.
	 * @param value the new value of reversalDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalDate
     */
    public void setReversalDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalFileCode.
     * @return the value of reversalFileCode.
	 * @see #setReversalFileCode
     */
    @MetaData (size=5, scale=0, offset=51, required=false)
    public Long getReversalFileCode();
    	
    /**
     * Set the value of reversalFileCode.
	 * @param value the new value of reversalFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalFileCode
     */
    public void setReversalFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of sourceOfTrxCode.
     * @return the value of sourceOfTrxCode.
	 * @see #setSourceOfTrxCode
     */
    @MetaData (size=1, scale=0, offset=54, required=false)
    public String getSourceOfTrxCode();
    	
    /**
     * Set the value of sourceOfTrxCode.
	 * @param value the new value of sourceOfTrxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSourceOfTrxCode
     */
    public void setSourceOfTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trxAmount.
     * @return the value of trxAmount.
	 * @see #setTrxAmount
     */
    @MetaData (size=11, scale=2, offset=55, required=false)
    public Double getTrxAmount();
    	
    /**
     * Set the value of trxAmount.
	 * @param value the new value of trxAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxAmount
     */
    public void setTrxAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of adminSequenceNo.
     * @return the value of adminSequenceNo.
	 * @see #setAdminSequenceNo
     */
    @MetaData (size=11, scale=0, offset=61, required=false)
    public Long getAdminSequenceNo();
    	
    /**
     * Set the value of adminSequenceNo.
	 * @param value the new value of adminSequenceNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdminSequenceNo
     */
    public void setAdminSequenceNo(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageSequenceNo.
     * @return the value of coverageSequenceNo.
	 * @see #setCoverageSequenceNo
     */
    @MetaData (size=2, scale=0, offset=67, required=false)
    public String getCoverageSequenceNo();
    	
    /**
     * Set the value of coverageSequenceNo.
	 * @param value the new value of coverageSequenceNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageSequenceNo
     */
    public void setCoverageSequenceNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of explodeIndicator.
     * @return the value of explodeIndicator.
	 * @see #setExplodeIndicator
     */
    @MetaData (size=1, scale=0, offset=69, required=false)
    public String getExplodeIndicator();
    	
    /**
     * Set the value of explodeIndicator.
	 * @param value the new value of explodeIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExplodeIndicator
     */
    public void setExplodeIndicator(String value) throws BusinessObjectException;
}
