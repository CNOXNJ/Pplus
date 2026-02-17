package com.csc.fsg.life.pplus.policy.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.pplus.arch.bo.RealTimeFinancialTransaction;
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
 * Interface for PaymentTransaction object.
 */
public interface PaymentTransaction
	extends UserContextAware, RealTimeFinancialTransaction 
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
     * Get the value of origProcessDate.
     * @return the value of origProcessDate.
	 * @see #setOrigProcessDate
     */
    @MetaData (size=8, scale=0, offset=206, required=false)
    public Date getOrigProcessDate();
    	
    /**
     * Set the value of origProcessDate.
	 * @param value the new value of origProcessDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrigProcessDate
     */
    public void setOrigProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pplusFutureUse.
     * @return the value of pplusFutureUse.
	 * @see #setPplusFutureUse
     */
    @MetaData (size=29, scale=0, offset=214, required=false)
    public String getPplusFutureUse();
    	
    /**
     * Set the value of pplusFutureUse.
	 * @param value the new value of pplusFutureUse.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPplusFutureUse
     */
    public void setPplusFutureUse(String value) throws BusinessObjectException;
    
    /**
     * Get the value of PaymentTransactionErrorCode.
	 * @return the value of PaymentTransactionErrorCode
     */
    @MetaData (size=4, occurrenceCount=10, offset=243)
    public List<PaymentTransactionErrorCode> getPaymentTransactionErrorCode();
    
    /**
     * Create an new instance of PaymentTransactionErrorCodeCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PaymentTransactionErrorCode createPaymentTransactionErrorCode() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PaymentTransactionErrorCode list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePaymentTransactionErrorCode(PaymentTransactionErrorCode value) throws BusinessObjectException;
    
    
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
     * Get the value of insuredLastName.
     * @return the value of insuredLastName.
	 * @see #setInsuredLastName
     */
    @MetaData (size=35, scale=0, offset=582, required=false)
    public String getInsuredLastName();
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyStatus.
     * @return the value of policyStatus.
	 * @see #setPolicyStatus
     */
    @MetaData (size=1, scale=0, offset=617, required=false)
    public String getPolicyStatus();
    	
    /**
     * Set the value of policyStatus.
	 * @param value the new value of policyStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyStatus
     */
    public void setPolicyStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageQualifier.
     * @return the value of coverageQualifier.
	 * @see #setCoverageQualifier
     */
    @MetaData (size=40, scale=0, offset=618, required=false)
    public String getCoverageQualifier();
    	
    /**
     * Set the value of coverageQualifier.
	 * @param value the new value of coverageQualifier.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageQualifier
     */
    public void setCoverageQualifier(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cqFormatMethod.
     * @return the value of cqFormatMethod.
	 * @see #setCqFormatMethod
     */
    @MetaData (size=1, scale=0, offset=657, required=false)
    public String getCqFormatMethod();
    	
    /**
     * Set the value of cqFormatMethod.
	 * @param value the new value of cqFormatMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCqFormatMethod
     */
    public void setCqFormatMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgType.
     * @return the value of cvgType.
	 * @see #setCvgType
     */
    @MetaData (size=2, scale=0, offset=658, required=false)
    public String getCvgType();
    	
    /**
     * Set the value of cvgType.
	 * @param value the new value of cvgType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgType
     */
    public void setCvgType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgEffDte.
     * @return the value of cvgEffDte.
	 * @see #setCvgEffDte
     */
    @MetaData (size=8, scale=0, offset=660, required=false)
    public Date getCvgEffDte();
    	
    /**
     * Set the value of cvgEffDte.
	 * @param value the new value of cvgEffDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgEffDte
     */
    public void setCvgEffDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgAppSignDte.
     * @return the value of cvgAppSignDte.
	 * @see #setCvgAppSignDte
     */
    @MetaData (size=8, scale=0, offset=668, required=false)
    public Date getCvgAppSignDte();
    	
    /**
     * Set the value of cvgAppSignDte.
	 * @param value the new value of cvgAppSignDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgAppSignDte
     */
    public void setCvgAppSignDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgPlanCode.
     * @return the value of cvgPlanCode.
	 * @see #setCvgPlanCode
     */
    @MetaData (size=6, scale=0, offset=676, required=false)
    public String getCvgPlanCode();
    	
    /**
     * Set the value of cvgPlanCode.
	 * @param value the new value of cvgPlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgPlanCode
     */
    public void setCvgPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgPiece.
     * @return the value of cvgPiece.
	 * @see #setCvgPiece
     */
    @MetaData (size=1, scale=0, offset=682, required=false)
    public String getCvgPiece();
    	
    /**
     * Set the value of cvgPiece.
	 * @param value the new value of cvgPiece.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgPiece
     */
    public void setCvgPiece(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumCategory.
     * @return the value of premiumCategory.
	 * @see #setPremiumCategory
     */
    @MetaData (size=1, scale=0, offset=758, required=false, avref="CommCategoryInd")
    public String getPremiumCategory();
    	
    /**
     * Set the value of premiumCategory.
	 * @param value the new value of premiumCategory.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumCategory
     */
    public void setPremiumCategory(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionIndicator.
     * @return the value of commissionIndicator.
	 * @see #setCommissionIndicator
     */
    @MetaData (size=1, scale=0, offset=759, required=false)
    public String getCommissionIndicator();
    	
    /**
     * Set the value of commissionIndicator.
	 * @param value the new value of commissionIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionIndicator
     */
    public void setCommissionIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of multiplePymtInd.
     * @return the value of multiplePymtInd.
	 * @see #setMultiplePymtInd
     */
    @MetaData (size=2, scale=0, offset=760, required=false)
    public Long getMultiplePymtInd();
    	
    /**
     * Set the value of multiplePymtInd.
	 * @param value the new value of multiplePymtInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMultiplePymtInd
     */
    public void setMultiplePymtInd(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of _1035Indicator.
     * @return the value of _1035Indicator.
	 * @see #set_1035Indicator
     */
    @MetaData (size=1, scale=0, offset=762, required=false)
    public String get_1035Indicator();
    	
    /**
     * Set the value of _1035Indicator.
	 * @param value the new value of _1035Indicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #get_1035Indicator
     */
    public void set_1035Indicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of initialPaymentIndicator.
     * @return the value of initialPaymentIndicator.
	 * @see #setInitialPaymentIndicator
     */
    @MetaData (size=1, scale=0, offset=763, required=false)
    public String getInitialPaymentIndicator();
    	
    /**
     * Set the value of initialPaymentIndicator.
	 * @param value the new value of initialPaymentIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInitialPaymentIndicator
     */
    public void setInitialPaymentIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of percentOverride.
     * @return the value of percentOverride.
	 * @see #setPercentOverride
     */
    @MetaData (size=5, scale=2, offset=764, required=false)
    public Double getPercentOverride();
    	
    /**
     * Set the value of percentOverride.
	 * @param value the new value of percentOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPercentOverride
     */
    public void setPercentOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of pctOverride.
     * @return the value of pctOverride.
	 * @see #setPctOverride
     */
    @MetaData (size=5, scale=4, offset=764, required=false)
    public Double getPctOverride();
    	
    /**
     * Set the value of pctOverride.
	 * @param value the new value of pctOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPctOverride
     */
    public void setPctOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of durationOverride.
     * @return the value of durationOverride.
	 * @see #setDurationOverride
     */
    @MetaData (size=3, scale=0, offset=767, required=false)
    public Long getDurationOverride();
    	
    /**
     * Set the value of durationOverride.
	 * @param value the new value of durationOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDurationOverride
     */
    public void setDurationOverride(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of durationAdjustment.
     * @return the value of durationAdjustment.
	 * @see #setDurationAdjustment
     */
    @MetaData (size=3, scale=0, offset=769, required=false)
    public Long getDurationAdjustment();
    	
    /**
     * Set the value of durationAdjustment.
	 * @param value the new value of durationAdjustment.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDurationAdjustment
     */
    public void setDurationAdjustment(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of surrenderedAmount.
     * @return the value of surrenderedAmount.
	 * @see #setSurrenderedAmount
     */
    @MetaData (size=11, scale=2, offset=771, required=false)
    public Double getSurrenderedAmount();
    	
    /**
     * Set the value of surrenderedAmount.
	 * @param value the new value of surrenderedAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSurrenderedAmount
     */
    public void setSurrenderedAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of surrdByFileCode.
     * @return the value of surrdByFileCode.
	 * @see #setSurrdByFileCode
     */
    @MetaData (size=5, scale=0, offset=777, required=false)
    public Long getSurrdByFileCode();
    	
    /**
     * Set the value of surrdByFileCode.
	 * @param value the new value of surrdByFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSurrdByFileCode
     */
    public void setSurrdByFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=780, required=false)
    public String getUserArea1();
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea2.
     * @return the value of userArea2.
	 * @see #setUserArea2
     */
    @MetaData (size=60, scale=0, offset=840, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trxDescription.
     * @return the value of trxDescription.
	 * @see #setTrxDescription
     */
    @MetaData (size=40, scale=0, offset=900, required=false)
    public String getTrxDescription();
    	
    /**
     * Set the value of trxDescription.
	 * @param value the new value of trxDescription.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxDescription
     */
    public void setTrxDescription(String value) throws BusinessObjectException;
    
    /**
     * Get the value of percentOverrideIndicator.
     * @return the value of percentOverrideIndicator.
	 * @see #setPercentOverrideIndicator
     */
    @MetaData (size=1, scale=0, offset=940, required=false)
    public String getPercentOverrideIndicator();
    	
    /**
     * Set the value of percentOverrideIndicator.
	 * @param value the new value of percentOverrideIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPercentOverrideIndicator
     */
    public void setPercentOverrideIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassCode.
     * @return the value of specialClassCode.
	 * @see #setSpecialClassCode
     */
    @MetaData (size=2, scale=0, offset=941, required=false)
    public String getSpecialClassCode();
    	
    /**
     * Set the value of specialClassCode.
	 * @param value the new value of specialClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialClassCode
     */
    public void setSpecialClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumClassCode.
     * @return the value of premiumClassCode.
	 * @see #setPremiumClassCode
     */
    @MetaData (size=1, scale=0, offset=943, required=false)
    public String getPremiumClassCode();
    	
    /**
     * Set the value of premiumClassCode.
	 * @param value the new value of premiumClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumClassCode
     */
    public void setPremiumClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sequenceCapIndicator.
     * @return the value of sequenceCapIndicator.
	 * @see #setSequenceCapIndicator
     */
    @MetaData (size=1, scale=0, offset=944, required=false)
    public String getSequenceCapIndicator();
    	
    /**
     * Set the value of sequenceCapIndicator.
	 * @param value the new value of sequenceCapIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSequenceCapIndicator
     */
    public void setSequenceCapIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planFirstDepositDate.
     * @return the value of planFirstDepositDate.
	 * @see #setPlanFirstDepositDate
     */
    @MetaData (size=8, scale=0, offset=945, required=false)
    public Date getPlanFirstDepositDate();
    	
    /**
     * Set the value of planFirstDepositDate.
	 * @param value the new value of planFirstDepositDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanFirstDepositDate
     */
    public void setPlanFirstDepositDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumRateFactor.
     * @return the value of premiumRateFactor.
	 * @see #setPremiumRateFactor
     */
    @MetaData (size=5, scale=3, offset=953, required=false)
    public Double getPremiumRateFactor();
    	
    /**
     * Set the value of premiumRateFactor.
	 * @param value the new value of premiumRateFactor.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumRateFactor
     */
    public void setPremiumRateFactor(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of contraPremiumInd.
     * @return the value of contraPremiumInd.
	 * @see #setContraPremiumInd
     */
    @MetaData (size=1, scale=0, offset=956, required=false)
    public String getContraPremiumInd();
    	
    /**
     * Set the value of contraPremiumInd.
	 * @param value the new value of contraPremiumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContraPremiumInd
     */
    public void setContraPremiumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRteVarCdeA.
     * @return the value of commRteVarCdeA.
	 * @see #setCommRteVarCdeA
     */
    @MetaData (size=2, scale=0, offset=957, required=false)
    public String getCommRteVarCdeA();
    	
    /**
     * Set the value of commRteVarCdeA.
	 * @param value the new value of commRteVarCdeA.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRteVarCdeA
     */
    public void setCommRteVarCdeA(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRteVarCdeB.
     * @return the value of commRteVarCdeB.
	 * @see #setCommRteVarCdeB
     */
    @MetaData (size=2, scale=0, offset=959, required=false)
    public String getCommRteVarCdeB();
    	
    /**
     * Set the value of commRteVarCdeB.
	 * @param value the new value of commRteVarCdeB.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRteVarCdeB
     */
    public void setCommRteVarCdeB(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRteVarCdeC.
     * @return the value of commRteVarCdeC.
	 * @see #setCommRteVarCdeC
     */
    @MetaData (size=2, scale=0, offset=961, required=false)
    public String getCommRteVarCdeC();
    	
    /**
     * Set the value of commRteVarCdeC.
	 * @param value the new value of commRteVarCdeC.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRteVarCdeC
     */
    public void setCommRteVarCdeC(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nsfIndicator.
     * @return the value of nsfIndicator.
	 * @see #setNsfIndicator
     */
    @MetaData (size=1, scale=0, offset=963, required=false)
    public String getNsfIndicator();
    	
    /**
     * Set the value of nsfIndicator.
	 * @param value the new value of nsfIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNsfIndicator
     */
    public void setNsfIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planCodeOverride.
     * @return the value of planCodeOverride.
	 * @see #setPlanCodeOverride
     */
    @MetaData (size=6, scale=0, offset=964, required=false)
    public String getPlanCodeOverride();
    	
    /**
     * Set the value of planCodeOverride.
	 * @param value the new value of planCodeOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanCodeOverride
     */
    public void setPlanCodeOverride(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planOverrideIndicator.
     * @return the value of planOverrideIndicator.
	 * @see #setPlanOverrideIndicator
     */
    @MetaData (size=1, scale=0, offset=970, required=false)
    public String getPlanOverrideIndicator();
    	
    /**
     * Set the value of planOverrideIndicator.
	 * @param value the new value of planOverrideIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanOverrideIndicator
     */
    public void setPlanOverrideIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nonStandardIndicator.
     * @return the value of nonStandardIndicator.
	 * @see #setNonStandardIndicator
     */
    @MetaData (size=1, scale=0, offset=1000, required=false)
    public String getNonStandardIndicator();
    	
    /**
     * Set the value of nonStandardIndicator.
	 * @param value the new value of nonStandardIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNonStandardIndicator
     */
    public void setNonStandardIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassCommissionCode.
     * @return the value of specialClassCommissionCode.
	 * @see #setSpecialClassCommissionCode
     */
    @MetaData (size=1, scale=0, offset=1001, required=false)
    public String getSpecialClassCommissionCode();
    	
    /**
     * Set the value of specialClassCommissionCode.
	 * @param value the new value of specialClassCommissionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialClassCommissionCode
     */
    public void setSpecialClassCommissionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassCommissionInd.
     * @return the value of specialClassCommissionInd.
	 * @see #setSpecialClassCommissionInd
     */
    @MetaData (size=1, scale=0, offset=1002, required=false)
    public String getSpecialClassCommissionInd();
    	
    /**
     * Set the value of specialClassCommissionInd.
	 * @param value the new value of specialClassCommissionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialClassCommissionInd
     */
    public void setSpecialClassCommissionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassPremium.
     * @return the value of specialClassPremium.
	 * @see #setSpecialClassPremium
     */
    @MetaData (size=11, scale=2, offset=1003, required=false)
    public Double getSpecialClassPremium();
    	
    /**
     * Set the value of specialClassPremium.
	 * @param value the new value of specialClassPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialClassPremium
     */
    public void setSpecialClassPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of ratingFactorCommissionCode.
     * @return the value of ratingFactorCommissionCode.
	 * @see #setRatingFactorCommissionCode
     */
    @MetaData (size=1, scale=0, offset=1009, required=false)
    public String getRatingFactorCommissionCode();
    	
    /**
     * Set the value of ratingFactorCommissionCode.
	 * @param value the new value of ratingFactorCommissionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRatingFactorCommissionCode
     */
    public void setRatingFactorCommissionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ratingFactorCommissionInd.
     * @return the value of ratingFactorCommissionInd.
	 * @see #setRatingFactorCommissionInd
     */
    @MetaData (size=1, scale=0, offset=1010, required=false)
    public String getRatingFactorCommissionInd();
    	
    /**
     * Set the value of ratingFactorCommissionInd.
	 * @param value the new value of ratingFactorCommissionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRatingFactorCommissionInd
     */
    public void setRatingFactorCommissionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ratingFactorPremium.
     * @return the value of ratingFactorPremium.
	 * @see #setRatingFactorPremium
     */
    @MetaData (size=11, scale=2, offset=1011, required=false)
    public Double getRatingFactorPremium();
    	
    /**
     * Set the value of ratingFactorPremium.
	 * @param value the new value of ratingFactorPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRatingFactorPremium
     */
    public void setRatingFactorPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of PaymentTransactionFlatExtraInfo.
	 * @return the value of PaymentTransactionFlatExtraInfo
     */
    @MetaData (size=8, occurrenceCount=6, offset=1017)
    public List<PaymentTransactionFlatExtraInfo> getPaymentTransactionFlatExtraInfo();
    
    /**
     * Create an new instance of PaymentTransactionFlatExtraInfoCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PaymentTransactionFlatExtraInfo createPaymentTransactionFlatExtraInfo() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PaymentTransactionFlatExtraInfo list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePaymentTransactionFlatExtraInfo(PaymentTransactionFlatExtraInfo value) throws BusinessObjectException;
    
    
    /**
     * Get the value of basisAmount.
     * @return the value of basisAmount.
	 * @see #setBasisAmount
     */
    @MetaData (size=11, scale=2, offset=1065, required=false)
    public Double getBasisAmount();
    	
    /**
     * Set the value of basisAmount.
	 * @param value the new value of basisAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBasisAmount
     */
    public void setBasisAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of priorPaidToDate.
     * @return the value of priorPaidToDate.
	 * @see #setPriorPaidToDate
     */
    @MetaData (size=8, scale=0, offset=1071, required=false)
    public Date getPriorPaidToDate();
    	
    /**
     * Set the value of priorPaidToDate.
	 * @param value the new value of priorPaidToDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPriorPaidToDate
     */
    public void setPriorPaidToDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of paidToDate.
     * @return the value of paidToDate.
	 * @see #setPaidToDate
     */
    @MetaData (size=8, scale=0, offset=1079, required=false)
    public Date getPaidToDate();
    	
    /**
     * Set the value of paidToDate.
	 * @param value the new value of paidToDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidToDate
     */
    public void setPaidToDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of totalPolicyCommissions.
     * @return the value of totalPolicyCommissions.
	 * @see #setTotalPolicyCommissions
     */
    @MetaData (size=11, scale=2, offset=1087, required=false)
    public Double getTotalPolicyCommissions();
    	
    /**
     * Set the value of totalPolicyCommissions.
	 * @param value the new value of totalPolicyCommissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalPolicyCommissions
     */
    public void setTotalPolicyCommissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of lastFinActivityDate.
     * @return the value of lastFinActivityDate.
	 * @see #setLastFinActivityDate
     */
    @MetaData (size=8, scale=0, offset=1093, required=false)
    public Date getLastFinActivityDate();
    	
    /**
     * Set the value of lastFinActivityDate.
	 * @param value the new value of lastFinActivityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastFinActivityDate
     */
    public void setLastFinActivityDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumDuration.
     * @return the value of premiumDuration.
	 * @see #setPremiumDuration
     */
    @MetaData (size=3, scale=0, offset=1101, required=false)
    public String getPremiumDuration();
    	
    /**
     * Set the value of premiumDuration.
	 * @param value the new value of premiumDuration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumDuration
     */
    public void setPremiumDuration(String value) throws BusinessObjectException;
}
