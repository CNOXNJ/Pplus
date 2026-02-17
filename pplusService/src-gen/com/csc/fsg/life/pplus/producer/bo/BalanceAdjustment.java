package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.pplus.arch.bo.PPlusTransaction;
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
 * Interface for BalanceAdjustment object.
 */
public interface BalanceAdjustment
	extends UserContextAware, PPlusTransaction 
{
    
    /**
     * Get the value of rdwLength.
     * @return the value of rdwLength.
	 * @see #setRdwLength
     */
    @MetaData (size=4, scale=0, offset=0, required=false)
    public Long getRdwLength();
    	
    /**
     * Set the value of rdwLength.
	 * @param value the new value of rdwLength.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRdwLength
     */
    public void setRdwLength(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=4, required=false)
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
    @MetaData (size=15, scale=0, offset=7, required=false)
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
    @MetaData (size=10, scale=0, offset=22, required=false)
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
    @MetaData (size=3, scale=0, offset=32, required=false)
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
    @MetaData (size=4, scale=0, offset=35, required=false)
    public String getTrxCode();
    	
    /**
     * Set the value of trxCode.
	 * @param value the new value of trxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxCode
     */
    public void setTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=39, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of dateProcessed.
     * @return the value of dateProcessed.
	 * @see #setDateProcessed
     */
    @MetaData (size=7, scale=0, offset=47, required=false)
    public Long getDateProcessed();
    	
    /**
     * Set the value of dateProcessed.
	 * @param value the new value of dateProcessed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDateProcessed
     */
    public void setDateProcessed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of timeProcessed.
     * @return the value of timeProcessed.
	 * @see #setTimeProcessed
     */
    @MetaData (size=7, scale=0, offset=51, required=false)
    public Long getTimeProcessed();
    	
    /**
     * Set the value of timeProcessed.
	 * @param value the new value of timeProcessed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeProcessed
     */
    public void setTimeProcessed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of groupProcessIndicator.
     * @return the value of groupProcessIndicator.
	 * @see #setGroupProcessIndicator
     */
    @MetaData (size=1, scale=0, offset=55, required=false)
    public String getGroupProcessIndicator();
    	
    /**
     * Set the value of groupProcessIndicator.
	 * @param value the new value of groupProcessIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupProcessIndicator
     */
    public void setGroupProcessIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of operId.
     * @return the value of operId.
	 * @see #setOperId
     */
    @MetaData (size=4, scale=0, offset=66, required=false)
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
    @MetaData (size=4, scale=0, offset=70, required=false)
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
    @MetaData (size=8, scale=0, offset=74, required=false)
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
    @MetaData (size=1, scale=0, offset=82, required=false)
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
    @MetaData (size=1, scale=0, offset=83, required=false)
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
    @MetaData (size=3, scale=0, offset=84, required=false)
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
    @MetaData (size=8, scale=0, offset=87, required=false)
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
    @MetaData (size=5, scale=0, offset=95, required=false)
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
    @MetaData (size=8, scale=0, offset=98, required=false)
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
     * Get the value of reversalCode.
     * @return the value of reversalCode.
	 * @see #setReversalCode
     */
    @MetaData (size=1, scale=0, offset=108, required=false)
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
    @MetaData (size=8, scale=0, offset=109, required=false)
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
    @MetaData (size=5, scale=0, offset=117, required=false)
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
    @MetaData (size=1, scale=0, offset=120, required=false)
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
    @MetaData (size=11, scale=2, offset=121, required=false)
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
    @MetaData (size=11, scale=0, offset=127, required=false)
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
    @MetaData (size=2, scale=0, offset=133, required=false)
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
    @MetaData (size=1, scale=0, offset=135, required=false)
    public String getExplodeIndicator();
    	
    /**
     * Set the value of explodeIndicator.
	 * @param value the new value of explodeIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExplodeIndicator
     */
    public void setExplodeIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productCode.
     * @return the value of productCode.
	 * @see #setProductCode
     */
    @MetaData (size=2, scale=0, offset=136, required=false)
    public String getProductCode();
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductCode
     */
    public void setProductCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of systemYear.
     * @return the value of systemYear.
	 * @see #setSystemYear
     */
    @MetaData (size=2, scale=0, offset=143, required=false)
    public Long getSystemYear();
    	
    /**
     * Set the value of systemYear.
	 * @param value the new value of systemYear.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemYear
     */
    public void setSystemYear(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of systemMonth.
     * @return the value of systemMonth.
	 * @see #setSystemMonth
     */
    @MetaData (size=2, scale=0, offset=145, required=false)
    public Long getSystemMonth();
    	
    /**
     * Set the value of systemMonth.
	 * @param value the new value of systemMonth.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemMonth
     */
    public void setSystemMonth(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of systemDay.
     * @return the value of systemDay.
	 * @see #setSystemDay
     */
    @MetaData (size=2, scale=0, offset=147, required=false)
    public Long getSystemDay();
    	
    /**
     * Set the value of systemDay.
	 * @param value the new value of systemDay.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemDay
     */
    public void setSystemDay(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of hourAndMinute.
     * @return the value of hourAndMinute.
	 * @see #setHourAndMinute
     */
    @MetaData (size=4, scale=0, offset=149, required=false)
    public Long getHourAndMinute();
    	
    /**
     * Set the value of hourAndMinute.
	 * @param value the new value of hourAndMinute.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHourAndMinute
     */
    public void setHourAndMinute(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of internExternInd.
     * @return the value of internExternInd.
	 * @see #setInternExternInd
     */
    @MetaData (size=1, scale=0, offset=153, required=false)
    public String getInternExternInd();
    	
    /**
     * Set the value of internExternInd.
	 * @param value the new value of internExternInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInternExternInd
     */
    public void setInternExternInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of batchCode.
     * @return the value of batchCode.
	 * @see #setBatchCode
     */
    @MetaData (size=2, scale=0, offset=154, required=false)
    public String getBatchCode();
    	
    /**
     * Set the value of batchCode.
	 * @param value the new value of batchCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBatchCode
     */
    public void setBatchCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sequenceNo.
     * @return the value of sequenceNo.
	 * @see #setSequenceNo
     */
    @MetaData (size=5, scale=0, offset=156, required=false)
    public Long getSequenceNo();
    	
    /**
     * Set the value of sequenceNo.
	 * @param value the new value of sequenceNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSequenceNo
     */
    public void setSequenceNo(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of clientIdNumber.
     * @return the value of clientIdNumber.
	 * @see #setClientIdNumber
     */
    @MetaData (size=15, scale=0, offset=161, required=false)
    public String getClientIdNumber();
    	
    /**
     * Set the value of clientIdNumber.
	 * @param value the new value of clientIdNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClientIdNumber
     */
    public void setClientIdNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of admnPostNumber.
     * @return the value of admnPostNumber.
	 * @see #setAdmnPostNumber
     */
    @MetaData (size=12, scale=0, offset=176, required=false)
    public String getAdmnPostNumber();
    	
    /**
     * Set the value of admnPostNumber.
	 * @param value the new value of admnPostNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdmnPostNumber
     */
    public void setAdmnPostNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of origEffectiveDate.
     * @return the value of origEffectiveDate.
	 * @see #setOrigEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=188, required=false)
    public Date getOrigEffectiveDate();
    	
    /**
     * Set the value of origEffectiveDate.
	 * @param value the new value of origEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrigEffectiveDate
     */
    public void setOrigEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of recordType.
     * @return the value of recordType.
	 * @see #setRecordType
     */
    @MetaData (size=1, scale=0, offset=196, required=false)
    public String getRecordType();
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecordType
     */
    public void setRecordType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of actionInd.
     * @return the value of actionInd.
	 * @see #setActionInd
     */
    @MetaData (size=1, scale=0, offset=197, required=false)
    public String getActionInd();
    	
    /**
     * Set the value of actionInd.
	 * @param value the new value of actionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getActionInd
     */
    public void setActionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyProcessDate.
     * @return the value of historyProcessDate.
	 * @see #setHistoryProcessDate
     */
    @MetaData (size=8, scale=0, offset=198, required=false)
    public Date getHistoryProcessDate();
    	
    /**
     * Set the value of historyProcessDate.
	 * @param value the new value of historyProcessDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryProcessDate
     */
    public void setHistoryProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pplusFutureUse.
     * @return the value of pplusFutureUse.
	 * @see #setPplusFutureUse
     */
    @MetaData (size=37, scale=0, offset=206, required=false)
    public String getPplusFutureUse();
    	
    /**
     * Set the value of pplusFutureUse.
	 * @param value the new value of pplusFutureUse.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPplusFutureUse
     */
    public void setPplusFutureUse(String value) throws BusinessObjectException;
    
    /**
     * Get the value of BalanceAdjustmentErrorCode.
	 * @return the value of BalanceAdjustmentErrorCode
     */
    @MetaData (size=4, occurrenceCount=10, offset=243)
    public List<BalanceAdjustmentErrorCode> getBalanceAdjustmentErrorCode();
    
    /**
     * Create an new instance of BalanceAdjustmentErrorCodeCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public BalanceAdjustmentErrorCode createBalanceAdjustmentErrorCode() throws BusinessObjectException;
    
    /**
	 * Remove an object from the BalanceAdjustmentErrorCode list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeBalanceAdjustmentErrorCode(BalanceAdjustmentErrorCode value) throws BusinessObjectException;
    
    
    /**
     * Get the value of fundNumber.
     * @return the value of fundNumber.
	 * @see #setFundNumber
     */
    @MetaData (size=3, scale=0, offset=283, required=false)
    public String getFundNumber();
    	
    /**
     * Set the value of fundNumber.
	 * @param value the new value of fundNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFundNumber
     */
    public void setFundNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartnerIdNum.
     * @return the value of tradePartnerIdNum.
	 * @see #setTradePartnerIdNum
     */
    @MetaData (size=20, scale=0, offset=324, required=false)
    public String getTradePartnerIdNum();
    	
    /**
     * Set the value of tradePartnerIdNum.
	 * @param value the new value of tradePartnerIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePartnerIdNum
     */
    public void setTradePartnerIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clearinghouseName.
     * @return the value of clearinghouseName.
	 * @see #setClearinghouseName
     */
    @MetaData (size=30, scale=0, offset=344, required=false)
    public String getClearinghouseName();
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartnerCtlNum.
     * @return the value of tradePartnerCtlNum.
	 * @see #setTradePartnerCtlNum
     */
    @MetaData (size=30, scale=0, offset=374, required=false)
    public String getTradePartnerCtlNum();
    	
    /**
     * Set the value of tradePartnerCtlNum.
	 * @param value the new value of tradePartnerCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePartnerCtlNum
     */
    public void setTradePartnerCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clearinghouseCtlNum.
     * @return the value of clearinghouseCtlNum.
	 * @see #setClearinghouseCtlNum
     */
    @MetaData (size=30, scale=0, offset=404, required=false)
    public String getClearinghouseCtlNum();
    	
    /**
     * Set the value of clearinghouseCtlNum.
	 * @param value the new value of clearinghouseCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseCtlNum
     */
    public void setClearinghouseCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distribCustAcctNum.
     * @return the value of distribCustAcctNum.
	 * @see #setDistribCustAcctNum
     */
    @MetaData (size=30, scale=0, offset=434, required=false)
    public String getDistribCustAcctNum();
    	
    /**
     * Set the value of distribCustAcctNum.
	 * @param value the new value of distribCustAcctNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistribCustAcctNum
     */
    public void setDistribCustAcctNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distribTrxIdNum.
     * @return the value of distribTrxIdNum.
	 * @see #setDistribTrxIdNum
     */
    @MetaData (size=30, scale=0, offset=464, required=false)
    public String getDistribTrxIdNum();
    	
    /**
     * Set the value of distribTrxIdNum.
	 * @param value the new value of distribTrxIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistribTrxIdNum
     */
    public void setDistribTrxIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of applicationCtlNum.
     * @return the value of applicationCtlNum.
	 * @see #setApplicationCtlNum
     */
    @MetaData (size=20, scale=0, offset=494, required=false)
    public String getApplicationCtlNum();
    	
    /**
     * Set the value of applicationCtlNum.
	 * @param value the new value of applicationCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApplicationCtlNum
     */
    public void setApplicationCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of fillerFutureUse.
     * @return the value of fillerFutureUse.
	 * @see #setFillerFutureUse
     */
    @MetaData (size=68, scale=0, offset=514, required=false)
    public String getFillerFutureUse();
    	
    /**
     * Set the value of fillerFutureUse.
	 * @param value the new value of fillerFutureUse.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFillerFutureUse
     */
    public void setFillerFutureUse(String value) throws BusinessObjectException;
    
    /**
     * Get the value of description.
     * @return the value of description.
	 * @see #setDescription
     */
    @MetaData (size=40, scale=0, offset=582, required=false)
    public String getDescription();
    	
    /**
     * Set the value of description.
	 * @param value the new value of description.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDescription
     */
    public void setDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountAffected.
     * @return the value of accountAffected.
	 * @see #setAccountAffected
     */
    @MetaData (size=4, scale=0, offset=622, required=true, avref="AccountAffected")
    public String getAccountAffected();
    	
    /**
     * Set the value of accountAffected.
	 * @param value the new value of accountAffected.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountAffected
     */
    public void setAccountAffected(String value) throws BusinessObjectException;
    
    /**
     * Get the value of offsetAccountNumber.
     * @return the value of offsetAccountNumber.
	 * @see #setOffsetAccountNumber
     */
    @MetaData (size=20, scale=0, offset=626, required=false)
    public String getOffsetAccountNumber();
    	
    /**
     * Set the value of offsetAccountNumber.
	 * @param value the new value of offsetAccountNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOffsetAccountNumber
     */
    public void setOffsetAccountNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of adjustmentAmount.
     * @return the value of adjustmentAmount.
	 * @see #setAdjustmentAmount
     */
    @MetaData (size=11, scale=2, offset=657, required=true)
    public Double getAdjustmentAmount();
    	
    /**
     * Set the value of adjustmentAmount.
	 * @param value the new value of adjustmentAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdjustmentAmount
     */
    public void setAdjustmentAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of checkDate.
     * @return the value of checkDate.
	 * @see #setCheckDate
     */
    @MetaData (size=8, scale=0, offset=663, required=false)
    public Date getCheckDate();
    	
    /**
     * Set the value of checkDate.
	 * @param value the new value of checkDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCheckDate
     */
    public void setCheckDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of checkNumber.
     * @return the value of checkNumber.
	 * @see #setCheckNumber
     */
    @MetaData (size=6, scale=0, offset=671, required=false)
    public String getCheckNumber();
    	
    /**
     * Set the value of checkNumber.
	 * @param value the new value of checkNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCheckNumber
     */
    public void setCheckNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of debitCreditCode.
     * @return the value of debitCreditCode.
	 * @see #setDebitCreditCode
     */
    @MetaData (size=1, scale=0, offset=677, required=true, avref="DebitCreditInd")
    public String getDebitCreditCode();
    	
    /**
     * Set the value of debitCreditCode.
	 * @param value the new value of debitCreditCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDebitCreditCode
     */
    public void setDebitCreditCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of acctgGenerationInd.
     * @return the value of acctgGenerationInd.
	 * @see #setAcctgGenerationInd
     */
    @MetaData (size=1, scale=0, offset=678, required=false)
    public String getAcctgGenerationInd();
    	
    /**
     * Set the value of acctgGenerationInd.
	 * @param value the new value of acctgGenerationInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAcctgGenerationInd
     */
    public void setAcctgGenerationInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of earningsSourceR.
     * @return the value of earningsSourceR.
	 * @see #setEarningsSourceR
     */
    @MetaData (size=2, scale=0, offset=679, required=true, avref="EarningsSource")
    public String getEarningsSourceR();
    	
    /**
     * Set the value of earningsSourceR.
	 * @param value the new value of earningsSourceR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEarningsSourceR
     */
    public void setEarningsSourceR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of earningsSource.
     * @return the value of earningsSource.
	 * @see #setEarningsSource
     */
    @MetaData (size=2, scale=0, offset=679, required=false)
    public Long getEarningsSource();
    	
    /**
     * Set the value of earningsSource.
	 * @param value the new value of earningsSource.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEarningsSource
     */
    public void setEarningsSource(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of businessCodeR.
     * @return the value of businessCodeR.
	 * @see #setBusinessCodeR
     */
    @MetaData (size=2, scale=0, offset=681, required=false, avref="CajBusinessCode")
    public String getBusinessCodeR();
    	
    /**
     * Set the value of businessCodeR.
	 * @param value the new value of businessCodeR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessCodeR
     */
    public void setBusinessCodeR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of businessCode.
     * @return the value of businessCode.
	 * @see #setBusinessCode
     */
    @MetaData (size=2, scale=0, offset=681, required=false)
    public Long getBusinessCode();
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of productType.
     * @return the value of productType.
	 * @see #setProductType
     */
    @MetaData (size=10, scale=0, offset=683, required=false)
    public String getProductType();
    	
    /**
     * Set the value of productType.
	 * @param value the new value of productType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductType
     */
    public void setProductType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=693, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of assigneeTaxNumber.
     * @return the value of assigneeTaxNumber.
	 * @see #setAssigneeTaxNumber
     */
    @MetaData (size=15, scale=0, offset=696, required=false)
    public String getAssigneeTaxNumber();
    	
    /**
     * Set the value of assigneeTaxNumber.
	 * @param value the new value of assigneeTaxNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssigneeTaxNumber
     */
    public void setAssigneeTaxNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of assigneeSuffix.
     * @return the value of assigneeSuffix.
	 * @see #setAssigneeSuffix
     */
    @MetaData (size=1, scale=0, offset=711, required=false)
    public String getAssigneeSuffix();
    	
    /**
     * Set the value of assigneeSuffix.
	 * @param value the new value of assigneeSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssigneeSuffix
     */
    public void setAssigneeSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of decreaseTaxInc.
     * @return the value of decreaseTaxInc.
	 * @see #setDecreaseTaxInc
     */
    @MetaData (size=1, scale=0, offset=712, required=false)
    public String getDecreaseTaxInc();
    	
    /**
     * Set the value of decreaseTaxInc.
	 * @param value the new value of decreaseTaxInc.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDecreaseTaxInc
     */
    public void setDecreaseTaxInc(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAccountId.
     * @return the value of agentAccountId.
	 * @see #setAgentAccountId
     */
    @MetaData (size=6, scale=0, offset=713, required=false)
    public String getAgentAccountId();
    	
    /**
     * Set the value of agentAccountId.
	 * @param value the new value of agentAccountId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAccountId
     */
    public void setAgentAccountId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of compElementOrGroup.
     * @return the value of compElementOrGroup.
	 * @see #setCompElementOrGroup
     */
    @MetaData (size=6, scale=0, offset=719, required=false)
    public String getCompElementOrGroup();
    	
    /**
     * Set the value of compElementOrGroup.
	 * @param value the new value of compElementOrGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompElementOrGroup
     */
    public void setCompElementOrGroup(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productGroup.
     * @return the value of productGroup.
	 * @see #setProductGroup
     */
    @MetaData (size=8, scale=0, offset=725, required=false)
    public String getProductGroup();
    	
    /**
     * Set the value of productGroup.
	 * @param value the new value of productGroup.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductGroup
     */
    public void setProductGroup(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distMemoCode.
     * @return the value of distMemoCode.
	 * @see #setDistMemoCode
     */
    @MetaData (size=2, scale=0, offset=733, required=false)
    public String getDistMemoCode();
    	
    /**
     * Set the value of distMemoCode.
	 * @param value the new value of distMemoCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistMemoCode
     */
    public void setDistMemoCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of legacyId.
     * @return the value of legacyId.
	 * @see #setLegacyId
     */
    @MetaData (size=10, scale=0, offset=735, required=false)
    public String getLegacyId();
    	
    /**
     * Set the value of legacyId.
	 * @param value the new value of legacyId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLegacyId
     */
    public void setLegacyId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of batchControlNumber.
     * @return the value of batchControlNumber.
	 * @see #setBatchControlNumber
     */
    @MetaData (size=6, scale=0, offset=745, required=false)
    public Long getBatchControlNumber();
    	
    /**
     * Set the value of batchControlNumber.
	 * @param value the new value of batchControlNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBatchControlNumber
     */
    public void setBatchControlNumber(Long value) throws BusinessObjectException;
}
