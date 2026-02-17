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
 * Interface for ErrorEventReverrIndexLine object.
 */
public interface ErrorEventReverrIndexLine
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
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=3, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=18, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=28, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trxCode.
     * @return the value of trxCode.
	 * @see #setTrxCode
     */
    @MetaData (size=4, scale=0, offset=31, required=false)
    public String getTrxCode();
    	
    /**
     * Set the value of trxCode.
	 * @param value the new value of trxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxCode
     */
    public void setTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effDate.
     * @return the value of effDate.
	 * @see #setEffDate
     */
    @MetaData (size=8, scale=0, offset=35, required=false)
    public Date getEffDate();
    	
    /**
     * Set the value of effDate.
	 * @param value the new value of effDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffDate
     */
    public void setEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of errorCode.
     * @return the value of errorCode.
	 * @see #setErrorCode
     */
    @MetaData (size=4, scale=0, offset=43, required=false)
    public String getErrorCode();
    	
    /**
     * Set the value of errorCode.
	 * @param value the new value of errorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorCode
     */
    public void setErrorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originatorCode.
     * @return the value of originatorCode.
	 * @see #setOriginatorCode
     */
    @MetaData (size=8, scale=0, offset=47, required=false)
    public String getOriginatorCode();
    	
    /**
     * Set the value of originatorCode.
	 * @param value the new value of originatorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginatorCode
     */
    public void setOriginatorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deletedRevisedInd.
     * @return the value of deletedRevisedInd.
	 * @see #setDeletedRevisedInd
     */
    @MetaData (size=1, scale=0, offset=55, required=false)
    public String getDeletedRevisedInd();
    	
    /**
     * Set the value of deletedRevisedInd.
	 * @param value the new value of deletedRevisedInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeletedRevisedInd
     */
    public void setDeletedRevisedInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalCode.
     * @return the value of reversalCode.
	 * @see #setReversalCode
     */
    @MetaData (size=1, scale=0, offset=56, required=false)
    public String getReversalCode();
    	
    /**
     * Set the value of reversalCode.
	 * @param value the new value of reversalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalCode
     */
    public void setReversalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trxAmount.
     * @return the value of trxAmount.
	 * @see #setTrxAmount
     */
    @MetaData (size=11, scale=2, offset=57, required=false)
    public Double getTrxAmount();
    	
    /**
     * Set the value of trxAmount.
	 * @param value the new value of trxAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxAmount
     */
    public void setTrxAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=63, required=false)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastName.
     * @return the value of lastName.
	 * @see #setLastName
     */
    @MetaData (size=35, scale=0, offset=71, required=false)
    public String getLastName();
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastName
     */
    public void setLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of systemSourceCode.
     * @return the value of systemSourceCode.
	 * @see #setSystemSourceCode
     */
    @MetaData (size=2, scale=0, offset=106, required=false)
    public String getSystemSourceCode();
    	
    /**
     * Set the value of systemSourceCode.
	 * @param value the new value of systemSourceCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemSourceCode
     */
    public void setSystemSourceCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageSeqNum.
     * @return the value of coverageSeqNum.
	 * @see #setCoverageSeqNum
     */
    @MetaData (size=2, scale=0, offset=108, required=false)
    public String getCoverageSeqNum();
    	
    /**
     * Set the value of coverageSeqNum.
	 * @param value the new value of coverageSeqNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageSeqNum
     */
    public void setCoverageSeqNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeProcessed.
     * @return the value of timeProcessed.
	 * @see #setTimeProcessed
     */
    @MetaData (size=7, scale=0, offset=110, required=false)
    public Long getTimeProcessed();
    	
    /**
     * Set the value of timeProcessed.
	 * @param value the new value of timeProcessed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeProcessed
     */
    public void setTimeProcessed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of dateProcessed.
     * @return the value of dateProcessed.
	 * @see #setDateProcessed
     */
    @MetaData (size=7, scale=0, offset=117, required=false)
    public Long getDateProcessed();
    	
    /**
     * Set the value of dateProcessed.
	 * @param value the new value of dateProcessed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDateProcessed
     */
    public void setDateProcessed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of groupProcessInd.
     * @return the value of groupProcessInd.
	 * @see #setGroupProcessInd
     */
    @MetaData (size=1, scale=0, offset=124, required=false)
    public String getGroupProcessInd();
    	
    /**
     * Set the value of groupProcessInd.
	 * @param value the new value of groupProcessInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupProcessInd
     */
    public void setGroupProcessInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageQualifier.
     * @return the value of coverageQualifier.
	 * @see #setCoverageQualifier
     */
    @MetaData (size=40, scale=0, offset=125, required=false)
    public String getCoverageQualifier();
    	
    /**
     * Set the value of coverageQualifier.
	 * @param value the new value of coverageQualifier.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageQualifier
     */
    public void setCoverageQualifier(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deleteFlag.
     * @return the value of deleteFlag.
	 * @see #setDeleteFlag
     */
    @MetaData (size=1, scale=0, offset=165, required=false, avref="DeleteFlag")
    public String getDeleteFlag();
    	
    /**
     * Set the value of deleteFlag.
	 * @param value the new value of deleteFlag.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeleteFlag
     */
    public void setDeleteFlag(String value) throws BusinessObjectException;
}
